package cc.mochi262.mixin;

import cc.mochi262.MochiClient;
import cc.mochi262.SwingSpeedModule;
import cc.mochi262.event.impl.player.JumpEvent;
import java.util.Optional;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_1309.class, remap = false)
public class LivingEntityMixin {
   @Inject(method = "jump", at = @At("TAIL"))
   public void jumpInject(CallbackInfo ci) {
      if (MochiClient.INSTANCE != null && MochiClient.mc != null && MochiClient.mc.field_1724 != null && this == MochiClient.mc.field_1724) {
         MochiClient.INSTANCE.getMochiEventBus().post(new JumpEvent());
      }
   }

   @Inject(method = "getHandSwingDuration", at = @At("HEAD"), cancellable = true)
   public void getHandSwingDurationInject(CallbackInfoReturnable<Integer> cir) {
      if (MochiClient.INSTANCE != null && MochiClient.mc != null) {
         Optional optional = MochiClient.INSTANCE.getModuleManager().findFirst(SwingSpeedModule.class);
         if (optional.isPresent()) {
            SwingSpeedModule swingSpeedModule = (SwingSpeedModule)optional.get();
            if (swingSpeedModule.isEnabled()) {
               cir.setReturnValue(swingSpeedModule.intValue());
            }
         }
      }
   }
}
