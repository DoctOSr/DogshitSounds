# v1.1-v9 — Mindustry 9（bleeding-edge build 28069）

**下载：** `DogShitSounds-v9.jar`

## 变化

- 移植到 Mindustry 9 bleeding-edge（实测 build 28069）
  - `mod.hjson` 增加 `legacyCompatible: true`——v9 会静默跳过 `minGameVersion < 161` 的 Java 模组
  - `UnitType` 使用 `mindustry.type.UnitType`
- **每次死亡独立随机**：不再"每个兵种固定一个、5 秒轮换"
- **关闭 16 ms 同名音效限流**（`Sound.setMinInterval(-1)`）
- **音效从 3 个增加到 13 个**，重编码为单声道 44.1k ogg
- **响度归一**：RMS 跨度 11.3 dB → 2.1 dB，峰值 ≤ -0.5 dBFS
- 新增 `build-direct.bat` / `build-direct.sh`：直接对着游戏 jar 编译，不依赖 maven 上的正式版

## 安装

下载 `DogShitSounds-v9.jar` → 丢进 mods → 重启游戏。

⚠️ 装过同名内部 id 的旧坏版本，请先在模组界面删掉再放新的。
