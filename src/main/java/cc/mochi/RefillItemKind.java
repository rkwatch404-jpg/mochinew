package cc.mochi262;

public enum RefillItemKind {
   NONE,
   POTION,
   TOTEM;

   private static final RefillItemKind[] ENUM_VALUES = new RefillItemKind[]{NONE, POTION, TOTEM};

   private static RefillItemKind[] computeRefillItemKindArray() {
      return new RefillItemKind[]{NONE, POTION, TOTEM};
   }

   public static RefillItemKind[] getENUM_VALUES() {
      return ENUM_VALUES;
   }
}
