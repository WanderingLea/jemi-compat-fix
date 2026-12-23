<div align="center">

# JEMI JEI-15.75 Compat Fix (`jemi-compat-fix`)

**EMI 1.1.x JEMI 桥接 × JEI 15.59+/15.75+ 客户端兼容补丁 / Client-side Mixin bridge fix for EMI 1.1.x + JEI 15.75+**

**简体中文** | [English](#english)

[![Release](https://img.shields.io/github/v/release/WanderingLea/jemi-compat-fix?include_prereleases&style=flat-square&logo=github&label=Release&color=0078D7)](https://github.com/WanderingLea/jemi-compat-fix/releases)
[![License](https://img.shields.io/github/license/WanderingLea/jemi-compat-fix?style=flat-square&logo=gnu&logoColor=white&label=License&color=2D2D2D)](LICENSE)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-62B47A?style=flat-square&logo=minecraft&logoColor=white)](https://www.minecraft.net/)
[![Loader](https://img.shields.io/badge/Loader-Forge%2047%2B-1F4E79?style=flat-square&logo=curseforge&logoColor=white)](https://files.minecraftforge.net/)

[![EMI](https://img.shields.io/badge/EMI-1.1.x-107C10?style=flat-square&logo=modrinth&logoColor=white)](https://modrinth.com/mod/emi)
[![JEI](https://img.shields.io/badge/JEI-15.59%2B%20%2F%2015.75%2B-D83B01?style=flat-square&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/jei)
[![Co-developed with Google Gemini](https://img.shields.io/badge/Co--developed%20with-Google%20Gemini-8E75B2?style=flat-square&logo=googlegemini&logoColor=white)](https://github.com/apps/gemini-code-assist)

</div>

---

## 简体中文

一个轻量级 **纯客户端 Mixin 兼容补丁**，用于修复 **EMI 1.1.x**（内置 JEMI 桥接层）与较新版 **JEI 15.59+ / 15.75+**（以及 **匠魂 Tinkers' Construct 3.12+** 等调用新 JEI GUI Widget API 的模组）配合时的接口缺失崩溃问题。

- **当前版本**：`v1.0.0`
- **代码仓库**：[WanderingLea/jemi-compat-fix](https://github.com/WanderingLea/jemi-compat-fix)
- **开源协议**：**GNU GPL-3.0-or-later**（[LICENSE](LICENSE)），附第 7 条链接例外（[LINKING-EXCEPTION.md](LINKING-EXCEPTION.md)）
- **贡献者**：[鲤愚 (WanderingLea)](https://github.com/WanderingLea)、[Gemini Code Assist](https://github.com/apps/gemini-code-assist)

### 解决的问题

在 Minecraft 1.20.1 Forge 中同时安装 EMI `1.1.x` 和 JEI `15.59+` / `15.75+` 时，JEI 新增了一批 `IRecipeExtrasBuilder`、`IRecipeSlotBuilder`、`ITooltipBuilder`、`ITextWidget`、`IScrollBoxWidget`、`IScrollGridWidget`、`IDrawableWidget`、`IPlaceable` 等接口方法。EMI 1.1.x 的 JEMI 桥接类尚未实现这些新方法，导致查看匠魂 3.12+ 等配方页面或流体提示时抛出 `AbstractMethodError` 崩溃或界面异常。

本模组通过 10 个客户端 Mixin 补齐这些缺失的桥接方法：
- `JemiTooltipBuilderMixin`
- `JemiRecipeExtrasBuilderMixin`
- `JemiPlaceableMixin`
- `JemiTextWidgetMixin`
- `JemiRecipeLayoutBuilderMixin`
- `JemiRecipeSlotMixin` / `JemiRecipeSlotBuilderMixin` / `JemiRecipeSlotDrawableMixin`
- `JemiScrollBoxWidgetMixin` / `JemiScrollGridWidgetMixin`

### 安装与运行环境

- **Minecraft**：`1.20.1`
- **加载器**：Forge `47+`（测试环境 `47.4.28`）
- **生效端**：**纯客户端（Client-only）**，服务端无需安装
- **测试环境**：EMI `1.1.24` + JEI `15.75.0.244` + Tinkers' Construct `3.12.1.231`

### 从源码构建

需要 **JDK 17**、本地 Forge 1.20.1 客户端 `libraries` 目录以及包含 EMI 与 JEI 的 `mods` 目录：

```powershell
.\build.ps1 -LibrariesDir "path\to\client\libraries" -ModsDir "path\to\mods"
```

### 开源协议与致谢

- **开源协议**：本项目遵循 **GNU General Public License v3.0 or later (`GPL-3.0-or-later`)**，详见 [LICENSE](LICENSE)，并附带针对 Minecraft、Forge 及第三方模组运行时链接的 **GPLv3 第 7 条附加许可（[LINKING-EXCEPTION.md](LINKING-EXCEPTION.md)）**。
- **开发者与贡献者**：[鲤愚 (WanderingLea)](https://github.com/WanderingLea)、[Gemini Code Assist](https://github.com/apps/gemini-code-assist)。
- **致谢**：感谢 EMI、Just Enough Items (JEI)、Tinkers' Construct 与 Minecraft Forge 社区。

---

<a id="english"></a>

## English

A lightweight **client-side Mixin compatibility patch** implementing missing **JEI 15.59+ / 15.75+ API** methods in **EMI 1.1.x**'s JEMI bridge classes on **Minecraft 1.20.1 (Forge)**.

- **Current Version**: `v1.0.0`
- **Repository**: [WanderingLea/jemi-compat-fix](https://github.com/WanderingLea/jemi-compat-fix)
- **License**: **GNU GPL-3.0-or-later** ([LICENSE](LICENSE)) with Section 7 Linking Exception ([LINKING-EXCEPTION.md](LINKING-EXCEPTION.md))
- **Contributors**: [WanderingLea](https://github.com/WanderingLea), [Gemini Code Assist](https://github.com/apps/gemini-code-assist)

### Problem Solved

When running EMI `1.1.x` alongside newer JEI `15.59+` / `15.75+` builds and mods that rely on newer JEI GUI widget APIs (such as **Tinkers' Construct 3.12+**), EMI's JEMI bridge lacks several newly introduced interface methods, causing `AbstractMethodError` crashes during recipe layout building or fluid tooltip rendering.

This mod injects clean bridge implementations across 10 JEMI classes:
- `JemiTooltipBuilder` & `JemiRecipeExtrasBuilder`
- `JemiPlaceable`, `JemiTextWidget`, `JemiScrollBoxWidget`, `JemiScrollGridWidget`
- `JemiRecipeLayoutBuilder`, `JemiRecipeSlot`, `JemiRecipeSlotBuilder`, `JemiRecipeSlotDrawable`
- Plus a `JemiDrawableWidgetAdapter` for drawable widget alignment and tooltips

### Requirements & Installation

- **Minecraft**: `1.20.1`
- **Mod Loader**: Forge `47+` (tested on `47.4.28`)
- **Side**: **Client-only** (not required on servers)
- **Tested with**: EMI `1.1.24`, JEI `15.75.0.244`, Tinkers' Construct `3.12.1.231`

### Building from Source

Requires **JDK 17**, a local Forge 1.20.1 client `libraries` directory, and a `mods` directory containing EMI and JEI:

```powershell
.\build.ps1 -LibrariesDir "path\to\client\libraries" -ModsDir "path\to\mods"
```

### License & Credits

- **License**: **GNU General Public License v3.0 or later** ([LICENSE](LICENSE)), with an **Additional Permission under GPLv3 Section 7** ([LINKING-EXCEPTION.md](LINKING-EXCEPTION.md)) permitting linking and runtime combination with Minecraft, Minecraft Forge, and independent third-party mods.
- **Contributors**: [WanderingLea](https://github.com/WanderingLea), [Gemini Code Assist](https://github.com/apps/gemini-code-assist).
