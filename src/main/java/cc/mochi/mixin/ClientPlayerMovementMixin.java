package cc.mochi.mixin;

import cc.mochi.ActionSchedulers;
import cc.mochi.MochiClient;
import cc.mochi.RotationManager;
import cc.mochi.event.impl.player.MovementSendEvent;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_746.class)
public class ClientPlayerMovementMixin {
   @Unique
   private double mochi$lastEyeHeight = Double.NaN;
   @Shadow
   private double field_3940;
   @Shadow
   private float field_3941;
   @Shadow
   private double field_3926;
   @Shadow
   private double field_3924;
   @Shadow
   private float field_3925;

   @Inject(method = "tick", at = @At("HEAD"))
   private void restoreRotationStepOrigin(CallbackInfo ci) {
      ActionSchedulers.finishTick2();
      RotationManager.updateStateForClientPlayerEntity2((class_746)this);
   }

   @Inject(method = "sendMovementPackets", at = @At("HEAD"))
   private void beforeMovementSend(CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         class_243 vec3d = Double.isFinite(this.mochi$lastEyeHeight)
            ? new class_243(this.field_3926, this.field_3940 + this.mochi$lastEyeHeight, this.field_3924)
            : null;
         MochiClient.INSTANCE.getMochiEventBus().post(new MovementSendEvent.Before(this.field_3941, this.field_3925, vec3d));
         ActionSchedulers.finishTick();
      }
   }

   @Inject(method = "sendMovementPackets", at = @At("RETURN"))
   private void afterMovementSend(CallbackInfo ci) {
      class_746 clientPlayerEntity = (class_746)this;
      this.mochi$lastEyeHeight = clientPlayerEntity.method_23320() - clientPlayerEntity.method_23318();
      if (MochiClient.INSTANCE != null) {
         MochiClient.INSTANCE
            .getMochiEventBus()
            .post(
               new MovementSendEvent.After(
                  this.field_3941, this.field_3925, new class_243(this.field_3926, this.field_3940 + this.mochi$lastEyeHeight, this.field_3924)
               )
            );
      }
   }
}
