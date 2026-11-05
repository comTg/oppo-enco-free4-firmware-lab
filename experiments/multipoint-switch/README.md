# 多点连接音乐切换实验（B140 候选）

状态：**2026-11-05 已上机，双耳两次读回 running140**（`trial/result.json`）。发送字节已独立核对（`checks/wire-audit.json`）。用户实测“先暂停 A 再播放 B”反馈“切换正常”（`trial/listening-feedback.json`）；其他场景未反馈，可靠恢复仍未验证。再次上机前先读根目录 `docs/操作与复用.md`。

按用户要求，补丁路径没有做模拟器测试，靠静态反汇编核对和真机验证。

## 要解决的问题

双设备连接时，A 已无声、B 在播放，耳机却长时间不切到 B。

静态分析（证据见 `analysis/`）确认的原因：

- 音乐焦点仲裁 `app_bt_audio_music_ext_policy`（VA `0x2C158C3C`）在 A 的 A2DP 仍处于 streaming 时，对 B 的音乐请求返回 DELAYED；抢占开关 `app_bt_manager+0x338` 在初始化时写死为 0。
- A 让出焦点只有两条路：A 端挂起 A2DP（立即）；或 A 的 AVRCP 报 PAUSED **且当时两台都在推流** → 500ms 确认 → 快速切换定时器（2000ms）→ 主耳按蓝牙时钟同步切换。
- 先暂停 A、再播放 B 时，PAUSED 发生在只有 A 推流的时刻，快速切换不会启动；B 一直 DELAYED，直到 A 端系统自己挂起 A2DP（几秒到不挂起）。

## 本补丁做什么

B 开始推流或报告播放、且两台都在推流时（事件处理函数 `0x2C15BE92` 处），若当前播放设备 A 的 AVRCP 状态为 **PAUSED(2)** 且其快速切换定时器未启动，就以 **1000ms** 启动该定时器。

定时器到期后的检查与切换完全走原厂路径：回调 `0x2C15A5E0` 再次确认 A 仍在推流且不是 PLAYING，由主耳 `app_ibrt_if_switch_streaming_a2dp` 按蓝牙时钟同步左右耳切换，B 以临时焦点接管，A 等 B 结束后恢复。

不改变的行为：A 报 PLAYING（包括静音播放）时仍不切；STOPPED/未知状态不触发；原 2000ms 定时、500ms 确认、通话路径均不变。

新增代码放在同一函数内一段只做日志输出的代码（`0x2C15BD4C`–`0x2C15BD79`）中，该段原有的唯一有效操作 `r4=3` 保留，镜像长度不变。

## 目录约定

| 路径 | 放什么 | 规则 |
| --- | --- | --- |
| `patch-spec.json` | 源 SHA、每处修改的地址/原字节/新字节/前后反汇编、版本号 | 唯一的补丁定义；由 `tools/gen_patch_spec.py` 生成，手改后必须重跑 `--check` |
| `build.py` | 从 B139 OTA 构建 B140 | 只用 Python 标准库；输出目录必须不存在 |
| `tools/` | 生成补丁定义、导出分析证据的脚本 | 需要 capstone；不碰设备 |
| `analysis/` | 静态分析结论与反汇编证据 | 只追加，不覆盖历史结论 |
| `firmware/` | 构建产物与构建收据 | 成功产物不覆盖；新版本用新文件名 |
| `android-helper/` | B140 专用手机工具源码与 Java 协议测试（复制自 `tools/android-helper/` 后改写） | 包名 `cn.local.free4trial.b140`，与 B139 工具共存；`build/`、`.local/`（本地签名密钥）不归档 |
| `prebuilt/` | 实际安装到手机的签名 APK | 安装过的 APK 不覆盖 |
| `trial/` | 真机试刷的原始事件、收发字节、Mac 音频路由存档 | 只追加；原始日志不改写 |
| `checks/` | 测试、整包和发送字节核对的机器可读结果 | 每次重跑覆盖同名结果文件 |
| （根目录 `SHA256SUMS.txt`） | 本目录归档文件的字节校验 | 本目录文件变更后在根清单里更新对应条目；`android-helper/build/`、`.local/` 不入清单 |

## 复现

在仓库根目录执行（均不连接手机或耳机）：

```sh
# 1. 补丁定义与当前 B139 镜像一致（需要 capstone）
python3 experiments/multipoint-switch/tools/gen_patch_spec.py --check

# 2. 构建到新目录并逐项核对（只用标准库）
python3 experiments/multipoint-switch/build.py .local/b140-rebuild

# 3. 整包容器、两处 CRC、版本字段
python3 tools/verify_project.py --ota experiments/multipoint-switch/firmware/EXPERIMENTAL_B140.ota.bin --program experiments/multipoint-switch/firmware/EXPERIMENTAL_B140.program.bin

# 4. B140 手机工具的 Java 协议模拟（需要 JDK17）
python3 experiments/multipoint-switch/android-helper/run_tests.py

# 5. 试刷抓到的收发字节独立重组核对
python3 experiments/multipoint-switch/tools/verify_wire.py experiments/multipoint-switch/trial
```

## 真机试刷（2026-11-05）

- 工具：`prebuilt/free4-b140-trial.apk`（包名 `cn.local.free4trial.b140`，新本地签名，与 B139 工具共存）。
- 刷前：双耳 running139、无 backup、电量 70/70、盒 90、在盒离耳开盖；临时停欢律；Mac 输出临时切到扬声器；手机后台王者荣耀正向 Free4 推流，经用户同意强制结束。
- 过程：SYNC/START 成功，2626 DATA 与 36 块校验全为 0，0304=000000，0306=00（UTC 08:54:54.811）。
- 刷后：两次新连接读回 `1,2,140,2,2,140,3,1,01,3,2,105`；Mac 输出自动回到 Free4，欢律已重新打开。
- 原始记录：`trial/events-b140.jsonl`、`trial/wire-b140-{tx,rx}.bin`、`trial/mac-route-*`；结论：`trial/result.json`。

## 还没验证

- 实听场景：先暂停 A 再播放 B 已反馈“切换正常”，但没有测延迟；A 播放中播放 B（应保持原行为）；A 暂停后 1 秒内恢复（不应切走）；通话中；单设备连接。
- 实际切换延迟、左右耳同步、误切换率、长期稳定性、耗电。

## B141：后播放者优先（在 B140 基础上）

状态：**2026-11-05 已上机，双耳两次读回 running141**（`b141/trial/result.json`），发送字节已独立核对（`b141/checks/wire-audit.json`）。用户实听切换与来电后反馈“都正常”（`b141/trial/listening-feedback.json`，未逐项记录测了哪些场景，没有测延迟）。目录 `b141/`，与 B140 文件分开存放，B140 的产物和记录不改动。

上机过程：刷前双耳 running140、无 backup、耳机电量 50/50（工具门槛下限）、盒 90、在盒开盖；停欢律和旧 B139 工具，Mac 输出临时切扬声器，手机与 Mac 均无音频占用；每次点击前确认前台是 B141 工具。SYNC/START 成功，2626 DATA 与 36 块校验全为 0，0304=000000，0306=00（UTC 10:00:57.527）。刷后 Mac 输出回到 Free4，欢律已重开。原始记录在 `b141/trial/`。

要解决：A 一直报 PLAYING 却没有声音（后台游戏、静音视频、电脑占着音频会话）时，B 开始播放也不会切换。

行为（同一钩子 `0x2C15BE92`，触发设备 B 不是当前设备，且两台都在推流时）：

1. 任一设备有来电建立、通话或通话音频（调用固件自带的只读判断 `0x2C158594`）→ 什么都不做。通话、振铃、双通话、挂断恢复全部交给原厂逻辑。
2. B 的 AVRCP 状态为 PLAYING → 立即走原厂切换入口 `app_ibrt_if_switch_streaming_a2dp`。保护条件照搬原厂事件 0x2C 的写法：`0x2C121AB0(当前设备)` 为真才调用。切换入口自己还会拒绝有通话音频、或推流设备不足 2 台的情况。
3. 否则沿用 B140：当前设备 A 为 PAUSED 且快速切换未启动 → 以 1000ms 启动快速切换定时器。

行为变化：在 A 上听歌时，在 B 上点播放会切到 B（不再等 A 暂停）。B 暂停后，原厂暂停路径会在约 2.5 秒后切回仍在推流的 A。

代码位置（全在事件处理函数 `0x2C15BC78` 内，不改任何通话相关函数）：

- `0x2C15BD50`–`0x2C15BD79`：入口判断（复用 B140 的那段空间）。
- `0x2C15BDD4`–`0x2C15BDE5`：AVRCP 状态回包路径上的一条日志，改为直接返回，腾出 16 字节放标志检查。
- `0x2C15C5A2`–`0x2C15C5D1`：A2DP 延迟播放功能的代码，入口条件 `app_bt_manager+0x351` 在初始化时写死为 0、全固件没有其他写入点，原本走不到；改为切换和定时器启动代码，原入口改成直接返回。

| 路径 | 放什么 |
| --- | --- |
| `b141/patch-spec.json` | B141 全部修改（含 B140 的 3 处），由 `tools/gen_patch_spec.py --variant b141` 生成 |
| `b141/firmware/` | `EXPERIMENTAL_B141.{ota,program}.bin` 与构建收据 |
| `b141/android-helper/`、`b141/prebuilt/` | B141 专用手机工具（包名 `cn.local.free4trial.b141`，前置条件双耳 running140） |
| `b141/checks/`、`b141/trial/` | 校验结果与真机记录 |

B141 之后的版本不再新建专用手机工具：离线构建出 `.ota.bin` 和 `build-receipt.json` 后，用 `tools/free4-flasher/make_bundle.py` 生成签名固件包、`push_bundle.py` 推进已安装的通用刷写器（见 `docs/操作与复用.md` 4.1）。在双耳 running141 的设备上，`--require-running` 填 141。
