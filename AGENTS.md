# 本实验目录的工作上下文

先读 `README.md`、`CURRENT_STATE.json`、`docs/操作与复用.md`，并遵守上级 mygit/AGENTS.md。

- 当前设备标签142对应的是**123代码+B补丁+多点切换补丁+后播放优先+响应速度常量**（`experiments/response-timing`）；不是官方固件。按实际镜像SHA和代码布局工作，不能按版本显示猜地址。
- 历史123→B123只得到running138/backup123；B139由两次查询证实双耳running139；2026-11-05 B140再由两次查询证实双耳running140，用户实测“先暂停A再播放B”反馈“切换正常”；同日 B141 由两次查询证实双耳running141，用户实听切换与来电反馈“都正常”（未逐项记录场景）。
- B141 OTA SHA256=`3f1a24e1930f33633ec15ce4704eff8fcac82f5a1712431051c8d9ae9e1582f6`；程序SHA256=`dd3f21bcb231f169e491e10b5a20556ea22d17d53f4dda00185d17010ea9cd1c`。改多点切换或任何音频事件处理前先读 `experiments/multipoint-switch/analysis/call-handling.md`，不得影响通话逻辑。
- B142（`experiments/response-timing`）2026-12-30 由通用刷写器刷入，两次查询证实双耳running142，用户实听反馈“都正常”（未逐项记录场景）：B141 + 5 个等待常量，OTA SHA256=`69777e72b00b7bece464b941a7ed2d6ea1821bd23c056bc34dea8e44a979bfe1`；程序SHA256=`943dfd384a59073bb91f347051f78841d51ee201fe7e68b619d0cd673db6e3a4`。它对B139保护区 `app_anc_fadeout` 有一处用户批准的1字节例外，写在该实验的 `patch-spec.json`；其余保护区照旧，新的例外要先得到用户批准再写进补丁定义。降噪淡入450ms与硬件系数切换450ms对齐，不单独缩短。
- B140 OTA SHA256=`7c7c43453325b0559935aca7fc12e6fec97bc01633c7bb239aff6357da7190d9`；程序SHA256=`f01e7b96ae14ec3da190bee6ad7c7cd36df23a75093f4b9e1dfd57d2da977c9a`。
- B139 OTA SHA256=`ac099061b9342f7a23dc755f7ef959072910a4c8f05f22910998aa169d9e2fe9`。
- B139程序SHA256=`64c622c10a174120219abdacf787e03511b344de46ffa2a036cf2605852e0b18`。
- 保留固件基线和历史记录。新实验使用新目录/文件，不覆盖成功包、源码快照或原始日志。
- 优先离线构建和比对。现有工具的入口是 `tools/verify_project.py`、`rebuild_and_verify.py`、`run_helper_tests.py`。
- 所有真机工作按用户请求范围执行；先读取当前PID、running/backup、电量与盒内状态。`tools/android-helper` 是B139工具（前置条件运行138），`experiments/multipoint-switch/android-helper` 是B140工具（前置条件运行139），`experiments/multipoint-switch/b141/android-helper` 是B141工具（前置条件运行140）；对已运行141的设备它们都只读后停止。这些单版本工具只作历史证据保留。
- 以后的固件刷写统一用 `tools/free4-flasher`（包名 `cn.local.free4flasher`，手机上只装一次），不再为每个版本新建APK。新固件 = 新的签名固件包：只能由 `tools/free4-flasher/make_bundle.py` 在容器/CRC/版本/PID校验和构建收据SHA比对都通过后生成并签名，再用 `push_bundle.py` 推入App。前置running版本和允许的backup写在签名的manifest里。不要手写或改manifest，不要改App去掉验签、SHA或前置条件，也不能通过删除保护条件来绕过未知状态。签名私钥只在 `.local/free4-flasher/`。
- `experiments/single-tap-anc/android-helper` 是按键设置工具，不碰固件（**只认140/141，在当前142上会读后停止**；放行142前要先按其README重新核对按键相关区域，B142改动了其中的降噪计时常量）：前置条件双耳同为running140或同为running141且无backup（141放行的依据是B141程序与B140在全部按键相关摘录区逐字节一致，`dump_evidence.py --check`复核；B141重建后须重跑）、能力位含按键命令组、`0x0108`读到唯一的右耳单击项；只写右耳单击一项（`0x0401`，功能码只允许8噪声控制/0无），写后必须`0x0108`读回且其余项不变。2026-11-05 在双耳running141上写入右耳单击=8，`0x8401`=00，读回18项只变这一项（`experiments/single-tap-anc/trial/result.json`）；用户实测单击右耳反馈“能切换”（未测延迟/误触）。设备当前右耳单击=噪声控制，恢复用该工具写0。
- versionType2是running、3是backup；backup和commit成功均不能证明新固件已运行。
- `0109`原始状态bit0为反向：`&1==0`才在盒；缺项/失败不能默认在盒。充电标记不能代替盒内查询。
- 只保留一个SPP操作者；保留原欢律及其数据。正常升级用已证实03xx流程，不猜补选槽、调试擦写或激活命令。
- 内层CRC与外层CRC都只覆盖从文件0到真实CRC字段的`0x`前缀末尾，不包含后面的8位CRC及余下尾部。选择最后一个真实CRC字段，不能命中较早的格式模板。
- 不全局替换123字符串或010203字节；实际版本只改真实SW_VER字段并重新校验。
- 编码/CRC/传输、启动版本读回、实际声学体验是不同证据层。只报告各自实测范围。
- 缺少138完整镜像与包外bootloader，可靠恢复仍未证实；不要把备用项或一次成功试刷称为可靠回滚。
- 本仓库按公开分享（GitHub）整理：欢律 APK（`reference/apps/*.apk`）、签名密钥、`.local/`、构建产物不进 Git；APK 只保留 SHA 清单（`reference/apps/README.md`）。原始日志和手机工具源码含作者设备的蓝牙地址，作为证据保持原样，不改写。
- 根 `SHA256SUMS.txt` 覆盖全部归档文件；改动或新增文件后同步更新对应条目，再跑 `tools/verify_project.py`。不进 Git 的 APK 在缺失时由该脚本标为跳过。
