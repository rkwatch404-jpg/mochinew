package cc.mochi262;

public enum ElytraSpeedState {
   GROUND,
   RELEASE,
   DEPLOY,
   GLIDING;

   private static final ElytraSpeedState[] ENUM_VALUES = new ElytraSpeedState[]{GROUND, RELEASE, DEPLOY, GLIDING};

   private static ElytraSpeedState[] computeElytraSpeedStateArray() {
      return new ElytraSpeedState[]{GROUND, RELEASE, DEPLOY, GLIDING};
   }

   public static ElytraSpeedState[] getENUM_VALUES() {
      return ENUM_VALUES;
   }
}
