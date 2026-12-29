package cc.mochi.mixin;

import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RenderType.class)
public interface RenderLayerAccessor {
   @Accessor("renderSetup")
   RenderSetup mochi$getRenderSetup();

   @Accessor("name")
   String mochi$getName();
}
