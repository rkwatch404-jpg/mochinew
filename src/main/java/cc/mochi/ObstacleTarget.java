package cc.mochi262;

import net.minecraft.class_2338;
import net.minecraft.class_243;

public record ObstacleTarget(ObstacleKind kind, class_2338 cell, class_243 aimPoint, double distance, int ticksAhead) {
   public static int getTicksAhead(ObstacleTarget obstacleTarget) {
      return obstacleTarget.ticksAhead;
   }

   public static double getDistance(ObstacleTarget obstacleTarget) {
      return obstacleTarget.distance;
   }

   public class_243 getAimPoint() {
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

   public class_2338 getCell() {
      return this.cell;
   }
}
