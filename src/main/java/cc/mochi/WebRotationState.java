package cc.mochi262;

public enum WebRotationState {
   IDLE,
   ROTATING,
   SETTLING;

   private static WebRotationState[] computeWebRotationStateArray() {
      return new WebRotationState[]{IDLE, ROTATING, SETTLING};
   }
}
