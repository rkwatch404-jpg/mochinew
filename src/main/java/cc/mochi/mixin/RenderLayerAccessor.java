package cc.mochi.mixin;

import net.minecraft.RenderSetup;
import net.minecraft.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RenderType.class)
public interface RenderLayerAccessor {
   @Accessor("renderSetup")
   RenderSetup mochi$getRenderSetup();

   @Accessor("name")
   String mochi$getName();
}
