package cc.mochi262;

public enum ScaffoldMode {
   NORMAL("Normal"),
   GROUND("Grounded"),
   FORWARD("Forward"),
   TURN("Placing"),
   RETURN("Returning");

   public final String label;

   public static ScaffoldMode getRETURN() {
      return RETURN;
   }

   private static ScaffoldMode[] computeScaffoldModeArray() {
      return new ScaffoldMode[]{NORMAL, GROUND, FORWARD, getTURN(), getRETURN()};
   }

   ScaffoldMode(String label2) {
      this.label = label2;
   }

   public static ScaffoldMode getTURN() {
      return TURN;
   }
}
