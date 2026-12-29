package cc.mochi.mixin;

import net.minecraft.GuiRenderer;
import net.minecraft.GameRenderer;
import net.minecraft.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GameRenderer.class)
public interface GameRendererAccessor {
   @Accessor("fogRenderer")
   FogRenderer getFogRenderer();

   @Accessor("guiRenderer")
   GuiRenderer getGuiRenderer();
}
