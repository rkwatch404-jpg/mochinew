package cc.mochi262;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;

public class TrajectoryTrail {
   long createdAtMillis;
   List<class_243> points = new ArrayList<>();

   boolean isOlderThan(double doubleValue) {
      return (System.currentTimeMillis() - this.createdAtMillis) / 1000.0 > doubleValue;
   }

   public TrajectoryTrail() {
      this.createdAtMillis = System.currentTimeMillis();
   }
}
