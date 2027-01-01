package cc.mochi262.mixin;

import cc.mochi262.ItemMeshRenderer;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_898.class, remap = false)
public class EntityRenderManagerMixin {
   @Inject(method = "render", at = @At("HEAD"))
   private void mochi$beginOutline(
      class_10017 state, class_12075 cameraState, double x, double y, double z, class_4587 matrices, class_11659 queue, CallbackInfo ci
   ) {
      ItemMeshRenderer.updateStateForEntityRenderState(state);
   }

   @Inject(method = "getAndUpdateRenderState", at = @At("RETURN"))
   private void mochi$tagOutline(class_1297 entity, float tickProgress, CallbackInfoReturnable<class_10017> cir) {
      ItemMeshRenderer.updateStateForEntity(entity, (class_10017)cir.getReturnValue());
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void mochi$endOutline(
      class_10017 state, class_12075 cameraState, double x, double y, double z, class_4587 matrices, class_11659 queue, CallbackInfo ci
   ) {
      ItemMeshRenderer.updateState6();
   }
}
