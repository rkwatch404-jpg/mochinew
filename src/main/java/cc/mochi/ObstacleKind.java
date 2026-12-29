package cc.mochi262;

public enum ObstacleKind {
   COBWEB,
   FLUID;

   private static ObstacleKind[] createValues() {
      return new ObstacleKind[]{COBWEB, FLUID};
   }
}
