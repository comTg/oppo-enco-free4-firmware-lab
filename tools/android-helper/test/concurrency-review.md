# 独立助手并发与提交条件审查

审查范围：MainActivity、TrialEngine、OpoCodec，以及 minimal-protocol.txt。没有修改这三个实现文件、没有接触手机或真实蓝牙。新增 TrialEngineTest.java 为纯 Java 离线模拟流测试。

## 当前仍需修正的并发窗口

**[P2] MainActivity.java:48–77、121–125 — Activity 销毁后，probe worker 仍可能新建会话资源。**

`connectProbe()` 创建后台线程，线程稍后才分别赋值 socket 和 engine；`onDestroy()` 只在当时调用一次 closeSession，没有设置 destroyed／会话取消 token。若销毁发生在线程开始之后、socket／engine 赋值之前，closeSession 看不到这些稍后创建的资源，旧 Activity 的 worker 仍能连接并执行 probe，还会向旧 UI 投递“校验通过”。这可能与重新打开后的会话并存。单任务启动与屏蔽返回键减少了用户误操作，但不覆盖所有 Activity 销毁／重建。

置信度 9/10（由线程与资源赋值顺序确定；未在 Android 设备上复现）。建议销毁时先设置 volatile cancellation／generation 标记，worker 在创建资源、连接返回、创建 engine 与更新 UI 前后核对所属会话；若已取消，立即关闭刚创建的本地引用。应以每会话局部引用管理 socket／日志流，而非让旧线程使用可重绑定的 Activity 字段。

此问题本身不会自动发起 flash；主要风险是旧 probe／连接存活并干扰新的单会话。没有发现最新版 Engine 中确定的“忽略已收到拒绝后继续 commit”路径。

## 已修正并验证的提交问题

初审时成功 0305 在任意阶段均锁存 completeInd，最后 DATA／BLOCK ACK 前的 indication 可被后来当作 validation 完成。实现者已加入 validationPhase 门控；现在仅在所有 DATA 与 BLOCK 确认完成后启用，commit 前关闭。

独立测试把 0305 精确放在最后一个 DATA 的确认之前。最新版会同 sequence 回 8305 并记录忽略，随后仍发送 0304，收到当前 validation 成功后只发一次 commit。测试完整覆盖真实 B 的 1312155 字节及每块 CRC。

Activity 的 busy 时跳过 closeSession 也已由实现者改为 onDestroy 无条件关闭；manifest 加 singleTask，执行中屏蔽返回键。上面的资源创建竞态是这项修正剩余的窗口。

## 新增测试结果

本代理新增并运行 `TrialEngineTest.java`，Java 17，6 个场景均通过：

| 场景 | 结果 |
| --- | --- |
| SYNC 非 0（7） | 不发 START，commit 0。 |
| START 非 0（18） | 不发 DATA，commit 0。 |
| DATA 非 0（3） | 不发 BLOCK，commit 0。 |
| DATA 没有确认 | 5027 ms 超时，不发 BLOCK，commit 0。 |
| 最后 DATA ACK 前早到成功 0305 | 忽略其 validation 含义；仍需 0304；commit 恰 1。 |
| 关闭后 flash | 不发 SYNC，commit 0。 |

测试输出见 trial-engine-test-results.txt；输入 hash、编译／测试退出码见 trial-engine-test-receipt.json。Engine／Codec 在运行前后的 SHA256 一致：

- TrialEngine：`0b9b8728817b0e2cba64fce7ca130c57b01534e169e6b27e6946dac12307717b`
- OpoCodec：`357c0d68a4a8115cb8c46f1dc646de36df474b11f70d73e754b35ef5125cc612`

另一代理的 codec-engine-integration-review.json 记录同一 Engine／Codec hash 下的 8 个互补模拟场景，包含 BLOCK 拒绝、VALIDATION 拒绝、ERROR_IND、成功处理中的 status2→0、validation 0305、type 错误，以及 300 项 Codec 检查。此处没有重复执行其测试，也没有把它们说成本代理的 Android／硬件测试。

## 其他边界

权限与连接检查有明确停止条件：Android 31+ 先申请 CONNECT／SCAN，绑定目标 MAC，要求已配对，使用产品 UUID；PID、双耳 138、双耳电量和 OTA 能力不匹配即停止。查询中的 0101 是 MTU 协商，不能称作完全无状态读取。

Reader 按帧和分片读取，严格校验长度和序号；request 只有匹配 command／sequence 才返回。非 0 的 SYNC、START、DATA、BLOCK 与拒绝类 validation 均不会被当成功；status2 是处理中，按协议等待后重试。

5 秒测试证明的是等待确认的超时。它不证明 Android BluetoothSocket 的 connect／write 在所有系统和链路状态都能于同样时间内返回。真实连接兼容、运行系统生命周期、138 是否接受此镜像、双耳启动和恢复能力均未由这些离线测试建立。

审查结论：OTA 提交门槛在已测范围通过；Activity 会话取消窗口建议先修正。不是设备试刷成功或固件可恢复的结论。
