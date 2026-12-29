package cc.mochi262;

import cc.mochi262.utils.platform.PlatformService;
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
      // Separate minimal mod: 4 requested modules only (keybind-toggled via KeyboardMixin)
      Module[] gameplayModules = new Module[]{
         new TriggerBotModule(),
         new XbowCartModule(),
         new AutoMaceModule(),
         new LungeSwapModule()
      };
      this.addModules(gameplayModules);
   }

   private void addModules(Module... moduleArray) {
      getModules2(this).addAll(Arrays.asList(moduleArray));
   }

   public <T> List<T> toList(Class<T> objectValue) {
      return (List<T>)(List)getModules2(this)
         .stream()
         .filter(module -> module.isEnabled())
         .filter(module2 -> objectValue.isInstance(module2))
         .map(module3 -> objectValue.cast(module3))
         .toList();
   }

   public List toList2() {
      return getModules2(this).stream().filter(module -> module.isEnabled()).toList();
   }

   public List<Module> getModules() {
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
