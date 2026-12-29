package cc.mochi;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public record ObstacleTarget(ObstacleKind kind, BlockPos cell, Vec3 aimPoint, double distance, int ticksAhead) {
   public static int getTicksAhead(ObstacleTarget obstacleTarget) {
      return obstacleTarget.ticksAhead;
   }

   public static double getDistance(ObstacleTarget obstacleTarget) {
      return obstacleTarget.distance;
   }

   public Vec3 getAimPoint() {
      return this.aimPoint;
   }

   public static ObstacleKind getKind(ObstacleTarget obstacleTarget) {
      return obstacleTarget.kind;
   }

   public double getDistance2() {
      return getDistance(this);
   }

   public int getTicksAhead2() {
      return getTicksAhead(this);
   }

   public ObstacleKind getKind2() {
      return getKind(this);
   }

   public BlockPos getCell() {
      return this.cell;
   }
}
