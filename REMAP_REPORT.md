# REMAP REPORT: Intermediary 1.21.11 -> official Mojang names (Mochi minimal 26.2 build)

## Источник маппингов (без угадывания)

- `obf -> Mojang`: client.txt **1.21.11** (зеркало `InventivetalentDev/minecraft-assets`, ветка `1.21.11`, `mappings/client.txt`).
- `intermediary -> obf`: `FabricMC/intermediary` `mappings/1.21.11.tiny` (GitHub, ref `master`).
- Джойн по obf-именам даёт `intermediary -> Mojang`. Для 26.2 файл intermediary не существует (MC 26.2 необфусцирован), поэтому базис — официальные имена 1.21.11; CI #22 подтвердил совпадение имён в 26.2 (GuiGraphics, ClickType, client.input.*).
- Файлы маппингов в репозиторий НЕ коммитятся (EULA Mojang запрещает редистрибуцию) — скачиваются скриптом при запуске/в CI.

## Покрытие

- классы: 224/224 (включая вложенные через `$`-ключи tiny)
- методы и record-компоненты (comp_*): 442/442
- поля: 214/214 (4 поля `VertexFormat$Mode` вне client.txt — спец-кейс)
- итого уникальных токенов: 880, замен выполнено: 8546 в 209 файлах компилируемого набора (472 файла)
- остаток class_/method_/field_/comp_ в неисключённых файлах: **0** (проверено grep)

## Спец-кейсы (вне client.txt)

- `class_5596` -> `com.mojang.blaze3d.vertex.VertexFormat.Mode` (имя подтверждено сигнатурами в client.txt)
- `field_27377`->`LINES`, `field_27379`->`TRIANGLES`, `field_27382`->`QUADS`, `field_29344`->`QUAD_STRIP`, `field_29345`->`TRIANGLE_FAN` (выведены по контексту вызовов и порядку констант enum; проверить на первом CI-прогоне по 26.2)

## TOP-15 самых частых символов

| токен | вхождений | Mojang-имя 26.2 |
|---|---|---|
| `class_243` | 608 | `net.minecraft.world.phys.Vec3` |
| `field_1724` | 341 | `player` |
| `class_238` | 277 | `net.minecraft.world.phys.AABB` |
| `class_310` | 267 | `net.minecraft.client.Minecraft` |
| `class_2338` | 210 | `net.minecraft.core.BlockPos` |
| `class_1799` | 169 | `net.minecraft.world.item.ItemStack` |
| `class_746` | 157 | `net.minecraft.client.player.LocalPlayer` |
| `class_3532` | 133 | `net.minecraft.util.Mth` |
| `class_2350` | 130 | `net.minecraft.core.Direction` |
| `class_1297` | 113 | `net.minecraft.world.entity.Entity` |
| `class_1657` | 103 | `net.minecraft.world.entity.player.Player` |
| `method_31548` | 97 | `getInventory` |
| `class_3965` | 93 | `net.minecraft.world.phys.BlockHitResult` |
| `class_1937` | 83 | `net.minecraft.world.level.Level` |
| `field_1350` | 81 | `z` |

## Безопасные исключения

- **0 файлов**: fixpoint-анализ рефереров показал, что все 209 файлов с токенами достижимы от seeds (8 целевых модулей, ядро, GUI-запуск, активные миксины). Например: `HotbarPatternCapture` <- `HotbarPatternEditor` <- `SettingEditor`; `MinecraftClientAccess17` <- `TriggerBotModule` (целевой); `ProjectionMatrices` <- `GameRendererMixin`; `BlockCollisionData` <- `WorldHazardView` (цепочка к KnockbackDisplace/SpearReach).
- `AcceleratedBackendProvider` оставлен (активный accelerated-бэкенд, инстанцируется `RenderBackendManager`).

## Скрипт и CI

- `scripts/remap_intermediary.py` — воспроизводимый проход (download + join + remap + `--verify`). Идемпотентен.
- `.github/workflows/build.yml` — добавлен шаг ремапа + выгрузка диагностики (jar-список Loom-кэша, tiny, client.txt) в артефакт `mochi-mapping-diagnostics`.
- Оговорка: имена взяты из официальных маппингов 1.21.11; символы, переименованные в 26.2, проявятся на первом CI-прогоне точечно (ожидаемо немного).
