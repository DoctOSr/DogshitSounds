# Dogshit Sounds Mod — v8 / v9 修复版

把**所有兵种的死亡音效**替换成一堆 shit 音，每次死亡随机抽一个。

> 这是 [pppopipupu/DogshitSounds](https://github.com/pppopipupu/DogshitSounds) 的**修复/续更分支**。
> 原仓库停留在 Mindustry 7.0.1（`v154.2`）时代，一年多没有更新，在新版本上编译不过、也加载不了。
> 本分支把它移植到 **Mindustry 8（正式版 160.8）** 与 **Mindustry 9（bleeding-edge build 28069）**，
> 并重写了音效播放逻辑。

## 下载

| 目标版本 | 文件 | 说明 |
|---|---|---|
| Mindustry 8（正式版 160.8） | [DogShitSounds-v8.jar](../../releases/download/v1.1-v8/DogShitSounds-v8.jar) | 用 160.8 jar 编译 |
| Mindustry 9（BE 28069） | [DogShitSounds-v9.jar](../../releases/download/v1.1-v9/DogShitSounds-v9.jar) | 用 28069 jar 编译 |

两个构建的源码**完全相同**，只是编译时对着不同的游戏 jar；装错版本一般也能跑，但按版本下更稳。

## 功能

- **每一次单位死亡独立随机**播放一个音效（不是每种兵固定一个）
- 音效池共 **13 个**，全部做过响度归一（RMS 跨度 11.3 dB → 2.1 dB）
- 峰值统一压在 **-0.5 dBFS 以下**，不再削波糊成一片
- 关闭了引擎对同名音效的 16 ms 限流（`Sound.setMinInterval(-1)`），
  大规模同时死亡时能真的同时听到很多个声音
- 无依赖、无配置文件，装进 mods 就能用

## 安装

1. 按上表下载对应版本的 jar
2. 丢进 mods 目录：
   - Windows: `%APPDATA%\Mindustry\mods\`
   - Linux: `~/.local/share/Mindustry/mods/`
   - macOS: `~/Library/Application Support/Mindustry/mods/`
3. 游戏里「模组」菜单启用，重启游戏

> ⚠️ 如果你之前装过**同名内部 id**（`dogshitSounds-java-mod`）的坏版本，游戏会记住
> `failed` 标记并静默跳过新 jar。先在模组界面把它删掉，再重新放进去。

## 构建

maven 上只有正式版，bleeding-edge 没有发布 artifact，所以直接对着游戏 jar 编译：

```bash
# Windows
build-direct.bat "C:\path\to\Mindustry.jar"

# Linux / macOS / CI
./build-direct.sh /path/to/Mindustry.jar
```

产物：`DogShitSounds.jar`。

想用 Gradle（等官方发布正式版时）：把 `build.gradle` 里的 `mindustryVersion` 改成
[MindustryRepo](https://github.com/Zelaux/MindustryRepo) 上有的版本，然后 `./gradlew deploy`。

更多移植细节见 [BUILD-UPDATE.md](BUILD-UPDATE.md)。

## 相对上游的改动

| 项 | 上游 (v154.2) | 本分支 |
|---|---|---|
| `UnitType` | `mindustry.gen.UnitType` | `mindustry.type`（v8 起就换了包） |
| 选音方式 | 每兵种固定一个，5 秒重洗 | 每次死亡独立随机 |
| 限流 | 引擎默认 16 ms | 关闭（`setMinInterval(-1)`） |
| 音效数 | 3 个 mp3 | 13 个 ogg，响度归一 |
| 加载条件 | 无 | `legacyCompatible: true`（v9 要求，否则 Java 模组被跳过） |

## 致谢与声明

- 原始模组、玩法思路、取名：**[pppopipupu/DogshitSounds](https://github.com/pppopipupu/DogshitSounds)**
- 音效素材来自原仓库与社区素材库；本仓库仅做格式转换与响度归一
- 上游仓库**没有附带 LICENSE**（即默认保留所有权利）。本仓库作为 fork 保留了完整提交历史，
  便于追溯来源；如果你要把它用于分发或二次开发，建议先联系原作者确认授权，或至少保留本节的署名与链接。

## 许可证

见上一节。若原作者后续添加许可证，本分支会跟随。
