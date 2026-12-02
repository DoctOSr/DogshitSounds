# v1.1 — Mindustry v9 (build 28069) 支持

把停在 7.0.1 时代的老模组救活，并重写了死亡音效的播放逻辑。

## 变化

- **移植到 Mindustry bleeding-edge build 28069（v9）**
  - `UnitType` → `mindustry.type.UnitType`
  - `Vars.world` → `Vars.state.world`，`Groups.unit` → `Vars.state.entities.unit`
  - `mod.hjson` 增加 `legacyCompatible: true`（否则 v9 会静默跳过 minGameVersion < 161 的 Java 模组）
- **每次死亡独立随机**：不再"每个兵种固定一个，5 秒轮换"
- **关闭 16 ms 同名音效限流**：单位成批死亡时能同时听到多个声音
- **音效从 3 个增加到 13 个**，全部重编码为单声道 44.1k ogg
- **响度归一**：RMS 跨度 11.3 dB → 2.1 dB，峰值 ≤ -0.5 dBFS（旧版是真峰值 +3.6 dBTP 的削波状态）
- 新增 `build-direct.bat` / `build-direct.sh`：直接对着游戏 jar 编译，不依赖 maven 上的正式版

## 安装

下载 `DogShitSounds.jar` → 丢进 `mods` → 重启游戏。

⚠️ 如果装过同名内部 id 的旧坏版本，请先在模组界面删掉再放新的。
