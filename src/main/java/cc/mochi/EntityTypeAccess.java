package cc.mochi;

import net.minecraft.EntityType;
import net.minecraft.MinecartTNT;
import net.minecraft.FluidTags;
import net.minecraft.Fluid;
import net.minecraft.TagKey;
import net.minecraft.HitResult.Type;
import net.minecraft.ClipContext.Fluid;
import net.minecraft.ClipContext.Block;

public class EntityTypeAccess {
   public static Block getCOLLIDER() {
      return Block.COLLIDER;
   }

   public static EntityType<MinecartTNT> getTNT_MINECART() {
      return EntityType.TNT_MINECART;
   }

   public static Fluid getNONE() {
      return Fluid.NONE;
   }

   public static Type getBLOCK() {
      return Type.BLOCK;
   }

   public static TagKey<Fluid> getWATER() {
      return FluidTags.WATER;
   }
}
