package cc.mochi;

import java.util.List;
import net.minecraft.class_238;
import net.minecraft.class_243;

public interface HazardView {
   default boolean testBox(class_238 box) {
      return true;
   }

   class_243 computeVec3dForBox(class_238 var1, class_243 var2);

   default double computeDoubleForHazardKind(HazardKind hazardKind) {
      return KnockbackSimulator.computeDoubleForHazardKind(hazardKind, "Balanced");
   }

   default boolean testBox2(class_238 box) {
      return true;
   }

   boolean testBox3(class_238 var1);

   boolean testBox4(class_238 var1, class_243 var2);

   default double computeDoubleForBox(class_238 box) {
      return 1.0;
   }

   List computeList();

   double computeDoubleForBox2(class_238 var1);
}
