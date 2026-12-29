package cc.mochi262;

import java.awt.Color;

public enum ControlTone {
   NEUTRAL,
   ACCENT,
   SUCCESS,
   WARNING,
   DANGER;

   private static final ControlTone[] ENUM_VALUES = new ControlTone[]{NEUTRAL, ACCENT, SUCCESS, WARNING, DANGER};

   public Color computeColorForThemeSnapshot(ThemeSnapshot themeSnapshot) {
      return switch (this) {
         case NEUTRAL -> themeSnapshot.getPrimaryText();
         case ACCENT -> themeSnapshot.getAccentText2();
         default -> this.computeColorForThemeSnapshot2(themeSnapshot);
      };
   }

   public Color computeColorForThemeSnapshot2(ThemeSnapshot themeSnapshot) {
      return switch (this) {
         case NEUTRAL -> themeSnapshot.getSecondaryText2();
         case ACCENT -> themeSnapshot.getAccent2();
         case SUCCESS -> themeSnapshot.getSuccess();
         case WARNING -> themeSnapshot.getWarning2();
         case DANGER -> themeSnapshot.getDanger();
      };
   }

   public static ControlTone[] getENUM_VALUES() {
      return ENUM_VALUES;
   }

   private static ControlTone[] createValues() {
      return new ControlTone[]{NEUTRAL, ACCENT, SUCCESS, WARNING, DANGER};
   }
}
