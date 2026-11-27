# Soul Out Plus (灵魂出窍 Plus)

灵魂出窍自由视角 + 远程操作：出窍状态下准星直接放置（方块朝向跟随灵魂视角）、挖掘、方块交互、实体攻击，并支持 Servux 1 tick 实时只读查看容器。

本项目基于原作者 [**Damomo11**](https://github.com/Damomo11/souloutplus) 的上游仓库（Tweakeroo 自由视角 + Litematica Printer 远程操作思路）开发，并由 **K1nse_** 进行二改优化与功能增强。

## 共创与作者

- **原作者**：[Damomo11](https://github.com/Damomo11)（上游仓库：[Damomo11/souloutplus](https://github.com/Damomo11/souloutplus)）
- **二改 / 共创**：[K1nse_](https://github.com/K1nse-91)

## 核心功能（原版基础）

- **灵魂出窍**：身体留在原地不动，灵魂（相机）自由飞行、穿墙，支持移动惯性与记住上次出窍位置
- **远程放置与挖掘**：出窍时准星直接右键放置（方块朝向 = 灵魂视角朝向）、左键挖掘
- **Shift + 右键 = 放置**：对准音符盒、活板门等可交互方块时，Shift 状态透传给服务端，按住潜行直接贴靠放置而非触发交互
- **实体交互 / 攻击**：出窍时支持对实体进行交互与攻击
- **距离独立配置**：放置、挖掘、实体攻击距离各自独立配置；支持单人自动调高交互属性（最高 64 格）与多人服务器上限夹紧
- **精确放置与防手抖**：支持精确放置协议（自动 / V3 / V2 Carpet / 关闭）、服务端头朝向同步确认，以及按住热键吸附最近六向视角
- **5 栏 MaLiLib 配置界面 + ModMenu 集成**：通用 / 距离 / 放置与挖掘 / 渲染 / 热键，支持单项重置与 `config/souloutplus.json` 持久化

## 二改优化与新增特性

- **Servux 只读容器预览（1 tick 实时刷新）**：
  - 出窍时右键被遮挡（打不开盖子）或超出本体服务端交互距离的容器（潜影盒、单/双箱子、木桶、漏斗、发射器/投掷器、熔炉/高炉/烟熏炉），自动通过 `servux:entity_data` 打开只读预览界面
  - **打开期间每 1 tick 原地实时刷新**：物品槽位变化以及熔炉燃烧火焰、烧炼进度条实时同步更新，界面无闪烁；若同时安装 MiniHUD / Litematica，则自动共用其 `IDataSyncer` 避免通道冲突
- **出窍第一人称手臂防抖修复**：
  - 修复 MC 26.2 下开启「显示双手」后飞行时 `ClientAvatarState` 行走摇晃累计导致的手臂剧烈抖动，并同步本体的手部惯性朝向参数
- **受击安全自动回魂 + 自定义最低血量**：
  - 新增「出窍受击自动回魂」开关与「自动回魂最低血量」阈值（`0.5`–`40.0` 半颗心，默认 `20.0`）；出窍期间本体受伤且血量不高于设定值时立刻自动回魂并提示
- **出窍渲染与视觉独立控制**：
  - 支持分别控制 **显示本体 / 显示双手 / 显示快捷栏 / 显示状态栏（血量/饥饿/护甲/经验）**，并在屏幕左上角显示 `<灵魂出窍中>` 状态徽标
  - **去遮挡与流体迷雾**：出窍穿墙、入水或进入岩浆时屏蔽方块窒息黑屏与流体迷雾
  - **临时夜视**：出窍期间自动开启客户端夜视，方便在黑暗机械或矿洞内部排查
- **快捷栏切换模式增强**：
  - 支持「正常切换」「滚轮调飞行速度（数字键仍可切快捷栏）」「锁定物品栏」三种模式
- **交互细节与合规保护**：
  - 集成水桶/熔岩桶瞄准优化、原版每 tick 操作频率限制，以及其它自由视角模组占用相机时的冲突守卫提示
- **Minecraft 26.1–26.3 单包全版本通用**：
  - 通过 Mixin 插件（`SoulOutPlusMixinPlugin`）与运行时适配桥自动识别 `26.1`（`Gui`/`LevelRenderer`）、`26.2`（`Hud`/`LevelExtractor`）与 `26.3`（`ItemActivation`、`PlayerRenderState` 手部/水下遮罩渲染管线），单个 JAR 即可同时兼容 `26.1`、`26.1.1`、`26.1.2`、`26.2`、`26.3`

## 环境要求

- Minecraft **26.1 – 26.3**（`26.1`、`26.1.1`、`26.1.2`、`26.2`、`26.3`，Java 25）
- Fabric Loader ≥ 0.18.0
- **MaLiLib** ≥ 0.28（按游戏版本匹配对应 0.28.x / 0.29.x / 0.30.x）
- Fabric API
- ModMenu（可选）
- Servux（可选，用于多人服远程/遮挡容器只读实时查看；装有 MiniHUD / Litematica 时也可协同工作）

> 旧版本 **1.21.9 / 1.21.10 / 1.21.11**（混淆+intermediary 时代）的构建线在 [`1.21.11` 分支](https://github.com/Damomo11/souloutplus/tree/1.21.11)。

## 安装与热键

将构建产物放入 `.minecraft/mods` 文件夹。默认热键未绑定，进游戏后在 **ModMenu → Soul Out Plus → 热键** 中自行绑定：

| 热键 | 说明 |
|---|---|
| 灵魂出窍开关 | 切换出窍 / 回魂 |
| 打开配置界面 | 打开 Soul Out Plus 5 栏设置界面 |
| 回到本体 | 灵魂瞬移回本体位置 |
| 相机吸附六向 | 按住时灵魂视角吸附到最近六向朝向 |

## 交互源三态

| 模式 | 行为 |
|---|---|
| `SOUL`（默认） | 射线从灵魂眼睛打出，放置朝向跟随灵魂视角 |
| `BODY` | 射线从本体眼睛打出（接近 Tweakeroo `freeCameraPlayerInputs` 效果） |
| `OFF` | 出窍时屏蔽左右键（Tweakeroo 默认行为） |

## 构建

需要 **JDK 25**：

```powershell
.\gradlew.bat build
```

构建产物位于 `build/libs/`。

## 致谢

- [Damomo11/souloutplus](https://github.com/Damomo11/souloutplus)（Damomo11）— 原作者仓库与 MC 26.2 基础架构
- [Tweakeroo](https://github.com/maruohon/tweakeroo)（maruohon）— 自由视角实现参考
- [litematica-printer-autyism](https://github.com/Autyism/litematica-printer-autyism)（Autyism）— 远程操作思路参考
- MaLiLib（masa）— 配置系统与数据同步接口

## License

LGPL-3.0
