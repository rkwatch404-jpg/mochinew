package cc.mochi;

import cc.mochi.utils.platform.PlatformService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class ModuleManager {
   private final List<Module> modules = new ArrayList<>();

   private static boolean equals(Class objectValue, Module module) {
      return module.getClass().equals(objectValue);
   }

   public ModuleManager() {
      this.registerModules();
      this.sortModules();
   }

   public List getModulesByCategory(ModuleCategory moduleCategory) {
      return this.modules.stream().filter(module -> testModuleCategory(moduleCategory, module)).toList();
   }

   private static boolean testModuleCategory(ModuleCategory moduleCategory, Module module) {
      return module.getCategory() == moduleCategory;
   }

   public static List<Module> getModules2(ModuleManager moduleManager) {
      return moduleManager.modules;
   }

   private void registerModules() {
      Module[] moduleArray = new Module[]{
         new TotemHitModule(),
         new AntiMissModule(),
         new KeyLavaModule(),
         new AutoPotModule(),
         new AutoWebModule(),
         new CrystalOptimizerModule(),
         new TriggerBotModule(),
         new AutoComboModule(),
         new HitSelectModule(),
         new BreachSwapModule(),
         new SpearReachModule(),
         new AutoMaceModule(),
         new AutoAnchorModule(),
         new SilentSafeAnchorModule(),
         new LungeSwapModule(),
         new KeyAnchorModule(),
         new AimAssistModule(),
         new AutoStunModule(),
         new InstaCartModule(),
         new XbowCartModule(),
         new AutoCrystalModule(),
         new AutoHitCrystalModule(),
         new AutoDrainModule(),
         new RightClickShieldModule()
      };
      this.addModules(moduleArray);
      Module[] moduleArray2 = new Module[]{
         new SprintModule(),
         new SpeedModule(),
         new SnapTapModule(),
         new NoJumpDelayModule(),
         new ScaffoldModule(),
         new JumpResetModule(),
         new AutoWindChargeModule(),
         new AutoMLGModule(),
         new PearlSwitchModule(),
         new KeyPearlModule(),
         new PearlCatchModule()
      };
      this.addModules(moduleArray2);
      Module[] moduleArray3 = new Module[]{
         new AutoTotemModule(),
         new HoverTotemModule(),
         new PotRefillModule(),
         new AutoCartRefillModule(),
         new FastXPModule(),
         new ReBuffNotifierModule(),
         new NoBreakDelayModule(),
         new NoHurtCamModule(),
         new FreeCamModule(),
         new AutoReconnectModule(),
         new AutoRespawnModule(),
         new NickModule(),
         new MouseTweaksModule(),
         new AutoToolModule()
      };
      this.addModules(moduleArray3);
      Module[] moduleArray4 = new Module[]{
         new FullBrightModule(),
         new DynamicIslandModule(),
         new TargetHUDModule(),
         new SwingSpeedModule(),
         new NotificationsModule(),
         new OutlineESPModule(),
         new OutlinesModule(),
         new TargetESPModule(),
         new ArrayListModule(),
         new TrajectoriesModule(),
         new AntiDebuffModule(),
         new HitFXModule(),
         new JumpCirclesModule(),
         new WatermarkModule(),
         new KeyBindsModule(),
         new StatsModule(),
         new CoordinatesModule(),
         new PotionsModule(),
         new ArmorModule(),
         new KeystrokesModule(),
         new ESPModule(),
         new NameTagsModule()
      };
      this.addModules(moduleArray4);
      Object objectValue;
      if (PlatformService.isMobile()) {
         objectValue = new ClickGuiLauncherModule();
      } else {
         objectValue = new ClickGuiModule();
      }

      Object objectValue2 = objectValue;
      Module[] moduleArray5 = new Module[]{
         (Module)objectValue2,
         new ConfigManagerModule(),
         new ThemeManagerModule(),
         new FriendsModule(),
         new SelfDestructModule(),
         new HudEditorModule(),
         new ClickSimulationModule()
      };
      this.addModules(moduleArray5);
   }

   private void addModules(Module... moduleArray) {
      getModules2(this).addAll(Arrays.asList(moduleArray));
   }

   public List toList(Class objectValue) {
      return getModules2(this)
         .stream()
         .filter(module -> module.isEnabled())
         .filter(module2 -> objectValue.isInstance(module2))
         .map(module3 -> objectValue.cast(module3))
         .toList();
   }

   public List toList2() {
      return getModules2(this).stream().filter(module -> module.isEnabled()).toList();
   }

   public List getModules() {
      return this.modules;
   }

   private void sortModules() {
      getModules2(this).sort(Comparator.comparing(module -> module.getName(), String.CASE_INSENSITIVE_ORDER));
   }

   public List getModulesByCategory2(ModuleCategory moduleCategory) {
      return this.getModulesByCategory(moduleCategory);
   }

   public Optional findFirst(Class objectValue) {
      return this.modules.stream().filter(module -> equals(objectValue, module)).map(module2 -> (Module)objectValue.cast(module2)).findFirst();
   }
}
