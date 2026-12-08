# Neo DDR

[English](#english) · [简体中文](#简体中文)

## English

Neo DDR is an authorized port of **Deep Dark: Regrowth 1.2.6.1** by **Clorofite aka clorobored**. **GoodCarnival386** ported the mod from **Minecraft 1.20.1 / Forge** to **Minecraft 1.21.1 / NeoForge**. The port retains **All Rights Reserved (ARR)**. [Rights and credits](LICENSE)

### Installation and world saves

- The current release build is `0.0.1`, and the mod ID is `neoddr`.
- Requires Minecraft `1.21.1`, Java `21`, NeoForge `21.1.268` or later, and GeckoLib for NeoForge `4.8.4` or later.
- Place the release JAR in your instance’s `mods/` directory. **Start with a new world.** Create a new single-player save or set a new `level-name` on a dedicated server. Worlds from the original Forge version are unsupported.

### Changes from the original mod

| Area | Changes |
| --- | --- |
| Project and registries | Removed the MCreator project and generator dependencies. The project uses standard Java, Gradle, and NeoForge for builds, content registration, events, and networking. The mod and resource namespace changed to `neoddr`. |
| World generation | Ported Forge biome modifiers and underground features to NeoForge. Restored the Deep Light and Rotten Caverns biomes, along with sculk vegetation and natural mob spawning in the Deep Dark. Builds with legacy resources include all 92 original configured features. The default development build includes 46. |
| Blocks and entities | Restored block orientation, waterlogging, and two-block-tall plant behavior where applicable. An open Time Capsule provides 54 slots, with contents saved in its block entity. All 17 spawn eggs spawn their respective entities. Builds with legacy resources include entity models and basic animations. Entity AI is simplified, and delayed updates for Sculk Moss remain disabled. |
| Advancements and gameplay | Ported 17 advancements and revised some descriptions to match their current triggers. Life Fruits add up to 20 points of maximum health, and the number consumed is saved for each player. The Stalker can trigger cave chimes and the Insanity effect. |
| Music discs and Easter egg | Migrated three playable music discs to the 1.21.1 jukebox song component. The Castle Easter egg uses NeoForge networking, with the server checking that the player is holding the disc and enters the correct input sequence. |
| Models and localization | Fixed the blank Soul Key advancement icon, Omnitrident model inheritance, and parent model and texture references in several legacy models. Organized the English and Spanish language files and added Simplified Chinese localization. |

Under **Options → Controls → Key Binds**, the Neo DDR category includes **R** for the Void Necklace or Phantom Armor ability and **G** for the Ancient Illusioner Mask or Ancient Armor ability. This port also restores falling tile traps, disguised sculk sensor ambushes, Sleeping Annihilator encounters, and tendril reactions. Some legacy AI, visual effects, and equipment state transitions still differ from the original. [Legacy world generation notes (Chinese)](migration/legacy-worldgen/README.md)

### Build and test

Use JDK 21 and the included Gradle Wrapper. The default build uses the source and resources in this repository and produces a `yyyyMMdd-HHmmss-SNAPSHOT` version based on UTC. The GitHub Actions workflow uses the default build to run server-side GameTests.

Windows PowerShell

```powershell
.\gradlew.bat build runGameTestServer
```

Linux / macOS

```bash
bash ./gradlew build runGameTestServer
```

#### Build for modpack testing

Place the resources you have permission to use and have migrated to 1.21.1 in `.local/legacy-resources/`. Use `assets/neoddr/` and `data/neoddr/` within that directory and `neoddr` in resource references. The release build combines these resources with `src/legacy/resources/` and checks for required files. Git ignores `.local/` and `build/`.

Windows PowerShell

```powershell
.\gradlew.bat '-PreleaseBuild=true' build
```

Linux / macOS

```bash
bash ./gradlew -PreleaseBuild=true build
```

The release build outputs `build/libs/neoddr-0.0.1.jar`. For development, pass `-PincludeLegacyResources=true` to `runClient` or `runGameTestServer`. Snapshot JARs built in this mode have `with-legacy-resources` in their filename.

The current release passed 23 server-side GameTests, including equipment checks, ability cooldowns, replica behavior, and trap activation. The repaired models were checked after baking in an isolated client. Modpack compatibility testing is pending.

### Permission and credits

- **Clorofite aka clorobored** created the original **Deep Dark: Regrowth**.
- **GoodCarnival386** obtained permission from the original author and maintains the **Neo DDR** port to NeoForge.
- The project retains **All Rights Reserved (ARR)**. Use and redistribution of source code, assets, and builds are subject to applicable law and permission granted by the rights holders. [ARR rights notice](LICENSE)
- The NeoForge MDK template files retain their original MIT license. [Template license](TEMPLATE_LICENSE.txt)

---

## 简体中文

Neo DDR 是 **Deep Dark: Regrowth 1.2.6.1** 的授权移植版，由 **GoodCarnival386** 将原模组从 **Minecraft 1.20.1 / Forge** 移植到 **Minecraft 1.21.1 / NeoForge**。原作者为 **Clorofite aka clorobored**，移植版继续沿用 **All Rights Reserved（ARR，保留所有权利）**。[权利声明与署名](LICENSE)

### 安装与存档

- 当前正式构建版本为 `0.0.1`，模组 ID 为 `neoddr`。
- 需要 Minecraft `1.21.1`、Java `21`、NeoForge `21.1.268` 或更高版本，以及 NeoForge 版 GeckoLib `4.8.4` 或更高版本。
- 将正式版 JAR 放入实例的 `mods/` 目录。**首次使用请新建世界。** 单人游戏请创建新存档，专用服务器请设置新的 `level-name`。原 Forge 版本的世界不在此移植版的支持范围内。

### 相比原模组的改动

| 范围 | 移植版改动 |
| --- | --- |
| 工程与注册 | 移除了 MCreator 工程和生成器依赖。使用标准 Java、Gradle 和 NeoForge 维护构建、内容注册、事件与网络通信。模组和资源命名空间改为 `neoddr`。 |
| 世界生成 | 将 Forge 生物群系修改器和地下特征迁移到 NeoForge。恢复「深渊微光」「腐朽洞窟」两个地下群系，以及深暗之域的幽匿植被和自然刷怪配置。带素材构建收录原版全部 92 项配置特征，默认开发构建收录其中 46 项。 |
| 方块与实体 | 恢复部分方块的朝向、含水和双层植物行为。时间胶囊开启后提供 54 格容器，内容随方块实体保存。17 种刷怪蛋可生成对应实体，带素材构建提供实体模型和基础动画。当前实体 AI 经过简化，旧版幽匿苔藓的延迟更新仍停用。 |
| 进度与玩法 | 迁移了 17 项进度，部分描述已按当前触发条件调整。生命果实最多提高 20 点生命值上限，并随玩家保存使用次数。潜行者可触发洞穴风铃和疯狂效果。 |
| 唱片与彩蛋 | 将三张可在唱片机中播放的唱片迁移到 1.21.1 的唱片机歌曲组件。Castle 彩蛋由 NeoForge 网络包处理，服务端校验玩家手持唱片和输入顺序。 |
| 模型与语言 | 修复了灵魂钥匙进度图标空白、全知三叉戟模型继承，以及部分旧模型的父模型与贴图引用。整理了英文和西班牙文语言文件，并添加简体中文本地化。 |

在 **选项 → 控制 → 按键绑定** 的 Neo DDR 分类中，默认按 **R** 触发虚空项链或幻翼套装的技能，按 **G** 触发远古幻术师面具或远古套装的技能。本版还恢复了坠落石瓦、伪装幽匿感测体伏击、沉睡湮灭者唤醒和卷须反应。部分旧版实体 AI、视觉效果和装备状态切换仍有差异。[旧版世界生成配置](migration/legacy-worldgen/README.md)

### 构建与测试

使用 JDK 21 和仓库内的 Gradle Wrapper。默认构建使用仓库里的源码和资源，生成以 UTC 时间命名的 `yyyyMMdd-HHmmss-SNAPSHOT`。仓库中的 GitHub Actions 工作流使用默认构建运行服务端 GameTest。

Windows PowerShell

```powershell
.\gradlew.bat build runGameTestServer
```

Linux / macOS

```bash
bash ./gradlew build runGameTestServer
```

#### 整合包测试用构建

先将有权使用且已迁移到 1.21.1 的素材放入 `.local/legacy-resources/`。资源目录为 `assets/neoddr/` 和 `data/neoddr/`，内部引用使用 `neoddr`。正式构建会合并该目录与 `src/legacy/resources/`，并检查关键素材是否齐全。`.local/` 和 `build/` 均由 Git 忽略。

Windows PowerShell

```powershell
.\gradlew.bat '-PreleaseBuild=true' build
```

Linux / macOS

```bash
bash ./gradlew -PreleaseBuild=true build
```

正式版输出为 `build/libs/neoddr-0.0.1.jar`。开发时可用 `-PincludeLegacyResources=true` 启动 `runClient` 或 `runGameTestServer`。该模式的快照 JAR 文件名带有 `with-legacy-resources`。

当前正式版已通过 23 项服务端 GameTest，新增覆盖装备判定、技能冷却、拟态体行为和陷阱触发。已在隔离客户端检查修复后模型的烘焙结果。整合包兼容性留待后续实测。

### 授权与署名

- 原作 **Deep Dark: Regrowth** 由 **Clorofite aka clorobored** 创作。
- **GoodCarnival386** 已取得原作者授权，并负责 **Neo DDR** 的 NeoForge 移植。
- 项目沿用 **All Rights Reserved（ARR）**。源码、素材及构建产物的使用和再分发应遵守适用法律与权利人授予的许可。[ARR 权利声明](LICENSE)
- NeoForge MDK 模板文件适用其原有的 MIT 许可。[模板许可](TEMPLATE_LICENSE.txt)
