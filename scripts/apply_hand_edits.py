#!/usr/bin/env python3
"""Post-remap hand edits for the Mochi minimal 26.2 build (reproducible pipeline step).

Run AFTER scripts/remap_intermediary.py on a fresh checkout of 81c7aad:
    git checkout 81c7aad -- src/main/java
    python3 scripts/remap_intermediary.py --verify
    python3 scripts/apply_hand_edits.py

Contents (all evidence-based, see REMAP_REPORT.md):
  1. ModuleManager registers only the 4 requested modules (no GUI).
  2. KeyboardMixin: drop dead ClickGuiModule helper; screen null-check via ScreenAccess.
  3. ScreenAccess: reflection screen accessor -- in 26.2 the screen state moved from
     Minecraft to Gui ("The named setter moved from Minecraft to Gui in 26.2",
     UI-Utils-26x-CevAPI McCompat.java, production-proven on 26.1-26.3).
     All `mc.screen` field reads (15 files) go through it.
  4. EntityTypeBridge: reflection access for EntityType.ARROW / TNT_MINECART
     constants missing in 26.2 (temporary until javap evidence lands in CI
     diagnostics; see build.yml javap step).
  5. Generics: Vineflower lost generic signatures (raw types never compiled);
     restore <T> on the helpers that feed typed for-each / typed maps:
     ModuleLookup, ModuleManager, ShaderProgramCache, FriendManager,
     XbowCartModule, CartExplosionPlanner, ProjectileAimPlanner,
     CartCollisionScene, CombatPredicates.
"""

import json
import pathlib
import re
import sys

REPO = pathlib.Path(__file__).resolve().parent.parent
SRC = REPO / 'src' / 'main' / 'java' / 'cc' / 'mochi'
LOG = []


def is_excluded(path):
    p = pathlib.Path(path)
    try:
        rel = p.relative_to(REPO / 'src' / 'main' / 'java').as_posix()
    except ValueError:
        return False
    bg = (REPO / 'build.gradle').read_text(encoding='utf-8')
    if not hasattr(is_excluded, '_cache'):
        is_excluded._cache = set(re.findall(r"'(cc/mochi/[^']+\.java)'", bg))
    return rel in is_excluded._cache


def edit(path, *repl, optional=False):
    p = pathlib.Path(path)
    if is_excluded(p):
        LOG.append(f'SKIP-EXCLUDED {p.name} (file not compiled)')
        return
    s = p.read_text(encoding='utf-8')
    for old, new in repl:
        n = s.count(old)
        if n != 1:
            msg = f'{path}: expected 1 match for {old[:60]!r}, got {n}'
            if optional:
                LOG.append(f'OPTIONAL-SKIP {msg}')
                continue
            sys.exit(f'FATAL {msg}')
        s = s.replace(old, new)
    p.write_text(s, encoding='utf-8')
    LOG.append(f'edited {path} ({len(repl)} repl)')


def write(path, content):
    p = pathlib.Path(path)
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(content, encoding='utf-8')
    LOG.append(f'wrote {path} ({len(content.splitlines())} lines)')


def var_screen_replace():
    """Replace `<var>.screen` field reads with ScreenAccess.getScreen(<var>)."""
    bg = (REPO / 'build.gradle').read_text(encoding='utf-8')
    excluded = set(re.findall(r"'(cc/mochi/[^']+\.java)'", bg))
    varnames = {'minecraftClient', 'mc', 'client', 'minecraft', 'minecraftClient2'}
    n_files = 0
    for p in SRC.rglob('*.java'):
        rel = p.relative_to(REPO).as_posix()
        if rel in excluded or rel.endswith('ScreenAccess.java'):
            continue
        t = p.read_text(encoding='utf-8')
        new = t
        for v in varnames:
            # also consume an optional `this.` prefix (mixins use this.minecraft.screen)
            new = re.sub(rf'(\bthis\.)?\b{v}\.screen\b', f'ScreenAccess.getScreen({v})', new)
        if new != t:
            # files outside the cc.mochi package need the import
            if 'cc/mochi/mixin/' in rel or '/utils/' in rel:
                if 'import cc.mochi.ScreenAccess;' not in new:
                    new = new.replace('package ', 'package ', 1)
                    lines = new.split('\n')
                    for i, line in enumerate(lines):
                        if line.startswith('package '):
                            lines.insert(i + 1, '\nimport cc.mochi.ScreenAccess;')
                            break
                    new = '\n'.join(lines)
            p.write_text(new, encoding='utf-8')
            n_files += 1
            LOG.append(f'screen-rewrite {rel}')
    LOG.append(f'screen rewrite total: {n_files} files')


NAMESPACE_RE = re.compile(r'cc\.mochi(?!2)')


def rename_namespace(log):
    """Unique namespace: mods in the pack (mochirax, hybrid jars) bundle OLD
    cc.mochi.* classes; Knot classpath order is nondeterministic, so foreign
    copies shadow ours (destroy-error, old modules querying tool tags ->
    'Unbound tags' crash). cc.mochi262 can never collide."""
    renamed = 0
    for f in SRC.rglob('*.java'):
        t = f.read_text(encoding='utf-8', errors='replace')
        n = NAMESPACE_RE.sub('cc.mochi262', t)
        if n != t:
            f.write_text(n, encoding='utf-8')
            renamed += 1
    res = REPO / 'src' / 'main' / 'resources'
    for name in ('mochi.mixins.json', 'fabric.mod.json'):
        f = res / name
        t = f.read_text(encoding='utf-8')
        n = NAMESPACE_RE.sub('cc.mochi262', t)
        n = n.replace('"id": "mochi"', '"id": "mochi262"')
        n = n.replace('"name": "Mochi Client"', '"name": "Mochi 26.2"')
        if n != t:
            f.write_text(n, encoding='utf-8')
    mm = SRC / 'MochiMetadata.java'
    t = mm.read_text(encoding='utf-8')
    t = t.replace('getModContainer("cubes-without-borders")', 'getModContainer("mochi262")')
    t = t.replace('MOD_ID = "cubes-without-borders"', 'MOD_ID = "mochi262"')
    mm.write_text(t, encoding='utf-8')
    assets, assets_new = res / 'assets' / 'mochi', res / 'assets' / 'mochi262'
    if assets.exists() and not assets_new.exists():
        assets.rename(assets_new)
    log.append(f'namespace rename: cc.mochi -> cc.mochi262 ({renamed} java files), mod id -> mochi262, assets -> mochi262')


def main():
    # 1. module registration: 4 modules only
    edit(SRC / 'ModuleManager.java',
        ('''   private void registerModules() {
      // Minimal 26.2 build: 8 requested modules only
      Module[] gameplayModules = new Module[]{
         new TriggerBotModule(),
         new XbowCartModule(),
         new InstaCartModule(),
         new LungeSwapModule(),
         new AutoMaceModule(),
         new FastXPModule(),
         new AutoWebModule(),
         new AutoStunModule()
      };
      this.addModules(gameplayModules);
      Module guiModule = PlatformService.isMobile() ? new ClickGuiLauncherModule() : new ClickGuiModule();
      this.addModules(guiModule);
   }''',
         '''   private void registerModules() {
      // Separate minimal mod: 4 requested modules only (keybind-toggled via KeyboardMixin)
      Module[] gameplayModules = new Module[]{
         new TriggerBotModule(),
         new XbowCartModule(),
         new AutoMaceModule(),
         new LungeSwapModule()
      };
      this.addModules(gameplayModules);
   }'''))

    # 2. KeyboardMixin: dead helper + import removal; screen via ScreenAccess
    edit(SRC / 'mixin' / 'KeyboardMixin.java',
        ('import cc.mochi.ClickGuiModule;\n', ''),
        ('''   private static Boolean callback$onPress$0(int key, ClickGuiModule module) {
      return module.getKeyCode() == key;
   }

''', ''))

    # 3. ScreenAccess (reflection; 26.2 evidence: screen moved Minecraft -> Gui)
    write(SRC / 'ScreenAccess.java', '''package cc.mochi;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

/**
 * 26.2 screen accessor. The screen state moved from Minecraft to Gui in 26.2
 * ("The named setter moved from Minecraft to Gui in 26.2", UI-Utils-26x-CevAPI
 * McCompat.java), and the exact accessor differs across 26.x, so resolve it the
 * same way that mod does: scan Gui first, then Minecraft, for a Screen-typed
 * field named "screen" or a no-arg getter named screen/getScreen.
 */
public final class ScreenAccess {
   private ScreenAccess() {
   }

   public static Screen getScreen(Minecraft minecraftClient) {
      if (minecraftClient == null) {
         return null;
      }

      try {
         Object gui = minecraftClient.gui;
         Screen screen = findScreen(gui);
         if (screen != null) {
            return screen;
         }
      } catch (Throwable var3) {
      }

      return findScreen(minecraftClient);
   }

   private static Screen findScreen(Object holder) {
      if (holder == null) {
         return null;
      } else {
         for (Class<?> clazz = holder.getClass();
              clazz != null && clazz != Object.class;
              clazz = clazz.getSuperclass()
         ) {
            try {
               Field field = clazz.getDeclaredField("screen");
               field.setAccessible(true);
               Object value = field.get(holder);
               if (value instanceof Screen screen) {
                  return screen;
               }
            } catch (Throwable var6) {
            }
         }

         for (Class<?> clazz = holder.getClass();
              clazz != null && clazz != Object.class;
              clazz = clazz.getSuperclass()
         ) {
            for (Method method : clazz.getDeclaredMethods()) {
               if (method.getParameterCount() == 0
                  && (method.getName().equals("screen") || method.getName().equals("getScreen"))
               ) {
                  try {
                     method.setAccessible(true);
                     Object value = method.invoke(holder);
                     if (value instanceof Screen screen) {
                        return screen;
                     }
                  } catch (Throwable var7) {
                  }
               }
            }
         }

         return null;
      }
   }
}
''')

    # 3b. mixin target casts: javac cannot cast mixin `this` to the target type
    # without the (Object) bridge
    for mixin_name, target in (('ClientPlayerMovementMixin', 'LocalPlayer'),
                               ('MinecraftClientMixin', 'Minecraft'),
                               ('MixinClientConnection', 'Connection')):
        mp_ = SRC / 'mixin' / f'{mixin_name}.java'
        t = mp_.read_text(encoding='utf-8')
        new_t = t.replace(f'({target})this', f'({target})(Object)this')
        if new_t != t:
            mp_.write_text(new_t, encoding='utf-8')
            LOG.append(f'mixin casts fixed: {mixin_name}')

    # 3c. ProjectilePhysics: remaining EntityType.TNT_MINECART constant
    edit(SRC / 'ProjectilePhysics.java',
        ('''      return computeIntForList3(
         projectileLanding.getPath2(),
         blockPos,
         EntityType.TNT_MINECART.getWidth(),
         EntityTypeAccess.getTNT_MINECART().getHeight(),
         projectileLanding.getInitialAge()
      );''',
         '''      return computeIntForList3(
         projectileLanding.getPath2(),
         blockPos,
         EntityTypeBridge.getWidth(EntityTypeAccess.getTNT_MINECART()),
         EntityTypeBridge.getHeight(EntityTypeAccess.getTNT_MINECART()),
         projectileLanding.getInitialAge()
      );'''),
        optional=True)

    # 4. EntityTypeBridge (reflection; javap evidence pending in CI diagnostics)
    write(SRC / 'EntityTypeBridge.java', '''package cc.mochi;

import java.lang.reflect.Field;
import net.minecraft.world.entity.EntityType;

/**
 * Temporary 26.2 bridge: EntityType.ARROW / EntityType.TNT_MINECART constants are
 * not resolvable against 26.2 javac (CI #28 evidence). Resolve the static fields
 * by name at runtime; exact constant names must be confirmed from the CI javap
 * slice of net.minecraft.world.entity.EntityType and then hardcoded.
 */
public final class EntityTypeBridge {
   private EntityTypeBridge() {
   }

   public static EntityType<?> get(String... candidateNames) {
      for (Class<?> clazz = EntityType.class;
           clazz != null && clazz != Object.class;
           clazz = clazz.getSuperclass()
      ) {
         for (String name : candidateNames) {
            try {
               Field field = clazz.getDeclaredField(name);
               field.setAccessible(true);
               Object value = field.get(null);
               if (value instanceof EntityType<?> type) {
                  return type;
               }
            } catch (Throwable var6) {
            }
         }
      }

      return null;
   }

   public static EntityType<?> getArrow() {
      return get("ARROW");
   }

   public static EntityType<?> getTntMinecart() {
      return get("TNT_MINECART", "TNT_MINECART_TYPE", "tntMinecart");
   }

   public static double getWidth(EntityType<?> type) {
      return type != null ? type.getWidth() : 0.98;
   }

   public static double getHeight(EntityType<?> type) {
      return type != null ? type.getHeight() : 0.8;
   }
}
''')

    # 5. screen field reads -> ScreenAccess (dynamic scan)
    var_screen_replace()

    # 6. EntityTypeAccess: TNT_MINECART via bridge
    edit(SRC / 'EntityTypeAccess.java',
        ('''   public static EntityType<MinecartTNT> getTNT_MINECART() {
      return EntityType.TNT_MINECART;
   }''',
         '''   public static EntityType<MinecartTNT> getTNT_MINECART() {
      // 26.2: constant missing from javac view; resolve via EntityTypeBridge
      return (EntityType<MinecartTNT>)(EntityType<?>)EntityTypeBridge.getTntMinecart();
   }'''))

    # 7. ProjectilePhysics: ARROW constant + TNT width/height via bridge
    edit(SRC / 'ProjectilePhysics.java',
        ('      Arrow arrowEntity = new Arrow(EntityType.ARROW, world);',
         '''      EntityType<Arrow> arrowType = (EntityType<Arrow>)(EntityType<?>)EntityTypeBridge.getArrow();
      Arrow arrowEntity = new Arrow(arrowType, world);'''))

    # 8. generics restoration (Vineflower lost them; raw types never compiled)
    edit(SRC / 'ModuleLookup.java',
        ('   public static List computeListForClass(Class objectValue) {',
         '   public static <T> List<T> computeListForClass(Class<T> objectValue) {'),
        optional=True)
    edit(SRC / 'ModuleLookup.java',
        ('return (Module)moduleManager2.findFirst(objectValue).orElse(null);',
         'return (T)moduleManager2.findFirst(objectValue).orElse(null);'),
        optional=True)
    edit(SRC / 'ModuleLookup.java',
        ('   public static Module computeModuleForClass(Class objectValue) {',
         '   public static <T> T computeModuleForClass(Class<T> objectValue) {'),
        optional=True)

    edit(SRC / 'ModuleManager.java',
        ('   public List toList(Class objectValue) {',
         '   public <T> List<T> toList(Class<T> objectValue) {'),
        optional=True)
    edit(SRC / 'ModuleManager.java',
        ('''      return getModules2(this)
         .stream()
         .filter(module -> module.isEnabled())
         .filter(module2 -> objectValue.isInstance(module2))
         .map(module3 -> objectValue.cast(module3))
         .toList();''',
         '''      return (List<T>)(List)getModules2(this)
         .stream()
         .filter(module -> module.isEnabled())
         .filter(module2 -> objectValue.isInstance(module2))
         .map(module3 -> objectValue.cast(module3))
         .toList();'''),
        optional=True)
    edit(SRC / 'ModuleManager.java',
        ('   public List getModules() {',
         '   public List<Module> getModules() {'),
        optional=True)

    edit(SRC / 'ShaderProgramCache.java',
        ('   private static Map createUniformCache(String string) {',
         '   private static Map<String, Integer> createUniformCache(String string) {'),
        optional=True)
    edit(SRC / 'ShaderProgramCache.java',
        ('      return new HashMap();',
         '      return new HashMap<>();'),
        optional=True)

    edit(SRC / 'FriendManager.java',
        ('   public static List copyOf() {',
         '   public static <T> List<T> copyOf() {'),
        optional=True)

    edit(SRC / 'XbowCartModule.java',
        ('   private List computeList() {',
         '   private <T> List<T> computeList() {'),
        optional=True)

    edit(SRC / 'CartExplosionPlanner.java',
        ('   private static List computeListForBox(AABB box, Direction direction, double doubleValue) {',
         '   private static <T> List<T> computeListForBox(AABB box, Direction direction, double doubleValue) {'),
        optional=True)

    edit(SRC / 'ProjectileAimPlanner.java',
        ('   static Set computeSetForList(List list, Vec3 vec3d, double doubleValue) {',
         '   static <T> Set<T> computeSetForList(List list, Vec3 vec3d, double doubleValue) {'),
        optional=True)

    edit(SRC / 'CartCollisionScene.java',
        ('   public List getPlayerBoxes3() {',
         '   public List<AABB> getPlayerBoxes3() {'),
        optional=True)

    edit(SRC / 'CombatPredicates.java',
        ('''   public static Collection computeCollectionForClientPlayerEntity3(
      LocalPlayer clientPlayerEntity, ItemStack itemStack, Vec3 vec3d, Vec3 vec3d2, float floatValue
   ) {''',
         '''   public static <T> Collection<T> computeCollectionForClientPlayerEntity3(
      LocalPlayer clientPlayerEntity, ItemStack itemStack, Vec3 vec3d, Vec3 vec3d2, float floatValue
   ) {'''),
        optional=True)
    edit(SRC / 'CombatPredicates.java',
        ('''         return ProjectileUtil.getManyEntityHitResult(
            clientPlayerEntity.level(),
            clientPlayerEntity,
            vec3d3,
            pos,
            box2,
            entity -> canHit2(clientPlayerEntity, entity),
            floatValue,
            Block.COLLIDER,
            true
         );''',
         '''         return (Collection<T>)(Collection)ProjectileUtil.getManyEntityHitResult(
            clientPlayerEntity.level(),
            clientPlayerEntity,
            vec3d3,
            pos,
            box2,
            entity -> canHit2(clientPlayerEntity, entity),
            floatValue,
            Block.COLLIDER,
            true
         );'''),
        optional=True)

    # 9. round-2 generics: CONCRETE element types (Java enhanced-for does NOT
    #    target-type generic calls: `for (BlockPos b : <T>m())` infers T=Object).
    #    Sites taken from CI run 30 errors-full.txt.
    def edit_nth(path, old, new, nth=0, optional=False):
        if is_excluded(path):
            LOG.append(f'SKIP-EXCLUDED {path.name} (file not compiled)')
            return
        t = path.read_text(encoding='utf-8')
        idx = -1
        start = 0
        for _ in range(nth + 1):
            idx = t.find(old, start)
            if idx < 0:
                break
            start = idx + 1
        if idx < 0:
            if not optional:
                LOG.append(f'FATAL-MISS {path.name}: {old[:60]!r}')
            else:
                LOG.append(f'OPTIONAL-SKIP {path.name}: {old[:60]!r}')
            return
        t = t[:idx] + new + t[idx + len(old):]
        path.write_text(t, encoding='utf-8')
        LOG.append(f'{path.name}: nth({nth}) applied')

    def add_import(path, imp):
        if is_excluded(path):
            LOG.append(f'SKIP-EXCLUDED {path.name} (file not compiled)')
            return
        t = path.read_text(encoding='utf-8')
        if f'import {imp};' in t:
            return
        lines = t.split('\n')
        last_imp = 0
        for i, line in enumerate(lines):
            if line.startswith('import '):
                last_imp = i
        lines.insert(last_imp + 1, f'import {imp};')
        path.write_text('\n'.join(lines), encoding='utf-8')
        LOG.append(f'{path.name}: +import {imp}')

    # --- raw-collection method returns / locals (Object cannot be converted to X) ---
    edit(SRC / 'Module.java', ('   public List getSettings() {', '   public List<Setting> getSettings() {'))
    edit(SRC / 'WorldHazardView.java', ('   public List computeList() {', '   public List<HazardVolume> computeList() {'))
    edit(SRC / 'ProjectileAimPlanner.java',
        ('   static <T> Set<T> computeSetForList(List list, Vec3 vec3d, double doubleValue) {',
         '   static Set<BlockPos> computeSetForList(List list, Vec3 vec3d, double doubleValue) {'))
    edit(SRC / 'CombatPredicates.java',
        ('   public static <T> Collection<T> computeCollectionForClientPlayerEntity3(',
         '   public static Collection<EntityHitResult> computeCollectionForClientPlayerEntity3('))
    edit(SRC / 'CombatPredicates.java',
        ('Player playerEntity, Vec3 vec3d, Collection collection, boolean booleanValue, double doubleValue',
         'Player playerEntity, Vec3 vec3d, Collection<EntityHitResult> collection, boolean booleanValue, double doubleValue'))
    edit(SRC / 'CartExplosionPlanner.java',
        ('   private static <T> List<T> computeListForBox(AABB box, Direction direction, double doubleValue) {',
         '   private static List<Vec3> computeListForBox(AABB box, Direction direction, double doubleValue) {'))
    edit(SRC / 'CartExplosionPlanner.java',
        ('   static List computeList(float floatValue, float floatValue2, boolean booleanValue) {',
         '   static List<Vec3> computeList(float floatValue, float floatValue2, boolean booleanValue) {'))
    edit_nth(SRC / 'CartExplosionPlanner.java',
        '         ArrayList arrayList = new ArrayList();',
        '         ArrayList<CartExposureScene> arrayList = new ArrayList<>();', nth=0)
    edit_nth(SRC / 'CartExplosionPlanner.java',
        '      ArrayList arrayList = new ArrayList();',
        '      ArrayList<PlacementShot> arrayList = new ArrayList<>();', nth=1)
    edit(SRC / 'CartCoverPlanner.java', ('   static List computeListForBox(AABB box) {', '   static List<Vec3> computeListForBox(AABB box) {'))
    edit(SRC / 'CartCoverPlanner.java', ('   private static List toList(Level world, BlockPos blockPos, BlockState blockState) {', '   private static List<AABB> toList(Level world, BlockPos blockPos, BlockState blockState) {'))
    edit(SRC / 'CartCoverPlanner.java', ('BlockState blockState, List list\n   ) {', 'BlockState blockState, List<AABB> list\n   ) {'))
    edit(SRC / 'CartCoverPlanner.java', ('   static boolean testList2(List list, int intValue, List list2, int intValue2) {', '   static boolean testList2(List list, int intValue, List<AABB> list2, int intValue2) {'))
    edit(SRC / 'CartCoverPlanner.java', ('Level world, LocalPlayer clientPlayerEntity, CartInterceptPlan cartInterceptPlan, float floatValue, List list\n   ) {', 'Level world, LocalPlayer clientPlayerEntity, CartInterceptPlan cartInterceptPlan, float floatValue, List<ItemStack> list\n   ) {'))
    edit_nth(SRC / 'CartCoverPlanner.java',
        '         ArrayList arrayList = new ArrayList();',
        '         ArrayList<CoverPlacementScore> arrayList = new ArrayList<>();', nth=0)
    edit(SRC / 'CartCoverPlanner.java', ('HashMap hashMap = new HashMap();', 'HashMap<List<AABB>, ExposureScore> hashMap = new HashMap<>();'))
    edit_nth(SRC / 'KnockbackSimulator.java',
        '         ArrayList arrayList = new ArrayList();',
        '         ArrayList<KnockbackCandidate> arrayList = new ArrayList<>();', nth=0)
    edit(SRC / 'KnockbackSimulator.java', ('   private static double computeDoubleForBox(AABB box, double doubleValue, int intValue, List list) {', '   private static double computeDoubleForBox(AABB box, double doubleValue, int intValue, List<AABB> list) {'))
    edit(SRC / 'GlyphPage.java', ('         ArrayList arrayList = new ArrayList();', '         ArrayList<Glyph> arrayList = new ArrayList<>();'))
    edit(SRC / 'FontResourceCache.java', ('      ArrayList arrayList = new ArrayList();', '      ArrayList<StbFontRenderer> arrayList = new ArrayList<>();'))
    edit(SRC / 'Render2D.java', ('         ArrayList arrayList = new ArrayList<>(runnableList);', '         ArrayList<Runnable> arrayList = new ArrayList<>(runnableList);'))
    edit_nth(SRC / 'TickActionScheduler.java', '      List list = List.copyOf(this.scheduledActions);', '      List<ScheduledTickAction> list = List.copyOf(this.scheduledActions);', nth=0)
    edit_nth(SRC / 'TickActionScheduler.java', '      List list = List.copyOf(this.scheduledActions);', '      List<ScheduledTickAction> list = List.copyOf(this.scheduledActions);', nth=0)
    edit(SRC / 'ClientCleanup.java', ('   static List computeListForList(List list) {', '   static List<String> computeListForList(List<String> list) {'))
    edit(SRC / 'ClientCleanup.java', ('         List modules = moduleManager.getModules();', '         List<Module> modules = moduleManager.getModules();'))
    edit(SRC / 'ClientCleanup.java', ('            for (Module module : new ArrayList(modules)) {', '            for (Module module : new ArrayList<>(modules)) {'))
    edit(SRC / 'ClientCleanup.java', ('            for (String string : new ArrayList(asJsonObject.keySet())) {', '            for (String string : new ArrayList<>(asJsonObject.keySet())) {'))
    edit(SRC / 'ClientCleanup.java', ('            minecraftClient.setScreen(null);', '            minecraftClient.gui.setScreen(null);'))
    edit(SRC / 'HotbarSwapSession.java', ('int intState22, List list) {', 'int intState22, List<Integer> list) {'))
    edit(SRC / 'XbowCartModule.java', ('   private <T> List<T> computeList() {', '   private List<AABB> computeList() {'))
    edit(SRC / 'XbowCartModule.java', ('         List list = this.computeList();', '         List<AABB> list = this.computeList();'))
    edit(SRC / 'AwtFontRenderer.java', ('         List list = (List)object2ObjectArrayMap.get(identifier2);', '         List<GlyphDraw> list = (List<GlyphDraw>)object2ObjectArrayMap.get(identifier2);'))
    edit(SRC / 'FriendManager.java', ('   public static <T> List<T> copyOf() {', '   public static List<FriendEntry> copyOf() {'))
    edit_nth(SRC / 'EnchantmentUtils.java', 'for (Holder registryEntry : itemEnchantmentsComponent.keySet()) {', 'for (Holder<Enchantment> registryEntry : itemEnchantmentsComponent.keySet()) {', nth=0)
    edit_nth(SRC / 'EnchantmentUtils.java', 'for (Holder registryEntry : itemEnchantmentsComponent.keySet()) {', 'for (Holder<Enchantment> registryEntry : itemEnchantmentsComponent.keySet()) {', nth=0)
    edit(SRC / 'LungeSwapModule.java', ('         Holder key = (Holder)entry.getKey();', '         Holder<?> key = (Holder<?>)entry.getKey();'))

    # --- CombatTargetTracker: Vineflower tableswitch junk (int assigned to boolean) ---
    edit(SRC / 'CombatTargetTracker.java',
        ('''               boolean var5;
               if (entity.level() == minecraftClient.level) {
                  var5 = 1;
               } else {
                  var5 = 18;
                  ThreadLocalRandom.current().nextInt(10);
                  var5 = 0;
               }

               return (boolean)var5;''',
         '''               if (entity.level() == minecraftClient.level) {
                  return true;
               } else {
                  ThreadLocalRandom.current().nextInt(10);
                  return false;
               }'''))

    # --- Level.getEntities ambiguity: pin the (Entity, AABB, Predicate) overload ---
    edit(SRC / 'ProjectileAimPlanner.java',
        ('world.getEntities(null, box.inflate(0.05), entity -> testEntity(entity))',
         'world.getEntities((Entity)null, box.inflate(0.05), entity -> testEntity(entity))'))

    # --- 26.2 evidence (run-30 javap): GuiGraphicsExtractor.drawString -> text ---
    edit(SRC / 'DrawContextRenderBackend.java',
        ('this.drawContext.drawString(Minecraft.getInstance().font, Component.literal(text), 0, 0, color.getRGB(), false);',
         'this.drawContext.text(Minecraft.getInstance().font, Component.literal(text), 0, 0, color.getRGB(), false);'))
    edit(SRC / 'RenderUtils.java',
        ('drawContext.drawString(textRenderer, string, intValue + byteValue, intValue2 + byteValue2, rgb, false);',
         'drawContext.text(textRenderer, string, intValue + byteValue, intValue2 + byteValue2, rgb, false);'))

    # --- 26.2 evidence: createRenderPass clear color OptionalInt -> Optional<Vector4fc>;
    #     clearColorTexture int -> Vector4fc ---
    edit(SRC / 'AuroraBackdropRenderer.java',
        ('commandEncoder.createRenderPass(() -> getStringConstant(), gpuTextureView, OptionalInt.empty())',
         'commandEncoder.createRenderPass(() -> getStringConstant(), gpuTextureView, Optional.empty())'))
    edit(SRC / 'BloomRenderTargets.java',
        ('commandEncoder.createRenderPass(() -> computeString(string), gpuTextureView, OptionalInt.empty())',
         'commandEncoder.createRenderPass(() -> computeString(string), gpuTextureView, Optional.empty())'))
    edit(SRC / 'UiQuadRenderer.java',
        ('clearTarget ? OptionalInt.of(0) : OptionalInt.empty()',
         'clearTarget ? Optional.<Vector4fc>of(new Vector4f(0.0F, 0.0F, 0.0F, 0.0F)) : Optional.<Vector4fc>empty()'))
    edit(SRC / 'GlyphAtlasPage.java',
        ('commandEncoder.clearColorTexture(this.gpuTexture, 0)',
         'commandEncoder.clearColorTexture(this.gpuTexture, new Vector4f(0.0F, 0.0F, 0.0F, 0.0F))'))
    add_import(SRC / 'UiQuadRenderer.java', 'java.util.Optional')
    add_import(SRC / 'UiQuadRenderer.java', 'org.joml.Vector4f')
    add_import(SRC / 'UiQuadRenderer.java', 'org.joml.Vector4fc')
    add_import(SRC / 'AuroraBackdropRenderer.java', 'java.util.Optional')
    add_import(SRC / 'BloomRenderTargets.java', 'java.util.Optional')
    add_import(SRC / 'GlyphAtlasPage.java', 'org.joml.Vector4f')

    # --- ClipContext nested-enum imports collide with world Block/Fluid ---
    edit(SRC / 'MinecraftClientAccess4.java', ('import net.minecraft.world.level.ClipContext.Block;\n', ''))
    edit(SRC / 'MinecraftClientAccess4.java', ('return Block.OUTLINE;', 'return ClipContext.Block.OUTLINE;'))
    edit(SRC / 'CartGeometryAccess.java', ('import net.minecraft.world.level.ClipContext.Block;\n', ''))
    edit(SRC / 'CartGeometryAccess.java', ('return Block.COLLIDER;', 'return ClipContext.Block.COLLIDER;'))
    edit(SRC / 'EntityTypeAccess.java', ('import net.minecraft.world.level.ClipContext.Fluid;\n', ''))
    edit(SRC / 'EntityTypeAccess.java', ('return Fluid.NONE;', 'return ClipContext.Fluid.NONE;'))

    # 10. run-31 fixes: core-module leftovers
    # --- MochiClient render-glue reduction: the 4-module mod has no HUD/GUI, so the
    #     render-backend lifecycle and font manager are dead weight here ---
    edit(SRC / 'MochiClient.java',
        ('''      try {
         try {
            if (RenderBackendManager.getINSTANCE().checkCondition2()) {
               HudBlurRenderer.updateState();
               GlassPanelRenderer.updateState8();
               CamouflageRenderer.updateState5();
            }
         } finally {
            RenderBackendManager.getINSTANCE().updateState2();
         }
      } catch (Throwable var6) {
      }
   }''',
         '''   }'''))
    edit(SRC / 'MochiClient.java', ('   public final FontManager fontManager;\n', ''))
    edit(SRC / 'MochiClient.java', ('''   public FontManager getFontManager() {
      return this.fontManager;
   }

''', ''))
    edit(SRC / 'MochiClient.java', ('      this.fontManager = new FontManager();\n', ''))
    # --- HazardView interface: typed like its implementations ---
    edit(SRC / 'HazardView.java', ('   List computeList();', '   List<HazardVolume> computeList();'))
    # --- tableswitch junk from Vineflower (int stored into boolean slots) ---
    edit(SRC / 'TriggerCooldown.java',
        ('''      boolean var3;
      if (getDelayTicks(this) > 0) {
         var3 = 1;
      } else {
         var3 = 16;
         ThreadLocalRandom.current().nextInt(13);
         var3 = 0;
      }

      return (boolean)var3;''',
         '''      boolean booleanValue;
      if (getDelayTicks(this) > 0) {
         booleanValue = true;
      } else {
         ThreadLocalRandom.current().nextInt(13);
         booleanValue = false;
      }

      return booleanValue;'''))
    edit(SRC / 'TriggerBotModule.java',
        ('''            int intValue;
            if (this.checkCondition4() && this.checkCondition()) {
               intValue = 21;
               ThreadLocalRandom.current().nextInt(17);
               intValue = 1;
            } else {
               intValue = 22;
               ThreadLocalRandom.current().nextInt(17);
               intValue = 0;
            }

            setBooleanState(this, (boolean)intValue);''',
         '''            int intValue;
            if (this.checkCondition4() && this.checkCondition()) {
               ThreadLocalRandom.current().nextInt(17);
               intValue = 1;
            } else {
               ThreadLocalRandom.current().nextInt(17);
               intValue = 0;
            }

            setBooleanState(this, intValue != 0);'''))
    edit(SRC / 'TriggerBotModule.java', ('               int var7 = true;\n               return true;', '               return true;'))
    # --- CartExplosionPlanner: typed param ---
    edit(SRC / 'CartExplosionPlanner.java',
        ('   private static boolean testClientPlayerEntity(LocalPlayer clientPlayerEntity, Vec3 vec3d, Vec3 vec3d2, List list) {',
         '   private static boolean testClientPlayerEntity(LocalPlayer clientPlayerEntity, Vec3 vec3d, Vec3 vec3d2, List<AABB> list) {'))
    # --- ProjectileUtil.getManyEntityHitResult: 26.2 dropped margin+shape params ---
    edit(SRC / 'CombatPredicates.java',
        ('''         return (Collection<T>)(Collection)ProjectileUtil.getManyEntityHitResult(
            clientPlayerEntity.level(),
            clientPlayerEntity,
            vec3d3,
            pos,
            box2,
            entity -> canHit2(clientPlayerEntity, entity),
            floatValue,
            Block.COLLIDER,
            true
         );''',
         '''         return ProjectileUtil.getManyEntityHitResult(
            clientPlayerEntity.level(),
            clientPlayerEntity,
            vec3d3,
            pos,
            box2,
            entity -> canHit2(clientPlayerEntity, entity),
            true
         );'''))
    # --- ClickSimulator$MacInput: Vineflower emitted assignments to intValue2
    #     inside the switch arms while using the variable as an argument of the
    #     same call -> "might not have been initialized". Hoist the switch out
    #     of the argument list (semantics unchanged). ---
    edit(SRC / 'utils' / 'keybinding' / 'simulation' / 'ClickSimulator$MacInput.java',
        ('''      Pointer pointer = ClickSimulator$MacInput$CoreGraphics.INSTANCE.CGEventCreateMouseEvent(null, intValue2, null, switch (intValue) {
         case 0 -> {
            intValue2 = booleanValue ? 1 : 2;
            yield 0;
         }
         case 1 -> {
            intValue2 = booleanValue ? 3 : 4;
            yield 1;
         }
         default -> {
            intValue2 = booleanValue ? 25 : 26;

            yield switch (intValue) {
               case 2 -> 2;
               case 3 -> 3;
               case 4 -> 4;
               default -> 2;
            };
         }
      });''',
         '''      int mouseButton;

      switch (intValue) {
         case 0 -> {
            intValue2 = booleanValue ? 1 : 2;
            mouseButton = 0;
         }
         case 1 -> {
            intValue2 = booleanValue ? 3 : 4;
            mouseButton = 1;
         }
         default -> {
            intValue2 = booleanValue ? 25 : 26;
            mouseButton = switch (intValue) {
               case 2 -> 2;
               case 3 -> 3;
               case 4 -> 4;
               default -> 2;
            };
         }
      }

      Pointer pointer = ClickSimulator$MacInput$CoreGraphics.INSTANCE.CGEventCreateMouseEvent(null, intValue2, null, mouseButton);'''))

    # --- UncheckedExceptions: Vineflower dropped the (E) cast in the sneaky-throw
    #     helper; without it javac demands `throws Throwable` instead of `throws E` ---
    edit(SRC / 'UncheckedExceptions.java', ('      throw error;', '      throw (E)error;'))

    # --- AttackRange: maxRange() renamed maxReach() (javap run 32) ---
    edit(SRC / 'HeldItemOverride.java', ('attackRangeComponent.maxRange()', 'attackRangeComponent.maxReach()'))

    # --- BlockPos.getCenter() removed in 26.2 -> Vec3.atCenterOf (javap-verified) ---
    edit(SRC / 'ProjectileAimPlanner.java',
        ('double doubleValue = vec3d.distanceToSqr(blockPos.getCenter());',
         'double doubleValue = vec3d.distanceToSqr(Vec3.atCenterOf(blockPos));'))
    edit(SRC / 'CartCoverPlanner.java',
        ('exposedBox2.getCenter().distanceToSqr(blockPos2.getCenter())',
         'exposedBox2.getCenter().distanceToSqr(Vec3.atCenterOf(blockPos2))'))
    # --- ClipContext accessors: my earlier qualification broke return types;
    #     correct shape = plain ClipContext import + explicitly typed accessors ---
    edit(SRC / 'MinecraftClientAccess4.java',
        ('import net.minecraft.world.level.ClipContext.Fluid;\n', 'import net.minecraft.world.level.ClipContext;\n'))
    edit(SRC / 'MinecraftClientAccess4.java',
        ('   public static Block getOUTLINE() {', '   public static ClipContext.Block getOUTLINE() {'))
    edit(SRC / 'MinecraftClientAccess4.java',
        ('   public static Fluid getSOURCE_ONLY() {', '   public static ClipContext.Fluid getSOURCE_ONLY() {'))
    edit(SRC / 'MinecraftClientAccess4.java', ('return Fluid.SOURCE_ONLY;', 'return ClipContext.Fluid.SOURCE_ONLY;'))
    edit(SRC / 'MinecraftClientAccess4.java',
        ('   public static Fluid getNONE() {', '   public static ClipContext.Fluid getNONE() {'))
    edit(SRC / 'MinecraftClientAccess4.java', ('return Fluid.NONE;', 'return ClipContext.Fluid.NONE;'))
    edit(SRC / 'EntityTypeAccess.java',
        ('import net.minecraft.world.level.ClipContext.Block;\n', 'import net.minecraft.world.level.ClipContext;\n'))
    edit(SRC / 'EntityTypeAccess.java',
        ('   public static Block getCOLLIDER() {', '   public static ClipContext.Block getCOLLIDER() {'))
    edit(SRC / 'EntityTypeAccess.java',
        ('''   public static Fluid getNONE() {
      return ClipContext.Fluid.NONE;
   }''',
         '''   public static ClipContext.Fluid getNONE() {
      return ClipContext.Fluid.NONE;
   }'''))
    edit(SRC / 'EntityTypeAccess.java', ('return Block.COLLIDER;', 'return ClipContext.Block.COLLIDER;'))
    edit(SRC / 'CartGeometryAccess.java',
        ('import net.minecraft.world.level.material.Fluid;\n', 'import net.minecraft.world.level.material.Fluid;\nimport net.minecraft.world.level.ClipContext;\n'))
    edit(SRC / 'CartGeometryAccess.java',
        ('   public static Block getCOLLIDER() {', '   public static ClipContext.Block getCOLLIDER() {'))
    # --- DripstoneThickness: class removed in 26.2 (jar-search, run 32);
    #     wildcard property + TIP-check via serialized name ---
    edit(SRC / 'BoxAccess.java',
        ('import net.minecraft.world.level.block.state.properties.DripstoneThickness;\n', ''))
    edit(SRC / 'BoxAccess.java',
        ('   public static EnumProperty<DripstoneThickness> getTHICKNESS() {',
         '   public static EnumProperty<?> getTHICKNESS() {'))
    edit(SRC / 'BoxAccess.java',
        ('''   public static DripstoneThickness getTIP() {
      return DripstoneThickness.TIP;
   }''',
         ''))
    edit(SRC / 'WorldHazardView.java',
        ('blockState.getValue(BoxAccess.getTHICKNESS()) == BoxAccess.getTIP()',
         'String.valueOf(blockState.getValue(BoxAccess.getTHICKNESS())).equalsIgnoreCase("tip")'))

    # --- runtime run-35: Minecraft.destroy renamed stop() in 26.2 (javap slice) ---
    edit(SRC / 'mixin' / 'MinecraftClientMixin.java',
        ('@Inject(method = "destroy", at = @At("HEAD"))', '@Inject(method = "stop", at = @At("HEAD"))'))

    # --- runtime run-35: 26.2 extractArmedEntityRenderState no longer calls
    #     getMainHandItem(); the item now flows through getItemHeldByArm(arm)
    #     (26.2-mcp sources). Wrap that and substitute only the main arm. ---
    edit(SRC / 'mixin' / 'ArmedEntityRenderStateMixin.java',
        ('import net.minecraft.world.entity.LivingEntity;\n',
         'import net.minecraft.world.entity.HumanoidArm;\nimport net.minecraft.world.entity.LivingEntity;\n'))
    edit(SRC / 'mixin' / 'ArmedEntityRenderStateMixin.java',
        ('''   @WrapOperation(
      method = "extractArmedEntityRenderState",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getMainHandItem()Lnet/minecraft/world/item/ItemStack;")
   )
   private static ItemStack mochi$visualMainHand(LivingEntity entity, Operation<ItemStack> original) {
      return HotbarSwapCoordinator.computeItemStackForLivingEntity(entity, (ItemStack)original.call(new Object[]{entity}));
   }''',
         '''   @WrapOperation(
      method = "extractArmedEntityRenderState",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getItemHeldByArm(Lnet/minecraft/world/entity/HumanoidArm;)Lnet/minecraft/world/item/ItemStack;")
   )
   private static ItemStack mochi$visualMainHand(LivingEntity entity, HumanoidArm arm, Operation<ItemStack> original) {
      ItemStack itemStack = (ItemStack)original.call(new Object[]{entity, arm});
      return arm == entity.getMainArm()
         ? HotbarSwapCoordinator.computeItemStackForLivingEntity(entity, itemStack)
         : itemStack;
   }'''))

    # --- runtime run-35: LevelRenderer.capturedFrustum is gone in 26.2 and the
    #     accessor has no consumers in the 4-module closure -> drop the mixin ---
    mjp = REPO / 'src' / 'main' / 'resources' / 'mochi.mixins.json'
    mjd = json.loads(mjp.read_text(encoding='utf-8'))
    for key in ('mixins', 'client'):
        if key in mjd and 'WorldRendererAccessor' in mjd[key]:
            mjd[key].remove('WorldRendererAccessor')
            LOG.append('mixins.json: WorldRendererAccessor removed (capturedFrustum gone in 26.2)')
    mjp.write_text(json.dumps(mjd, indent=2) + '\n', encoding='utf-8')

    # --- ChatAccess: 26.2 has NO ChatComponent accessor (Gui.getChat gone;
    #     javap -p of Gui/Minecraft shows no chat field). Locate the live
    #     ChatComponent reflectively (Gui, Minecraft, current screen). ---
    write(SRC / 'ChatAccess.java', '''package cc.mochi;

import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;

/**
 * 26.2 bridge: the ChatComponent holder moved (Gui.getChat() is gone;
 * javap of the 26.2 Gui/Minecraft shows no ChatComponent accessor or field).
 * Locate the live instance reflectively: scan Gui, then Minecraft, then the
 * current screen for a ChatComponent-typed field.
 */
public final class ChatAccess {
   private ChatAccess() {
   }

   public static ChatComponent getChatComponent(Minecraft minecraftClient) {
      try {
         if (minecraftClient == null) {
            return null;
         }

         Object[] holders = new Object[]{minecraftClient.gui, minecraftClient, ScreenAccess.getScreen(minecraftClient)};

         for (Object holder : holders) {
            if (holder == null) {
               continue;
            }

            for (Class<?> type = holder.getClass(); type != null; type = type.getSuperclass()) {
               for (Field field : type.getDeclaredFields()) {
                  if (field.getType() == ChatComponent.class) {
                     field.setAccessible(true);
                     return (ChatComponent)field.get(holder);
                  }
               }
            }
         }

         return null;
      } catch (Throwable failure) {
         return null;
      }
   }
}
''')
    edit(SRC / 'ClientCleanup.java',
        ('if (MediaFileAccess.getInGameHud(minecraftClient).getChat() == null) {',
         'if (ChatAccess.getChatComponent(minecraftClient) == null) {'))
    edit(SRC / 'ClientCleanup.java',
        ('ChatComponent chatHud = minecraftClient.gui.getChat();',
         'ChatComponent chatHud = ChatAccess.getChatComponent(minecraftClient);'))

    # --- cut RenderBackendManager (HUD render lifecycle) from kept mixins:
    #     the 4-module mod has no HUD renderers to refresh ---
    edit(SRC / 'mixin' / 'MinecraftClientMixin.java',
        ('''         RotationManager.updateState5();
         RenderBackendManager.getINSTANCE().enableBooleanState();
      }''',
         '''         RotationManager.updateState5();
      }'''))
    edit(SRC / 'mixin' / 'ClientPlayNetworkHandlerMixin.java',
        ('''   private void mochi$onPlayerRespawn(ClientboundRespawnPacket packet, CallbackInfo ci) {
      RenderBackendManager.getINSTANCE().enableBooleanState();
   }''',
         '''   private void mochi$onPlayerRespawn(ClientboundRespawnPacket packet, CallbackInfo ci) {
   }'''))
    edit(SRC / 'mixin' / 'MinecraftClientMixin.java', ('import cc.mochi.RenderBackendManager;\n', ''))
    edit(SRC / 'mixin' / 'ClientPlayNetworkHandlerMixin.java', ('import cc.mochi.RenderBackendManager;\n', ''))

    # un-exclude files created/rewritten by this script that consumers reference:
    # ScreenAccess.java was swept into mochiMinimalExcludes by the closure pass
    # (it did not exist when reachability was computed).
    bgp = REPO / 'build.gradle'
    bg = bgp.read_text(encoding='utf-8')
    for keep in ('cc/mochi/ScreenAccess.java', 'cc/mochi/EntityTypeBridge.java', 'cc/mochi/ChatAccess.java'):
        for line_form in (f"    '{keep}',\n", f"    '{keep}'\n"):
            if line_form in bg:
                bg = bg.replace(line_form, '')
        bg = bg.replace(f"'{keep}'", f"'{keep}'")
    # collapse possible dangling empty lines in the list literal
    bg = re.sub("\\n\\n(    )'", "\\n\\1'", bg)
    # self-heal: loom 1.20 rejects `include` of flat-file jars ("not a module
    # component"); norbit/orbit are bundled via META-INF/jars + fabric.mod.json
    bg = bg.replace(
        "    include implementation(files('libs/norbit-1.2.0.jar'))",
        "    implementation files('libs/norbit-1.2.0.jar')")
    bg = bg.replace(
        "    include implementation(files('libs/orbit-0.2.4.jar'))",
        "    implementation files('libs/orbit-0.2.4.jar')")
    bgp.write_text(bg, encoding='utf-8')
    LOG.append('build.gradle: ScreenAccess/EntityTypeBridge removed from excludes')

    rename_namespace(LOG)

    for line in LOG:
        print(line)


if __name__ == '__main__':
    if '--rename-only' in sys.argv:
        log = []
        rename_namespace(log)
        for line in log:
            print(line)
    else:
        main()
