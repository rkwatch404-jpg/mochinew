package cc.mochi262;

import java.util.List;
import net.minecraft.class_239;
import net.minecraft.class_243;

public record TrajectoryResult(List<class_243> points, class_239 hit) {
   public List getPoints() {
      return this.points;
   }

   public class_239 getHit() {
      return this.hit;
   }
}
