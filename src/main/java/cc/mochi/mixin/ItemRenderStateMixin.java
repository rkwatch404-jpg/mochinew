package cc.mochi.mixin;

import cc.mochi.ItemMeshRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import com.mojang.blaze3d.vertex.PoseStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemStackRenderState.class)
public class ItemRenderStateMixin {
   @Inject(method = "submit", at = @At("RETURN"))
   private void mochi$exitItem(PoseStack matrices, SubmitNodeCollector queue, int light, int overlay, int outlineColors, CallbackInfo ci) {
      ItemMeshRenderer.updateState4();
   }

   @Inject(method = "submit", at = @At("HEAD"))
   private void mochi$enterItem(PoseStack matrices, SubmitNodeCollector queue, int light, int overlay, int outlineColors, CallbackInfo ci) {
      ItemMeshRenderer.updateState5();
   }
}
