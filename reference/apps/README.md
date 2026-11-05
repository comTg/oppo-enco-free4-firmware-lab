# 欢律 App 快照（不随仓库分发）

分析时使用的两个 OPPO 欢律（`com.heytap.headset`）安装包是第三方版权软件，体积约 51 MB，**没有提交到 Git**。仓库里的反编译摘录、字节码核对都以下列文件为准：

| 文件名 | 版本 | 大小（字节） | SHA256 | 用途 |
| --- | --- | --- | --- | --- |
| `com.heytap.headset-16.7.1.apk` | 16.7.1 | 26869583 | `3c221d9dad0dcd98921da9a8be631d69eb1abba2a4ccce6f46845df5a14581f8` | 最初的协议与 OTA 流程分析 |
| `com.heytap.headset-17.6.5.apk` | 17.6.5（versionCode 117006005） | 26297357 | `eacb314e092cfb6c2f075eee834498412255cadf184978f3dc16400f6e1dd5d4` | 实际手机上运行的版本，状态机与版本类型核对 |

需要复核时，从官方渠道或自己的手机（`adb shell pm path com.heytap.headset` 后 `adb pull`）取得同版本 APK，按上表文件名放回本目录。`tools/verify_project.py` 发现文件存在时会校验 SHA256，缺失时只标为跳过。
