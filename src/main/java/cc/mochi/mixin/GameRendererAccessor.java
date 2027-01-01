package cc.mochi262.mixin;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = GameRenderer.class, remap = false)
public interface GameRendererAccessor {
   @Accessor("fogRenderer:Lnet/minecraft/client/renderer/fog/FogRenderer;")
   FogRenderer getFogRenderer();

   @Accessor("guiRenderer:Lnet/minecraft/client/gui/render/GuiRenderer;")
   GuiRenderer getGuiRenderer();
}
