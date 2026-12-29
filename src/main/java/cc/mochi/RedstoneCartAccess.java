package cc.mochi262;

import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.PoweredRailBlock;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Fluid;

public class RedstoneCartAccess {
   public static BooleanProperty getPOWERED() {
      return PoweredRailBlock.POWERED;
   }

   public static double getMaxX(AABB box) {
      return box.maxX;
   }

   public static Fluid getNONE() {
      return Fluid.NONE;
   }

   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static ClientInput getInput(LocalPlayer clientPlayerEntity) {
      return clientPlayerEntity.input;
   }

   public static AxisDirection getPOSITIVE() {
      return AxisDirection.POSITIVE;
   }

   public static double getY(Vec3 vec3d) {
      return vec3d.y;
   }

   public static double getMinY(AABB box) {
      return box.minY;
   }

   public static Vec3 getZERO() {
      return Vec3.ZERO;
   }

   public static Plane getHORIZONTAL() {
      return Plane.HORIZONTAL;
   }

   public static Type getBLOCK() {
      return Type.BLOCK;
   }

   public static double getMinZ(AABB box) {
      return box.minZ;
   }

   public static double getLastZ(Entity entity) {
      return entity.zo;
   }

   public static Block getPOWERED_RAIL() {
      return Blocks.POWERED_RAIL;
   }

   public static double getLastY(Entity entity) {
      return entity.yo;
   }

   public static double getLastX(Entity entity) {
      return entity.xo;
   }

   public static Input getPlayerInput(ClientInput input) {
      return input.keyPresses;
   }
}
