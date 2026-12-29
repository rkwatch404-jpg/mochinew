package cc.mochi262;

public class ModuleCategorySwitchMap {
   static final int[] intArray = new int[ModuleCategory.values().length];

   static {
      try {
         intArray[ModuleCategory.COMBAT.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         intArray[ModuleCategory.MOVEMENT.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         intArray[ModuleCategory.PLAYER.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         intArray[ModuleCategory.RENDER.ordinal()] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         intArray[ModuleCategory.CLIENT.ordinal()] = 5;
      } catch (NoSuchFieldError var3) {
      }

      try {
         intArray[ModuleCategory.MISC.ordinal()] = 6;
      } catch (NoSuchFieldError var2) {
      }

      try {
         intArray[ModuleCategory.CONFIG.ordinal()] = 7;
      } catch (NoSuchFieldError var1) {
      }
   }
}
