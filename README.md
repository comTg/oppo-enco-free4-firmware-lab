# OPPO Enco Free4 固件分析与补丁实验

> **English summary:** Analysis notes, offline build/verification tools and real-device trial records for the OPPO Enco Free4 (PID `068C10`) earbud firmware. Unofficial patches on top of official firmware 123: faster ANC/transparency switching (B139), a multipoint music-switch fix (B140) and latest-play-wins multipoint switching that stays out of every call path (B141). Research only, no warranty — see the disclaimer at the bottom.

> [!WARNING]
> 这里的固件都是**非官方修改版**。刷写可能让耳机工作异常甚至无法使用，本项目**没有验证过可靠的恢复/回滚方法**。仓库里的手机刷写工具写死了作者设备的蓝牙地址，不能直接用于其他耳机。本仓库是研究记录，不是给普通用户的刷机包。

## 这是什么

OPPO Enco Free4 有两个用着别扭的地方：

1. 在降噪和通透之间切换，要等 2～3 秒才生效；
2. 同时连两台设备时，A 暂停、B 开始播放，耳机迟迟不切到 B。

本仓库记录了从官方固件包解析、静态反汇编定位原因、构造补丁包，到真机 OTA 写入和版本读回的全过程，保留每一步的原始证据，并提供不连接任何设备就能复现的离线构建与校验脚本。

## 当前成果

| 版本 | 改了什么 | 基于 | 真机结果 |
| --- | --- | --- | --- |
| B139 | 降噪/通透切换的初始计时 1500 ms → 500 ms；去掉提示音 7/12 的等待分支 | 官方 123 | 双耳读回 running139；试听反馈“无异常，明显变快” |
| B140 | B139 + 多点切换：B 开始播放时，若 A 已是 AVRCP 暂停状态且两台都在推流，以 1000 ms 启动原厂快速切换定时器 | B139 | 2026-11-05 双耳两次读回 running140；“先暂停 A 再播放 B”反馈“切换正常” |
| B141 | B140 + 后播放者优先：B 报告 AVRCP 播放时直接走原厂同步切换入口；任一设备有来电、通话或通话音频时完全不介入 | B140 | 2026-11-05 双耳两次读回 running141；切换与来电实听反馈“都正常” |
| **B142**（当前） | B141 + 响应速度：单击确认 400 → 300 ms、降噪应用计时 500 → 200 ms、双耳戴好后开降噪 800 → 200 ms、降噪淡出 450 → 250 ms；只改 5 个常量 | B141 | 2026-12-30 双耳两次读回 running142；实听反馈“都正常” |

139～142 只是版本标签，执行代码都来自官方 123。设备原先运行 138，而官方服务器只提供 123：版本号仍为 123 的补丁包（B123）传输和提交都成功，但只进入 backup，仍运行 138；把版本号改为 139、并补齐双耳在盒和音频空闲条件后才真正运行。两次之间不止一个条件不同，不能断言唯一原因是防降级。

| 文件 | SHA256 |
| --- | --- |
| 官方 123 OTA `firmware/official-123/1_all_123_0.bin` | `d734479e28d6a7cb040dd3e464c778debd5833fc28ea313f28b228ca1db14197` |
| B139 OTA `firmware/B139/EXPERIMENTAL_B139.ota.bin` | `ac099061b9342f7a23dc755f7ef959072910a4c8f05f22910998aa169d9e2fe9` |
| B140 OTA `experiments/multipoint-switch/firmware/EXPERIMENTAL_B140.ota.bin` | `7c7c43453325b0559935aca7fc12e6fec97bc01633c7bb239aff6357da7190d9` |
| B141 OTA `experiments/multipoint-switch/b141/firmware/EXPERIMENTAL_B141.ota.bin` | `3f1a24e1930f33633ec15ce4704eff8fcac82f5a1712431051c8d9ae9e1582f6` |
| B142 OTA `experiments/response-timing/firmware/EXPERIMENTAL_B142.ota.bin` | `69777e72b00b7bece464b941a7ed2d6ea1821bd23c056bc34dea8e44a979bfe1` |

最新的机器可读状态见 [CURRENT_STATE.json](CURRENT_STATE.json)。

另有一个**不改固件**的按键设置实验：[experiments/single-tap-anc](experiments/single-tap-anc/README.md) 用 `0x0401` 把右耳单击设成「噪声控制」，让单击右耳在降噪和通透之间切换。2026-11-05 已在双耳 running141 上写入，读回证实只改了右耳单击这一项；用户实测单击右耳反馈「能切换」。

### 还没验证的

- B142 也只有一句总体反馈“都正常”，没有逐项记录，单击和入耳降噪快了多少没有测量；
- 切换延迟的毫秒数：两个补丁都只有主观试听反馈，没有测量；
- B141 只有一句总体反馈“都正常”，没有逐项记录测了哪些场景；A 暂停后 1 秒内恢复、单设备连接、B 残留“播放中”状态时的通知音误切换未单独验证；
- 长按识别、左右耳同步、误切换率、长期稳定性、耗电；
- **可靠恢复**：手上没有 138 完整镜像和包外 bootloader，backup 项不等于能回滚到可启动的旧固件。

## 技术要点

- **OTA 容器**：4 字节 `FFFFFFFF` 头，随后 18 段“大端长度 + LZMA-Alone 流”，最后是 ASCII 元数据；解压后的程序为 2,327,508 字节，基址 `0x2C018000`（执行别名 `0x0C018000`）。
- **两层 CRC32**：程序内和整包尾各有一个真实的 `CRC32_OF_IMAGE=0x` 字段，覆盖范围都是从文件开头到 CRC 值起点（含 `0x` 前缀，不含 8 位 CRC 及其后内容）。程序里还有同名的查找模板，要取最后一个真实字段。
- **版本字段**：内外两处真实 `SW_VER=` 必须一致。只改这两处并重算 CRC，不全局替换 `123` 字符串或字节。
- **升级协议**（legacy SPP）：SYNC → START → DATA/块校验 → `0304` 验证 → `0306` 提交，任何非 0 状态立即停止。
- **提交成功 ≠ 已运行**：必须重新查询 `0105`，`versionType` 2 才是 running，3 只是 backup。
- **证据分层**：编码/CRC/传输、启动版本读回、实际听感是三层不同的证据，各自只说明各自的范围。

补丁的具体地址、改前改后字节和反汇编在 [config/patch-spec-123.json](config/patch-spec-123.json)（B139）和 [experiments/multipoint-switch/patch-spec.json](experiments/multipoint-switch/patch-spec.json)（B140）。这些地址只对 SHA256 匹配的镜像有效。

## 离线复现

下面的命令都不连接手机或耳机，在仓库根目录执行：

```bash
# 全仓 SHA256 清单 + 全部归档固件镜像的容器、CRC、版本校验（Python 标准库）
python3 tools/verify_project.py

# 从官方 123 重建 A/B 候选与 B139，逐字节比对（Python 标准库）
python3 tools/rebuild_and_verify.py

# 从 B139 构建 B140 并核对，输出目录必须不存在（Python 标准库）
python3 experiments/multipoint-switch/build.py .local/b140-rebuild

# 从 B141 构建 B142，输出目录必须不存在（Python 标准库）
python3 experiments/response-timing/build.py .local/b142-rebuild

# 两个手机工具的 Java 协议模拟测试（需要 JDK 17）
python3 tools/run_helper_tests.py
python3 experiments/multipoint-switch/android-helper/run_tests.py

# 核对 B140 补丁定义与镜像一致（需要 capstone：pip install -r requirements-analysis.txt）
python3 experiments/multipoint-switch/tools/gen_patch_spec.py --check

# 单击降噪实验：反汇编摘录核对（需要 capstone）与按键工具的 Java 模拟（需要 JDK 17）
python3 experiments/single-tap-anc/tools/dump_evidence.py --check
python3 experiments/single-tap-anc/android-helper/run_tests.py

# 通用刷写器：签名固件包 + 协议模拟测试，用临时测试密钥（需要 JDK 17）
python3 tools/free4-flasher/run_tests.py
```

环境：Python 3.9+（需带 `lzma` 模块）；JDK 17 只用于 Java 测试；重新构建手机工具 APK 还需要 Android SDK，见 [操作与复用](docs/操作与复用.md)。

## 仓库结构

| 路径 | 内容 |
| --- | --- |
| `firmware/official-123/` | 官方 123 OTA 包、解压后的程序、下载收据 |
| `firmware/B123/` | 最早的 A/B 候选（A 未上机，B 只进入 backup） |
| `firmware/B139/` | B139 包与程序镜像，也是 B140 的构建输入 |
| `experiments/multipoint-switch/` | **当前的 B140**：补丁定义、构建脚本、分析、手机工具、试刷记录 |
| `experiments/response-timing/` | B142 响应速度候选：补丁定义、构建与独立核对脚本、固件、上机记录 |
| `experiments/single-tap-anc/` | 右耳单击 → 噪声控制的按键设置：分析、证据、手机工具、上机记录（不改固件） |
| `config/` | B139 补丁定义、`verify_project.py` 校验的固件清单 |
| `tools/` | A/B 与 B139 构建脚本，完整性、重建和协议测试工具 |
| `tools/free4-flasher/` | **通用刷写器**：手机上只装一次的 App（不含固件），加上 Mac 端的签名固件包生成（`make_bundle.py`）和推送（`push_bundle.py`）脚本；以后的新固件都走它。`prebuilt/` 是实际安装的 APK 与安装收据 |
| `tools/android-helper/` | B139 手机刷写工具源码、Java 测试与资产（单版本工具，历史证据） |
| `tools/mac/` | 试刷时临时切换 Mac 音频输出的 Swift 代码（会改变系统输出，不是离线脚本） |
| `prebuilt/` | 实际安装过的 B139 工具 APK（自签名）及其源码身份收据 |
| `analysis/` | 降噪原生代码、OTA、协议、版本字段、App 定点反编译分析 |
| `records/01`～`06` | 按阶段保存的原始报告、字节、UI 状态、校验和试听反馈 |
| `checks/` | 离线重建与核对的机器可读结果 |
| `reference/apps/` | 欢律 App 的版本与 SHA256 清单（APK 本身不随仓库分发） |
| `docs/` | 操作手册与证据索引 |
| `SHA256SUMS.txt` | 全部归档文件的字节级校验清单 |
| `ARCHIVE_SOURCE_MAP.json` | 每个文件从原工作区复制过来时的原路径、新路径、大小和 SHA256 |
| `AGENTS.md` | 继续实验时必须遵守的约束（给 AI 助手，也适合人读） |

## 从哪里读起

1. [docs/操作与复用.md](docs/操作与复用.md)：基线选择、容器与校验约定、手机工具构建、实际升级流程、已知限制。
2. [docs/分析与证据索引.md](docs/分析与证据索引.md)：按“想改降噪 / 想改多点切换 / 想理解协议 / 想判断恢复”定位证据。
3. [experiments/multipoint-switch/README.md](experiments/multipoint-switch/README.md)：多点切换问题的根因、补丁做什么和不做什么、真机试刷过程。
4. [AGENTS.md](AGENTS.md)：继续实验前的硬性规则，例如不能靠删除版本保护来强刷、提交成功不等于已运行。

## 阅读历史记录的注意事项

- `records/` 下的报告保持当时原样，其中“未上机”“NO_GO”“running138/backup123”等结论对应当时阶段，以最新记录和 `CURRENT_STATE.json` 为准。
- 部分旧分析脚本和收据保留了原工作区的绝对路径，这是有意保持证据原样；可用 `ARCHIVE_SOURCE_MAP.json` 找到它们在本仓库中的位置。现有的构建和校验入口都只用相对路径。
- 原始日志和手机工具源码里保留了作者设备的蓝牙地址，作为证据没有脱敏。

## 没有包含的内容

- 欢律 App 安装包：第三方版权软件，见 [reference/apps/README.md](reference/apps/README.md)。
- 手机工具的签名私钥、Python venv、Android SDK、JDK、JADX 发行包。预编译 APK 可以原样安装；自行构建时 `build.py` 会在 `.local/` 生成新的本地测试密钥。

---

## 声明

本项目仅用于**非盈利的学习与研究用途**，不提供任何形式的担保，也不用于任何商业目的。

- OPPO、Enco、欢律（HeyMelody）等名称，以及仓库中涉及的原厂固件、App 和反编译内容，其版权与商标归 OPPO 及相应权利人所有。本项目与 OPPO 无关，未获其授权或认可。
- 修改或刷写固件可能导致设备损坏、失去保修，由使用者自行承担全部风险。
- 如本仓库内容侵犯了您的权益，请通过 GitHub Issue 联系，核实后会及时删除。
