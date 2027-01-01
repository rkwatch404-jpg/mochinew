package cc.mochi262.mixin;

import cc.mochi262.FullBrightModule;
import cc.mochi262.MochiClient;
import java.util.Optional;
import net.minecraft.class_2874;
import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_765.class, remap = false)
public class LightmapTextureManagerMixin {
   @Inject(method = "getBrightness(Lnet/minecraft/world/dimension/DimensionType;I)F", at = @At("HEAD"), cancellable = true)
   private static void setBrightness(class_2874 dimensionType, int light, CallbackInfoReturnable<Float> ci) {
      if (isFullBrightEnabled()) {
         ci.setReturnValue(1.0F);
      }
   }

   @Inject(method = "getBrightness(FI)F", at = @At("HEAD"), cancellable = true)
   private static void setBrightnessFloat(float f, int i, CallbackInfoReturnable<Float> ci) {
      if (isFullBrightEnabled()) {
         ci.setReturnValue(1.0F);
      }
   }

   private static boolean isFullBrightEnabled() {
      if (MochiClient.INSTANCE != null && MochiClient.INSTANCE.moduleManager != null) {
         Optional optional = MochiClient.INSTANCE.moduleManager.findFirst(FullBrightModule.class);
         return optional.isPresent() && ((FullBrightModule)optional.get()).checkCondition();
      } else {
         return false;
      }
   }
}
