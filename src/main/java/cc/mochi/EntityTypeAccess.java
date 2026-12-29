package cc.mochi262;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.tags.TagKey;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext;

public class EntityTypeAccess {
   public static ClipContext.Block getCOLLIDER() {
      return ClipContext.Block.COLLIDER;
   }

   public static EntityType<MinecartTNT> getTNT_MINECART() {
      // 26.2: constant missing from javac view; resolve via EntityTypeBridge
      return (EntityType<MinecartTNT>)(EntityType<?>)EntityTypeBridge.getTntMinecart();
   }

   public static ClipContext.Fluid getNONE() {
      return ClipContext.Fluid.NONE;
   }

   public static Type getBLOCK() {
      return Type.BLOCK;
   }

   public static TagKey<Fluid> getWATER() {
      return FluidTags.WATER;
   }
}
