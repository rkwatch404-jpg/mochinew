package cc.mochi262;

public enum AttackWaitState {
   SWING,
   WAIT,
   RELEASE_AND_WAIT;

   private static final AttackWaitState[] ENUM_VALUES = new AttackWaitState[]{SWING, WAIT, RELEASE_AND_WAIT};

   public static AttackWaitState[] getENUM_VALUES() {
      return ENUM_VALUES;
   }

   private static AttackWaitState[] computeAttackWaitStateArray() {
      return new AttackWaitState[]{SWING, WAIT, RELEASE_AND_WAIT};
   }
}
