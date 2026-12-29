package cc.mochi262;

public enum DrainAction {
   BUCKET,
   WEB,
   PRE_AIM;

   private static DrainAction[] computeDrainActionArray() {
      return new DrainAction[]{BUCKET, getWEB(), getPRE_AIM()};
   }

   public static DrainAction getPRE_AIM() {
      return PRE_AIM;
   }

   public static DrainAction getWEB() {
      return WEB;
   }
}
