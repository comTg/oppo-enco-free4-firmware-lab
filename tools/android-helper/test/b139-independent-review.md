# B139 助手本次独立验收

**34 个纯 Java 离线模拟场景全部通过；未发现本次变更引入的确定误发 SYNC／误提交问题。** 未执行 Android UI、真实蓝牙、设备刷写或恢复测试。没有修改 MainActivity、TrialEngine、OpoCodec 或原 helper。

本次证据是带 `b139-` 前缀的结果和收据。目录中复制来的旧 B123 收据及旧 concurrency-review.md 不代表 B139 当前状态。

## 身份绑定

- APK：1352139 字节，SHA256 `f099eee1463e773cc72cf76821fd47a709a8c54edd56a1f20e40ac06a8ed1823`。
- APK 内 assets/B.ota.bin 与本次真实测试资产相同：1312155 字节，SHA256 `ac099061b9342f7a23dc755f7ef959072910a4c8f05f22910998aa169d9e2fe9`。
- 本次测试编译使用新 helper 的实际 Engine／Codec；测试期间源文件 SHA256 没有变化。构建收据所列三个源文件与当前文件、已测 Engine／Codec 哈希一致。
- 原 helper 的三个实现文件和三个测试源文件在检查前后的哈希一致。

完整绑定见 `b139-independent-test-receipt.json`。本代理只检查 APK 身份与嵌入资产，没有把离线 Java 测试说成 APK 在手机上运行通过。

## 26 个独立场景

本次适配 TrialEngineTest.java，使用内存队列模拟耳机字节流。

- running=139：停止，不发 SYNC；running=123／backup=138、只有 backup、缺 running、缺一耳 backup、backup 非 123 同样停止。
- running 双耳 138／backup 双耳 123：通过完整传输；backup 全部缺项也通过。证明 backup=123 未被误当作 running 123，也不能由 backup=138 冒充 running138。
- 0109 初次出盒、在耳、缺项、重复、count0、非0状态和长度不足：停止，SYNC=0、commit=0。
- 第一次 0109 通过，第二次变为出盒、在耳、缺项或非0状态：SYNC=0、commit=0。
- 盒盖打开且双耳原始状态仍 inBox/offEar：通过；没有误把 cover bit 当作盒内位。
- SYNC、START、DATA 非0拒绝均不进入后续提交；DATA 无确认在 5038 ms 超时，commit=0。
- 最后 DATA ACK 前早到 0305：忽略其 validation 含义，仍需 0304，再单次 commit。
- 连接关闭后 flash：不发 SYNC。

0109 模拟响应采用实际 SDK 原始位：bit0=0 在盒、bit1=0 离耳；正常样本为 `00 02 01 00 02 04`，左右独立两条，第二耳仅盒盖位为打开。每个会进入 SYNC 的场景都断言先获得两次 0109 响应。

## 8 个协议模拟场景

本次适配并实际重跑新目录 ProtocolHarness.java，使用配对管道流，版本回应为 vt2 running138／vt3 backup123，各两耳；0109 同样准确返回两耳状态。

NORMAL、COMPLETE_IND、VERSION_TEXT、EARLY_COMPLETE_IND 全部成功；BLOCK_REJECT、VALIDATION_REJECT、ERROR_IND、BAD_START 均 commit=0。完整成功流程逐段校验实际 B139 字节、递增 offset、MTU512、4096 块边界、CRC32、validation status2→0 和仅一次 commit；成功流均传输 2883 个 DATA 包。ERROR_IND 同 sequence 8308 ACK 也已检查。

结果分别为 `b139-trial-engine-results.txt` 和 `b139-protocol-harness-results.txt`。没有复用旧 B123 测试收据作为这次结果。

## 静态审查

- Engine 第 109–122 行明确把 vt2、vt3 放入不同 map，并分别检查 running 和 backup，不再集合混算。
- 第 148–161 行严格检查 0109 的状态、count、总长度、左右独立项和原始在盒／离耳位；第 131、168 行分别在 probe 和 SYNC 前调用。
- 第 211、226 行的 validationPhase 门控仍在，早到 0305 不会跳过校验；状态机其余传输／拒绝门槛由上述协议测试重新验证。
- MainActivity 的 resources 锁与 destroyed 检查覆盖日志、socket、engine 的创建／销毁窗口；onDestroy 先置 destroyed 后关闭资源，新创建 socket 在已销毁时立即关闭，创建 engine 前再次检查。前次报告的“销毁后迟到创建连接”P2 已在静态结构上修正。
- 成功提交后显式关闭 Engine 和 socket，日志仍区分协议提交与运行验证。

离线检查不能证明实际设备会接受候选、能运行 B139、具有可靠恢复能力或产生声学改善；这些没有被本次通过结论覆盖。
