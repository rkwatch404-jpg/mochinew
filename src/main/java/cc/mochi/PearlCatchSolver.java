package cc.mochi262;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_3966;

public final class PearlCatchSolver {
   private static final double[] doubleArray2;
   private static final double[] doubleArray3;

   private static class_243 computeVec3dForMovementSnapshot(float floatValue, float floatValue2, MovementSnapshot movementSnapshot, class_243 vec3d) {
      return ProjectileLaunchMath.computeVec3dForVec3d(
         ProjectileLaunchMath.computeFloat2(floatValue),
         ProjectileLaunchMath.computeFloat(floatValue2),
         1.5F,
         vec3d,
         movementSnapshot.getMovement2(),
         movementSnapshot.getOnGround()
      );
   }

   private static PearlCatchSolution computePearlCatchSolutionForProjectilePath(
      ProjectilePath projectilePath,
      int intValue,
      MovementSnapshot movementSnapshot,
      float floatValue,
      float floatValue2,
      class_243 vec3d,
      int intValue2,
      int intValue3
   ) {
      WindIntercept windIntercept = computeWindInterceptForProjectilePath(projectilePath, intValue, movementSnapshot.getSpawn2(), vec3d, intValue2, intValue3);
      if (windIntercept == null) {
         return null;
      }

      ThreadLocalRandom.current().nextInt(15);
      double doubleValue = 0.0;

      for (int intValue4 = 0; intValue4 < getDoubleArray3().length; intValue4++) {
         for (int intValue5 = 0; intValue5 < getDoubleArray3().length; intValue5++) {
            for (int intValue6 = 0; intValue6 < getDoubleArray3().length; intValue6++) {
               double doubleValue2 = getDoubleArray3()[intValue4];
               class_243 vec3d2 = new class_243(doubleValue2 * 0.0172275, doubleArray3[intValue5] * 0.0172275, doubleArray3[intValue6] * 0.0172275);
               class_243 vec3d3 = computeVec3dForMovementSnapshot(floatValue, floatValue2, movementSnapshot, vec3d2);
               if (computeWindInterceptForProjectilePath(projectilePath, intValue, movementSnapshot.getSpawn2(), vec3d3, intValue2, intValue3) != null) {
                  doubleValue += getDoubleArray2()[intValue4] * getDoubleArray2()[intValue5] * getDoubleArray2()[intValue6];
               }
            }
         }
      }

      float floatValue3 = 0.0F;
      if (computeWindInterceptForProjectilePath(projectilePath, intValue - 1, movementSnapshot.getSpawn2(), vec3d, intValue2, intValue3) != null) {
         floatValue3 = 0.5F;
      }

      if (computeWindInterceptForProjectilePath(projectilePath, intValue + 1, movementSnapshot.getSpawn2(), vec3d, intValue2, intValue3) != null) {
         floatValue3 += 0.5F;
      }

      return new PearlCatchSolution(
         floatValue,
         floatValue2,
         vec3d,
         intValue,
         windIntercept.getAge2(),
         windIntercept.getPoint(),
         windIntercept.getWindPos2(),
         (float)doubleValue,
         floatValue3
      );
   }

   private static List computeListForVec3d(class_243 vec3d, RotationLimit rotationLimit) {
      ArrayList arrayList = new ArrayList(2);
      float[] floatArray = ProjectileLaunchMath.computeFloatArrayForVec3d2(vec3d, rotationLimit.getYaw());
      float floatValue = floatArray[0];
      arrayList.add(rotationLimit.computeFloatArray(floatValue, floatArray[1]));
      float[] floatArray2 = ProjectileLaunchMath.computeFloatArrayForVec3d3(vec3d, rotationLimit.getYaw());
      float floatValue2 = rotationLimit.computeFloat(floatArray2[0], floatArray2[1]);
      if (floatValue2 + 0.5F < rotationLimit.computeFloat(floatArray[0], floatArray[1])) {
         floatValue2 = floatArray2[0];
         float floatValue3 = floatArray2[1];
         floatValue = floatArray[0];
         double doubleValue = ProjectileLaunchMath.computeDouble(floatValue2, floatValue3, floatValue, floatArray[1]);
         if (doubleValue <= 6.0) {
            ThreadLocalRandom.current().nextInt(13);
            floatValue = floatArray2[0];
            arrayList.add(rotationLimit.computeFloatArray(floatValue, floatArray2[1]));
            ThreadLocalRandom.current().nextInt(3);
         }
      }

      return arrayList;
   }

   private static double computeDoubleForProjectileSegment(
      ProjectileSegment projectileSegment, double doubleValue52, double doubleValue53, class_243 vec3d, class_243 vec3d2, double doubleValue3
   ) {
      double doubleValue62 = computeDoubleForProjectileSegment2(projectileSegment, doubleValue52, vec3d, vec3d2, doubleValue3);

      for (int intValue = 0; intValue < 40; intValue++) {
         double doubleValue5 = (doubleValue52 + doubleValue53) * 0.5;
         double doubleValue6 = computeDoubleForProjectileSegment2(projectileSegment, doubleValue5, vec3d, vec3d2, doubleValue3);
         if (Math.signum(doubleValue6) == Math.signum(doubleValue62)) {
            doubleValue52 = doubleValue5;
            doubleValue62 = doubleValue6;
         } else {
            doubleValue53 = doubleValue5;
         }
      }

      return (doubleValue52 + doubleValue53) * 0.5;
   }

   private static WindIntercept computeWindInterceptForProjectilePath(
      ProjectilePath projectilePath, int intValue, class_243 vec3d, class_243 vec3d2, int intValue2, int intValue3
   ) {
      class_243 vec3d3 = vec3d;
      int intValue4 = Math.min(intValue2, intValue3);

      for (int intValue5 = 0; intValue5 < intValue4; intValue5++) {
         ProjectileSegment projectileSegment = projectilePath.computeProjectileSegment(intValue + 1 + intValue5);
         if (projectileSegment == null) {
            return null;
         }

         Optional optional = WindChargeSimulator.computeBoxForVec3d(vec3d3)
            .method_1014(projectileSegment.getTolerance2())
            .method_992(projectileSegment.getFrom2(), projectileSegment.getSweepEnd2());
         if (optional.isPresent()) {
            if (projectileSegment.getHit() instanceof class_3966 var11
               && projectileSegment.getFrom2().method_1025(var11.method_17784()) < projectileSegment.getFrom2().method_1025((class_243)optional.get())) {
               return null;
            }

            return new WindIntercept(projectileSegment.getAge(), (class_243)optional.get(), vec3d3);
         }

         if (projectileSegment.checkCondition()) {
            return null;
         }

         ThreadLocalRandom.current().nextInt(5);
         vec3d3 = vec3d3.method_1019(vec3d2);
      }

      return null;
   }

   private PearlCatchSolver() {
   }

   public static double[] getDoubleArray2() {
      return doubleArray2;
   }

   public static PearlCatchSolution computePearlCatchSolutionForWorld(
      class_1937 world,
      class_1297 entity,
      ProjectilePath projectilePath,
      int intValue,
      MovementSnapshot movementSnapshot,
      float floatValue,
      float floatValue2,
      int intValue2
   ) {
      class_243 vec3d = computeVec3dForMovementSnapshot(floatValue, floatValue2, movementSnapshot, null);
      int intValue3 = computeIntForWorld(world, entity, movementSnapshot.getSpawn2(), vec3d, intValue2);
      return computePearlCatchSolutionForProjectilePath(projectilePath, intValue, movementSnapshot, floatValue, floatValue2, vec3d, intValue3, intValue2);
   }

   public static double[] getDoubleArray3() {
      return doubleArray3;
   }

   private static int computeIntForWorld(class_1937 world, class_1297 entity, class_243 vec3d, class_243 vec3d2, int intValue) {
      for (WindChargeSegment windChargeSegment : new WindChargeSimulator(world, entity, vec3d, vec3d2).computeList(intValue)) {
         if (windChargeSegment.checkCondition()) {
            return windChargeSegment.getAge2();
         }

         ThreadLocalRandom.current().nextInt(11);
      }

      return intValue + 1;
   }

   private static PearlCatchSolution computePearlCatchSolutionForPearlCatchSolution(
      PearlCatchSolution pearlCatchSolution, PearlCatchSolution pearlCatchSolution2, RotationLimit rotationLimit
   ) {
      if (pearlCatchSolution2 == null) {
         return pearlCatchSolution;
      }

      if (pearlCatchSolution == null) {
         return pearlCatchSolution2;
      }

      double doubleValue = pearlCatchSolution2.computeDouble();
      double doubleValue2 = pearlCatchSolution.computeDouble();
      if (doubleValue > doubleValue2 + 0.02) {
         return pearlCatchSolution2;
      }

      if (doubleValue + 0.02 < doubleValue2) {
         return pearlCatchSolution;
      }

      ThreadLocalRandom.current().nextInt(8);
      float floatValue = rotationLimit.computeFloat(pearlCatchSolution2.getYaw(), pearlCatchSolution2.getPitch());
      float floatValue2 = rotationLimit.computeFloat(pearlCatchSolution.getYaw(), pearlCatchSolution.getPitch());
      float floatValue3 = Math.abs(floatValue - floatValue2);
      if (floatValue3 > 0.5F) {
         ThreadLocalRandom.current().nextInt(11);
         return floatValue < floatValue2 ? pearlCatchSolution2 : pearlCatchSolution;
      }

      if (pearlCatchSolution2.getCatchAge() != pearlCatchSolution.getCatchAge()) {
         return pearlCatchSolution2.getCatchAge() < pearlCatchSolution.getCatchAge() ? pearlCatchSolution2 : pearlCatchSolution;
      }

      PearlCatchSolution pearlCatchSolution4;
      if (doubleValue > doubleValue2) {
         pearlCatchSolution4 = pearlCatchSolution2;
      } else {
         ThreadLocalRandom.current().nextInt(14);
         pearlCatchSolution4 = pearlCatchSolution;
      }

      return pearlCatchSolution4;
   }

   private static double computeDoubleForProjectileSegment2(
      ProjectileSegment projectileSegment, double doubleValue, class_243 vec3d, class_243 vec3d2, double doubleValue2
   ) {
      return add(projectileSegment, doubleValue).method_1020(vec3d).method_1022(vec3d2) - doubleValue2;
   }

   public static PearlCatchSolution computePearlCatchSolutionForWorld2(
      class_1937 world,
      class_1297 entity,
      ProjectilePath projectilePath,
      int intValue,
      MovementSnapshot movementSnapshot,
      int intValue2,
      RotationLimit rotationLimit,
      boolean booleanValue
   ) {
      if (projectilePath != null && movementSnapshot != null) {
         ThreadLocalRandom.current().nextInt(12);
         if (rotationLimit != null) {
            class_243 vec3d = computeVec3dForMovementSnapshot2(movementSnapshot);
            class_243 vec3d2 = WindChargeSimulator.createVec3d();
            PearlCatchSolution pearlCatchSolution = null;
            int intValue3 = Math.min(projectilePath.computeInt(), intValue + intValue2);

            for (int intValue4 = intValue + 2; intValue4 <= intValue3; intValue4++) {
               ProjectileSegment projectileSegment = projectilePath.computeProjectileSegment(intValue4);
               if (projectileSegment != null) {
                  int intValue5 = intValue4 - intValue - 1;
                  class_243 vec3d3 = movementSnapshot.getSpawn2().method_1019(vec3d.method_1021(intValue5));
                  double doubleValue = 1.5 * intValue5;
                  double doubleValue54 = 0.0;
                  double doubleValue52 = computeDoubleForProjectileSegment2(projectileSegment, 0.0, vec3d2, vec3d3, doubleValue);
                  int intValue6 = 1;

                  while (true) {
                     double doubleValue53 = intValue6 / 16.0;
                     double doubleValue5 = computeDoubleForProjectileSegment2(projectileSegment, doubleValue53, vec3d2, vec3d3, doubleValue);
                     if (Math.signum(doubleValue5) != Math.signum(doubleValue52)) {
                        double doubleValue6 = computeDoubleForProjectileSegment(projectileSegment, doubleValue54, doubleValue53, vec3d2, vec3d3, doubleValue);
                        class_243 vec3d4 = add(projectileSegment, doubleValue6).method_1020(vec3d2).method_1020(vec3d3);

                        for (float[] floatArray : computeListForVec3d(vec3d4, rotationLimit)) {
                           pearlCatchSolution = computePearlCatchSolutionForPearlCatchSolution(
                              pearlCatchSolution,
                              computePearlCatchSolutionForWorld(
                                 world, entity, projectilePath, intValue, movementSnapshot, floatArray[0], floatArray[1], intValue2
                              ),
                              rotationLimit
                           );
                        }
                     }

                     doubleValue54 = doubleValue53;
                     doubleValue52 = doubleValue5;
                     if (++intValue6 > 16) {
                        break;
                     }
                  }
               }
            }

            return pearlCatchSolution != null && booleanValue
               ? computePearlCatchSolutionForWorld4(world, entity, projectilePath, intValue, movementSnapshot, pearlCatchSolution, intValue2, rotationLimit)
               : pearlCatchSolution;
         }
      }

      return null;
   }

   private static class_243 add(ProjectileSegment projectileSegment, double doubleValue) {
      return projectileSegment.getFrom2().method_1019(projectileSegment.getSweepEnd2().method_1020(projectileSegment.getFrom2()).method_1021(doubleValue));
   }

   private static class_243 computeVec3dForMovementSnapshot2(MovementSnapshot movementSnapshot) {
      double x = Vec3dAccess.getX(movementSnapshot.getMovement2());
      double y;
      if (movementSnapshot.getOnGround()) {
         y = 0.0;
      } else {
         y = Vec3dAccess.getY(movementSnapshot.getMovement2());
      }

      return new class_243(x, y, Vec3dAccess.getZ(movementSnapshot.getMovement2()));
   }

   public static PearlCatchSolution computePearlCatchSolutionForWorld3(
      class_1937 world,
      class_1297 entity,
      ProjectilePath projectilePath,
      int intValue,
      MovementSnapshot movementSnapshot,
      int intValue2,
      List list,
      RotationLimit rotationLimit
   ) {
      if (projectilePath != null) {
         ThreadLocalRandom.current().nextInt(15);
         if (movementSnapshot != null && list != null && !list.isEmpty()) {
            float[] floatArray = (float[])list.get(0);
            class_243 spawn2 = movementSnapshot.getSpawn2();
            int intValue3 = computeIntForWorld(
               world, entity, spawn2, computeVec3dForMovementSnapshot(floatArray[0], floatArray[1], movementSnapshot, null), intValue2
            );
            PearlCatchSolution pearlCatchSolution = null;

            for (float[] floatArray2 : list) {
               pearlCatchSolution = computePearlCatchSolutionForPearlCatchSolution(
                  pearlCatchSolution,
                  computePearlCatchSolutionForProjectilePath(
                     projectilePath,
                     intValue,
                     movementSnapshot,
                     floatArray2[0],
                     floatArray2[1],
                     computeVec3dForMovementSnapshot(floatArray2[0], floatArray2[1], movementSnapshot, null),
                     intValue3,
                     intValue2
                  ),
                  rotationLimit
               );
            }

            return pearlCatchSolution == null
               ? null
               : computePearlCatchSolutionForWorld(
                  world, entity, projectilePath, intValue, movementSnapshot, pearlCatchSolution.getYaw(), pearlCatchSolution.getPitch(), intValue2
               );
         }
      }

      return null;
   }

   private static PearlCatchSolution computePearlCatchSolutionForWorld4(
      class_1937 world,
      class_1297 entity,
      ProjectilePath projectilePath,
      int intValue,
      MovementSnapshot movementSnapshot,
      PearlCatchSolution pearlCatchSolution,
      int intValue2,
      RotationLimit rotationLimit
   ) {
      int intValue3 = computeIntForWorld(world, entity, movementSnapshot.getSpawn2(), pearlCatchSolution.getVelocity(), intValue2);
      PearlCatchSolution pearlCatchSolution2 = pearlCatchSolution;
      float[] floatArray = new float[]{0.2F, 0.05F};

      for (float floatValue : floatArray) {
         PearlCatchSolution pearlCatchSolution22 = pearlCatchSolution2;
         class_243 vec3d = ProjectileLaunchMath.computeVec3d(
               ProjectileLaunchMath.computeFloat2(pearlCatchSolution2.getYaw()), ProjectileLaunchMath.computeFloat(pearlCatchSolution2.getPitch())
            )
            .method_1029();
         class_243 vec3d2 = vec3d.method_1036(new class_243(0.0, 1.0, 0.0));
         if (vec3d2.method_1027() < 1.0E-12) {
            ThreadLocalRandom.current().nextInt(4);
            float floatValue2 = pearlCatchSolution2.getYaw() * (float) (Math.PI / 180.0);
            double doubleValue = Math.cos(floatValue2);
            vec3d2 = new class_243(doubleValue, 0.0, Math.sin(floatValue2));
         }

         vec3d2 = vec3d2.method_1029();
         class_243 vec3d3 = vec3d2.method_1036(vec3d).method_1029();
         byte byteValue;
         if (floatValue == 0.2F) {
            byteValue = 3;
         } else {
            byteValue = 2;
         }

         byte byteValue2 = byteValue;

         for (int intValue5 = -byteValue2; intValue5 <= byteValue2; intValue5++) {
            for (int intValue6 = -byteValue2; intValue6 <= byteValue2; intValue6++) {
               if (intValue5 == 0 && intValue6 == 0) {
                  ThreadLocalRandom.current().nextInt(11);
               } else {
                  class_243 vec3d4 = vec3d.method_1019(vec3d2.method_1021(Math.tan(Math.toRadians(intValue5 * floatValue))))
                     .method_1019(vec3d3.method_1021(Math.tan(Math.toRadians(intValue6 * floatValue))));
                  float[] floatArray3 = ProjectileLaunchMath.computeFloatArrayForVec3d2(vec3d4, pearlCatchSolution22.getYaw());
                  float floatValue3 = floatArray3[0];
                  floatArray3 = rotationLimit.computeFloatArray(floatValue3, floatArray3[1]);
                  float floatValue4 = floatArray3[0];
                  float floatValue5 = floatArray3[1];
                  float floatValue6 = floatArray3[0];
                  pearlCatchSolution2 = computePearlCatchSolutionForPearlCatchSolution(
                     pearlCatchSolution2,
                     computePearlCatchSolutionForProjectilePath(
                        projectilePath,
                        intValue,
                        movementSnapshot,
                        floatValue4,
                        floatValue5,
                        computeVec3dForMovementSnapshot(floatValue6, floatArray3[1], movementSnapshot, null),
                        intValue3,
                        intValue2
                     ),
                     rotationLimit
                  );
               }
            }
         }
      }

      if (pearlCatchSolution2 == pearlCatchSolution) {
         return pearlCatchSolution;
      }

      PearlCatchSolution pearlCatchSolution4 = computePearlCatchSolutionForWorld(
         world, entity, projectilePath, intValue, movementSnapshot, pearlCatchSolution2.getYaw(), pearlCatchSolution2.getPitch(), intValue2
      );
      PearlCatchSolution pearlCatchSolution3;
      if (pearlCatchSolution4 != null) {
         pearlCatchSolution3 = computePearlCatchSolutionForPearlCatchSolution(pearlCatchSolution, pearlCatchSolution4, rotationLimit);
      } else {
         ThreadLocalRandom.current().nextInt(4);
         pearlCatchSolution3 = pearlCatchSolution;
      }

      return pearlCatchSolution3;
   }

   static {
      double[] doubleArray = new double[]{-0.5, 0.0, 0.5};
      doubleArray3 = doubleArray;
      doubleArray = new double[]{0.28125, 0.4375, 0.28125};
      doubleArray2 = doubleArray;
   }
}
