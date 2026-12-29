package cc.mochi262;

public enum StunState {
   IDLE,
   WAITING_ATTACK,
   WAITING_STUN,
   WAITING_SWAP_BACK;

   private static final StunState[] ENUM_VALUES = new StunState[]{IDLE, WAITING_ATTACK, WAITING_STUN, WAITING_SWAP_BACK};

   public static StunState getIDLE() {
      return IDLE;
   }

   public static StunState[] getENUM_VALUES() {
      return ENUM_VALUES;
   }

   private static StunState[] computeStunStateArray() {
      return new StunState[]{getIDLE(), WAITING_ATTACK, WAITING_STUN, WAITING_SWAP_BACK};
   }
}
