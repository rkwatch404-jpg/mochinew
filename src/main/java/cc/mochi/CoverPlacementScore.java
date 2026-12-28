package cc.mochi;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_238;

public record CoverPlacementScore(class_2338 cell, class_1799 stack, List<class_238> collision, double after, double score, double distance) {
   public static double getAfter(CoverPlacementScore coverPlacementScore) {
      return coverPlacementScore.after;
   }

   public double getAfter2() {
      return getAfter(this);
   }

   public class_2338 getCell() {
      return this.cell;
   }

   public double getScore() {
      return this.score;
   }

   public double getDistance() {
      return this.distance;
   }

   public List getCollision() {
      return this.collision;
   }

   public class_1799 getStack() {
      return this.stack;
   }
}
