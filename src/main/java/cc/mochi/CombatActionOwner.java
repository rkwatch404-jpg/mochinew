package cc.mochi262;

public enum CombatActionOwner {
   NONE,
   ATTRIBUTESWAP,
   AUTOSHIELDBREAK,
   KNOCKBACK,
   TRIGGERBOT,
   AUTOMACE;

   private static final CombatActionOwner[] ENUM_VALUES = new CombatActionOwner[]{NONE, ATTRIBUTESWAP, AUTOSHIELDBREAK, KNOCKBACK, TRIGGERBOT, AUTOMACE};

   private static CombatActionOwner[] computeCombatActionOwnerArray() {
      return new CombatActionOwner[]{NONE, ATTRIBUTESWAP, AUTOSHIELDBREAK, KNOCKBACK, TRIGGERBOT, AUTOMACE};
   }

   public static CombatActionOwner[] getENUM_VALUES() {
      return ENUM_VALUES;
   }
}
