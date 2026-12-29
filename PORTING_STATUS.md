
# ⚡ АКТУАЛЬНЫЙ СТАТУС (отдельный минимальный мод, 2026-12-29)
- **Сборка сужена до 4 модулей**: TriggerBotModule, XbowCartModule, AutoMaceModule, LungeSwapModule
  (+ AutoStunModule как кодовая зависимость TriggerBot; НЕ регистрируется, см. ModuleManager.registerModules()).
- **Компилируемый набор: 305 файлов** (482 в `mochiMinimalExcludes` через `setExcludes(List)`; исходники сохранены).
- **Миксины: 25 записей в mochi.mixins.json** (24 файла; отцеплены: GUI/HUD/фичевые миксины без потребителей).
- **Ремап**: scripts/remap_intermediary.py (v3) — дескрипторный джойн, ремонт импортов, перестройка
  mixin-аннотаций через src_decompiled/mochi.refmap.json; --verify: 0 tokens / 0 lambda$ / 0 yarn-остатков /
  0 unresolved-imports. Спец-имена: blockBreakingCooldown→destroyDelay, syncSelectedSlot→ensureHasSentCarriedItem.
- Переключение модулей: через кейбинды (KeyboardMixin, hold/toggle). GUI (ClickGui*) исключён из сборки.
- Детали: REMAP_REPORT.md.

# Mochi Client: Инвентаризация и план портирования (1.21.11 → Fabric 26.2)

## Статус переноса исходников

Исходники из `origin/main:src_decompiled` (декомпилированы Vineflower из `Mochi-Client-Mod-Fabric-1.21.11.jar`) перенесены в стандартную структуру Fabric-мода в ветке `arena/080f5f0c-mochinew`:

- `src/main/java/cc/` — **787 `.java` файлов** (включая ядро, все 84 `*Module`, 44 Mixin/Accessor, 27 событий `cc/mochi/event/impl/`, утилиты и вспомогательные `*Plan`/`*State`/`*Planner`/`*Access` классы).
- `src/main/resources/assets/` — **105 файлов ресурсов** (шрифты, иконки, шейдеры `assets/mochi/shaders/`).
- `src/main/resources/fabric.mod.json` — настроен под `minecraft: ~26.2`, `java: >=25`, `id: "mochi"`.
- `src/main/resources/mochi.mixins.json` — `compatibilityLevel: "JAVA_25"`, все 44 миксина/аксессора.
- `libs/norbit-1.2.0.jar`, `libs/orbit-0.2.4.jar` — извлечены и подключены в `build.gradle`.
- `build.gradle`, `settings.gradle`, `gradle.properties` — настроены под **Java 25** и **Minecraft 26.2**.

> **Важно про маппинги:** декомпилированный код в `src_decompiled` использует **Intermediary**-имена (`net.minecraft.class_XXXX`, `method_XXXX`, `field_XXXX`). Только в 9 приоритетных модулях и их вспомогательных классах встречается **56** классов, **160** методов и **53** поля Intermediary. Перед сборкой под `26.2` их нужно прогнать через `migrateMappings` / Yarn 26.2 (на машине с JDK 25 и доступом к `maven.fabricmc.net`).

---

## 1. Приоритетные модули (9 из 9 найдены в JAR)

| # | Модуль | Класс в 1.21.11 JAR | Статус | Примечания по переносу на 26.2 |
|---|--------|---------------------|--------|-------------------------------|
| 1 | `xbow cart` | `cc.mochi.XbowCartModule` | `blocked` | Требуется декомпиляция; проверить `CrossbowItem` / `DataComponentTypes.CHARGED_PROJECTILES`, переключение слотов и синхронизацию с `MinecraftClientAccessor` |
| 2 | `insta cart` | `cc.mochi.InstaCartModule` | `blocked` | Требуется декомпиляция; проверить пакеты/интеракции размещения рельс и вагонетки с TNT (`ClientPlayerInteractionManagerMixin`) |
| 3 | `trigger bot` | `cc.mochi.TriggerBotModule` | `blocked` | Требуется декомпиляция; использует события `TriggerBotCooldownEvent`, `TriggerBotReadyEvent`; проверить кулдаун атаки и raycast |
| 4 | `auto mace` | `cc.mochi.AutoMaceModule` | `blocked` | Требуется декомпиляция; использует события `AutoMaceSyncEvent`, `MaceHitEvent`; проверить механику падения и смену слота на булаву |
| 5 | `auto totem` | `cc.mochi.AutoTotemModule` | `blocked` | Требуется декомпиляция; проверить `HandledScreenMixin`/`HandledScreenAccessor` и пакеты инвентаря/свапа в offhand |
| 6 | `spear reach` | `cc.mochi.SpearReachModule` | `blocked` | Найден напрямую в 1.21.11 JAR; требуется декомпиляция и проверка совместимости с механикой дальности/атаки 26.2 |
| 7 | `auto combo` | `cc.mochi.AutoComboModule` | `blocked` | Требуется декомпиляция; проверить тайминги атак, кулдауны и синхронизацию слотов |
| 8 | `auto cart refill` | `cc.mochi.AutoCartRefillModule` | `blocked` | Требуется декомпиляция; проверить индексы слотов инвентаря/хотбара и защиту от десинхронизации |
| 9 | `fast xp` | `cc.mochi.FastXPModule` | `blocked` | Требуется декомпиляция; проверить `itemUseCooldown` в `MinecraftClientAccessor` и проверку `ExperienceBottleItem` |

---

## 2. Полный список модулей (`*Module.class`, всего 84)

Базовые классы (2): `Module`, `GroupedModule`.

### Боевые / PvP (остальные)
| Класс | Статус |
|-------|--------|
| `AimAssistModule` | `blocked` |
| `AnchorModule` | `blocked` |
| `AntiMissModule` | `blocked` |
| `AutoAnchorModule` | `blocked` |
| `AutoCrystalModule` | `blocked` |
| `AutoDrainModule` | `blocked` |
| `AutoHitCrystalModule` | `blocked` |
| `AutoStunModule` | `blocked` |
| `AutoWebModule` | `blocked` |
| `AutoWindChargeModule` | `blocked` |
| `BreachSwapModule` | `blocked` |
| `CrystalOptimizerModule` | `blocked` |
| `HitCobModule` | `blocked` |
| `HitSelectModule` | `blocked` |
| `KeyAnchorModule` | `blocked` |
| `KeyLavaModule` | `blocked` |
| `KeyPearlModule` | `blocked` |
| `KnockbackDisplaceModule` | `blocked` |
| `LungeSwapModule` | `blocked` |
| `PearlCatchModule` | `blocked` |
| `PearlSwitchModule` | `blocked` |
| `RightClickShieldModule` | `blocked` |
| `SilentSafeAnchorModule` | `blocked` |
| `TotemHitModule` | `blocked` |

### Инвентарь / Утилиты / Движение
| Класс | Статус |
|-------|--------|
| `AntiDebuffModule` | `blocked` |
| `AutoMLGModule` | `blocked` |
| `AutoPotModule` | `blocked` |
| `AutoReconnectModule` | `blocked` |
| `AutoRespawnModule` | `blocked` |
| `AutoToolModule` | `blocked` |
| `ClickSimulationModule` | `blocked` |
| `FreeCamModule` | `blocked` |
| `FriendsModule` | `blocked` |
| `FullBrightModule` | `blocked` |
| `HoverTotemModule` | `blocked` |
| `JumpResetModule` | `blocked` |
| `MouseTweaksModule` | `blocked` |
| `NickModule` | `blocked` |
| `NoBreakDelayModule` | `blocked` |
| `NoHurtCamModule` | `blocked` |
| `NoJumpDelayModule` | `blocked` |
| `PotRefillModule` | `blocked` |
| `ReBuffNotifierModule` | `blocked` |
| `ScaffoldModule` | `blocked` |
| `SelfDestructModule` | `blocked` |
| `SnapTapModule` | `blocked` |
| `SpeedModule` | `blocked` |
| `SprintModule` | `blocked` |

### Визуал / HUD / ClickGUI / Конфиги
| Класс | Статус |
|-------|--------|
| `ArmorModule` | `blocked` |
| `ArrayListModule` | `blocked` |
| `ClickGuiLauncherModule` | `blocked` |
| `ClickGuiModule` | `blocked` |
| `ConfigManagerModule` | `blocked` |
| `CoordinatesModule` | `blocked` |
| `DynamicIslandModule` | `blocked` |
| `ESPModule` | `blocked` |
| `HitFXModule` | `blocked` |
| `HudEditorModule` | `blocked` |
| `JumpCirclesModule` | `blocked` |
| `KeyBindsModule` | `blocked` |
| `KeystrokesModule` | `blocked` |
| `NameTagsModule` | `blocked` |
| `NotificationsModule` | `blocked` |
| `OutlineESPModule` | `blocked` |
| `OutlinesModule` | `blocked` |
| `PotionsModule` | `blocked` |
| `StatsModule` | `blocked` |
| `SwingSpeedModule` | `blocked` |
| `TargetESPModule` | `blocked` |
| `TargetHUDModule` | `blocked` |
| `ThemeManagerModule` | `blocked` |
| `TrajectoriesModule` | `blocked` |
| `WatermarkModule` | `blocked` |

---

## 3. Mixin / Accessor классы (`mochi.mixins.json`, 44 записи)

**Common (`mixins`, 22):**
`CameraMixin`, `ChatScreenMixin`, `ClientPlayerInteractionManagerMixin`, `ClientPlayerMovementMixin`, `ClientPlayerInteractionManagerMixin$ClientPlayerInteractionManagerAccessor`, `EntityMixin`, `ExampleMixin`, `FireBlockAccessor`, `GameRendererAccessor`, `GameRendererMixin`, `HandledScreenMixin`, `InGameHudMixin`, `KeyboardMixin`, `LivingEntityMixin`, `MinecraftClientAccessor`, `MinecraftClientMixin`, `MixinClientConnection`, `MouseHandlerAccessor`, `MouseMixin`, `PlayerEntityMixin`, `PersistentProjectileAccessor`, `WorldRendererMixin`.

**Client (`client`, 22):**
`ArmedEntityRenderStateMixin`, `BatchingRenderCommandQueueMixin`, `ChatHudMixin`, `ClientPlayNetworkHandlerMixin`, `EntityRenderManagerMixin`, `EntityRendererMixin`, `EntityS2CPacketAccessor`, `FramebufferAccessor`, `GuiRendererMixin`, `HandledScreenAccessor`, `HeldItemRendererMixin`, `InputAccessor`, `ItemRenderStateMixin`, `KeyBindingAccessor`, `KeyboardInputMixin`, `LightmapTextureManagerMixin`, `LivingEntityAccessor`, `LivingEntityRendererMixin`, `PlayerListHudMixin`, `RenderLayerAccessor`, `StatusEffectFogModifierMixin`, `WorldRendererAccessor`.

---

## 4. Зависимости и ресурсы

- **Вложенные JAR (`META-INF/jars/`):** `norbit-1.2.0.jar`, `orbit-0.2.4.jar` (шина событий — совместимость сохраняется в `build.gradle`).
- **События (`cc/mochi/event/impl/`):** 27 классов, включая `AutoMaceSyncEvent`, `MaceHitEvent`, `TriggerBotCooldownEvent`, `TriggerBotReadyEvent`, `PacketEvent`, `Render2DEvent`, `Render3DEvent`, `TickEvent`, `TickEndEvent`.
- **Шейдеры (`assets/mochi/shaders/`):** `backdrop/aurora.fsh`, `bloom/*`, `glass/*`, `gui/*`, `jumpcircles/*`, `mobile/*`, `outlines/*`. При поломке пайплайна рендера 26.2 рекомендуется временно вынести проблемные пост-проходы (bloom/glass/outlines) под безопасный фолбэк.

---

## 5. Как завершить порт локально (JDK 21+ и доступ к Maven)

```bash
# 1. Извлечь вложенные зависимости в libs/
mkdir -p libs
unzip -j Mochi-Client-Mod-Fabric-1.21.11.jar "META-INF/jars/*.jar" -d libs/

# 2. Декомпилировать JAR в src/main/java (например, с помощью Vineflower или CFR)
java -jar vineflower.jar Mochi-Client-Mod-Fabric-1.21.11.jar src/main/java

# 3. Скопировать ресурсы (assets/mochi)
unzip Mochi-Client-Mod-Fabric-1.21.11.jar "assets/*" -d src/main/resources/

# 4. Уточнить версии yarn_mappings / loader_version / fabric_version в gradle.properties
#    под актуальный билд Fabric 26.2 и выполнить сборку:
gradle build
```

---

## 6. Чеклист ручных тестов в игре после сборки

1. **PvP / кристаллы:** `TriggerBotModule`, `AutoComboModule`, `AutoCrystalModule`, `CrystalOptimizerModule` — проверить кулдаун атак, raycast и отсутствие десинхронизации слотов.
2. **Вагонетки:** `XbowCartModule`, `InstaCartModule`, `AutoCartRefillModule` — проверить зарядку арбалета, установку рельс/вагонетки и пополнение из инвентаря.
3. **Тотем:** `AutoTotemModule`, `HoverTotemModule` — проверить свап в offhand при низком HP и отсутствие зависания курсора/слотов.
4. **Булава и копьё:** `AutoMaceModule`, `SpearReachModule` — проверить срабатывание при падении, синхронизацию `AutoMaceSyncEvent`/`MaceHitEvent` и дистанцию атаки.
5. **Опыт:** `FastXPModule` — проверить скорость броска пузырьков опыта и сброс `itemUseCooldown`.
6. **UI / рендер:** открыть ClickGUI, проверить шрифты и шейдеры (`bloom`, `glass`, `outlines`, `jumpcircles`).
