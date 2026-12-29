package cc.mochi262;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;

public record BlockFaceCandidate(class_2338 block, class_2350 side, class_243 point, double score) {
   public class_2350 getSide2() {
      return getSide(this);
   }

   public class_2338 getBlock2() {
      return getBlock(this);
   }

   public static class_2338 getBlock(BlockFaceCandidate blockFaceCandidate) {
      return blockFaceCandidate.block;
   }

   public double getScore() {
      return this.score;
   }

   public class_243 getPoint2() {
      return getPoint(this);
   }

   public static class_2350 getSide(BlockFaceCandidate blockFaceCandidate) {
      return blockFaceCandidate.side;
   }

   public static class_243 getPoint(BlockFaceCandidate blockFaceCandidate) {
      return blockFaceCandidate.point;
   }
}
