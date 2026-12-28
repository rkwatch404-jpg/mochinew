package cc.mochi;

import java.util.List;
import net.minecraft.class_243;
import net.minecraft.class_3965;

public record ProjectileLanding(class_3965 landing, List<class_243> path, int initialAge) {
   public List getPath2() {
      return getPath(this);
   }

   public static List<class_243> getPath(ProjectileLanding projectileLanding) {
      return projectileLanding.path;
   }

   public class_3965 getLanding() {
      return this.landing;
   }

   public int getInitialAge() {
      return this.initialAge;
   }
}
