package cc.mochi262;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_9236;
import net.minecraft.class_3959.class_3960;

public final class WindChargeSimulator {
   private int counter;
   private final class_1297 entity;
   private boolean booleanState;
   private boolean booleanState2;
   private class_243 vec3d;
   private class_243 vec3d2;
   private final class_1937 world;

   public WindChargeSegment computeWindChargeSegment() {
      if (this.booleanState) {
         return null;
      }

      this.counter++;
      if (getWorld(this) != null) {
         double y = getVec3d(this).field_1351;
         int topYInclusive = getWorld(this).method_31600();
         if (y >= topYInclusive + 31) {
            setBooleanState(this, true);
            return new WindChargeSegment(getCounter(this), this.vec3d, getVec3d(this), null, true);
         }

         ThreadLocalRandom.current().nextInt(7);
      }

      class_243 vec3d22 = getVec3d2(this);
      class_243 vec3d3 = getVec3d2(this).method_1029();
      vec3d22 = vec3d22.method_1019(vec3d3.method_1021(0.0));
      setVec3d2(this, vec3d22.method_1021(1.0));
      class_243 vec3d4 = getVec3d(this);
      class_243 pos = vec3d4.method_1019(this.vec3d2);
      class_239 hitResult = null;
      if (this.world != null) {
         class_3965 collisionsIncludingWorldBorder = getWorld(this)
            .method_61717(new class_3959(vec3d4, pos, class_3960.field_17558, ProjectileCollisionAccess.getNONE(), class_3726.method_16194()));
         if (collisionsIncludingWorldBorder.method_17783() != ProjectileCollisionAccess.getMISS()) {
            pos = collisionsIncludingWorldBorder.method_17784();
            hitResult = collisionsIncludingWorldBorder;
         }

         class_3966 entityHitResult = this.computeEntityHitResultForVec3d(vec3d4, pos, ProjectileLaunchMath.max(getCounter(this)));
         if (entityHitResult != null) {
            hitResult = entityHitResult;
         }
      }

      this.vec3d = hitResult != null ? hitResult.method_17784() : vec3d4.method_1019(this.vec3d2);
      if (!this.booleanState2) {
         this.booleanState2 = this.checkCondition();
      }

      if (hitResult != null) {
         setBooleanState(this, true);
      }

      return new WindChargeSegment(getCounter(this), vec3d4, pos, hitResult, false);
   }

   public static int getCounter(WindChargeSimulator windChargeSimulator) {
      return windChargeSimulator.counter;
   }

   public static class_1937 getWorld(WindChargeSimulator windChargeSimulator) {
      return windChargeSimulator.world;
   }

   public List computeList(int intValue) {
      ArrayList arrayList = new ArrayList(Math.max(0, intValue));

      for (int intValue2 = 0; intValue2 < intValue && !getBooleanState3(this); intValue2++) {
         WindChargeSegment windChargeSegment = this.computeWindChargeSegment();
         if (windChargeSegment == null) {
            break;
         }

         arrayList.add(windChargeSegment);
      }

      return arrayList;
   }

   public static class_243 getVec3d(WindChargeSimulator windChargeSimulator) {
      return windChargeSimulator.vec3d;
   }

   public WindChargeSimulator(class_1937 world2, class_1297 entity2, class_243 vec3d3, class_243 vec3d22) {
      this.world = world2;
      this.entity = entity2;
      this.vec3d = vec3d3;
      this.vec3d2 = vec3d22;
   }

   public int getCounter42() {
      return getCounter(this);
   }

   public static class_1297 getEntity(WindChargeSimulator windChargeSimulator) {
      return windChargeSimulator.entity;
   }

   private class_3966 computeEntityHitResultForVec3d(class_243 vec3d3, class_243 vec3d4, float floatValue) {
      class_238 box = computeBoxForVec3d(vec3d3).method_18804(getVec3d2(this)).method_1014(1.0);
      class_1297 entity42 = null;
      class_243 vec3d5 = null;
      double doubleValue22 = Double.MAX_VALUE;

      for (class_1297 entity4 : this.world.method_8333(null, box, entity3 -> this.testEntity(entity3))) {
         Optional optional = entity4.method_5829().method_1014(floatValue).method_992(vec3d3, vec3d4);
         if (!optional.isEmpty()) {
            double doubleValue2 = vec3d3.method_1025((class_243)optional.get());
            if (doubleValue2 < doubleValue22) {
               entity42 = entity4;
               vec3d5 = (class_243)optional.get();
               doubleValue22 = doubleValue2;
            }
         }
      }

      return entity42 == null ? null : new class_3966(entity42, vec3d5);
   }

   private static boolean intersects(class_238 box, class_1297 entity2) {
      return box.method_994(entity2.method_5829());
   }

   private boolean checkCondition() {
      if (this.entity == null) {
         return true;
      }

      class_238 box = computeBoxForVec3d(this.vec3d).method_18804(this.vec3d2).method_1014(1.0);
      return this.entity.method_5668().method_24204().filter(ProjectileCollisionAccess.getCAN_HIT()).noneMatch(entity2 -> intersects(box, entity2));
   }

   public static class_243 createVec3d() {
      return new class_243(0.0, 0.006249994F, 0.0);
   }

   public boolean getBooleanState() {
      return this.booleanState;
   }

   public static class_243 getVec3d2(WindChargeSimulator windChargeSimulator) {
      return windChargeSimulator.vec3d2;
   }

   public static boolean getBooleanState2(WindChargeSimulator windChargeSimulator) {
      return windChargeSimulator.booleanState2;
   }

   public class_243 getVec3d52() {
      return getVec3d(this);
   }

   public static class_238 computeBoxForVec3d(class_243 vec3d3) {
      double doubleValue = ProjectileCollisionAccess.getY(vec3d3) - 0.15F;
      return new class_238(
         vec3d3.field_1352 - 0.15625,
         doubleValue,
         vec3d3.field_1350 - 0.15625,
         ProjectileCollisionAccess.getX(vec3d3) + 0.15625,
         doubleValue + 0.3125,
         ProjectileCollisionAccess.getZ(vec3d3) + 0.15625
      );
   }

   public static void setBooleanState(WindChargeSimulator windChargeSimulator, boolean booleanState3) {
      windChargeSimulator.booleanState = booleanState3;
   }

   private boolean testEntity(class_1297 entity2) {
      if (entity2 instanceof class_9236 || entity2.method_5864() == class_1299.field_6110) {
         return false;
      } else {
         return !entity2.method_49108() || ProjectileCollisionAccess.getNoClip(entity2)
            ? false
            : getEntity(this) == null || getBooleanState2(this) || !getEntity(this).method_5794(entity2);
      }
   }

   public class_243 getVec3d23() {
      return this.vec3d2;
   }

   public static boolean getBooleanState3(WindChargeSimulator windChargeSimulator) {
      return windChargeSimulator.booleanState;
   }

   public static void setVec3d2(WindChargeSimulator windChargeSimulator, class_243 vec3d22) {
      windChargeSimulator.vec3d2 = vec3d22;
   }
}
