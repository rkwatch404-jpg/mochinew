package cc.mochi;

public enum AnchorActionState {
   NONE,
   CHARGE,
   SHIELD,
   EXPLODE,
   DONE;

   public static AnchorActionState getCHARGE() {
      return CHARGE;
   }

   private static AnchorActionState[] computeAnchorActionStateArray() {
      return new AnchorActionState[]{getNONE(), getCHARGE(), SHIELD, EXPLODE, DONE};
   }

   public static AnchorActionState getNONE() {
      return NONE;
   }
}
