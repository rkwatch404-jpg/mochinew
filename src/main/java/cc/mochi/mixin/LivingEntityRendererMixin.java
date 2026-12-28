package cc.mochi.mixin;

import cc.mochi.RotationManager;
import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_3532;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_922.class)
public class LivingEntityRendererMixin {
   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
      at = @At("RETURN")
   )
   private void mochi$easeLocalLook(class_1309 entity, class_10042 state, float tickDelta, CallbackInfo ci) {
      if (!state.field_53455) {
         float[] floatArray = RotationManager.computeFloatArrayForEntity(entity, tickDelta);
         if (floatArray != null) {
            state.field_53447 = class_3532.method_15393(floatArray[0] - state.field_53446);
            state.field_53448 = floatArray[1];
         }
      }
   }
}
