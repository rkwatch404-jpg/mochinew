# ПРОМТ ДЛЯ GEMINI — полный контекст сессии и задача

Скопируй всё, что ниже черты, и отдай Gemini как первое сообщение (или как «восстановление контекста»).

---

# РОЛЬ И ЦЕЛЬ

Ты — инженер, продолжающий портирование клиентского Fabric-мода **Mochi** с **Minecraft 1.21.11** на **Fabric для Minecraft 26.2 под Java 25**. Ты подхватываешь работу на середине: сборка почти дошла до компиляции, остался хвост расхождений имён 26.2 и проверка mixin-строк. Ниже — полное восстановление контекста: проект, окружение, все решения и их причины, история CI, текущее состояние файлов и твоя пошаговая задача.

# 1. ПРОЕКТ

- Репозиторий: `rkwatch404-jpg/mochinew` (GitHub). Рабочая ветка: **`arena/080f5f0c-mochinew`**, привязана к открытому PR (ранее эта же ветка мержилась как PR #1 и PR #22; пользователь иногда сам мержит `main` в ветку — последний раз коммит-мерж `7a3683d`).
- Исходник мода: декомпилированные исходники Mochi под **Fabric 1.21.11** (Yarn/Intermediary имена вида `class_310`, `method_25394`, `field_1724`, `comp_4798`). Они лежат в `origin/main` в папке `src_decompiled/` (787 `.java` файлов в `cc/**`, плюс `META-INF/jars/norbit-1.2.0.jar` и `orbit-0.2.4.jar` — шина событий Orbit/Norbit, и `assets/mochi/*` — шрифты, иконки, шейдеры). Из `src_decompiled` код перенесён в `src/main/java/cc/…` рабочей сборки.
- Мод клиентский, entrypoint `cc.mochi.MochiClient`, ядро — `MochiClient` + `ModuleManager` + `Module`, события — своя шина (Orbit/Norbit, готовые jar'ы в `libs/`, подключаются через `include implementation(files('libs/...'))`).

## Целевая платформа
- **Minecraft 26.2 — НЕобфусцированная версия**: в jar'е уже официальные Mojang-имена, блока `mappings` в build.gradle быть НЕ должно, `modImplementation` заменён на `implementation`.
- **Java 25** (class file 69): `JavaVersion.VERSION_25`, `options.release = 25`, `java >= 25` в fabric.mod.json, `compatibilityLevel: "JAVA_25"` в mixins.json.
- Версии, которые реально резолвятся в CI: `net.fabricmc.fabric-loom` **1.20-SNAPSHOT** (CI видит 1.20.2), `com.mojang:minecraft:26.2`, `net.fabricmc:fabric-loader:0.20.1`, `net.fabricmc.fabric-api:fabric-api:0.161.2+26.2`. Ранние версии loom (1.9/1.14/1.15) падали (Unsupported class file 69 / нет yarn 26.2 / нет officialMojangMappings / `Configuration 'mappings' has no dependencies`) — не откатывайся на них.

# 2. ЖЁСТКИЕ ПРАВИЛА (нарушать нельзя)

1. **Исходники не удалять.** Всё «лишнее» исключается только через `sourceSets.main.java.exclude` в `build.gradle` (сами `.java` файлы остаются в репо).
2. **Сборка сужена до 8 целевых модулей + их рекурсивные зависимости** (это требование пользователя): `TriggerBotModule`, `XbowCartModule`, `InstaCartModule`, `LungeSwapModule`, `AutoMaceModule`, `FastXPModule`, `AutoWebModule`, `AutoStunModule`. Плюс обязательное ядро/GUI, без которых не собирается запуск: `MochiClient`, `ModuleManager`, `Module`, `ClickGuiModule`, `ClickGuiLauncherModule`, `UiScreen`, `ClickGuiScreen` (экран меню), `SelfDestructModule` (на него ссылается ClickGuiScreen).
3. **Никаких молчаливых TODO-заглушек** в целевых модулях; хелперы (`*Access`, `*Plan`, `*State`, `*Planner`, `*Utils`) сохранять близко к оригинальной логике.
4. **Не угадывать имена** (GuiGraphics/ClickType/что угодно) без верификации по client.txt / javap / jar из кэша Loom. Переопределения вносить только в таблицы скрипта, а не правками «наугад» по коду.
5. **Не коммитить файлы маппингов Mojang** (`client.txt`) в репозиторий — EULA Mojang запрещает их редистрибуцию. Скрипт скачивает их при запуске и кэширует в `~/.cache/mochi-mappings/`.
6. **exclude-список — через `setExcludes(List)`**, не через `exclude(vararg...)`: 315 путей упираются в лимит 255 аргументов метода JVM (CI #21 упал с `bad parameter count 264`). Список называется `mochiMinimalExcludes` и лежит в конце `build.gradle`.
7. Коммитить и пушить только в `arena/080f5f0c-mochinew`. Перед пушем всегда `git fetch origin` — пользователь может двигать ветку и мержить main параллельно.

# 3. ОКРУЖЕНИЕ

- **Локальная песочница**: НЕ установлены `java`, `javac`, `gradle`, декомпиляторы; **нет сетевого доступа** к `maven.fabricmc.net`, `piston-meta.mojang.com`, `piston-data.mojang.com`. Есть доступ ТОЛЬКО к `github.com`, `api.github.com`, `codeload.github.com` (и pypi/npm). `gh` CLI авторизован. Локально собрать mod нельзя — сборка идёт в **GitHub Actions** (workflow `Build Mochi 26.2`, `workflow_dispatch`).
- Поиск маппингов на GitHub (уже решено, не повторяй поиск):
  - **obf → Mojang**: официальный `client.txt` 1.21.11 из зеркала `InventivetalentDev/minecraft-assets`, ветка `1.21.11`, файл `mappings/client.txt`:
    `https://api.github.com/repos/InventivetalentDev/minecraft-assets/contents/mappings/client.txt?ref=1.21.11`
    Формат: классы `net.minecraft.client.Minecraft -> gfj:`; члены `    [from:to:]тип имя(парамы) -> obf` (у методов obf справа БЕЗ скобок, слева с ними); у blaze3d/joml классов obf-имя справа — реальное dotted имя (`... -> com.mojang.blaze3d.buffers.GpuBufferSlice:`). Перегруженные методы обфусцируются в ОДНО obf-имя — ключ (owner, obf) неоднозначен для **10 087** ключей, нужна дезамбигуация по дескриптору.
  - **intermediary → obf**: `FabricMC/intermediary`, файл `mappings/1.21.11.tiny`, ref `master` (не `main`!):
    `https://api.github.com/repos/FabricMC/intermediary/contents/mappings/1.21.11.tiny?ref=master`
    Формат tiny v1: `v1 <official=obf> intermediary`, строки `CLASS obf intermediary`, `METHOD owner_obf (дескриптор) obf intermediary`. Вложенные классы — через `$` в обеих колонках. Для **26.2 intermediary-файлов не существует** (26.2 необфусцирован) — поэтому базис ремапа: официальные имена **1.21.11**; совпадение с 26.2 для неизменённых символов подтверждено javap в CI (#22, #24: GuiGraphics, ClickType, `net.minecraft.client.input.{CharacterEvent,KeyEvent,MouseButtonEvent}` существуют в 26.2 с этими же именами).

# 4. ЧТО УЖЕ СДЕЛАНО (хронология, коммиты ветки)

1. `0115088` — скаффолд Fabric 26.2/Java 25 (`build.gradle`, `gradle.properties`, `settings.gradle`, `fabric.mod.json`, `mochi.mixins.json`, `libs/{norbit-1.2.0,orbit-0.2.4}.jar`) + перенос 787 исходников в `src/main/java`.
2. Открыт PR #1; серия экспериментов с loom/маппингами (см. историю CI ниже); остановились на loom 1.20-SNAPSHOT без блока mappings.
3. `38ba392` — `ModuleManager.registerModules()` урезан до минимального набора (сейчас регистрирует ровно 8 целевых модулей + `ClickGuiLauncherModule`/`ClickGuiModule` по `PlatformService.isMobile()`).
4. `64a02e1` → `be62fa8` — сборка сужена: сначала exclude(vararg) 263 файла, затем пересчёт замыкания по импортам/типам → **472 файла в компиляции, 315 в exclude** (787 всего).
5. `309f032` — фикс CI #21: `exclude(...)` → `def mochiMinimalExcludes = [...]` + `setExcludes(mochiMinimalExcludes)`.
6. Ручные миграции отдельных файлов на Mojang-имена: `MinecraftAccess`, `Module`, `UiQuadRenderer`, `UiScreen`, `UiRenderContext`, `ItemListSetting`, `MinecraftClientAccess`, `MinecraftClientAccess39/40/18`, `CartCollisionScene`, `GlassBackdropRenderer`, `ProjectileLanding`, `RailPlacementCandidate`, `MainFramebufferBridge`, `DrawContextRenderBackend`, `RoundedBlurRegion`, `ProjectileState`, `InstaCartModule`, `HotbarSwapSession`, `WorldChangeEvent`, `ClickGuiScreen` (коммиты `7b559fb`…`3ae9e78`, `fa0b687`, `0454285`).
7. `81c7aad` — «расцепка» лишних модулей: из **заменённых на no-op/удалённых** мест 6 клеевых файлов убраны ссылки на незарегистрированные модули (в `mixin/MinecraftClientMixin` — AnchorModule/AutoHitCrystalModule/AntiMissModule/FriendsModule; в `mixin/ClientPlayerInteractionManagerMixin` — AnchorModuleAccess/AutoComboModule; в `mixin/GameRendererMixin` — хендлер NoHurtCamModule; в `InventorySynchronization` — ClickSimulationModule → `return false;`; в `MochiClient` — вызов OutlinesModule; в `ClickGuiScreen` — блок HudEditorModule). Исключены: 19 `*Module.java`, осиротевшие шимы `MinecraftClientAccess23/48`, `AnchorModuleAccess`, 11 однокомпонентных фичевых миксинов (`Camera/KeyboardInput/Mouse/Entity/LivingEntity/HandledScreen/ChatHud/EntityRenderer/PlayerListHud/LightmapTextureManager/StatusEffectFogModifier`) и scaffold-`ExampleMixin`. `mochi.mixins.json` подрезан **44 → 32** записи (синхронизирован с exclude). `AcceleratedBackendProvider` НЕ исключён — это активный accelerated UI-бэкенд (инстанцируется `RenderBackendManager`, юзается `OpenGlRenderBackend`/`NoOpRenderBackend`).
8. `0130189` — массовый ремап **всего компилируемого набора** с Intermediary на официальные Mojang-имена скриптом `scripts/remap_intermediary.py` (209 файлов, 8 546 замен), добавлен `REMAP_REPORT.md`, в CI добавлен шаг ремапа.
9. `7a3683d` — пользователь мержил `main` в ветку: пришли `src_decompiled/`, `.github/workflows/decompile.yml`, но мерж **затёр** мои правки `build.yml` — восстановлены в следующем коммите.
10. `c5e7e55` — **главный фикс**: переписан джойн маппингов в `scripts/remap_intermediary.py` на дескрипторную дезамбигуацию (см. §5), полный ремап перегнан заново (209 файлов, 8 546 замен, **0 остаточных intermediary-токенов** в компилируемом наборе), `build.yml` восстановлен и расширен диагностикой.
11. `83ae839` — убран случайно закоммиченный `scripts/__pycache__`, добавлен в `.gitignore`.

# 5. КЛЮЧЕВОЕ ТЕХНИЧЕСКОЕ РЕШЕНИЕ — скрипт ремапа

`scripts/remap_intermediary.py` (python3, только stdlib) — воспроизводимый проход:
1. Качает `1.21.11.tiny` и `client-1.21.11.txt` в `--cache-dir` (по умолчанию `~/.cache/mochi-mappings`; поддерживает `GITHUB_TOKEN`/`GH_TOKEN`; НЕ коммитит их).
2. Парсит client.txt **двумя проходами** (сначала все заголовки классов → карта moj↔obf, потом члены): иначе `AABB.expandTowards(Vec3)` встречается раньше секции `Vec3` и имя не резолвится. Дескрипторы восстанавливаются из Mojang-сигнатур обратной картой moj→obf; dotted-имена blaze3d → slashed JVM-форма.
3. Джойн intermediary→Mojang идёт по **(owner, obf_name, descriptor)** — это чинит 10 087 неоднозначных ключей. Первая версия джойнила по (owner, obf) last-wins и портила имена: `getItemInHand→lambda$readAdditionalSaveData$7`, `inflate→getBottomCenter`, `getViewVector→getRandomZ`, `scale→z`, `add→reverse`, `getEntityHitResult→getMobArrow` — именно отсюда были «расхождения 26.2» в отчёте CI #24 (на деле это были артефакты ремапа, а не 26.2).
4. Имена `lambda$...` разрешаются ТОЛЬКО когда intermediary-токен сам является синтетикой MC (нужны для mixin-target строк: `method_62214` → `lambda$addMainPass$1` в `mixin/WorldRendererMixin.java` — легитимный target). Прочие lambda$-ссылки после ремапа = ошибка, скрипт их считает и печатает (сейчас: 1 легитимная target-строка, 0 невалидных).
5. Спец-кейсы в коде скрипта: `class_5596 → com.mojang.blaze3d.vertex.VertexFormat.Mode` (класс частично обфусцирован и отсутствует в client.txt; имя подтверждено сигнатурами методов в client.txt); константы `field_27377→LINES`, `field_27379→TRIANGLES`, `field_27382→QUADS`, `field_29344→QUAD_STRIP`, `field_29345→TRIANGLE_FAN` (выведены по контексту вызовов и порядку enum; **нужно подтвердить по javap 26.2**).
6. Таблицы переопределений 26.2 в скрипте:
   - `CLASS_OVERRIDES_26_2_APPLIED = {}` (пусто), `METHOD_OVERRIDES_26_2_APPLIED = {}` (пусто);
   - `CLASS_OVERRIDES_26_2_PENDING = {'class_332': 'net.minecraft.client.gui.GuiGraphicsExtractor'}`;
   - `METHOD_OVERRIDES_26_2_PENDING = {'handleInventoryMouseClick': 'handleContainerInput'}`;
   - `FIELD_OVERRIDES_26_2_PENDING = {'clickType': 'containerInputType'}`.
   PENDING — подтверждённые javap'ом расхождения 26.2 (CI #24), но НЕ применённые глобально, потому что требуется per-method проверка: в 26.2 `GuiGraphics` тоже существует, и слепой переименование всех `class_332`-токенов сломало бы вызовы. `handleInventoryMouseClick` сейчас в исключённом `MouseTweaksModule` (не компилируется).
7. Scope ремапа — ТОЛЬКО компилируемый набор (472 файла). Исключённые файлы всё ещё содержат `class_*`-токены — это сознательно, они не компилируются.
8. Запуск/перезапуск:
   - вернуть пре-ремап состояние: `git checkout 81c7aad -- src/main/java`
   - прогон: `python3 scripts/remap_intermediary.py --verify --report REMAP_REPORT.md`
   - `--verify` возвращает exit 1, если в компилируемом наборе остались intermediary-токены.
   Итог последнего прогона: maps classes=10220 fields=44886 methods=49332, ambiguous=0; remapped 209 files, 8546 replacements (class 4419, method 2617, field 1510); leftover 0; lambda$ 1 (легитимный mixin-target).

# 6. ТЕКУЩЕЕ СОСТОЯНИЕ ФАЙЛОВ

- `build.gradle` — loom 1.20-SNAPSHOT; minecraft 26.2; loader 0.20.1; fabric-api 0.161.2+26.2; без mappings; `implementation` + `include` norbit/orbit; `options.release=25`, `-Xmaxerrs 1000`; `sourceSets.main.java { setExcludes(mochiMinimalExcludes) }` со списком из 315 путей.
- `gradle.properties` — `minecraft_version=26.2`, `loader_version=0.20.1`, `fabric_version=0.161.2+26.2`.
- `src/main/resources/fabric.mod.json` — id `mochi`, entrypoint `cc.mochi.MochiClient`, `java >= 25`, `minecraft ~26.2`.
- `src/main/resources/mochi.mixins.json` — 32 записи (22→подрезано; только активные миксины).
- `src/main/java/cc/**` — 472 компилируемых файла (ремапнуты на Mojang-имена, 0 intermediary) + 315 исключённых (сохранены как есть, в компиляции не участвуют).
- В сборке остались `*Module.java` (15): 8 целевых + `Module` (базовый класс) + `ClickGuiModule`, `ClickGuiLauncherModule`, `SelfDestructModule`, `GroupedModule` (record для GUI кейбиндов, не регистрируется) + `SpearReachModule`, `KnockbackDisplaceModule` (прямые зависимости TriggerBotModule).
- `.github/workflows/build.yml` — `Build Mochi 26.2` (workflow_dispatch): checkout → temurin 25 → setup-gradle → «Find 26.2 GUI & ClickType classes» (javap-диагностика) → «Remap Intermediary → Mojang» (`python3 scripts/remap_intermediary.py --verify`) → `gradle build` с полным логом в `build/diagnostics/build-full-log.txt` → шаг «Extract full error list + javap slices» → два артефакта: `mochi-build-artifacts` (jar/reports) и **`mochi-mapping-diagnostics`** (`build-full-log.txt` полный без обрезки, `errors-full.txt`, `errors-context.txt`, `classes-in-errors.txt` — авто-извлечение классов из ошибок, `javap-slices.txt` — javap-срезы Vec3, AABB, ProjectileUtil, LocalPlayer, ClientLevel, GuiGraphicsExtractor, ContainerInput, GuiGraphics, ClickType, Screen, MultiPlayerGameMode, MultiBufferSource + все классы из ошибок, плюс `1.21.11.tiny` и `client-1.21.11.txt`).
- `scripts/remap_intermediary.py`, `REMAP_REPORT.md`, `PORTING_STATUS.md` (инвентарь модулей/миксинов/событий/ассетов + чеклист ручного теста в игре).
- `src_decompiled/**` — оригинальные декомпилированные исходники 1.21.11 (эталон логики), пришли мержем из main; `«класс файлы.zip»` — мусорный файл из main, игнорируй.

# 7. ИСТОРИЯ CI «Build Mochi 26.2»

- loom 1.9/1.14/1.15 + yarn/mojmap-варианты: Unsupported class file 69 / `Could not find net.fabricmc:yarn:26.2+build.1` / `Failed to find official mojang mappings for 26.2` / `Configuration 'mappings' has no dependencies` / нет fabric-api 0.119.0+26.2 → итог: loom 1.20-SNAPSHOT, без mappings, fabric-api 0.161.2+26.2 (резолвится).
- **#8**: compileJava ~100 ошибок — Intermediary `class_*` в исходниках.
- **#21**: падение на КОНФИГУРАЦИИ Gradle: `bad parameter count 264` (exclude с 263 аргументами) → `setExcludes(List)`.
- **#22**: диагностика подтвердила `net.minecraft.client.gui.GuiGraphics` и `net.minecraft.world.inventory.ClickType` в 26.2; ошибки в `AcceleratedBackendProvider`, `AutoHitCrystalModule`, `ComboTargetTracker` (в логе имелся в виду реально существующий `CombatTargetTracker` — нужен TriggerBot/AutoMace, оставлен; `AutoHitCrystalModule` отцеплён от миксина и исключён; `AcceleratedBackendProvider` оставлен — активный бэкенд).
- **#23**: сузили до 472 файлов (209 с токенами), `-Xmaxerrs 1000`; 1000 ошибок — массовые intermediary-импорты.
- **#24**: 459 ошибок «расхождений 26.2» — на деле **артефакты коллизий ремапа** (см. §5), чинятся дескрипторным джойном (уже сделано, коммит `c5e7e55`). javap из кэша Loom в 26.2 показал: `GuiGraphicsExtractor` (в сигнатурах рендера) и `ContainerInput` + `handleContainerInput` (в MultiPlayerGameMode) — это настоящие расхождения 26.2, лежат в PENDING-таблицах.

# 8. ТВОЯ ЗАДАЧА (делай по шагам)

1. **Синхронизируйся**: `git fetch origin`, убедись, что ты на `arena/080f5f0c-mochinew`, локальный диск совпадает с remote (`git status` пустой; при расхождении — `git reset --hard origin/arena/080f5f0c-mochinew`, снапшот песочницы мог откатиться).
2. **Запусти сборку**: `gh workflow run build.yml --ref arena/080f5f0c-mochinew` (файл называется `.github/workflows/build.yml`, name «Build Mochi 26.2»), дождись завершения, скачай артефакт:
   `gh run download <run-id> -n mochi-mapping-diagnostics -D /tmp/diag`
3. **Разбери `errors-full.txt`** (полный список, без обрезки) + `javap-slices.txt`. Ожидаемые категории остаточных ошибок:
   a) **GuiGraphicsExtractor**: javap'ом проверь сигнатуры `net.minecraft.client.gui.screens.Screen.render/renderBackground` и сам класс `GuiGraphicsExtractor`. Если параметр рендера в 26.2 — `GuiGraphicsExtractor`, перенеси `'class_332'` из `CLASS_OVERRIDES_26_2_PENDING` в `CLASS_OVERRIDES_26_2_APPLIED` в `scripts/remap_intermediary.py`, перегони ремап (`git checkout 81c7aad -- src/main/java && python3 scripts/remap_intermediary.py --verify --report REMAP_REPORT.md`), закоммить. Если методы принимают GuiGraphics в одних местах и Extractor в других — правь точечно, документируй в REMAP_REPORT.md.
   b) **ContainerInput / handleContainerInput**: javap `net.minecraft.client.multiplayer.MultiPlayerGameMode`; подтверди точную сигнатуру; перенеси из PENDING в APPLIED (или правь точечно `MinecraftClientAccess39`; `MouseTweaksModule` сейчас исключён из сборки).
   c) **yarn-пути в mixin target/method строках** (~15 файлов): например `target = "Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;draw()V"` в `mixin/WorldRendererMixin.java`, `Lnet/minecraft/util/math/...`, `Lnet/minecraft/text/Text;` и т.п. Это runtime-строки Mixin'а — их надо перевести на 26.2-имена по javap (например `VertexConsumerProvider$Immediate` → 26.2-эквивалент в `com.mojang.blaze3d`/`MultiBufferSource`-семействе — проверь по `javap-slices.txt`/jar). Собери полный список: `grep -rEoh '"L?net/minecraft/[a-z][^"]*"' src/main/java --include='*.java' | sort -u`.
   d) **VertexFormat$Mode константы** (QUADS/TRIANGLES/LINES/QUAD_STRIP/TRIANGLE_FAN): подтверди по javap `com.mojang.blaze3d.vertex.VertexFormat$Mode` из 26.2-jar'а (или по ошибкам компиляции) и при расхождении поправь `SPECIAL_BARE` в скрипте.
   e) Прочие точечные переименования 26.2, которые не покрывает 1.21.11-базис: добавляй в `*_APPLIED`-таблицы скрипта (не правками кода наугад) и перегоняй ремап.
4. **Цикл до нуля**: коммит → пуш → новый workflow run → разбор diagnostics → правки. Повторять, пока `compileJava` не пройдёт. Потом `gradle build` должен собрать jar (артефакт `mochi-build-artifacts`).
5. **Обнови документацию**: `REMAP_REPORT.md` (что применено из PENDING, что найдено нового), `PORTING_STATUS.md` (актуальный статус), при необходимости комментарии в ремап-скрипте.
6. **Соблюдай правила** §2 (не удалять исходники, exclude через список, не коммитить client.txt, не угадывать имена, пуш только в свою ветку с предварительным fetch).
7. Отчитывайся пользователю по-русски, кратко: сколько файлов/символов, что исключено, что в диагностике, какие коммиты.

# 9. КРИТЕРИИ ПРИЁМКИ

- `grep -rE 'class_[0-9]+|method_[0-9]+|field_[0-9]+|comp_[0-9]+'` по всем **неисключённым** файлам `src/main/java` — 0 совпадений (сейчас выполняется).
- Невалидных `lambda$`-ссылок 0 (легитимные mixin-target задокументированы; сейчас 1: `lambda$addMainPass$1` в `WorldRendererMixin`).
- `gradle build` в CI зелёный, jar собирается.
- В `ModuleManager` зарегистрированы ровно 8 целевых модулей + GUI; exclude-набор не расширялся без причины.
- Всё закоммичено и запушено в `arena/080f5f0c-mochinew`.
