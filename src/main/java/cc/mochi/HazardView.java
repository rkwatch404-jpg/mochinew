package cc.mochi262;

import java.util.List;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public interface HazardView {
   default boolean testBox(AABB box) {
      return true;
   }

   Vec3 computeVec3dForBox(AABB var1, Vec3 var2);

   default double computeDoubleForHazardKind(HazardKind hazardKind) {
      return KnockbackSimulator.computeDoubleForHazardKind(hazardKind, "Balanced");
   }

   default boolean testBox2(AABB box) {
      return true;
   }

   boolean testBox3(AABB var1);

   boolean testBox4(AABB var1, Vec3 var2);

   default double computeDoubleForBox(AABB box) {
      return 1.0;
   }

   List<HazardVolume> computeList();

   double computeDoubleForBox2(AABB var1);
}
