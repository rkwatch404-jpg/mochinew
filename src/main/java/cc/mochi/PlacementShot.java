package cc.mochi262;

public record PlacementShot(BlockPlacementPlan plan, ShotAngle shot, double offLine) {
   public BlockPlacementPlan getPlan() {
      return this.plan;
   }

   public ShotAngle getShot() {
      return this.shot;
   }

   public double getOffLine() {
      return this.offLine;
   }
}
