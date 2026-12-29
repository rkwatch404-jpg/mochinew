package cc.mochi;

import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.PointedDripstoneBlock;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.minecraft.core.Holder;

public class BoxAccess {
   public static double getMaxZ(AABB box) {
      return box.maxZ;
   }

   public static Difficulty getPEACEFUL() {
      return Difficulty.PEACEFUL;
   }

   public static Block getFIRE() {
      return Blocks.FIRE;
   }

   public static double getMinX(AABB box) {
      return box.minX;
   }

   public static Block getPOWDER_SNOW() {
      return Blocks.POWDER_SNOW;
   }

   public static Block getSOUL_FIRE() {
      return Blocks.SOUL_FIRE;
   }

   public static EquipmentSlot getFEET() {
      return EquipmentSlot.FEET;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static double getMaxX(AABB box) {
      return box.maxX;
   }

   public static HazardKind getSOUL_FIRE2() {
      return HazardKind.SOUL_FIRE;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static Block getCOBWEB() {
      return Blocks.COBWEB;
   }

   public static Holder<MobEffect> getWITHER() {
      return MobEffects.WITHER;
   }

   public static HazardKind getCACTUS2() {
      return HazardKind.CACTUS;
   }

   public static Block getSOUL_CAMPFIRE() {
      return Blocks.SOUL_CAMPFIRE;
   }

   public static double getMaxY(AABB box) {
      return box.maxY;
   }

   public static HazardKind getWITHER_ROSE() {
      return HazardKind.WITHER_ROSE;
   }

   public static Block getLADDER() {
      return Blocks.LADDER;
   }

   public static HazardKind getLAVA() {
      return HazardKind.LAVA;
   }

   public static HazardKind getCOBWEB2() {
      return HazardKind.COBWEB;
   }

   public static Block getCACTUS() {
      return Blocks.CACTUS;
   }

   public static Block getSWEET_BERRY_BUSH() {
      return Blocks.SWEET_BERRY_BUSH;
   }

   public static EnumProperty<DripstoneThickness> getTHICKNESS() {
      return PointedDripstoneBlock.THICKNESS;
   }

   public static DripstoneThickness getTIP() {
      return DripstoneThickness.TIP;
   }

   public static HazardKind getCAMPFIRE() {
      return HazardKind.CAMPFIRE;
   }

   public static HazardKind getPOWDER_SNOW4() {
      return HazardKind.POWDER_SNOW;
   }

   public static Vec3 getZERO() {
      return Vec3.ZERO;
   }

   public static EnumProperty<Direction> getVERTICAL_DIRECTION() {
      return PointedDripstoneBlock.TIP_DIRECTION;
   }

   public static HazardKind getFIRE2() {
      return HazardKind.FIRE;
   }

   public static HazardKind getDRIPSTONE() {
      return HazardKind.DRIPSTONE;
   }
}
