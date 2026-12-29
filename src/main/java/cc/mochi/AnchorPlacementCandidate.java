package cc.mochi262;

import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3965;

public record AnchorPlacementCandidate(class_2338 cell, class_3965 supportHit, class_243 aimPoint, boolean alreadyPlaced, double score) {
   public class_243 getAimPoint() {
      return this.aimPoint;
   }

   public static class_3965 getSupportHit(AnchorPlacementCandidate anchorPlacementCandidate) {
      return anchorPlacementCandidate.supportHit;
   }

   public class_2338 getCell2() {
      return getCell(this);
   }

   public class_3965 getSupportHit2() {
      return getSupportHit(this);
   }

   public boolean getAlreadyPlaced() {
      return this.alreadyPlaced;
   }

   public static class_2338 getCell(AnchorPlacementCandidate anchorPlacementCandidate) {
      return anchorPlacementCandidate.cell;
   }

   public double getScore() {
      return this.score;
   }
}
