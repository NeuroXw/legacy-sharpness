# Legacy Sharpness

[![License: MIT](https://img.shields.io/badge/license-MIT-blue?style=flat-square)](https://github.com/NeuroXw/legacy-sharpness/blob/main/LICENSE)
[![Java 25](https://img.shields.io/badge/java-25-red?style=flat-square)](https://adoptium.net/)
[![Minecraft 26.2+](https://img.shields.io/badge/minecraft-26.2%2B-green?style=flat-square)](https://www.minecraft.net/)
[![NeoForge 26.2+](https://img.shields.io/badge/neoforge-26.2%2B-orange?style=flat-square)](https://neoforged.net/)
[![Forge 26.2+](https://img.shields.io/badge/forge-26.2%2B-orange?style=flat-square)](https://files.minecraftforge.net/)
[![Fabric 26.2+](https://img.shields.io/badge/fabric-26.2%2B-yellow?style=flat-square)](https://fabricmc.net/)

一个小模组，把锋利附魔改回 1.8.9 的伤害公式：每级增加 1.25 点攻击伤害，并在物品提示框里显示这部分加成。

支持 NeoForge、Forge 和 Fabric，需要 Java 25。可用的 Minecraft 版本和对应的 jar 以 Release 页面为准。

## 修改内容

原版锋利写在 `data/minecraft/enchantment/sharpness.json` 里，由 `minecraft:damage` 效果组件提供伤害：1 级 +1.0，之后每级 +0.5。模组用同名文件覆盖了这个定义，只把两个系数改成 1.25：

| 等级 | 1 | 2 | 3 | 4 | 5 |
| --- | --- | --- | --- | --- | --- |
| 攻击伤害加成 | 1.25 | 2.5 | 3.75 | 5 | 6.25 |

伤害仍在攻击命中时由原版结算，玩家属性面板里的“攻击伤害”不会变化。这和旧版锋利的做法一致。

所支持版本的锋利定义结构相同，因此同一份数据文件可以复用。攻速、盾牌、暴击、护甲以及其他附魔都没有改动。

## 提示框

带有锋利附魔的物品会在提示框里多出一行灰色文字。比如锋利 V 在英文客户端显示：

```text
+6.25 Attack Damage (Sharpness V)
```

中文客户端显示为 `+6.25 攻击伤害（锋利 V）`。数值按 `等级 × 1.25` 计算，不含其他附魔、暴击或目标护甲。物品隐藏附魔信息时这一行也不会显示；附魔书不会显示这行。

## 安装

选一个与你的 Minecraft 版本和加载器对应的 jar，放进 `mods` 目录。

Fabric 版需要 Fabric API；NeoForge 和 Forge 版不需要额外的前置模组。如果别的模组也覆盖了 `data/minecraft/enchantment/sharpness.json`，后加载的那个会生效。

## 从源码构建

需要 JDK 25。三个加载器各有一个独立的 Gradle 工程：

- `legacy-sharpness/`：NeoForge
- `legacy-sharpness-forge/`：Forge
- `legacy-sharpness-fabric/`：Fabric

进入对应工程目录后执行：

```bash
./gradlew build
```

jar 会生成在工程的 `build/libs/` 下。Windows 用 `gradlew.bat build`。

## 许可

MIT，见 [LICENSE](LICENSE)。
