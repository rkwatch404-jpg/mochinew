package cc.mochi262;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;

public final class ProjectileSimulator {
   private final class_1297 entity;
   private final int intState;
   private class_243 vec3d;
   private boolean booleanState;
   private final class_1937 world;
   private boolean booleanState2;
   private final class_243 vec3d2;
   private final class_1297 entity2;
   private int intState2;
   private boolean booleanState3;
   private class_243 vec3d3;

   public static class_1297 getEntity2(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.entity2;
   }

   public static boolean getBooleanState(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.booleanState;
   }

   public static void setIntState2(ProjectileSimulator projectileSimulator, int intState22) {
      projectileSimulator.intState2 = intState22;
   }

   public static class_1937 getWorld(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.world;
   }

   public static ProjectileSimulator computeProjectileSimulatorForWorld(
      class_1937 world2, class_1657 playerEntity, float floatValue, float floatValue2, class_243 vec3d4, class_243 vec3d5
   ) {
      class_243 vec3d6 = ProjectileLaunchMath.computeVec3dForVec3d(
         ProjectileLaunchMath.computeFloat2(floatValue), ProjectileLaunchMath.computeFloat(floatValue2), 1.5F, vec3d5, vec3d4, playerEntity.method_24828()
      );
      class_243 vec3d7 = ProjectileLaunchMath.computeVec3dForVec3d2(playerEntity.method_73189(), playerEntity.method_23320() - playerEntity.method_23318());
      return new ProjectileSimulator(world2, playerEntity, null, vec3d7, vec3d6, 0, false, false);
   }

   private boolean checkCondition() {
      if (getEntity(this) == null) {
         return true;
      }

      class_238 box = computeBoxForVec3d(this.vec3d).method_18804(this.vec3d3);
      class_238 box2 = box.method_1014(1.0);
      return this.entity.method_5668().method_24204().filter(class_1301.field_52443).noneMatch(entity3 -> intersects(box2, entity3));
   }

   private static boolean intersects(class_238 box, class_1297 entity3) {
      return box.method_994(entity3.method_5829());
   }

   public static void setVec3d3(ProjectileSimulator projectileSimulator, class_243 vec3d32) {
      projectileSimulator.vec3d3 = vec3d32;
   }

   public static ProjectileSimulator computeProjectileSimulatorForWorld2(
      class_1937 world2, class_1297 entity3, class_1297 entity4, class_243 vec3d4, class_243 vec3d5, int intValue, boolean booleanValue
   ) {
      byte byteValue;
      if (intValue > 0 && ProjectileLaunchMath.testWorld(world2, computeBoxForVec3d(vec3d4))) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      byte byteValue2 = byteValue;
      return new ProjectileSimulator(world2, entity3, entity4, vec3d4, vec3d5, intValue, byteValue2 != 0, booleanValue);
   }

   public static boolean getBooleanState22(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.booleanState2;
   }

   public static int getIntState2(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.intState2;
   }

   private boolean testEntity(class_1297 entity3) {
      if (entity3 != this.entity2) {
         if (entity3.method_49108()) {
            if (this.entity != null && !getBooleanState(this) && this.entity.method_5794(entity3)) {
               return false;
            }

            return true;
         }

         ThreadLocalRandom.current().nextInt(10);
      }

      return false;
   }

   public static class_243 getVec3d(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.vec3d;
   }

   public ProjectileSegment computeProjectileSegment() {
      if (getBooleanState22(this)) {
         ThreadLocalRandom.current().nextInt(12);
         return null;
      }

      setIntState2(this, this.intState2 + 1);
      class_243 vec3d32 = this.vec3d3;
      this.vec3d3 = vec3d32.method_1031(0.0, -0.03, 0.0);
      setVec3d3(this, this.vec3d3.method_1021(getBooleanState3(this) ? 0.8F : 0.99F));
      class_243 vec3d22 = getVec3d(this);
      class_243 pos = vec3d22.method_1019(getVec3d3(this));
      class_239 hitResult = null;
      if (this.world != null) {
         class_3965 collisionsIncludingWorldBorder = this.world
            .method_61717(
               new class_3959(
                  vec3d22,
                  pos,
                  Vec3dAccess5.getCOLLIDER(),
                  Vec3dAccess5.getNONE(),
                  this.entity2 != null ? class_3726.method_16195(getEntity2(this)) : class_3726.method_16194()
               )
            );
         if (collisionsIncludingWorldBorder.method_17783() != Vec3dAccess5.getMISS()) {
            pos = collisionsIncludingWorldBorder.method_17784();
            hitResult = collisionsIncludingWorldBorder;
         }
      }

      float floatValue = ProjectileLaunchMath.max(this.intState2);
      class_3966 entityHitResult;
      if (this.world == null) {
         ThreadLocalRandom.current().nextInt(3);
         entityHitResult = null;
      } else {
         entityHitResult = this.computeEntityHitResultForVec3d(vec3d22, pos, floatValue);
      }

      class_3966 entityHitResult2 = entityHitResult;
      if (entityHitResult2 != null) {
         hitResult = entityHitResult2;
      }

      this.vec3d = hitResult != null ? hitResult.method_17784() : vec3d22.method_1019(getVec3d3(this));
      if (!getBooleanState(this)) {
         setBooleanState(this, this.checkCondition());
      }

      setBooleanState3(this, ProjectileLaunchMath.testWorld(getWorld(this), computeBoxForVec3d(getVec3d(this))));
      if (hitResult != null) {
         this.booleanState2 = true;
      }

      return new ProjectileSegment(getIntState2(this), vec3d22, pos, this.vec3d3, floatValue, hitResult, this.booleanState);
   }

   public ProjectilePath computeProjectilePath(int intValue) {
      ArrayList arrayList = new ArrayList(Math.max(0, intValue));

      for (int intValue2 = 0; intValue2 < intValue && !this.booleanState2; intValue2++) {
         ThreadLocalRandom.current().nextInt(10);
         ProjectileSegment projectileSegment = this.computeProjectileSegment();
         if (projectileSegment == null) {
            break;
         }

         arrayList.add(projectileSegment);
      }

      return new ProjectilePath(this.intState, this.vec3d2, List.copyOf(arrayList));
   }

   public static void setBooleanState3(ProjectileSimulator projectileSimulator, boolean booleanState32) {
      projectileSimulator.booleanState3 = booleanState32;
   }

   public static boolean getBooleanState3(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.booleanState3;
   }

   public static class_238 computeBoxForVec3d(class_243 vec3d4) {
      double doubleValue = vec3d4.field_1352 - 0.125;
      double y = Vec3dAccess5.getY(vec3d4);
      double doubleValue2 = vec3d4.field_1350 - 0.125;
      double doubleValue3 = Vec3dAccess5.getX(vec3d4) + 0.125;
      double y2 = vec3d4.field_1351;
      return new class_238(doubleValue, y, doubleValue2, doubleValue3, y2 + 0.25, Vec3dAccess5.getZ(vec3d4) + 0.125);
   }

   public static class_243 getVec3d3(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.vec3d3;
   }

   public static class_1297 getEntity(ProjectileSimulator projectileSimulator) {
      return projectileSimulator.entity;
   }

   private ProjectileSimulator(
      class_1937 world2,
      class_1297 entity3,
      class_1297 entity22,
      class_243 vec3d4,
      class_243 vec3d32,
      int intValue,
      boolean booleanState32,
      boolean booleanState4
   ) {
      this.world = world2;
      this.entity = entity3;
      this.entity2 = entity22;
      this.intState = intValue;
      this.vec3d2 = vec3d4;
      this.vec3d = vec3d4;
      this.vec3d3 = vec3d32;
      this.intState2 = intValue;
      this.booleanState3 = booleanState32;
      this.booleanState = booleanState4;
   }

   public static ProjectileSimulator computeProjectileSimulatorForWorld3(
      class_1937 world2, class_1297 entity3, class_1297 entity4, int intValue, boolean booleanValue
   ) {
      byte byteValue;
      if (intValue > 0 && ProjectileLaunchMath.testWorld(world2, computeBoxForVec3d(entity4.method_73189()))) {
         byteValue = 1;
         ThreadLocalRandom.current().nextInt(4);
      } else {
         byteValue = 0;
      }

      byte byteValue2 = byteValue;
      return new ProjectileSimulator(world2, entity3, entity4, entity4.method_73189(), entity4.method_18798(), intValue, byteValue2 != 0, booleanValue);
   }

   private class_3966 computeEntityHitResultForVec3d(class_243 vec3d4, class_243 vec3d5, float floatValue) {
      class_238 box = computeBoxForVec3d(vec3d4).method_18804(this.vec3d3).method_1014(1.0);
      class_1297 entity52 = null;
      class_243 vec3d6 = null;
      double maxValue = Double.MAX_VALUE;

      for (class_1297 entity5 : getWorld(this).method_8333(getEntity2(this), box, entity4 -> this.testEntity(entity4))) {
         Optional optional = entity5.method_5829().method_1014(floatValue).method_992(vec3d4, vec3d5);
         if (!optional.isEmpty()) {
            double doubleValue = vec3d4.method_1025((class_243)optional.get());
            if (doubleValue < maxValue) {
               entity52 = entity5;
               vec3d6 = (class_243)optional.get();
               maxValue = doubleValue;
            }
         }
      }

      class_3966 entityHitResult;
      if (entity52 == null) {
         entityHitResult = null;
      } else {
         ThreadLocalRandom.current().nextInt(13);
         entityHitResult = new class_3966(entity52, vec3d6);
      }

      return entityHitResult;
   }

   public static void setBooleanState(ProjectileSimulator projectileSimulator, boolean booleanState4) {
      projectileSimulator.booleanState = booleanState4;
   }

   public static ProjectileSimulator createProjectileSimulator(class_243 vec3d4, class_243 vec3d5, int intValue) {
      return new ProjectileSimulator(null, null, null, vec3d4, vec3d5, intValue, false, true);
   }
}
