package cc.mochi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1667;
import net.minecraft.class_1675;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_3960;

public final class ProjectilePhysics {
   static int computeIntForList(List list, class_2338 blockPos, double doubleValue, double doubleValue2) {
      return computeIntForList3(list, blockPos, doubleValue, doubleValue2, 0);
   }

   private static class_243 computeVec3dForWorld(class_1937 world, class_1297 entity, class_243 vec3d, class_243 vec3d2) {
      class_3965 collisionsIncludingWorldBorder = world.method_61717(new class_3959(vec3d, vec3d2, class_3960.field_17558, EntityTypeAccess.getNONE(), entity));
      return collisionsIncludingWorldBorder.method_17783() == class_240.field_1332 ? collisionsIncludingWorldBorder.method_17784() : vec3d2;
   }

   public static class_243 computeVec3dForVec3d(class_243 vec3d) {
      class_243 vec3d2 = vec3d.method_1021(0.99F);
      return vec3d2.method_1031(0.0, -0.05, 0.0);
   }

   public static ProjectileLanding computeProjectileLandingForWorld(class_1937 world, class_1297 entity, class_243 vec3d, class_243 vec3d2, int intValue) {
      return computeProjectileLandingForWorld3(world, entity, vec3d, vec3d2, intValue, objectValue -> returnFalse((class_1297)objectValue));
   }

   private ProjectilePhysics() {
   }

   private static class_243 computeVec3dForVec3d2(class_243 vec3d, class_243 vec3d2) {
      return vec3d2;
   }

   static int computeIntForList2(List list, class_2338 blockPos, double doubleValue, double doubleValue2, int intValue, BiFunction biFunction) {
      double doubleValue3 = doubleValue / 2.0;
      double y = blockPos.method_10264();
      double doubleValue4 = y + 0.0625;
      double doubleValue5 = blockPos.method_10263() + 0.5 - doubleValue3;
      double z = blockPos.method_10260();
      z = z + 0.5 - doubleValue3;
      double x = blockPos.method_10263();
      class_238 box = new class_238(
         doubleValue5, doubleValue4, z, x + 0.5 + doubleValue3, doubleValue4 + doubleValue2, blockPos.method_10260() + 0.5 + doubleValue3
      );

      for (int intValue2 = 1; intValue2 < list.size(); intValue2++) {
         class_243 vec3d = (class_243)list.get(intValue2 - 1);
         class_243 vec3d2 = (class_243)list.get(intValue2);
         int intValue3 = intValue + intValue2;
         int intValue4 = intValue3 - 1;
         float floatValue = intValue4 - 2;
         float floatValue2 = Math.max(0.0F, Math.min(0.3F, floatValue / 20.0F));
         if (box.method_992(vec3d, vec3d2).isPresent()) {
            return intValue2;
         }

         if (!(floatValue2 <= 0.0F)) {
            Optional optional = box.method_1014(floatValue2).method_992(vec3d, vec3d2);
            if (optional.isPresent()
               && box.method_992((class_243)optional.get(), (class_243)biFunction.apply((class_243)optional.get(), box.method_1005())).isPresent()) {
               return intValue2;
            }
         }
      }

      return -1;
   }

   private static boolean testPredicate(Predicate predicate, boolean booleanValue, class_1297 entity, class_1297 entity2) {
      if (!predicate.test(entity2) && entity2.method_49108()) {
         if (booleanValue) {
            ThreadLocalRandom.current().nextInt(11);
            return true;
         }

         if (!entity.method_5794(entity2)) {
            return true;
         }
      }

      return false;
   }

   public static ProjectileLanding computeProjectileLandingForWorld2(
      class_1937 world, class_1297 entity, class_243 vec3d, class_243 vec3d2, int intValue, Predicate predicate, int intValue2
   ) {
      class_1667 arrowEntity = new class_1667(class_1299.field_6122, world);
      arrowEntity.method_7432(entity);
      class_243 vec3d3 = vec3d;
      class_243 vec3d22 = vec3d2;
      class_238 boundingBox = entity.method_5829();
      byte byteValue;
      if (!boundingBox.method_1014(1.0).method_1006(vec3d)) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      int byteValue3 = byteValue;
      ArrayList arrayList = new ArrayList();
      arrayList.add(vec3d);
      boolean raining = world.method_8419();
      int intValue4 = 0;

      do {
         class_243 vec3d5 = vec3d3.method_1019(vec3d22);
         if (!world.method_22340(class_2338.method_49638(vec3d3)) || !world.method_22340(class_2338.method_49638(vec3d5))) {
            return null;
         }

         if (raining) {
            if (world.method_8520(class_2338.method_49638(vec3d3))) {
               return null;
            }

            double x = vec3d3.field_1352;
            double y = vec3d3.field_1351;
            if (world.method_8520(class_2338.method_49637(x, y + 0.5, vec3d3.field_1350))) {
               return null;
            }
         }

         int intValue5 = Math.max(1, (int)Math.ceil(vec3d22.method_1033() * 8.0));

         for (int intValue6 = 0; intValue6 <= intValue5; intValue6++) {
            class_2338 blockPos = class_2338.method_49638(vec3d3.method_35590(vec3d5, (double)intValue6 / intValue5));
            if (!world.method_22340(blockPos) || world.method_8316(blockPos).method_15767(EntityTypeAccess.getWATER())) {
               return null;
            }
         }

         arrowEntity.method_33574(vec3d3);
         arrowEntity.method_18799(vec3d22);
         arrowEntity.field_6012 = intValue + intValue4;
         byte byteValue2;
         if (!entity.method_5829().method_994(arrowEntity.method_5829().method_18804(vec3d22).method_1014(1.0))) {
            ThreadLocalRandom.current().nextInt(10);
            byteValue2 = 1;
         } else {
            byteValue2 = 0;
         }

         byteValue3 = byteValue2 + (byteValue3 & ~byteValue2);
         if (intValue4 < intValue2) {
            vec3d3 = vec3d5;
            arrayList.add(vec3d5);
            vec3d22 = computeVec3dForVec3d(vec3d22);
         } else {
            class_3965 collisionsIncludingWorldBorder = world.method_61717(
               new class_3959(vec3d3, vec3d5, EntityTypeAccess.getCOLLIDER(), EntityTypeAccess.getNONE(), arrowEntity)
            );
            class_243 vec3d4;
            if (collisionsIncludingWorldBorder.method_17783() == class_240.field_1332) {
               vec3d4 = collisionsIncludingWorldBorder.method_17784();
            } else {
               vec3d4 = vec3d5;
            }

            class_243 vec3d6 = vec3d4;
            boolean escapedOwner = byteValue3 != 0;
            Collection collection = class_1675.method_75210(
               world,
               arrowEntity,
               vec3d3,
               vec3d6,
               arrowEntity.method_5829().method_18804(vec3d22).method_1014(1.0),
               entity2 -> testPredicate(predicate, escapedOwner, entity, entity2),
               false
            );
            if (!collection.isEmpty()) {
               return null;
            }

            if (collisionsIncludingWorldBorder.method_17783() == EntityTypeAccess.getBLOCK()) {
               arrayList.add(collisionsIncludingWorldBorder.method_17784());
               return new ProjectileLanding(collisionsIncludingWorldBorder, List.copyOf(arrayList), intValue);
            }

            vec3d3 = vec3d5;
            arrayList.add(vec3d5);
            vec3d22 = computeVec3dForVec3d(vec3d22);
         }
      } while (++intValue4 < 80);

      return null;
   }

   public static ProjectileLanding computeProjectileLandingForWorld3(
      class_1937 world, class_1297 entity, class_243 vec3d, class_243 vec3d2, int intValue, Predicate predicate
   ) {
      return computeProjectileLandingForWorld2(world, entity, vec3d, vec3d2, intValue, predicate, 0);
   }

   public static ProjectileLanding computeProjectileLandingForWorld4(class_1937 world, class_1297 entity, class_243 vec3d, class_243 vec3d2) {
      return computeProjectileLandingForWorld(world, entity, vec3d, vec3d2, 0);
   }

   static int computeIntForList3(List list, class_2338 blockPos, double doubleValue, double doubleValue2, int intValue) {
      return computeIntForList2(
         list,
         blockPos,
         doubleValue,
         doubleValue2,
         intValue,
         (objectValue, objectValue2) -> computeVec3dForVec3d2((class_243)objectValue, (class_243)objectValue2)
      );
   }

   private static boolean returnFalse(class_1297 entity) {
      return false;
   }

   public static int computeIntForWorld(class_1937 world, class_1297 entity, ProjectileLanding projectileLanding, class_2338 blockPos) {
      return computeIntForList2(
         projectileLanding.getPath2(),
         blockPos,
         EntityTypeAccess.getTNT_MINECART().method_17685(),
         EntityTypeAccess.getTNT_MINECART().method_17686(),
         projectileLanding.getInitialAge(),
         (objectValue, objectValue2) -> computeVec3dForWorld(world, entity, (class_243)objectValue, (class_243)objectValue2)
      );
   }

   public static int computeIntForProjectileLanding(ProjectileLanding projectileLanding, class_2338 blockPos) {
      return computeIntForList3(
         projectileLanding.getPath2(),
         blockPos,
         class_1299.field_6053.method_17685(),
         EntityTypeAccess.getTNT_MINECART().method_17686(),
         projectileLanding.getInitialAge()
      );
   }

   public static int computeIntForList4(List list, class_2338 blockPos) {
      return computeIntForList3(list, blockPos, EntityTypeAccess.getTNT_MINECART().method_17685(), EntityTypeAccess.getTNT_MINECART().method_17686(), 0);
   }
}
