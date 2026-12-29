package cc.mochi262;

public final class CriticalHitTiming {
   private CriticalHitTiming() {
   }

   public static AttackWaitState computeAttackWaitStateForCriticalHitState(CriticalHitState criticalHitState) {
      if (!criticalHitState.getCritTiming2() || !criticalHitState.getInCritRange2()) {
         return AttackWaitState.SWING;
      } else if (criticalHitState.checkCondition2()) {
         return AttackWaitState.SWING;
      } else if (criticalHitState.getAirborne2()) {
         return criticalHitState.checkCondition() ? AttackWaitState.RELEASE_AND_WAIT : AttackWaitState.WAIT;
      } else {
         return criticalHitState.getJumpHeld() ? AttackWaitState.WAIT : AttackWaitState.SWING;
      }
   }
}
