# 多点连接音乐切换：静态分析结论

源镜像：B139 program，SHA256 `64c622c1…0b18`（123 代码 + B 补丁），基址 `0x2C018000`。以下地址都是这个布局；换镜像必须重新定位。反汇编摘录由 `tools/dump_evidence.py` 生成，文件名见各条括号。

日志格式串不在镜像里（TRACE 只传 `0xFFC3xxxx` 编号），函数名来自 `__func__` 字符串和定时器名。事件编号、字段含义是按代码行为推断的，每条都注明依据。

## 关键数据

- `app_bt_manager` 位于 RAM `0x200FC090`。`+0x2B3` 是当前播放的 A2DP 设备号（0xFF 表示无）。`+0x334` 起是配置区，`app_bt_manager_init` 用常量写入：`+0x338=0`（抢占开关）、`+0x345=1`、`+0x346/+0x347/+0x348/+0x349=0`、`+0x351=0`（`manager-init-config.txt`）。没有找到运行时改写这些字节的代码。
- 设备结构（`app_bt_get_device` `0x2C1523EC` 返回）：
  - `+0x44` A2DP streaming。
  - `+0x7C` AVRCP 播放状态：GetPlayStatus/通知回包写入，0 停止、1 播放、2 暂停；`+0x47 = (status==1)`。
  - `+0x84/+0x8C` AVRCP 状态确认标志/定时器（500ms）。
  - `+0x85/+0x88` 快速切换标志/定时器 `APP_AVRCP_QUICK_SWITCH_FILTER_TIMER`。
  - `+0x110` 焦点状态（1 GAIN，-1 LOSS，-2 DELAYED/LOSS_TRANSIENT），`+0x115` 等待焦点。

## 焦点仲裁

- 请求（`focus-request.txt`）：栈空直接授予；否则调用当前持有者的 `ext_policy(holder, request)`，返回 0 失败、1 授予（新请求压栈，旧持有者收到 LOSS）、2 延迟（插入栈中等待）。
- 音乐策略 `app_bt_audio_music_ext_policy` `0x2C158C3C`（`music-ext-policy.txt`）：
  - 持有者设备不在 streaming → 授予。
  - 新请求是通话/铃声类（3/4）→ 授予。
  - 抢占开关 `+0x338=0` 且双方都是音乐 → **返回 2（延迟）**。
- 放弃（`focus-abandon.txt`）：弹出持有者后，下一个条目收到 GAIN 并开始播放。

## A 让出焦点的路径

1. A2DP 挂起（事件 0xC，`event-stream-suspend.txt`）：停快速切换、放弃焦点，B 立即接管。
2. AVRCP 暂停（`event-avrcp-status.txt` → `event-paused-both-streaming.txt` → `event-arm-quick-switch.txt`）：
   - 收到 PAUSED 先等 500ms 确认。
   - 只有**两台设备都在 streaming** 时才继续；若 A 是当前播放设备，以 2000ms 启动 A 的快速切换定时器。
   - 回调 `0x2C15A5E0`（`quick-switch-callback.txt`）再次确认 A 仍在 streaming 且不是 PLAYING，主耳调用 `app_ibrt_if_switch_streaming_a2dp`（`ibrt-switch-entry.txt`），在蓝牙时钟 +0x280 时隙处同步切换（`switch-streaming.txt`），对另一台设备发事件 0xD，B 以 GAIN_TRANSIENT 接管。

## 漏洞

- 先暂停 A、再播放 B：PAUSED 到达时只有 A 在推流，路径 2 直接返回，不会启动定时器。之后 B 开始推流（事件 0xA/0xB）或报告 PLAYING（`event-stream-start.txt`）时只会重新请求焦点，再次被策略判为延迟。B 一直等到 A 端系统挂起 A2DP，等待时间由 A 端决定。
- A 报 PLAYING 但实际静音（游戏、静音视频、电脑占着音频会话）：没有任何路径会切换。2026-11-05 刷写前实测：手机后台王者荣耀持续以 `USAGE_MEDIA` 向 Free4 输出，就是这种状态。

## B140 补丁的落点

- 钩子在事件处理 `0x2C15BE92`：这是“请求焦点后两台都在推流、当前设备有效”的出口，原本只有一条日志。进入时 `r4=0`（返回值）、`r5`=触发设备号、`r6=app_bt_manager`。
- 若当前设备不是触发设备、其 AVRCP 状态为 PAUSED、快速切换未启动，则以 1000ms 启动它的快速切换定时器。之后的检查和同步切换完全走原厂回调。
- 新代码放在 `0x2C15BD50`–`0x2C15BD79`：原为 AVRCP 状态事件的 3 条日志，唯一有效操作 `r4=3` 移到 `0x2C15BD4C`。全镜像扫描确认原代码没有跳转进入被复用的字节（`patch-spec.json` 的 `reachability`）。

## 不覆盖与未验证

- A 报 PLAYING 但静音的情况不处理；要处理需要“后播放者优先”或按音频能量判断静音，都会改变现有行为，另行评估。
- 静态分析与真机试刷不是同一证据层：切换延迟、左右耳同步、误切换率需要实听验证。

## 修订（2026-12-30）

「漏洞」一节第 2 条不对：A 报 PLAYING 但静音满 4 秒、且两台都在推流时，原厂会自动切走（回调 `0x2C0A6758`）。证据和后续候选见 `dual-connection-review.md`。
