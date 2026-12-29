package cc.mochi262;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_746;

public final class TrajectoryPlanner {
   public static TrajectoryResult computeTrajectoryResultForClientPlayerEntity(class_746 clientPlayerEntity, class_1937 world, int intValue) {
      return clientPlayerEntity == null
         ? new TrajectoryResult(List.of(), null)
         : computeTrajectoryResultForClientPlayerEntity2(
            clientPlayerEntity, world, intValue, clientPlayerEntity.method_36455(), clientPlayerEntity.method_36454()
         );
   }

   public static TrajectoryResult computeTrajectoryResultForClientPlayerEntity2(
      class_746 clientPlayerEntity, class_1937 world, int intValue, float floatValue, float floatValue2
   ) {
      if (clientPlayerEntity != null && world != null && intValue > 0) {
         ProjectilePath projectilePath = ProjectileSimulator.computeProjectileSimulatorForWorld(
               world, clientPlayerEntity, floatValue2, floatValue, ProjectileLaunchMath.createVec3d(clientPlayerEntity), null
            )
            .computeProjectilePath(intValue);
         ArrayList arrayList = new ArrayList(projectilePath.getSegments22().size() + 1);
         arrayList.add(projectilePath.getStart2());

         for (ProjectileSegment projectileSegment : projectilePath.getSegments22()) {
            arrayList.add(projectileSegment.computeVec3d());
         }

         return new TrajectoryResult(List.copyOf(arrayList), projectilePath.computeHitResult());
      } else {
         return new TrajectoryResult(List.of(), null);
      }
   }

   private TrajectoryPlanner() {
   }

   public static class_243 multiply(class_243 vec3d, boolean booleanValue) {
      return vec3d.method_1031(0.0, -0.03, 0.0).method_1021(booleanValue ? 0.8F : 0.99F);
   }
}
