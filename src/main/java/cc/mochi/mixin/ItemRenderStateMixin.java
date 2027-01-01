package cc.mochi262.mixin;

import cc.mochi262.ItemMeshRenderer;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_10444.class, remap = false)
public class ItemRenderStateMixin {
   @Inject(method = "render", at = @At("RETURN"))
   private void mochi$exitItem(class_4587 matrices, class_11659 queue, int light, int overlay, int outlineColors, CallbackInfo ci) {
      ItemMeshRenderer.updateState4();
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void mochi$enterItem(class_4587 matrices, class_11659 queue, int light, int overlay, int outlineColors, CallbackInfo ci) {
      ItemMeshRenderer.updateState5();
   }
}
