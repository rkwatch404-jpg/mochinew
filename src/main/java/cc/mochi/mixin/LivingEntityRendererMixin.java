package cc.mochi.mixin;

import cc.mochi.RotationManager;
import net.minecraft.LivingEntityRenderState;
import net.minecraft.LivingEntity;
import net.minecraft.Mth;
import net.minecraft.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {
   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
      at = @At("RETURN")
   )
   private void mochi$easeLocalLook(LivingEntity entity, LivingEntityRenderState state, float tickDelta, CallbackInfo ci) {
      if (!state.isUpsideDown) {
         float[] floatArray = RotationManager.computeFloatArrayForEntity(entity, tickDelta);
         if (floatArray != null) {
            state.yRot = Mth.wrapDegrees(floatArray[0] - state.bodyRot);
            state.xRot = floatArray[1];
         }
      }
   }
}
