# Legacy Sharpness

[![License: MIT](https://img.shields.io/badge/license-MIT-blue?style=flat-square)](https://github.com/NeuroXw/legacy-sharpness/blob/main/LICENSE)
[![Java 25](https://img.shields.io/badge/java-25-red?style=flat-square)](https://adoptium.net/)
[![Minecraft 26.3 | 26.4](https://img.shields.io/badge/minecraft-26.3%20%7C%2026.4-green?style=flat-square)](https://www.minecraft.net/)
[![NeoForge 26.3.x | 26.4.x](https://img.shields.io/badge/neoforge-26.3.x%20%7C%2026.4.x-orange?style=flat-square)](https://neoforged.net/)

一个 NeoForge 小模组，把锋利附魔改回 1.8.9 的伤害公式：每级增加 1.25 点攻击伤害，并在物品提示框里显示这部分加成。

支持 Minecraft 26.3 和 26.4，需要 NeoForge 26.3.x / 26.4.x 以及 Java 25。

## 修改内容

原版锋利写在 `data/minecraft/enchantment/sharpness.json` 里，由 `minecraft:damage` 效果组件提供伤害：1 级 +1.0，之后每级 +0.5。模组用同名文件覆盖了这个定义，只把两个系数改成 1.25：

| 等级 | 1 | 2 | 3 | 4 | 5 |
| --- | --- | --- | --- | --- | --- |
| 攻击伤害加成 | 1.25 | 2.5 | 3.75 | 5 | 6.25 |

伤害仍在攻击命中时由原版结算，玩家属性面板里的“攻击伤害”不会变化。这和旧版锋利的做法一致。

26.3 和 26.4 的锋利定义结构相同，因此同一份文件可以同时用于两个版本。攻速、盾牌、暴击、护甲以及其他附魔都没有改动。

## 提示框

带有锋利附魔的物品会在提示框里多出一行灰色文字。比如锋利 V 在英文客户端显示：

```text
+6.25 Attack Damage (Sharpness V)
```

中文客户端显示为 `+6.25 攻击伤害（锋利 V）`。数值按 `等级 × 1.25` 计算，不含其他附魔、暴击或目标护甲。物品隐藏附魔信息时这一行也不会显示；附魔书不会显示这行。

## 安装

需要 Minecraft 26.3 或 26.4，以及对应版本的 NeoForge（26.3 用 26.3.0.119 或更新的 26.3.x，26.4 用 26.4.0.34-beta 或更新的版本）。

把 `legacysharpness-1.0.0.jar` 放进 `mods` 目录，启动游戏即可。如果其他地方也有 `data/minecraft/enchantment/sharpness.json` 这个覆盖文件，后加载的会生效。

## 从源码构建

需要 JDK 25：

```bash
./gradlew build
```

Windows 用 `gradlew.bat build`。jar 会生成在 `build/libs/legacysharpness-1.0.0.jar`。

项目以 Minecraft 26.3 / NeoForge 26.3.0.119 为编译目标，模组元数据中的版本范围是 Minecraft `[26.3,26.5)`、NeoForge `[26.3.0.0-beta,26.5)`。

## 测试情况

1.0.0 的 jar 分别在 Minecraft 26.3 + NeoForge 26.3.0.119 和 Minecraft 26.4 + NeoForge 26.4.0.34-beta 的专用服务器上启动过。服务端读取到的锋利 1–5 级伤害加成为 1.25 / 2.5 / 3.75 / 5 / 6.25。

提示框部分没有在图形客户端里实际看过，只确认了代码可以编译、所用 API 在两个版本中都存在。

## 许可

MIT，见 [LICENSE](LICENSE)。
