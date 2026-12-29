package cc.mochi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.core.BlockPos.MutableBlockPos;

public final class WorldHazardView implements HazardView {
   private final Player playerEntity;
   private final CollisionContext shapeContext;
   private final Level world;
   private final boolean booleanState;
   private final HazardPreferences hazardPreferences;
   private final Map<Long, Boolean> booleanByLong;
   private final Map<Long, BlockCollisionData> blockCollisionDataByLong = new HashMap<>();
   private final List<AABB> boxList;
   private final AABB box;
   private final List<HazardVolume> hazardVolumeList = new ArrayList<>();

   @Override
   public double computeDoubleForBox2(AABB box2) {
      double doubleValue = BoxAccess.getMinX(box2) + BoxAccess.getMaxX(box2);
      doubleValue *= 0.5;
      double minY = box2.minY;
      return state3(
            this.computeBlockCollisionDataForBlockPos(
               BlockPos.lambda$static$0(doubleValue, minY - 0.500001, (BoxAccess.getMinZ(box2) + BoxAccess.getMaxZ(box2)) * 0.5)
            )
         )
         .lambda$static$0()
         .getFriction();
   }

   public static HazardPreferences getHazardPreferences(WorldHazardView worldHazardView) {
      return worldHazardView.hazardPreferences;
   }

   public static List<HazardVolume> getHazardVolumeList(WorldHazardView worldHazardView) {
      return worldHazardView.hazardVolumeList;
   }

   public static Player getPlayerEntity(WorldHazardView worldHazardView) {
      return worldHazardView.playerEntity;
   }

   public static Map<Long, BlockCollisionData> getBlockCollisionDataByLong(WorldHazardView worldHazardView) {
      return worldHazardView.blockCollisionDataByLong;
   }

   public static boolean snow(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.snow();
   }

   public static List<AABB> getBoxList(WorldHazardView worldHazardView) {
      return worldHazardView.boxList;
   }

   private void updateStateForBlockPos(BlockPos blockPos, BlockState blockState) {
      AABB box2 = new AABB(blockPos);
      HazardKind hazardKind = null;
      if (getHazardPreferences(this).webs() && blockState.lambda$static$1(Blocks.COBWEB)) {
         hazardKind = HazardKind.COBWEB;
      } else if (lava(this.hazardPreferences) && !this.booleanState && blockState.getFluidState().entityInside(FluidTags.LAVA)) {
         hazardKind = HazardKind.LAVA;
         double x = blockPos.setX();
         double y = blockPos.getY();
         double z = blockPos.getZ();
         double doubleValue = blockPos.setX() + 1;
         double doubleValue2 = blockPos.getY() + blockState.getFluidState().entityInside(getWorld(this), blockPos);
         int z2 = blockPos.getZ();
         box2 = new AABB(x, y, z, doubleValue, doubleValue2, z2 + 1);
      } else if (this.hazardPreferences.fire() && !this.booleanState) {
         if (blockState.lambda$static$1(BoxAccess.getFIRE())) {
            hazardKind = HazardKind.FIRE;
         } else if (blockState.lambda$static$1(BoxAccess.getSOUL_FIRE())) {
            hazardKind = HazardKind.SOUL_FIRE;
         } else if ((blockState.lambda$static$1(Blocks.CAMPFIRE) || blockState.lambda$static$1(Blocks.SOUL_CAMPFIRE))
            && (Boolean)blockState.trySetValue(CampfireBlock.LIT)) {
            hazardKind = blockState.lambda$static$1(BoxAccess.getSOUL_CAMPFIRE()) ? HazardKind.SOUL_CAMPFIRE : HazardKind.CAMPFIRE;
            double x2 = blockPos.setX();
            double doubleValue3 = blockPos.getY() + 0.4;
            double z3 = blockPos.getZ();
            int x3 = blockPos.setX();
            box2 = new AABB(x2, doubleValue3, z3, x3 + 1, blockPos.getY() + 0.46, blockPos.getZ() + 1);
         }
      }

      if (hazardKind == null && contact(this.hazardPreferences)) {
         if (blockState.lambda$static$1(Blocks.MAGMA_BLOCK)
            && !this.booleanState
            && !getPlayerEntity(this).isShiftKeyDown()
            && EnchantmentUtils.computeIntForItemStack(this.playerEntity.resolveSlot(EquipmentSlot.FEET), Enchantments.FROST_WALKER) == 0) {
            hazardKind = HazardKind.MAGMA;
            double x4 = blockPos.setX();
            double y2 = blockPos.getY();
            y2 += 0.99;
            double z4 = blockPos.getZ();
            double doubleValue4 = blockPos.setX() + 1;
            double doubleValue5 = blockPos.getY() + 1.04;
            int z5 = blockPos.getZ();
            box2 = new AABB(x4, y2, z4, doubleValue4, doubleValue5, z5 + 1);
         } else if (blockState.lambda$static$1(BoxAccess.getCACTUS())) {
            ThreadLocalRandom.current().nextInt(17);
            hazardKind = HazardKind.CACTUS;
            box2 = box2.getYsize(-0.05, 0.0, -0.05);
         } else if (blockState.lambda$static$1(BoxAccess.getSWEET_BERRY_BUSH()) && (Integer)blockState.trySetValue(SweetBerryBushBlock.AGE) > 0) {
            hazardKind = HazardKind.BERRY_BUSH;
         } else if (blockState.lambda$static$1(Blocks.WITHER_ROSE)
            && !this.playerEntity.lambda$readAdditionalSaveData$5(BoxAccess.getWITHER())
            && this.world.getDifficulty() != BoxAccess.getPEACEFUL()) {
            hazardKind = HazardKind.WITHER_ROSE;
         } else if (blockState.lambda$static$1(Blocks.POINTED_DRIPSTONE)) {
            ThreadLocalRandom.current().nextInt(16);
            if (blockState.trySetValue(BoxAccess.getVERTICAL_DIRECTION()) == Direction.UP
               && blockState.trySetValue(BoxAccess.getTHICKNESS()) == BoxAccess.getTIP()) {
               hazardKind = HazardKind.DRIPSTONE;
               box2 = blockState.lambda$static$0(this.world, blockPos, this.shapeContext).lambda$optimize$0().ofSize(blockPos);
               ThreadLocalRandom.current().nextInt(12);
            }
         }
      }

      if (hazardKind == null
         && snow(getHazardPreferences(this))
         && blockState.lambda$static$1(BoxAccess.getPOWDER_SNOW())
         && this.playerEntity.canFreeze()
         && !getPlayerEntity(this).resolveSlot(BoxAccess.getFEET()).lambda$static$2(Items.LEATHER_BOOTS)) {
         hazardKind = HazardKind.POWDER_SNOW;
      }

      if (hazardKind != null) {
         getHazardVolumeList(this).add(new HazardVolume(hazardKind, box2, this.computeDoubleForHazardKind(hazardKind)));
      }
   }

   public static BlockState state(BlockCollisionData blockCollisionData) {
      return blockCollisionData.state();
   }

   public static boolean lava(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.lava();
   }

   public static Level getWorld(WorldHazardView worldHazardView) {
      return worldHazardView.world;
   }

   public static boolean falls(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.falls();
   }

   public static BlockState state2(BlockCollisionData blockCollisionData) {
      return blockCollisionData.state();
   }

   @Override
   public double computeDoubleForBox(AABB box2) {
      double velocityMultiplier = box2.minX + BoxAccess.getMaxX(box2);
      double doubleValue = velocityMultiplier * 0.5;
      double doubleValue2 = (BoxAccess.getMinZ(box2) + box2.maxZ) * 0.5;
      BlockState blockState = state(this.computeBlockCollisionDataForBlockPos(BlockPos.lambda$static$0(doubleValue, box2.minY, doubleValue2)));
      float velocityMultiplier2 = blockState.lambda$static$0().getSpeedFactor();
      if (velocityMultiplier2 == 1.0F) {
         double minY6 = BoxAccess.getMinY(box2);
         velocityMultiplier = this.computeBlockCollisionDataForBlockPos(BlockPos.lambda$static$0(doubleValue, minY6 - 0.500001, doubleValue2))
            .state()
            .lambda$static$0()
            .getSpeedFactor();
      } else {
         velocityMultiplier = velocityMultiplier2;
      }

      return velocityMultiplier;
   }

   private Boolean computeBoolean(long longValue, int intValue, Long objectValue) {
      return this.checkCondition(BlockPos.lambda$static$0(longValue), intValue, BlockPos.lambda$betweenClosed$5(longValue));
   }

   public static boolean contact(HazardPreferences hazardPreferences2) {
      return hazardPreferences2.contact();
   }

   @Override
   public List computeList() {
      return this.hazardVolumeList;
   }

   public static AABB getBox(WorldHazardView worldHazardView) {
      return worldHazardView.box;
   }

   private BlockCollisionData computeBlockCollisionDataForBlockPos(BlockPos blockPos) {
      long longValue = blockPos.lambda$static$0();
      BlockCollisionData blockCollisionData = getBlockCollisionDataByLong(this).get(longValue);
      if (blockCollisionData != null) {
         return blockCollisionData;
      }

      BlockPos blockPos2 = blockPos.west();
      BlockState blockState = getWorld(this).getBlockState(blockPos2);
      ArrayList arrayList = new ArrayList();
      Iterator iterator = blockState.lambda$static$0(this.world, blockPos2, getShapeContext(this)).toAabbs().iterator();

      while (iterator.hasNext()) {
         ThreadLocalRandom.current().nextInt(8);
         AABB box2 = (AABB)iterator.next();
         arrayList.add(box2.ofSize(blockPos2));
      }

      BlockCollisionData blockCollisionData2 = new BlockCollisionData(blockState, arrayList);
      getBlockCollisionDataByLong(this).put(longValue, blockCollisionData2);
      this.updateStateForBlockPos(blockPos2, blockState);
      return blockCollisionData2;
   }

   @Override
   public boolean testBox2(AABB box2) {
      if (!falls(this.hazardPreferences)) {
         return false;
      }

      int intValue = Mth.lambda$outFromOrigin$1(BoxAccess.getMinX(box2));
      double minY = box2.minY;
      int intValue2 = Mth.lambda$outFromOrigin$1(minY - 0.02);
      int intValue3 = Mth.lambda$outFromOrigin$1(BoxAccess.getMinZ(box2));
      int intValue4 = Mth.lambda$outFromOrigin$1(box2.maxX - 1.0E-7);
      double minY2 = BoxAccess.getMinY(box2);

      for (BlockPos blockPos : BlockPos.lambda$static$2(
         intValue, intValue2, intValue3, intValue4, Mth.lambda$outFromOrigin$1(minY2 + 0.1), Mth.lambda$outFromOrigin$1(BoxAccess.getMaxZ(box2) - 1.0E-7)
      )) {
         BlockState blockState = this.computeBlockCollisionDataForBlockPos(blockPos).state();
         if (blockState.getFluidState().entityInside(FluidTags.WATER)
            || blockState.lambda$static$1(Blocks.COBWEB)
            || blockState.lambda$static$1(BoxAccess.getPOWDER_SNOW())
            || blockState.lambda$static$1(Blocks.HONEY_BLOCK)
            || blockState.lambda$static$1(Blocks.SLIME_BLOCK) && !this.playerEntity.isShiftKeyDown()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public boolean testBox(AABB box2) {
      double minX5 = BoxAccess.getMinX(box2);
      int intValue = Mth.lambda$outFromOrigin$1(minX5 + 1.0E-5);
      int intValue2 = Mth.lambda$outFromOrigin$1(BoxAccess.getMinY(box2) + 1.0E-5);
      int intValue3 = Mth.lambda$outFromOrigin$1(BoxAccess.getMinZ(box2) + 1.0E-5);
      double maxX5 = BoxAccess.getMaxX(box2);
      int intValue4 = Mth.lambda$outFromOrigin$1(maxX5 - 1.0E-5);
      double maxY = box2.maxY;
      int intValue5 = Mth.lambda$outFromOrigin$1(maxY - 1.0E-5);
      double maxZ2 = BoxAccess.getMaxZ(box2);
      Iterator iterator = BlockPos.lambda$static$2(intValue, intValue2, intValue3, intValue4, intValue5, Mth.lambda$outFromOrigin$1(maxZ2 - 1.0E-5)).iterator();

      BlockState blockState;
      do {
         if (!iterator.hasNext()) {
            return true;
         }

         BlockPos blockPos = (BlockPos)iterator.next();
         blockState = state2(this.computeBlockCollisionDataForBlockPos(blockPos));
         if (!blockState.getFluidState().getFlow()
            || blockState.lambda$static$1(BoxAccess.getCOBWEB())
            || blockState.lambda$static$1(BoxAccess.getPOWDER_SNOW())
            || blockState.lambda$static$1(Blocks.SWEET_BERRY_BUSH)
            || blockState.lambda$static$1(Blocks.LADDER)) {
            break;
         }

         if (blockState.lambda$static$1(Blocks.VINE)) {
            ThreadLocalRandom.current().nextInt(17);
            break;
         }
      } while (!blockState.lambda$static$1(Blocks.SCAFFOLDING));

      return false;
   }

   @Override
   public Vec3 computeVec3dForBox(AABB box2, Vec3 vec3d) {
      AABB box3 = box2.clip(vec3d);
      AABB box4 = box3.getBottomCenter(0.002);
      if (!this.testBox3(box4)) {
         return BoxAccess.getZERO();
      }

      ArrayList arrayList = new ArrayList<>(getBoxList(this));

      for (BlockPos blockPos : BlockPos.lambda$static$2(
         Mth.lambda$outFromOrigin$1(BoxAccess.getMinX(box4)),
         Mth.lambda$outFromOrigin$1(BoxAccess.getMinY(box4)),
         Mth.lambda$outFromOrigin$1(box4.minZ),
         Mth.lambda$outFromOrigin$1(BoxAccess.getMaxX(box4)),
         Mth.lambda$outFromOrigin$1(BoxAccess.getMaxY(box4)),
         Mth.lambda$outFromOrigin$1(box4.maxZ)
      )) {
         arrayList.addAll(collisions(this.computeBlockCollisionDataForBlockPos(blockPos)));
      }

      return KnockbackSimulator.computeVec3dForBox(box2, vec3d, arrayList);
   }

   @Override
   public boolean testBox4(AABB box2, Vec3 vec3d) {
      if (!voids(this.hazardPreferences)) {
         return false;
      }

      AABB box3 = box2.clip(vec3d).getYsize(0.1, 0.0, 0.1);
      if (!this.testBox3(box3)) {
         return false;
      }

      int intValue = Mth.lambda$outFromOrigin$1(BoxAccess.getMinY(getPlayerEntity(this).getBoundingBox()));
      int intValue2 = Mth.lambda$outFromOrigin$1(box3.minX);

      while (true) {
         double maxX6 = BoxAccess.getMaxX(box3);
         if (intValue2 > Mth.lambda$outFromOrigin$1(maxX6 - 1.0E-7)) {
            return true;
         }

         for (int intValue3 = Mth.lambda$outFromOrigin$1(BoxAccess.getMinZ(box3));
            intValue3 <= Mth.lambda$outFromOrigin$1(BoxAccess.getMaxZ(box3) - 1.0E-7);
            intValue3++
         ) {
            long longValue = BlockPos.lambda$static$0(intValue2, intValue, intValue3);
            boolean booleanValue = this.booleanByLong.computeIfAbsent(longValue, objectValue -> this.computeBoolean(longValue, intValue, objectValue));
            if (!booleanValue) {
               return false;
            }
         }

         intValue2++;
      }
   }

   public static CollisionContext getShapeContext(WorldHazardView worldHazardView) {
      return worldHazardView.shapeContext;
   }

   @Override
   public boolean testBox3(AABB box2) {
      if (!(BoxAccess.getMinX(box2) < getBox(this).minX)
         && !(BoxAccess.getMaxX(box2) > BoxAccess.getMaxX(getBox(this)))
         && !(BoxAccess.getMinZ(box2) < this.box.minZ)
         && !(box2.maxZ > BoxAccess.getMaxZ(getBox(this)))
         && !(box2.maxY > getBox(this).maxY)
         && !(BoxAccess.getMinY(box2) < getBox(this).minY)) {
         int intValue = Mth.lambda$outFromOrigin$1(BoxAccess.getMinX(box2)) >> 4;

         while (true) {
            int intValue2 = Mth.lambda$outFromOrigin$1(box2.maxX);
            if (intValue > intValue2 >> 4) {
               return getWorld(this).getWorldBorder().applyInitialSettings(box2);
            }

            int intValue3 = Mth.lambda$outFromOrigin$1(box2.minZ);
            intValue2 = 947692487;

            for (int intValue4 = intValue3 >> 4; intValue4 <= Mth.lambda$outFromOrigin$1(BoxAccess.getMaxZ(box2)) >> 4; intValue4++) {
               if (!getWorld(this).hasChunksAt(intValue, intValue4)) {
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

   public static List<AABB> collisions(BlockCollisionData blockCollisionData) {
      return blockCollisionData.collisions();
   }

   private static boolean isCollidable(Player playerEntity2, Entity entity) {
      return entity.setAirSupply(playerEntity2);
   }

   public static BlockState state3(BlockCollisionData blockCollisionData) {
      return blockCollisionData.state();
   }

   public WorldHazardView(Level world2, Player playerEntity2, HazardPreferences hazardPreferences2, double doubleValue) {
      this.booleanByLong = new HashMap<>();
      this.boxList = new ArrayList<>();
      this.world = world2;
      this.playerEntity = playerEntity2;
      this.hazardPreferences = hazardPreferences2;
      this.shapeContext = CollisionContext.getCollisionShape(playerEntity2);
      this.booleanState = playerEntity2.fireImmune() || playerEntity2.lambda$readAdditionalSaveData$5(MobEffects.FIRE_RESISTANCE);
      AABB boundingBox = playerEntity2.getBoundingBox();
      double doubleValue2 = boundingBox.minX - 24.0;
      double doubleValue3 = world2.getMinY() - 1;
      double minZ = boundingBox.minZ;
      minZ -= 24.0;
      double doubleValue4 = boundingBox.maxX + 24.0;
      double doubleValue5 = boundingBox.maxY + 6.0;
      double maxZ = boundingBox.maxZ;
      this.box = new AABB(doubleValue2, doubleValue3, minZ, doubleValue4, doubleValue5, maxZ + 24.0);

      for (Entity entity : world2.hasNearbyAlivePlayer(playerEntity2, boundingBox.getBottomCenter(24.0), entity2 -> isCollidable(playerEntity2, entity2))) {
         this.boxList.add(entity.getBoundingBox());
      }

      int intValue = Mth.lambda$static$0((int)Math.ceil(doubleValue), 3, 10);
      BlockPos blockPos = BlockPos.lambda$static$0(playerEntity2.position());

      for (int intValue2 = blockPos.setX() - intValue; intValue2 <= blockPos.setX() + intValue; intValue2++) {
         for (int intValue3 = blockPos.getZ() - intValue; intValue3 <= blockPos.getZ() + intValue; intValue3++) {
            if (world2.hasChunksAt(intValue2 >> 4, intValue3 >> 4)) {
               for (int intValue4 = Math.max(world2.getMinY(), blockPos.getY() - 4); intValue4 <= blockPos.getY() + 3; intValue4++) {
                  this.computeBlockCollisionDataForBlockPos(new BlockPos(intValue2, intValue4, intValue3));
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
      if (!this.world.hasChunksAt(intValue4, intValue3 >> 4)) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(11);
      MutableBlockPos mutable = new MutableBlockPos();
      int intValue22 = intValue2;

      while (true) {
         if (intValue22 < this.world.getMinY()) {
            ThreadLocalRandom.current().nextInt(8);
            return true;
         }

         mutable.cross(intValue, intValue22, intValue3);
         BlockState blockState = getWorld(this).getBlockState(mutable);
         if (!blockState.hasPostProcess()) {
            if (!blockState.lambda$static$0(getWorld(this), mutable, this.shapeContext).isEmpty()) {
               break;
            }

            ThreadLocalRandom.current().nextInt(11);
            if (!blockState.getFluidState().getFlow()
               || blockState.lambda$static$1(Blocks.COBWEB)
               || blockState.lambda$static$1(Blocks.POWDER_SNOW)
               || blockState.lambda$static$1(BoxAccess.getLADDER())
               || blockState.lambda$static$1(Blocks.VINE)
               || blockState.lambda$static$1(Blocks.SCAFFOLDING)) {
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
