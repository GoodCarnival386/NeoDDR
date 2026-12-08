# 旧版世界生成配置

旧版世界生成数据归档可放在 `.local/legacy-worldgen/` 供本地参考。部分迁移配置随源码提供。启用 `includeLegacyResources` 后，构建还会加载 `src/legacy/resources/` 和 `.local/legacy-resources/`。

归档包含 92 个配置特征、92 个放置特征、100 个 Forge 生物群系修改器。恢复时应先移植特征实现、编解码器和放置条件，再按依赖恢复放置特征并将修改器迁移到 NeoForge。每批恢复后可从项目根目录运行 `gradlew.bat -PincludeLegacyResources=true runGameTestServer` 检查数据包加载。

已迁移 32 项地下特征。Deep Light 包含 6 种矿石和 9 种 Grimstone，Rotten Caverns 包含 8 种地下方块特征。另有 9 项沿用全生物群系选择器，改用 `neoforge:any`。它们共用 `neoddr:overworld_ore`，配置与放置特征的路径保持原名，命名空间更新为 `neoddr`。修改器使用 `neoforge/biome_modifier/` 和 `neoforge:add_features`，将特征加入对应生物群系的 `underground_ores` 步骤。GameTest 检查注册和生物群系配置，实际生成取决于区块所在维度、生物群系和目标方块。

原版幽匿之地的 9 项装饰特征由源码资源加载。本地素材模式另在 `underground_structures` 阶段加入远古化石、幽匿之心和地下宝库。三者沿用旧版模板、基底和 `Y < -15` 的条件。每次尝试的概率分别为 10%、10% 和 6%，并在放置前检查旋转后的模板是否落在可写范围内。GameTest 构造有效基底并调用实际配置特征验证放置。

本地素材模式另加入三项带条件的地下特征。腐化深板岩与腐化燃魂水晶块沿用六面邻接检查，Galm Hole 检查候选位置上方的方块。地下矿石类特征累计 35 项。

Deep Light 的鬼花、月石水晶、幻影花和幻影芽已加入植被装饰阶段。它们可放置于对应的 Grimstone 基底，并保留参考版的亮度 7。区块生成概率沿用归档的放置配置。

新增 41 项后，带素材版收录全部 92 项原版配置特征。四种柱遗迹、时间胶囊舱、两种 Galmium 云和月石水晶簇的配置位于 `src/legacy/resources/`，模板 NBT 由本地素材提供。其余 33 项覆盖洞穴植被、陶罐及陷阱。多段方块在放置前检查上方空间。陷阱占位方块生成后会在服务端计划刻转换为具体陷阱。

种子 `0` 的新世界区块存档中已查到远古化石、幽匿之心、四种柱遗迹和时间胶囊舱。区块 `[52, 47]` 同时保存了地下宝库的门框和宝库箱实体。