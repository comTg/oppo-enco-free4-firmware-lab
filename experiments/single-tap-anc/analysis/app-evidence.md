# 欢律 App 侧定点摘录（按键功能）

- 输入：`reference/apps/com.heytap.headset-17.6.5.apk`，SHA256 `eacb314e092cfb6c2f075eee834498412255cadf184978f3dc16400f6e1dd5d4`（APK 不进 Git）。
- 工具：Androguard 4.1.4 自带的 DAD 反编译器；资源名用 Androguard ARSC 解析。下面是反编译后重建的代码摘录，不是原厂源码，变量名为反编译器生成。
- 已在仓库里的相关文件：`analysis/selected-jadx16/com/oplus/melody/btsdk/api/data/KeyFunctionInfo.java`（4 字节项 `deviceType/button/buttonAction/function`）、`SetCommandStateInfo.java`（`isKeyFunctionRsp()` 即 `0x8401`）。

## 1. 写入：`HeadsetCoreService.X0`（命令 1025 = 0x0401）

```java
byte[] v3_2 = new byte[((v1_2 * 4) + 1)];
v3_2[0] = ((byte) (v1_2 & 255));                 // 条数
while (v6 < v1_2) {
    if (((KeyFunctionInfo) p10.get(v6)).copyIntoData(v3_2, v4)) { v4 += 4; v6++; }  // 每项 4 字节
    ...
}
v0_0.b.z0(p9, v0_0.a.a(p9, p8, v3_2));
this.mPollCommandManager.t(264, p9);              // 写完立即重读 0x0108
```

## 2. 界面发出的项：`BaseEarControlFragment.y`（`com.oplus.melody.ui.component.control.a`）

```java
if (v4_6.getShowEar() != 1) { v6_1 = this.w(); } else { v6_1 = 2; }   // w(): 0 左页，1 右页
if (!v6_1) { v7_0 = 1; } else if (v6_1 != 1) { v7_0 = (v6_1 == 2) ? 4 : 255; } else { v7_0 = 2; }
// deviceType: 左 1，右 2，双耳 4
int v6_3 = db.a.c(this.getContext(), p21, this.c0);                    // 选中的文字 -> 功能码
switch (v4_6.getAction()) { case 1: ... case 27: v10_2 = 1; break; ... case 28..37: v10_2 = 6; }  // button
new KeyFunctionInfoDTO(v9_0, v10_2, Q.d(v4_6.getAction()), v6_3);
java.util.ArrayList v4_3 = new java.util.ArrayList(1); v4_3.add(v7_2);  // 只发改动的这一项
b.G().x0(v7_3, v6_6, v4_3, 1025);
```

`Q.d(action)`：16→1、17→2、18→3、11/19/20/27/31/35→4、22→6，其余原样返回。所以白名单动作 1 就是协议动作 1（单击）。

## 3. 功能码：`db.a.c`（文字 → 协议码，按判断顺序整理）

| 资源 | 中文 | 协议码 |
| --- | --- | --- |
| `melody_ui_earphone_function_control_none` | 无 | 0 |
| `melody_ui_earphone_function_listening_music` | 随心听歌 | 2 |
| `melody_ui_earphone_function_control_play_pause` | 播放 / 暂停 | 1 |
| `…listening_breeno` / `…google_assisant` / `melody_ui_guide_voice_assistant_title` | 语音助手 | 3 |
| `melody_ui_earphone_function_control_last_song` | 上一首 | 机型判断 `Z4.f.G` 为假时 5，为真时 4 |
| `melody_ui_earphone_function_control_next_song` | 下一首 | 为假时 6，为真时 5 |
| `melody_ui_earphone_function_control_adjust_volume` | 音量调节 | 7 |
| `melody_ui_earphone_sound_noise_switch` | 降噪开 / 关 | **8** |
| `melody_common_detail_main_set_noise_reduction` | 噪声控制 | **8** |

`db.a.a(8)` = 128；`db.a.d` 把位 128 显示成「降噪开 / 关」。白名单 `Control.support` 是这种位掩码，决定某一行能选哪些功能。

## 4. 白名单行：`WhitelistConfigDTO$Control`

字段：`action`、`button`、`defaultFunction`、`ear`、`entryStrModify`、`group`、`minSelectCount`、`showEar`、`support`。「耳机控制」页面只显示服务器白名单里有的行；Free4 白名单不在 APK 里，本次没有取得。

## 5. 读取：`PollCommandManager`（`com.oplus.melody.btsdk.protocol.commands.m`）

```java
public final boolean t(int p9, String p10) {          // p9 = 264 (0x0108)
    if (!S.u(k.a)) { v3_3.add((byte) 2); }             // S.u = 包名是 com.heytap.headset
    v3_3.add((byte) 3); v3_3.add((byte) 1);
    v7[0] = (byte) v3_3.size(); ...                     // 欢律发送 02 03 01
}
case 33032:                                            // 0x8108
    if (e.l(v0_80) == 0) {                             // payload[0] 状态为 0
        int v1_72 = (v0_80[1] & 255);                  // 条数
        if ((v0_80.length >= ((v1_72 * 4) + 2)) && (v1_72 != 0)) {
            for (...) v4_18.add(new KeyFunctionInfo(v6_4, v0_80)); v6_4 += 4;   // 从偏移 2 开始，每项 4 字节
```

## 6. 能力位：`PollCommandManager.G` 与 `i8.a.a`

`G` 从 `0x8100` 的 `payload[1]` 起按位读取：第 i 位（`payload[1 + i/8] & (1 << (i%8))`）表示支持 `i8.a.a[i]` 里的命令。对 `i8.a.<clinit>` 字节码做寄存器追踪，外层数组共 69 组，第 3 组是 `{264, 1025, 1046}`，也就是 0x0108、0x0401、0x0416 都由 `payload[1] & 0x08` 表示。
