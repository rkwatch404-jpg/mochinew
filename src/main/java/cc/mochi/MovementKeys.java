package cc.mochi262;

public final class MovementKeys {
   public static boolean isAnyMovementKeyPressed() {
      return MovementKeyAccess.getForwardKey(MovementKeyAccess.getOptions(MovementKeyAccess.getMc())).method_1434()
         || MovementKeyAccess.getBackKey(MovementKeyAccess.getOptions(MochiClient.mc)).method_1434()
         || MovementKeyAccess.getOptions(MochiClient.mc).field_1913.method_1434()
         || MovementKeyAccess.getMc().field_1690.field_1849.method_1434();
   }

   private MovementKeys() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
