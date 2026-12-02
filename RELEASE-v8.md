# v1.1-v8 — Mindustry 8（正式版 160.8）

**下载：** `DogShitSounds-v8.jar`

## 变化

- 修复原仓库在 Mindustry 8/9 上编译不过的问题：
  - `UnitType` 从 `mindustry.gen` 移到 `mindustry.type`
  - 音效播放改到 `ClientLoadEvent`，不再在 `loadContent` 阶段碰音频引擎
- **每次死亡独立随机**：不再"每个兵种固定一个、5 秒轮换"
- **关闭 16 ms 同名音效限流**（`Sound.setMinInterval(-1)`）：单位成批死亡时能同时听到多个声音
- **音效从 3 个增加到 13 个**，重编码为单声道 44.1k ogg
- **响度归一**：RMS 跨度 11.3 dB → 2.1 dB，峰值 ≤ -0.5 dBFS

## 安装

下载 `DogShitSounds-v8.jar` → 丢进 mods → 重启游戏。

⚠️ 装过同名内部 id 的旧坏版本，请先在模组界面删掉再放新的。
