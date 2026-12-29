package cc.mochi;

import net.minecraft.Input;
import net.minecraft.Entity;
import net.minecraft.Blocks;
import net.minecraft.Block;
import net.minecraft.AABB;
import net.minecraft.Vec3;
import net.minecraft.PoweredRailBlock;
import net.minecraft.BooleanProperty;
import net.minecraft.ClientInput;
import net.minecraft.LocalPlayer;
import net.minecraft.Direction.AxisDirection;
import net.minecraft.Direction.Plane;
import net.minecraft.HitResult.Type;
import net.minecraft.ClipContext.Fluid;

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
