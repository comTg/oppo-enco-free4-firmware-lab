# 当前已安装欢律的本地固件入口检查

对象：只读 `recovery-audit/current-app/phone-base.apk`，17.6.5／117006005，SHA256 `eacb314e092cfb6c2f075eee834498412255cadf184978f3dc16400f6e1dd5d4`。

**没有找到能从当前现成 App 正常进入的本地固件选择／升级路由。** 当前证据不支持把内部 16013 或 command 1008 直接交给别的普通 App 调用。此结论是静态路径检查，不是已在手机上尝试启动，也不是所有反射／动态路径绝对不存在的证明。本次没有操作手机、安装／卸载 APK、改变设置或发送耳机命令。

## Manifest 的入口边界

`AndroidManifest.xml` 是从当前 APK 解码的原清单，`manifest-components.json` 只统计 application 的直接组件：140 个组件，5 个显式 exported=true。

| 组件 | 声明位置 | 访问边界 |
| --- | --- | --- |
| StartupActivity | Manifest 第 76–81 行 | 唯一无附加 permission 的导出 Activity，只有 MAIN／LAUNCHER filter；没有 VIEW／文件导入 filter。 |
| FirmwareUpgradeActivity | 第 143–149 行 | exported=false；即使有 `com.heytap.headset.action.FIRMWARE_UPGRADE` filter，仍是内部 Activity。 |
| FirmwareUpgradeDeamonService | 第 254 行 | exported=false。 |
| BluetoothService | 第 291–295 行 | exported=false；其 BLUETOOTH_SERVICE action 不使它对外开放。 |
| HeadsetRpcMsgService | 第 382–386 行 | exported=true，但要求 `com.oplus.permission.safe.IOT`。未验证普通 helper 可获此权限。 |
| EponaProvider | 第 460 行 | exported=true，但要求 `com.oplus.permission.safe.SECURITY`。不是无权限外部入口。 |
| KeepAliveReceiver | 第 255–263 行 | exported=true，但 disabled，另有 OPLUS_COMPONENT_SAFE permission。 |
| ProfileInstallReceiver | 第 442–455 行 | exported=true，要求 android.permission.DUMP；用途是 profile installer，不是固件升级。 |

App 另声明 COMPONENT_SAFE 和 DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION 两个 signature 级别权限。未尝试授权、权限绕过、root、run-as 或借用其他包身份。

## 内部 local branch 存在，但没有发现正常客户端发送者

之前的当前 APK 单类输出 `recovery-audit/current-app/FirmwareRepositoryServerImpl.java:202–216` 确有 `handleMessage(16013)`，它接收升级类型、地址、本地文件路径并调用 `v()`；第 619–626 行交给 `Wa.a.S()`，该 helper 组装 command 1008、param_file_path 等字段。

但当前 `FirmwareRepositoryClientImpl.java` 的完整 1–141 行只发出 16001／2／3／6／7／8／11／12／15／16／17／18，未包含 16013 客户端方法。不是看到服务端 switch case 就等于具有正常 UI 入口。

`dex-entry-scan.json` 对全部 3 个 DEX 扫描了 16906 个类、93404 个方法、1822211 条指令：

- 没有任何 const 指令装入 16013；作为对照，普通前台路径的 16016 有 1 处直接发送常量。16013 的服务端 switch payload 不属于 const 指令，故这并不声称该数字在 DEX 完全不存在。
- `Wa.a.S()` 的直接调用者只有 `va.m.v()` 和 `PersonalDressRepositoryServerImpl.u()`。后者属于个性装扮传输，不能当作普通固件文件入口。
- 查到的文件选择动作来自 WebView 反馈附件、通用 AndroidX contract、个性装扮图片／视频；未找到连接到本地固件升级分支的选择器。

## 正常 UI 与隐藏菜单检查

- `FirmwareUpgradeActivity.java:37–47` 只创建正常 FirmwareUpgradeFragment 并转交 extras；第 79–85 行的菜单处理只有返回键。结合当前 Fragment 单类输出，没有本地文件选择／处理选中文件的路径。
- `StartupActivity.java:162–216` 是启动、设备列表／扫描、隐私和权限流程；该类没有处理本地固件路径或文件 URI 的代码。没有发现它把任意外部路径转交给升级内部组件的正常路由。
- `AboutFragment.java:294–300` 虽保留 `/demo_beta/main` 分支，实际构建偏好时第 465–472 行把 `key_demo_testing` 从父组删除。
- `MelodyAboutFragment.java:154–173` 同样从父组删除 pref_demo_testing_key 和 pref_demo_version_key。
- `FilePickerDialogCallbacks.java:194–220` 的 OPEN_DOCUMENT 是 CustomDressActivity 的媒体选择回退，只指定 image/*、video/*，与固件升级无关。
- `DebugHelperReceiver.java:34–40` 的动态 debug receiver 只注册 DRS 对账／上传动作；不是耳机 local upgrade receiver。

因此，保留当前安装和设置、使用其正常 UI 的约束下，**没有建立可执行的本地刷 B 路径**。这不会改变用户已经授权试刷 B 的事实，也不产生再次申请刷写授权的理由；这里只报告现成 App 路径的技术限制。独立 helper 是否可行应另行验证其协议和连接行为。

## 工具和证据边界

保存了原清单、结构化组件表、单类源码、DEX 直接引用扫描。`menu-removal-bytecode.json` 另核对两个 About 偏好构建方法及当前 APK 的 PreferenceGroup.j/k，确认最终调用 ArrayList.remove 删除菜单项。StartupActivity、FirmwareUpgradeActivity、FirmwareRepositoryClientImpl、DebugHelperReceiver、FilePickerDialogCallbacks 单类 JADX 退出码 0；AboutFragment 和 MelodyAboutFragment 退出码 3，所引用偏好构建方法有完整输出。未把它们表示为运行验证。扫描不能涵盖反射、字符串运行时拼接、动态下载代码或未安装的 split APK；对象仅为实际拉取的 base.apk。
