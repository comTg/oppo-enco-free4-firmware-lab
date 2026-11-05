# 当前欢律 17.6.5：低版本升级门槛与回包边界

## 审查对象

- 文件：`phone-base.apk`，来自本任务只读拉取的手机实际 base.apk。
- 包名／版本：`com.heytap.headset`，17.6.5，versionCode 117006005。
- 大小：26297357 字节。
- SHA256：`eacb314e092cfb6c2f075eee834498412255cadf184978f3dc16400f6e1dd5d4`。

本次没有接触手机或耳机。先读取 DEX SourceFile，随后仅对四个相关类运行 JADX 单类输出；未重新反编译整个 APK。`sourcefile-targets.json` 保留原始 DEX 名称和 SourceFile 对应关系。

## 核心结论

**当前 17.6.5 的正常发现新版本界面和自动 OTA 均仍拒绝候选版本 ≤ 当前版本。123 相对于 138 会落入低版本分支。** 这是 App 特定路径中的限制，不能外推为耳机内部的防回退机制已经被定位。

| 路径 | 实际位置 | 静态行为 |
| --- | --- | --- |
| 正常升级界面发现版本 | `FirmwareUpgradeFragment.java:860`，完整类名 `com.oplus.melody.ui.component.detail.automaticfirmwareupdate.FirmwareUpgradeFragment`，方法 `L(FirmwareDTO, boolean)`；第 899–939 行 | 从 DTO 取候选软件版本、从耳机版本列表取当前版本，比较后，相同走无新版本分支；候选较低在第 927–939 行清理状态并返回，不进入第 942 行的发现新版本显示／升级分支。 |
| 自动 OTA | `FirmwareRepositoryServerImpl.java:559`，原 DEX 类 `va.m`，JADX 包别名 `p326va.m`，方法 `u(String)`，内联原类 `va.g.apply(Object)`；第 575–596 行 | 第 581–582 行 `C0890q.b(softwareVersion, current) <= 0` 时抛 304、日志 `Firmware not modified`，在下载／启动 OTA 前停止。 |
| 已进行升级的 UI 恢复 | `FirmwareUpgradeFragment.java:978`，方法 `P(FirmwareDTO)`；第 1006–1009 行 | 同样比较版本；≤ 当前版本直接返回，不恢复为新版本提示。 |

版本比较 helper 是原 DEX `com.oplus.melody.common.util.q.b(String,String)`，JADX 别名 `C0890q`，输出 `FirmwareUtils.java:30–56`：把 null 当空串，将两个字符串左补零至相同长度，然后 `String.compareTo`。这里是三位数字软件版本 123／138，不应误读为硬件版本比较或语义化版本解析。

界面方法 `L` 前面有“已有升级阶段／正在升级”恢复状态分支，本报告限定的是正常发现新版本流程，未声称这个比较覆盖所有内部入口。

## 本地升级入口能证明什么

`FirmwareRepositoryServerImpl.java:202–216` 的 `handleMessage` 分支 16013 确实存在：从 Bundle 取升级类型、蓝牙地址和本地路径，构造 File，设置状态后调用 `v(File,String,int)`。

`v` 在第 619–626 行设置 upgradeType，调用 `Wa.a.S(context,type,1,address,file.getAbsolutePath())`。`core-bytecode.json` 中的原 DEX `Wa.a.S` 进一步证明它组装 command 1008 的 Intent，参数名为 `param_upgrade_type`、`param_address`、`param_file_path`、`param_upgrade_device_type`，再交给 `Wa.a.N`。

该分支及 helper 本身没有上述候选版本比较，但这**只证明内部存在提交本地路径的代码通道**。本次没有验证普通用户 UI 可进入、IPC 可达性、后续 UpgradeManager 文件检查、设备端对低版本／签名／包格式的接受条件，也未运行它。不能据此认定 138→123 可降级，更不能据此认定失联后可恢复。

## commit 回包不能证明回滚或启动成功

状态机原 DEX 类 `y8.d`，输出 `UpgradeStateMachine.java`。内部 `f` 是 `UpdateState`，方法 `c(Message)`：

- 第 1179–1187 行：前台路径发送 774／`0x0306 COMMIT_REQ`；后台类型 1 分支可直接结束当前升级流程。
- 第 1188–1204 行：收到 33542／`0x8306 COMMIT_CFM`，要求 payload 恰好 1 字节，将该字节当结果传给内部 finish 事件。
- `FirmwareRepositoryServerImpl.java:103–126` 的 finish 回调把 finish status 0 当成功状态，并记录／通知上层。

这一字节没有实际运行软件版本、启动后 hash、当前槽位、可回滚槽位或恢复入口信息。因此**单看 commit 成功回包或 finish status 0，不能证明重启后已经运行 123，也不能证明存在双槽回滚、坏包自动回退或硬砖恢复**。这里没有否定 App 其他阶段可能再查询版本；只是这两个回包／回调本身不能建立这些保证。

## 可复核字节码与工具边界

`core-bytecode.json` 保存原 DEX 指令，作为关键判断的第二种表示：

- Fragment `L`：offset `0x15a` 调比较 helper；`0x1ae` 用 `if-gez` 跳过低版本处理；负值分支日志位于 `0x1b2`，在 `0x1e0` 返回。
- Fragment `P`：offset `0xc0` 调比较；`0xc8 if-gtz` 仅允许正值继续。
- `va.g.apply`：offset `0x2e` 调比较；`0x36 if-lez` 跳到 304 异常构造分支。
- `y8.d$f.c`：保留 commit handler 完整指令，确认 length == 1 和结果字节的处理。

四个单类输出中 Repository／FirmwareUtils 的 JADX 退出码为 0；Fragment／UpgradeStateMachine 的退出码为 3。所需方法有完整输出，没有被当作全类无错误编译成功；上述核心分支另以原始 DEX 指令核对。没有基于 JADX 退出码或可读代码就声称运行验证。

结论边界：**正常 UI／自动 OTA 的 App 低版本限制得到确认；当前设备是否能接受低版本、重启后能否正常运行，以及固件损坏后能否恢复，仍未由本次静态检查证明。**
