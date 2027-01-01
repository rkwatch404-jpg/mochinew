package cc.mochi262.mixin;

import cc.mochi262.RotationManager;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.util.Mth;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LivingEntityRenderer.class, remap = false)
public class LivingEntityRendererMixin {
   @Inject(
      method = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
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
