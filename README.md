# Create Jetpack — Fabric 1.21.1（Create Reforged 适配版）

这是 [Create Jetpack](https://github.com/PssbleTrngle/CreateJetpack) 的非官方 Fabric 1.21.1 移植，当前源码适配 **Create Reforged 6.0.10.3**。

## 版本与前置

- Minecraft 1.21.1
- Fabric Loader ≥ 0.16.14
- Fabric API
- Fabric Language Kotlin ^1.13.3
- Create Reforged ≥ 6.0.10
- ForgeConfigAPIPort
- FlightLib 4.0.36（已作为 Jar-in-Jar 打包在本模组内）

## 操作

- 将喷气背包穿在胸甲槽，需要内部有压缩空气。
- 按住空格向上飞。
- 按 `G` 开启/关闭引擎。
- 按 `H` 开启/关闭悬停模式。

合成方式与原版 Create Jetpack 相同：使用黄铜等材料通过机械合成升级潜水面罩/后背罐。

## 构建

需要 JDK 21。仓库内的 `libs/` 已包含构建所需的本地模组文件。

```powershell
$env:JAVA_HOME = '<JDK 21 路径>'
.\gradlew.bat build
```

产物位于 `build/libs/create_jetpack-fabric-4.1.3.jar`。

## 移植说明

- 模组入口、HUD 和网络层已从 NeoForge 移植到 Fabric API。
- 适配 Registrate 1.6.0、Flywheel 0.9 API 以及 Create Reforged 的 `create:air_tank` 组件。
- 修复 FlightLib 4.0.36 Fabric 的以下问题：装备 `ItemStack` 无法被识别为 `IJetpack`、玩家默认设置缺失导致空指针、专用服务器加载客户端网络类、无效的 Quilt access widener 头。
- 修复 Reforged 配方格式（`acceptMirrored`）与战利品表组件引用。

## 许可

代码遵循上游 MIT 许可，原始资源文件的权利归原作者所有；详见 [LICENSE.md](LICENSE.md)。
