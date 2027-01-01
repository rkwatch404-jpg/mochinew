package cc.mochi262.mixin;

import cc.mochi262.FreeCamModule;
import cc.mochi262.MochiClient;
import cc.mochi262.RotationManager;
import cc.mochi262.event.impl.input.MouseClickEvent;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_312.class, remap = false)
public class MouseMixin {
   @Shadow
   @Final
   private class_310 field_1779;

   @Inject(method = "onMouseButton", at = @At("HEAD"))
   private void onMouseButton(long window, class_11910 mouseInput, int action, CallbackInfo ci) {
      if (MochiClient.INSTANCE != null && window == this.field_1779.method_22683().method_4490() && this.field_1779.field_1755 == null) {
         MouseClickEvent mouseClickEvent = new MouseClickEvent(mouseInput.comp_4801(), action, mouseInput.comp_4797());
         MochiClient.INSTANCE.getMochiEventBus().post(mouseClickEvent);
      }
   }

   @Redirect(method = "updateMouse(D)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"))
   private void redirectLocalPlayerLook(class_746 player, double cursorDeltaX, double cursorDeltaY) {
      if (!FreeCamModule.checkCondition3(cursorDeltaX, cursorDeltaY)) {
         RotationManager.updateStateForClientPlayerEntity(player, cursorDeltaX, cursorDeltaY);
      }
   }
}
