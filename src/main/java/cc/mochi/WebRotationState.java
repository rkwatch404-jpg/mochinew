package cc.mochi;

public enum WebRotationState {
   IDLE,
   ROTATING,
   SETTLING;

   private static WebRotationState[] computeWebRotationStateArray() {
      return new WebRotationState[]{IDLE, ROTATING, SETTLING};
   }
}
