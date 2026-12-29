package cc.mochi262.mixin;

import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RenderType.class)
public interface RenderLayerAccessor {
   @Accessor("state:Lnet/minecraft/client/renderer/rendertype/RenderSetup;")
   RenderSetup mochi$getRenderSetup();

   @Accessor("name:Ljava/lang/String;")
   String mochi$getName();
}
