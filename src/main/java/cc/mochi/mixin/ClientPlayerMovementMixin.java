package cc.mochi262.mixin;

import cc.mochi262.ActionSchedulers;
import cc.mochi262.MochiClient;
import cc.mochi262.RotationManager;
import cc.mochi262.event.impl.player.MovementSendEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LocalPlayer.class, remap = false)
public class ClientPlayerMovementMixin {
   @Unique
   private double mochi$lastEyeHeight = Double.NaN;
   @Shadow
   private double yLast;
   @Shadow
   private float yRotLast;
   @Shadow
   private double xLast;
   @Shadow
   private double zLast;
   @Shadow
   private float xRotLast;

   @Inject(method = "tick", at = @At("HEAD"))
   private void restoreRotationStepOrigin(CallbackInfo ci) {
      ActionSchedulers.finishTick2();
      RotationManager.updateStateForClientPlayerEntity2((LocalPlayer)(Object)this);
   }

   @Inject(method = "sendPosition", at = @At("HEAD"))
   private void beforeMovementSend(CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         Vec3 vec3d = Double.isFinite(this.mochi$lastEyeHeight)
            ? new Vec3(this.xLast, this.yLast + this.mochi$lastEyeHeight, this.zLast)
            : null;
         MochiClient.INSTANCE.getMochiEventBus().post(new MovementSendEvent.Before(this.yRotLast, this.xRotLast, vec3d));
         ActionSchedulers.finishTick();
      }
   }

   @Inject(method = "sendPosition", at = @At("RETURN"))
   private void afterMovementSend(CallbackInfo ci) {
      LocalPlayer clientPlayerEntity = (LocalPlayer)(Object)this;
      this.mochi$lastEyeHeight = clientPlayerEntity.getEyeY() - clientPlayerEntity.getY();
      if (MochiClient.INSTANCE != null) {
         MochiClient.INSTANCE
            .getMochiEventBus()
            .post(
               new MovementSendEvent.After(
                  this.yRotLast, this.xRotLast, new Vec3(this.xLast, this.yLast + this.mochi$lastEyeHeight, this.zLast)
               )
            );
      }
   }
}
