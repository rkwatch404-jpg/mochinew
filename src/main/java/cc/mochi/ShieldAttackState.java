package cc.mochi262;

public enum ShieldAttackState {
   IDLE,
   LOWER_SHIELD,
   ATTACK,
   RAISE_SHIELD;

   public static ShieldAttackState getATTACK() {
      return ATTACK;
   }

   private static ShieldAttackState[] computeShieldAttackStateArray() {
      return new ShieldAttackState[]{IDLE, LOWER_SHIELD, getATTACK(), getRAISE_SHIELD()};
   }

   public static ShieldAttackState getRAISE_SHIELD() {
      return RAISE_SHIELD;
   }
}
