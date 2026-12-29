package cc.mochi262;

public class ClickGuiPanelSwitchMap {
   static final int[] intArray = new int[ClickGuiTab.values().length];

   static {
      try {
         intArray[ClickGuiTab.CONFIGS.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         intArray[ClickGuiTab.THEMES.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         intArray[ClickGuiTab.FRIENDS.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
