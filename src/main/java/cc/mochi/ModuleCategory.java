package cc.mochi262;

public enum ModuleCategory {
   COMBAT("Combat"),
   MOVEMENT("Movement"),
   PLAYER("Player"),
   RENDER("Render"),
   MISC("Misc"),
   CLIENT("Client"),
   CONFIG("Config");

   private final String name;

   public static String getName2(ModuleCategory moduleCategory) {
      return moduleCategory.name;
   }

   private static ModuleCategory[] computeModuleCategoryArray() {
      return new ModuleCategory[]{COMBAT, MOVEMENT, PLAYER, RENDER, MISC, CLIENT, CONFIG};
   }

   ModuleCategory(String name2) {
      this.name = name2;
   }

   public String getName() {
      return getName2(this);
   }
}
