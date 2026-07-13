# Mob Work for MMCE / MMCE 生物协作附属

[中文](#中文说明) · [English](#english)

## 中文说明

Mob Work for MMCE 是一个适用于 Minecraft 1.12.2 的 [Modular Machinery: Community Edition](https://www.curseforge.com/minecraft/mc-mods/modularmachinery-community-edition) 附属模组。它允许整合包作者把“指定生物正在主动操作机器”设为 MMCE 配方必须持续满足的条件。

### 主要功能

- 新增可写入 MMCE 多方块结构的 `mobworkmmce:workstation` 生物工作站。
- 新增逐 tick 配方需求 `mobworkmmce:mob_worker`。
- 支持原版生物及其他模组注册的 `EntityLiving`。
- 生物会主动寻路到工作站、面向工作站并反复挥手，伴随敲击声和粒子效果。
- 普通路过、闲逛、仅站在附近或受击状态不会误触发配方。
- 生物受击后会清空工作预热，并暂时失去工作资格。
- 支持预热时间、搜索半径、交互距离和多个工人。
- 所有配方判定和 AI 驱动均由服务端负责。

### 配方示例

先把 `mobworkmmce:workstation` 加入机器结构，然后在配方的 `requirements` 数组中加入：

```json
{
  "type": "mobworkmmce:mob_worker",
  "io-type": "input",
  "entity": "minecraft:villager",
  "radius": 8,
  "work-distance": 2.25,
  "warmup": 20,
  "count": 1
}
```

参数说明：

- `entity`：生物注册名，例如 `minecraft:villager` 或其他模组的实体 ID。
- `radius`：工作站搜索生物的半径，范围 1–64。
- `work-distance`：生物抵达后允许工作的距离，不能大于 `radius`。
- `warmup`：配方开始前必须连续工作的 tick 数，范围 1–1200。
- `count`：同时需要的工人数，范围 1–32。

### 运行依赖

- Minecraft 1.12.2
- Forge 14.23.5.2860
- Modular Machinery: Community Edition 2.3.2
- MixinBooter 10.7 或更高版本
- CraftTweaker 4.1.20
- 客户端：[JEI 4.16.1.1013 或更高版本](https://www.curseforge.com/minecraft/mc-mods/jei/files/5846804)（MMCE 蓝图界面会直接使用 JEI 的渲染类）

### 已完成的验证

- Gradle clean build、JUnit 和 Forge 重混淆通过。
- 产物为 Java 8 字节码。
- 在标准 Forge 14.23.5.2860 独立服务端中成功加载。
- MixinBooter、CraftTweaker、MMCE 2.3.2 与本附属全部进入可用状态。
- MMCE 机器及配方加载无错误，测试世界成功启动至 `Done`。

### 兼容性说明

本模组适用于使用原版 `EntityLiving` 导航器的生物。完全自定义移动系统、没有地面导航器或持续强制覆盖 AI 的生物，可能需要专用兼容适配。

## English

Mob Work for MMCE is a Minecraft 1.12.2 addon for [Modular Machinery: Community Edition](https://www.curseforge.com/minecraft/mc-mods/modularmachinery-community-edition). It lets modpack authors require a specific mob to actively operate a machine for an MMCE recipe to run.

### Features

- Adds a `mobworkmmce:workstation` component for MMCE multiblock structures.
- Adds the per-tick recipe requirement `mobworkmmce:mob_worker`.
- Supports vanilla mobs and modded entities based on `EntityLiving`.
- Workers actively pathfind to the workstation, face it, and perform repeated arm swings with impact sounds and particles.
- Walking past, idling nearby, merely standing in range, or being hurt does not satisfy the recipe.
- Damage clears work warmup and temporarily disqualifies the worker.
- Configurable search radius, interaction distance, warmup duration, and worker count.
- AI control and recipe validation are server-authoritative.

### Recipe example

Add `mobworkmmce:workstation` to the machine structure, then include this object in the recipe's `requirements` array:

```json
{
  "type": "mobworkmmce:mob_worker",
  "io-type": "input",
  "entity": "minecraft:villager",
  "radius": 8,
  "work-distance": 2.25,
  "warmup": 20,
  "count": 1
}
```

Parameters:

- `entity`: Registry ID of the required mob, such as `minecraft:villager` or a modded entity ID.
- `radius`: Workstation search radius, from 1 to 64 blocks.
- `work-distance`: Maximum distance at which a worker can operate the station; must not exceed `radius`.
- `warmup`: Consecutive working ticks required before the recipe may start, from 1 to 1200.
- `count`: Number of simultaneous workers required, from 1 to 32.

### Requirements

- Minecraft 1.12.2
- Forge 14.23.5.2860
- Modular Machinery: Community Edition 2.3.2
- MixinBooter 10.7 or newer
- CraftTweaker 4.1.20
- Client: [JEI 4.16.1.1013 or newer](https://www.curseforge.com/minecraft/mc-mods/jei/files/5846804) (MMCE's blueprint GUI directly uses JEI renderer classes)

### Verification

- Gradle clean build, JUnit tests, and Forge reobfuscation pass.
- Output uses Java 8 bytecode.
- Successfully loaded in a clean standalone Forge 14.23.5.2860 dedicated server.
- MixinBooter, CraftTweaker, MMCE 2.3.2, and this addon all reached the available state.
- MMCE loaded its machines and recipes without errors, and the test world reached `Done`.

### Compatibility note

The generic worker driver targets mobs using the vanilla `EntityLiving` navigation system. Entities with fully custom movement, no ground navigator, or AI that continuously overrides navigation may require a dedicated compatibility adapter.

## License

GPL-3.0-only. This project links against MMCE's GPLv3 API.
