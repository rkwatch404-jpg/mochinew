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

import pathlib
import re
import sys

REPO = pathlib.Path(__file__).resolve().parent.parent
SRC = REPO / 'src' / 'main' / 'java' / 'cc' / 'mochi'
LOG = []


def edit(path, *repl, optional=False):
    p = pathlib.Path(path)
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

    # un-exclude files created/rewritten by this script that consumers reference:
    # ScreenAccess.java was swept into mochiMinimalExcludes by the closure pass
    # (it did not exist when reachability was computed).
    bgp = REPO / 'build.gradle'
    bg = bgp.read_text(encoding='utf-8')
    for keep in ('cc/mochi/ScreenAccess.java', 'cc/mochi/EntityTypeBridge.java'):
        for line_form in (f"    '{keep}',\n", f"    '{keep}'\n"):
            if line_form in bg:
                bg = bg.replace(line_form, '')
        bg = bg.replace(f"'{keep}'", f"'{keep}'")
    # collapse possible dangling empty lines in the list literal
    bg = re.sub("\\n\\n(    )'", "\\n\\1'", bg)
    bgp.write_text(bg, encoding='utf-8')
    LOG.append('build.gradle: ScreenAccess/EntityTypeBridge removed from excludes')

    for line in LOG:
        print(line)


if __name__ == '__main__':
    main()
