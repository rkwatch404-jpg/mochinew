package cc.mochi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3830;
import net.minecraft.class_3922;
import net.minecraft.class_2338.class_2339;

public final class WorldHazardView implements HazardView {
   private final class_1657 playerEntity;
   private final class_3726 shapeContext;
   private final class_1937 world;
   private final boolean booleanState;
   private final HazardPreferences hazardPreferences;
   private final Map<Long, Boolean> booleanByLong;
   private final Map<Long, BlockCollisionData> blockCollisionDataByLong = new HashMap<>();
   private final List<class_238> boxList;
   private final class_238 box;
   private final List<HazardVolume> hazardVolumeList = new ArrayList<>();

   @Override
   public double computeDoubleForBox2(class_238 box2) {
      double doubleValue = BoxAccess.getMinX(box2) + BoxAccess.getMaxX(box2);
      doubleValue *= 0.5;
      double minY = box2.field_1322;
      return state3(
            this.computeBlockCollisionDataForBlockPos(
               class_2338.method_49637(doubleValue, minY - 0.500001, (BoxAccess.getMinZ(box2) + BoxAccess.getMaxZ(box2)) * 0.5)
            )
         )
         .method_26204()
         .method_9499();
   }

   public static HazardPreferences getHazardPreferences(WorldHazardView worldHazardView) {
      return worldHazardView.hazardPreferences;
   }

   public static List<HazardVolume> getHazardVolumeList(WorldHazardView worldHazardView) {
      return worldHazardView.hazardVolumeList;
   }

   public static class_1657 getPlayerEntity(WorldHazardView worldHazardView) {
      return worldHazardView.playerEntity;
   }

   public static Map<Long, BlockCollisionData> getBlockCollisionDataByLong(WorldHazardView worldHazardView) {
      return worldHazardView.blockCollisionDataByLong;
   }

   public static boolean snow(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.snow();
   }

   public static List<class_238> getBoxList(WorldHazardView worldHazardView) {
      return worldHazardView.boxList;
   }

   private void updateStateForBlockPos(class_2338 blockPos, class_2680 blockState) {
      class_238 box2 = new class_238(blockPos);
      HazardKind hazardKind = null;
      if (getHazardPreferences(this).webs() && blockState.method_27852(class_2246.field_10343)) {
         hazardKind = HazardKind.COBWEB;
      } else if (lava(this.hazardPreferences) && !this.booleanState && blockState.method_26227().method_15767(class_3486.field_15518)) {
         hazardKind = HazardKind.LAVA;
         double x = blockPos.method_10263();
         double y = blockPos.method_10264();
         double z = blockPos.method_10260();
         double doubleValue = blockPos.method_10263() + 1;
         double doubleValue2 = blockPos.method_10264() + blockState.method_26227().method_15763(getWorld(this), blockPos);
         int z2 = blockPos.method_10260();
         box2 = new class_238(x, y, z, doubleValue, doubleValue2, z2 + 1);
      } else if (this.hazardPreferences.fire() && !this.booleanState) {
         if (blockState.method_27852(BoxAccess.getFIRE())) {
            hazardKind = HazardKind.FIRE;
         } else if (blockState.method_27852(BoxAccess.getSOUL_FIRE())) {
            hazardKind = HazardKind.SOUL_FIRE;
         } else if ((blockState.method_27852(class_2246.field_17350) || blockState.method_27852(class_2246.field_23860))
            && (Boolean)blockState.method_11654(class_3922.field_17352)) {
            hazardKind = blockState.method_27852(BoxAccess.getSOUL_CAMPFIRE()) ? HazardKind.SOUL_CAMPFIRE : HazardKind.CAMPFIRE;
            double x2 = blockPos.method_10263();
            double doubleValue3 = blockPos.method_10264() + 0.4;
            double z3 = blockPos.method_10260();
            int x3 = blockPos.method_10263();
            box2 = new class_238(x2, doubleValue3, z3, x3 + 1, blockPos.method_10264() + 0.46, blockPos.method_10260() + 1);
         }
      }

      if (hazardKind == null && contact(this.hazardPreferences)) {
         if (blockState.method_27852(class_2246.field_10092)
            && !this.booleanState
            && !getPlayerEntity(this).method_5715()
            && EnchantmentUtils.computeIntForItemStack(this.playerEntity.method_6118(class_1304.field_6166), class_1893.field_9122) == 0) {
            hazardKind = HazardKind.MAGMA;
            double x4 = blockPos.method_10263();
            double y2 = blockPos.method_10264();
            y2 += 0.99;
            double z4 = blockPos.method_10260();
            double doubleValue4 = blockPos.method_10263() + 1;
            double doubleValue5 = blockPos.method_10264() + 1.04;
            int z5 = blockPos.method_10260();
            box2 = new class_238(x4, y2, z4, doubleValue4, doubleValue5, z5 + 1);
         } else if (blockState.method_27852(BoxAccess.getCACTUS())) {
            ThreadLocalRandom.current().nextInt(17);
            hazardKind = HazardKind.CACTUS;
            box2 = box2.method_1009(-0.05, 0.0, -0.05);
         } else if (blockState.method_27852(BoxAccess.getSWEET_BERRY_BUSH()) && (Integer)blockState.method_11654(class_3830.field_17000) > 0) {
            hazardKind = HazardKind.BERRY_BUSH;
         } else if (blockState.method_27852(class_2246.field_10606)
            && !this.playerEntity.method_6059(BoxAccess.getWITHER())
            && this.world.method_8407() != BoxAccess.getPEACEFUL()) {
            hazardKind = HazardKind.WITHER_ROSE;
         } else if (blockState.method_27852(class_2246.field_28048)) {
            ThreadLocalRandom.current().nextInt(16);
            if (blockState.method_11654(BoxAccess.getVERTICAL_DIRECTION()) == class_2350.field_11036
               && blockState.method_11654(BoxAccess.getTHICKNESS()) == BoxAccess.getTIP()) {
               hazardKind = HazardKind.DRIPSTONE;
               box2 = blockState.method_26194(this.world, blockPos, this.shapeContext).method_1107().method_996(blockPos);
               ThreadLocalRandom.current().nextInt(12);
            }
         }
      }

      if (hazardKind == null
         && snow(getHazardPreferences(this))
         && blockState.method_27852(BoxAccess.getPOWDER_SNOW())
         && this.playerEntity.method_32316()
         && !getPlayerEntity(this).method_6118(BoxAccess.getFEET()).method_31574(class_1802.field_8370)) {
         hazardKind = HazardKind.POWDER_SNOW;
      }

      if (hazardKind != null) {
         getHazardVolumeList(this).add(new HazardVolume(hazardKind, box2, this.computeDoubleForHazardKind(hazardKind)));
      }
   }

   public static class_2680 state(BlockCollisionData blockCollisionData) {
      return blockCollisionData.state();
   }

   public static boolean lava(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.lava();
   }

   public static class_1937 getWorld(WorldHazardView worldHazardView) {
      return worldHazardView.world;
   }

   public static boolean falls(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.falls();
   }

   public static class_2680 state2(BlockCollisionData blockCollisionData) {
      return blockCollisionData.state();
   }

   @Override
   public double computeDoubleForBox(class_238 box2) {
      double velocityMultiplier = box2.field_1323 + BoxAccess.getMaxX(box2);
      double doubleValue = velocityMultiplier * 0.5;
      double doubleValue2 = (BoxAccess.getMinZ(box2) + box2.field_1324) * 0.5;
      class_2680 blockState = state(this.computeBlockCollisionDataForBlockPos(class_2338.method_49637(doubleValue, box2.field_1322, doubleValue2)));
      float velocityMultiplier2 = blockState.method_26204().method_23349();
      if (velocityMultiplier2 == 1.0F) {
         double minY6 = BoxAccess.getMinY(box2);
         velocityMultiplier = this.computeBlockCollisionDataForBlockPos(class_2338.method_49637(doubleValue, minY6 - 0.500001, doubleValue2))
            .state()
            .method_26204()
            .method_23349();
      } else {
         velocityMultiplier = velocityMultiplier2;
      }

      return velocityMultiplier;
   }

   private Boolean computeBoolean(long longValue, int intValue, Long objectValue) {
      return this.checkCondition(class_2338.method_10061(longValue), intValue, class_2338.method_10083(longValue));
   }

   public static boolean contact(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.contact();
   }

   @Override
   public List computeList() {
      return this.hazardVolumeList;
   }

   public static class_238 getBox(WorldHazardView worldHazardView) {
      return worldHazardView.box;
   }

   private BlockCollisionData computeBlockCollisionDataForBlockPos(class_2338 blockPos) {
      long longValue = blockPos.method_10063();
      BlockCollisionData blockCollisionData = getBlockCollisionDataByLong(this).get(longValue);
      if (blockCollisionData != null) {
         return blockCollisionData;
      }

      class_2338 blockPos2 = blockPos.method_10062();
      class_2680 blockState = getWorld(this).method_8320(blockPos2);
      ArrayList arrayList = new ArrayList();
      Iterator iterator = blockState.method_26194(this.world, blockPos2, getShapeContext(this)).method_1090().iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(8);
         class_238 box2 = (class_238)iterator.next();
         arrayList.add(box2.method_996(blockPos2));
      }

      BlockCollisionData blockCollisionData2 = new BlockCollisionData(blockState, arrayList);
      getBlockCollisionDataByLong(this).put(longValue, blockCollisionData2);
      this.updateStateForBlockPos(blockPos2, blockState);
      return blockCollisionData2;
   }

   @Override
   public boolean testBox2(class_238 box2) {
      if (!falls(this.hazardPreferences)) {
         return false;
      }

      int intValue = class_3532.method_15357(BoxAccess.getMinX(box2));
      double minY = box2.field_1322;
      int intValue2 = class_3532.method_15357(minY - 0.02);
      int intValue3 = class_3532.method_15357(BoxAccess.getMinZ(box2));
      int intValue4 = class_3532.method_15357(box2.field_1320 - 1.0E-7);
      double minY2 = BoxAccess.getMinY(box2);

      for (class_2338 blockPos : class_2338.method_10094(
         intValue, intValue2, intValue3, intValue4, class_3532.method_15357(minY2 + 0.1), class_3532.method_15357(BoxAccess.getMaxZ(box2) - 1.0E-7)
      )) {
         class_2680 blockState = this.computeBlockCollisionDataForBlockPos(blockPos).state();
         if (blockState.method_26227().method_15767(class_3486.field_15517)
            || blockState.method_27852(class_2246.field_10343)
            || blockState.method_27852(BoxAccess.getPOWDER_SNOW())
            || blockState.method_27852(class_2246.field_21211)
            || blockState.method_27852(class_2246.field_10030) && !this.playerEntity.method_5715()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean testBox(class_238 box2) {
      double minX5 = BoxAccess.getMinX(box2);
      int intValue = class_3532.method_15357(minX5 + 1.0E-5);
      int intValue2 = class_3532.method_15357(BoxAccess.getMinY(box2) + 1.0E-5);
      int intValue3 = class_3532.method_15357(BoxAccess.getMinZ(box2) + 1.0E-5);
      double maxX5 = BoxAccess.getMaxX(box2);
      int intValue4 = class_3532.method_15357(maxX5 - 1.0E-5);
      double maxY = box2.field_1325;
      int intValue5 = class_3532.method_15357(maxY - 1.0E-5);
      double maxZ2 = BoxAccess.getMaxZ(box2);
      Iterator iterator = class_2338.method_10094(intValue, intValue2, intValue3, intValue4, intValue5, class_3532.method_15357(maxZ2 - 1.0E-5)).iterator();

      class_2680 blockState;
      do {
         if (!iterator.hasNext()) {
            return true;
         }

         class_2338 blockPos = (class_2338)iterator.next();
         blockState = state2(this.computeBlockCollisionDataForBlockPos(blockPos));
         if (!blockState.method_26227().method_15769()
            || blockState.method_27852(BoxAccess.getCOBWEB())
            || blockState.method_27852(BoxAccess.getPOWDER_SNOW())
            || blockState.method_27852(class_2246.field_16999)
            || blockState.method_27852(class_2246.field_9983)) {
            break;
         }

         if (blockState.method_27852(class_2246.field_10597)) {
            ThreadLocalRandom.current().nextInt(17);
            break;
         }
      } while (!blockState.method_27852(class_2246.field_16492));

      return false;
   }

   @Override
   public class_243 computeVec3dForBox(class_238 box2, class_243 vec3d) {
      class_238 box3 = box2.method_18804(vec3d);
      class_238 box4 = box3.method_1014(0.002);
      if (!this.testBox3(box4)) {
         return BoxAccess.getZERO();
      }

      ArrayList arrayList = new ArrayList<>(getBoxList(this));

      for (class_2338 blockPos : class_2338.method_10094(
         class_3532.method_15357(BoxAccess.getMinX(box4)),
         class_3532.method_15357(BoxAccess.getMinY(box4)),
         class_3532.method_15357(box4.field_1321),
         class_3532.method_15357(BoxAccess.getMaxX(box4)),
         class_3532.method_15357(BoxAccess.getMaxY(box4)),
         class_3532.method_15357(box4.field_1324)
      )) {
         arrayList.addAll(collisions(this.computeBlockCollisionDataForBlockPos(blockPos)));
      }

      return KnockbackSimulator.computeVec3dForBox(box2, vec3d, arrayList);
   }

   @Override
   public boolean testBox4(class_238 box2, class_243 vec3d) {
      if (!voids(this.hazardPreferences)) {
         return false;
      }

      class_238 box3 = box2.method_18804(vec3d).method_1009(0.1, 0.0, 0.1);
      if (!this.testBox3(box3)) {
         return false;
      }

      int intValue = class_3532.method_15357(BoxAccess.getMinY(getPlayerEntity(this).method_5829()));
      int intValue2 = class_3532.method_15357(box3.field_1323);

      while (true) {
         double maxX6 = BoxAccess.getMaxX(box3);
         if (intValue2 > class_3532.method_15357(maxX6 - 1.0E-7)) {
            return true;
         }

         for (int intValue3 = class_3532.method_15357(BoxAccess.getMinZ(box3));
            intValue3 <= class_3532.method_15357(BoxAccess.getMaxZ(box3) - 1.0E-7);
            intValue3++
         ) {
            long longValue = class_2338.method_10064(intValue2, intValue, intValue3);
            boolean booleanValue = this.booleanByLong.computeIfAbsent(longValue, objectValue -> this.computeBoolean(longValue, intValue, objectValue));
            if (!booleanValue) {
               return false;
            }
         }

         intValue2++;
      }
   }

   public static class_3726 getShapeContext(WorldHazardView worldHazardView) {
      return worldHazardView.shapeContext;
   }

   @Override
   public boolean testBox3(class_238 box2) {
      if (!(BoxAccess.getMinX(box2) < getBox(this).field_1323)
         && !(BoxAccess.getMaxX(box2) > BoxAccess.getMaxX(getBox(this)))
         && !(BoxAccess.getMinZ(box2) < this.box.field_1321)
         && !(box2.field_1324 > BoxAccess.getMaxZ(getBox(this)))
         && !(box2.field_1325 > getBox(this).field_1325)
         && !(BoxAccess.getMinY(box2) < getBox(this).field_1322)) {
         int intValue = class_3532.method_15357(BoxAccess.getMinX(box2)) >> 4;

         while (true) {
            int intValue2 = class_3532.method_15357(box2.field_1320);
            if (intValue > intValue2 >> 4) {
               return getWorld(this).method_8621().method_11966(box2);
            }

            int intValue3 = class_3532.method_15357(box2.field_1321);
            intValue2 = 947692487;

            for (int intValue4 = intValue3 >> 4; intValue4 <= class_3532.method_15357(BoxAccess.getMaxZ(box2)) >> 4; intValue4++) {
               if (!getWorld(this).method_8393(intValue, intValue4)) {
                  return false;
               }
            }

            intValue++;
         }
      } else {
         return false;
      }
   }

   @Override
   public double computeDoubleForHazardKind(HazardKind hazardKind) {
      return KnockbackSimulator.computeDoubleForHazardKind(hazardKind, priority(this.hazardPreferences));
   }

   public static List<class_238> collisions(BlockCollisionData blockCollisionData) {
      return blockCollisionData.collisions();
   }

   private static boolean isCollidable(class_1657 playerEntity2, class_1297 entity) {
      return entity.method_30948(playerEntity2);
   }

   public static class_2680 state3(BlockCollisionData blockCollisionData) {
      return blockCollisionData.state();
   }

   public WorldHazardView(class_1937 world2, class_1657 playerEntity2, HazardPreferences hazardPreferences2, double doubleValue) {
      this.booleanByLong = new HashMap<>();
      this.boxList = new ArrayList<>();
      this.world = world2;
      this.playerEntity = playerEntity2;
      this.hazardPreferences = hazardPreferences2;
      this.shapeContext = class_3726.method_16195(playerEntity2);
      this.booleanState = playerEntity2.method_5753() || playerEntity2.method_6059(class_1294.field_5918);
      class_238 boundingBox = playerEntity2.method_5829();
      double doubleValue2 = boundingBox.field_1323 - 24.0;
      double doubleValue3 = world2.method_31607() - 1;
      double minZ = boundingBox.field_1321;
      minZ -= 24.0;
      double doubleValue4 = boundingBox.field_1320 + 24.0;
      double doubleValue5 = boundingBox.field_1325 + 6.0;
      double maxZ = boundingBox.field_1324;
      this.box = new class_238(doubleValue2, doubleValue3, minZ, doubleValue4, doubleValue5, maxZ + 24.0);

      for (class_1297 entity : world2.method_8333(playerEntity2, boundingBox.method_1014(24.0), entity2 -> isCollidable(playerEntity2, entity2))) {
         this.boxList.add(entity.method_5829());
      }

      int intValue = class_3532.method_15340((int)Math.ceil(doubleValue), 3, 10);
      class_2338 blockPos = class_2338.method_49638(playerEntity2.method_73189());

      for (int intValue2 = blockPos.method_10263() - intValue; intValue2 <= blockPos.method_10263() + intValue; intValue2++) {
         for (int intValue3 = blockPos.method_10260() - intValue; intValue3 <= blockPos.method_10260() + intValue; intValue3++) {
            if (world2.method_8393(intValue2 >> 4, intValue3 >> 4)) {
               for (int intValue4 = Math.max(world2.method_31607(), blockPos.method_10264() - 4); intValue4 <= blockPos.method_10264() + 3; intValue4++) {
                  this.computeBlockCollisionDataForBlockPos(new class_2338(intValue2, intValue4, intValue3));
               }
            }
         }
      }
   }

   public static String priority(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.priority();
   }

   private boolean checkCondition(int intValue, int intValue2, int intValue3) {
      int intValue4 = intValue >> 4;
      if (!this.world.method_8393(intValue4, intValue3 >> 4)) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(11);
      class_2339 mutable = new class_2339();
      int intValue22 = intValue2;

      while (true) {
         if (intValue22 < this.world.method_31607()) {
            ThreadLocalRandom.current().nextInt(8);
            return true;
         }

         mutable.method_10103(intValue, intValue22, intValue3);
         class_2680 blockState = getWorld(this).method_8320(mutable);
         if (!blockState.method_26215()) {
            if (!blockState.method_26194(getWorld(this), mutable, this.shapeContext).method_1110()) {
               break;
            }

            ThreadLocalRandom.current().nextInt(11);
            if (!blockState.method_26227().method_15769()
               || blockState.method_27852(class_2246.field_10343)
               || blockState.method_27852(class_2246.field_27879)
               || blockState.method_27852(BoxAccess.getLADDER())
               || blockState.method_27852(class_2246.field_10597)
               || blockState.method_27852(class_2246.field_16492)) {
               break;
            }
         }

         intValue22--;
      }

      return false;
   }

   public static boolean voids(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.voids();
   }
}
