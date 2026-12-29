package cc.mochi;

import cc.mochi.utils.platform.PlatformService;
import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public class ClickGuiModule extends Module {
   public static final ChoiceSetting themeSetting = new ThemeChoiceSetting("Theme", ThemeManager.getString2(), ThemeManager.computeStringArray());
   public static final BooleanSetting uISoundsSetting = new BooleanSetting("UI Sounds", true);
   public static final ChoiceSetting accentSourceSetting = new ChoiceSetting("Accent Source", "Theme", "Theme", "Custom");
   public static final ColorSetting accentColorSetting = new ColorSetting("Accent Color", new Color(255, 167, 199));
   @Deprecated
   public static final DoubleSetting legacyOpacitySetting = ClickGuiModule.opacitySetting;
   public static final BooleanSetting showSearchSetting = new BooleanSetting("Show Search", true);
   public static final BooleanSetting autoFocusSearchSetting = new BooleanSetting("Auto-focus Search", true);
   public static final BooleanSetting searchSettingNamesSetting = new BooleanSetting("Search Setting Names", true);
   public static final BooleanSetting showModuleDescriptionsSetting = new BooleanSetting("Show Module Descriptions", true);
   public static final DoubleSetting openingDurationSetting = new DoubleSetting("Opening Duration", 0.0, 1000.0, 320.0, 10.0);
   public static final DoubleSetting uIScaleSetting = new DoubleSetting("UI Scale", 0.75, 1.25, 1.0, 0.05);
   public static final ChoiceSetting backdropModeSetting;
   public static final DoubleSetting camoSpeedSetting = new DoubleSetting("Camo Speed", 0.1, 2.5, 0.8, 0.05);
   public static final BooleanSetting gradientSetting = new BooleanSetting("Gradient", false);
   public static final DoubleSetting blurStrengthSetting = new DoubleSetting("Blur Strength", 1.0, 30.0, 14.0, 1.0);
   public static final ChoiceSetting blurQualitySetting;
   public static final BooleanSetting onlyOnModuleSetting = new BooleanSetting("Only On Module", false);
   @Deprecated
   public static final DoubleSetting legacyBlurStrengthSetting = blurStrengthSetting;
   public static final BooleanSetting glassPanelsSetting = new BooleanSetting("Glass Panels", true);
   public static final ChoiceSetting easingSetting;
   public static final BooleanSetting cursorHighlightSetting = new BooleanSetting("Cursor Highlight", true);
   public static final BooleanSetting backgroundBlurSetting = new BooleanSetting("Background Blur", false);
   public static final BooleanSetting bloomSetting = new BooleanSetting("Bloom", true);
   public static final BooleanSetting reducedMotionSetting = new BooleanSetting("Reduced Motion", false);
   public static final DoubleSetting opacitySetting = new DoubleSetting("Opacity", 1.0, 100.0, 72.0, 1.0);
   @Deprecated
   public static final BooleanSetting legacyUiSoundsSetting = uISoundsSetting;
   public static final DoubleSetting glassRefractionSetting = new DoubleSetting("Glass Refraction", 0.0, 20.0, 10.0, 1.0);
   public static final DoubleSetting closingDurationSetting = new DoubleSetting("Closing Duration", 0.0, 1000.0, 220.0, 10.0);
   public static final DoubleSetting glassBlurSetting = new DoubleSetting("Glass Blur", 4.0, 40.0, 18.0, 1.0);
   public static final DoubleSetting bloomIntensitySetting = new DoubleSetting("Bloom Intensity", 0.0, 200.0, 100.0, 5.0);
   @Deprecated
   public static final ChoiceSetting gUIFontSetting = new ChoiceSetting("GUI Font", "Quicksand", "Quicksand");
   @Deprecated
   public static final BooleanSetting legacyBackgroundBlurSetting = backgroundBlurSetting;

   public static float max() {
      return Math.max(0.25F, Math.min(4.0F, ClickGuiModuleAccess2.getBlurStrengthSetting().floatValue() / 8.0F));
   }

   public static Color[] computeColorArrayForThemeSnapshot(ThemeSnapshot themeSnapshot) {
      return new Color[]{themeSnapshot.getGradientStart(), themeSnapshot.getGradientMid(), themeSnapshot.getGradientEnd2(), themeSnapshot.getAccent2()};
   }

   public static boolean getValue() {
      return reducedMotionSetting.getValue();
   }

   public static float getFloatConstant() {
      return 5.0F;
   }

   @Override
   public void onEnable() {
      ThemeManager.updateState(ClickGuiModuleAccess2.getThemeSetting().getSelected());
      if (ScreenAccess.getScreen(mc) == null) {
         mc.setScreen(new ClickGuiScreen());
      }

      this.setEnabled(false);
   }

   public static float floatValue() {
      return camoSpeedSetting.floatValue();
   }

   public static float floatValue2() {
      return blurStrengthSetting.floatValue();
   }

   public ClickGuiModule() {
      super("Click Gui", "Opens the Mochi ClickGUI", 344, ModuleCategory.CLIENT);
      updateState();
      Setting[] settingArray = new Setting[]{
         themeSetting,
         uISoundsSetting,
         accentSourceSetting,
         accentColorSetting,
         showSearchSetting,
         autoFocusSearchSetting,
         searchSettingNamesSetting,
         showModuleDescriptionsSetting,
         uIScaleSetting,
         backdropModeSetting,
         gradientSetting,
         onlyOnModuleSetting,
         camoSpeedSetting,
         opacitySetting,
         glassPanelsSetting,
         glassBlurSetting,
         glassRefractionSetting,
         cursorHighlightSetting,
         backgroundBlurSetting,
         blurStrengthSetting,
         blurQualitySetting,
         bloomSetting,
         bloomIntensitySetting,
         openingDurationSetting,
         closingDurationSetting,
         easingSetting,
         reducedMotionSetting
      };
      this.addSettings(settingArray);
   }

   public static boolean equals() {
      return backdropModeSetting.equals("Aurora");
   }

   public static float computeFloat() {
      return computeFloat2();
   }

   public static int getIntConstant() {
      return 0;
   }

   public static boolean checkCondition() {
      return ClickGuiModuleAccess2.getCursorHighlightSetting().getValue() && !ClickGuiModuleAccess2.getReducedMotionSetting().getValue();
   }

   private static Boolean valueOf() {
      return !ClickGuiModuleAccess2.getReducedMotionSetting().getValue();
   }

   public static boolean checkCondition2() {
      return ClickGuiModuleAccess2.getGradientSetting().getValue() && !onlyOnModuleSetting.getValue();
   }

   private static Boolean computeBoolean() {
      byte byteValue;
      if (!reducedMotionSetting.getValue()) {
         byteValue = 1;
      } else {
         byteValue = 12;
         ThreadLocalRandom.current().nextInt(11);
         byteValue = 0;
      }

      return byteValue != 0;
   }

   public static boolean getValue2() {
      return showModuleDescriptionsSetting.getValue();
   }

   public static float floatValue3() {
      return ClickGuiModuleAccess2.getGlassRefractionSetting().floatValue();
   }

   public static float getFloatConstant2() {
      return 10.0F;
   }

   public static void setValue(float floatValue) {
      uIScaleSetting.setValue(floatValue);
   }

   public static float max2() {
      return Math.max(0.0F, bloomIntensitySetting.floatValue() / 100.0F);
   }

   public static int computeInt() {
      int intValue = 22;
      ThreadLocalRandom.current().nextInt(14);
      if (ClickGuiModuleAccess2.getReducedMotionSetting().getValue()) {
         intValue = 0;
      } else {
         intValue = ClickGuiModuleAccess2.getOpeningDurationSetting().intValue();
         ThreadLocalRandom.current().nextInt(15);
      }

      return intValue;
   }

   public static ThemeSnapshot computeThemeSnapshot() {
      return ThemeSnapshot.computeThemeSnapshot();
   }

   public static float floatValue4() {
      return ClickGuiModuleAccess2.getGlassBlurSetting().floatValue();
   }

   public static boolean getValue3() {
      return ClickGuiModuleAccess2.getShowSearchSetting().getValue();
   }

   public static int computeInt2() {
      int intValue;
      if (reducedMotionSetting.getValue()) {
         intValue = 0;
      } else {
         intValue = closingDurationSetting.intValue();
         ThreadLocalRandom.current().nextInt(17);
      }

      return intValue;
   }

   public static boolean checkCondition3() {
      if (gradientSetting.getValue()) {
         if (onlyOnModuleSetting.getValue()) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(17);
      }

      return false;
   }

   public static String getSelected() {
      return blurQualitySetting.getSelected();
   }

   public static boolean getValue4() {
      return ClickGuiModuleAccess2.getBackgroundBlurSetting().getValue();
   }

   public static boolean getValue5() {
      return ClickGuiModuleAccess2.getAutoFocusSearchSetting().getValue();
   }

   private static Boolean valueOf2() {
      return !reducedMotionSetting.getValue();
   }

   public static Color computeColor() {
      ThemeManager.updateState(themeSetting.getSelected());
      return accentSourceSetting.equals("Custom") ? ClickGuiModuleAccess2.getAccentColorSetting().getValue() : ThemeManager.getOrDefault().getAccent2();
   }

   public static float getFloatConstant3() {
      return 4.0F;
   }

   public static String getSelected2() {
      return ClickGuiModuleAccess2.getEasingSetting().getSelected();
   }

   private static void updateState() {
      accentColorSetting.setVisibility(() -> equals2());
      autoFocusSearchSetting.setVisibility(showSearchSetting::getValue);
      ClickGuiModuleAccess2.getSearchSettingNamesSetting().setVisibility(showSearchSetting::getValue);
      ClickGuiModuleAccess2.getOnlyOnModuleSetting().setVisibility(ClickGuiModuleAccess2.getGradientSetting()::getValue);
      camoSpeedSetting.setVisibility(ClickGuiModuleAccess2.getGradientSetting()::getValue);
      ClickGuiModuleAccess2.getBlurQualitySetting().setVisibility(ClickGuiModuleAccess2.getBackgroundBlurSetting()::getValue);
      ClickGuiModuleAccess2.getBloomIntensitySetting().setVisibility(ClickGuiModuleAccess2.getBloomSetting()::getValue);
      glassBlurSetting.setVisibility(glassPanelsSetting::getValue);
      ClickGuiModuleAccess2.getGlassRefractionSetting().setVisibility(ClickGuiModuleAccess2.getGlassPanelsSetting()::getValue);
      cursorHighlightSetting.setVisibility(ClickGuiModuleAccess2.getGlassPanelsSetting()::getValue);
      openingDurationSetting.setVisibility(() -> computeBoolean());
      closingDurationSetting.setVisibility(() -> valueOf());
      ClickGuiModuleAccess2.getEasingSetting().setVisibility(() -> valueOf2());
   }

   public static int getIntConstant2() {
      return 0;
   }

   public static ThemeSnapshot computeThemeSnapshot2(float floatValue) {
      return ThemeSnapshot.computeThemeSnapshot2(floatValue);
   }

   public static boolean checkCondition4() {
      return showSearchSetting.getValue() && ClickGuiModuleAccess2.getSearchSettingNamesSetting().getValue();
   }

   public static String getSelected3() {
      return backdropModeSetting.getSelected();
   }

   public static boolean checkCondition5() {
      if (ClickGuiModuleAccess2.getBloomSetting().getValue() && !PlatformService.isMobile()) {
         ThreadLocalRandom.current().nextInt(13);
         return true;
      } else {
         return false;
      }
   }

   public static float getFloatConstant4() {
      return 20.0F;
   }

   public static float floatValue5() {
      return ClickGuiModuleAccess2.getUIScaleSetting().floatValue();
   }

   public static String getStringConstant() {
      return "Quicksand";
   }

   public static boolean getValue6() {
      return gradientSetting.getValue();
   }

   public static boolean getValue7() {
      return glassPanelsSetting.getValue();
   }

   private static Boolean equals2() {
      return accentSourceSetting.equals("Custom");
   }

   public static float computeFloat2() {
      return ClickGuiModuleAccess2.getOpacitySetting().floatValue() / 100.0F;
   }

   public static boolean getValue8() {
      return uISoundsSetting.getValue();
   }

   static {
      ThemeManager.updateStateForConsumer(objectValue -> themeSetting.setChoices((String[])objectValue));
      HudBloomRenderer.configureBloom(() -> checkCondition5(), () -> max2());
      String[] stringArray = new String[]{"None", "Dim", "Gradient", "Aurora"};
      backdropModeSetting = new ChoiceSetting("Backdrop Mode", "Aurora", stringArray);
      String[] stringArray2 = new String[]{"Performance", "Balanced", "Quality"};
      blurQualitySetting = new ChoiceSetting("Blur Quality", "Balanced", stringArray2);
      String[] stringArray3 = new String[]{"Ease Out Cubic", "Ease Out Quart", "Linear"};
      easingSetting = new ChoiceSetting("Easing", "Ease Out Cubic", stringArray3);
   }
}
