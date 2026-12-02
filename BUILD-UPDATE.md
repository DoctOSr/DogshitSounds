# 更新这个模组（v9 / bleeding-edge）

原仓库的 `build.gradle` 目标是 `v154.2`（Mindustry 7.0.1 时代），而 Mindustry 8/9 改了一批 API，
所以旧源码在新版本上编不过、也加载不了。下面是把这棵树救活需要动的东西，实机验证环境：
**Mindustry BE build 28069（version.properties: number=9, type=bleeding-edge），Java 25 运行时**。

## 1. 源码层面的破坏性变更

| 改动 | 旧写法 (v154) | 新写法 (v9 / 28069) |
|---|---|---|
| `UnitType` 换了包 | `mindustry.gen.UnitType` | **`mindustry.type.UnitType`** |
| 音频限流 | 无 | `Sound.at()` 带 `prioritize` 时，同一个 `Sound` 对象 16ms 内只放一次；要连续播必须 `sound.setMinInterval(-1)` |
| `Sounds` 类 | `mindustry.core.Sounds` | `mindustry.gen.Sounds` |
| 世界对象 | `Vars.world` | **`Vars.state.world`**（v9 把 world 挪进 GameState） |
| 单位集合 | `Groups.unit` | **`Vars.state.entities.unit`** |
| 实体组 | — | `Vars.state.entities.build / bullet / powerGraph ...` |

其余用到的 API（`Mod#init`、`Events.on(ClientLoadEvent.class, ...)`、`Vars.mods.getMod(Class)`、
`Vars.content.units()`、`new Sound(Fi)`、`Fi.walk/extEquals`）在 v9 里签名没变。

## 2. mod.hjson：为什么必须加 legacyCompatible

v9 的 `Mods.loadMod()` 里有一道闸：

```
if (minGameVersion 的主版本号 < 161 && !headless && !meta.legacyCompatible) -> 不加载 java 类
```

也就是说，声明 `minGameVersion: 154` 的 Java 模组在 28069 上会被**静默跳过**（日志里连报错都没有）。
两个选择：

* 保持 `minGameVersion: 154` + 加一行 `legacyCompatible: true`（这棵树现在的做法，外观和原版一致）；
* 或者把 `minGameVersion` 直接提到目标构建号（例如 `28069`），就不用 `legacyCompatible`。

## 3. 本地构建

maven 上只有**正式版**（Zelaux 的 MindustryRepo 镜像），bleeding-edge 构建没有发布 artifact，
所以直接对着游戏 jar 编译：

    # Windows
    build-direct.bat "C:\path\to\Mindustry-BE-Desktop-28069.jar"

    # Linux / macOS / CI
    ./build-direct.sh /path/to/Mindustry.jar

脚本用的是 `javac --release 8`，产物 `DogShitSounds.jar` 丢进 `%APPDATA%\Mindustry\mods`
（Linux 是 `~/.local/share/Mindustry/mods`）。

> 注意：如果你之前装过**同名内部 id**（`dogshitSounds-java-mod`）的坏版本，游戏会记住
> `mod-dogshitsounds-java-mod-failed=true / -enabled=false`，新 jar 放进去也不会加载。
> 解决办法：在游戏「模组」界面把它删掉再加一次，或者手动改 settings.bin。

## 4. 想用回 Gradle（等官方发布正式版时）

`build.gradle` 里只改一行：

    ext{ mindustryVersion = 'v154.2' }   // -> 改成 MindustryRepo 上有的最新正式版

然后 `./gradlew deploy`，产物 `build/libs/DogshitSounds.jar`。
`jabel` 和 `--release 8` 那些设置继续保留即可。

## 5. 发到 GitHub 的流程

    cd DogshitSounds
    git checkout -b v9-support
    git add -A
    git commit -m "Support Mindustry 8/9 (build 28069): port to mindustry.type.UnitType, bundle per-death random sounds"
    git push origin v9-support

然后二选一：

1. **给上游提 PR**：GitHub 上打开 `pppopipupu/DogshitSounds` → Pull requests → New pull request →
   选你的 fork 和分支。上游一年没动，大概率没人 review，PR 挂着也不影响你自己发版。
2. **自己发 Release**（推荐给朋友用）：fork 仓库 → Releases → Draft a new release →
   tag 例如 `v1.1-v9`，把构建出来的 `DogShitSounds.jar` 作为附件传上去，
   直接把 Release 链接发给朋友，他下载丢进 mods 就能用。

## 6. 想让 CI 自动构建 bleeding-edge 版

官方 bleeding-edge jar 从 `Anuken/MindustryBuilds` 的 release 里拿。把
`.github/workflows/commitTest.yml` 换成类似这样（未在本机跑过，逻辑是：下最新 BE jar → 编译 → 传 artifact）：

```yaml
name: Build Mod
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with: { distribution: temurin, java-version: '21' }

      - name: Download latest bleeding-edge jar
        run: |
          URL=$(curl -s https://api.github.com/repos/Anuken/MindustryBuilds/releases/latest \
                | grep -o 'https://[^"]*Mindustry-BE-Desktop-[0-9]*\.jar' | head -1)
          echo "jar: $URL"
          curl -L -o mindustry-be.jar "$URL"

      - name: Build
        run: |
          mkdir -p build/classes build/jarroot
          javac --release 8 -encoding UTF-8 -cp mindustry-be.jar -d build/classes src/dogshitSounds/DogShitSounds.java
          cp mod.hjson build/jarroot/
          cp -r assets/* build/jarroot/
          cp -r build/classes/dogshitSounds build/jarroot/
          jar --create --file DogShitSounds.jar -C build/jarroot .

      - uses: actions/upload-artifact@v4
        with: { name: DogShitSounds, path: DogShitSounds.jar }
```

## 7. 给朋友的最简方案

不用碰 GitHub：直接把他那份 `DogShitSounds.jar` 传过去，让他替换
`%APPDATA%\Mindustry\mods\` 里的同名 jar 就行。唯一的坑是上面第 3 节说的
「同名内部 id 曾经加载失败」——如果他的旧版是坏的，删掉再加一次即可。
