package cc.mochi262.mixin;

import cc.mochi262.FreeCamModule;
import cc.mochi262.RotationManager;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_4184.class, remap = false)
public abstract class CameraMixin {
   @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw(F)F"))
   private float redirectCameraYaw(class_1297 entity, float tickDelta) {
      if (RotationManager.testEntity(entity)) {
         return RotationManager.computeFloat6();
      }

      float floatValue = RotationManager.computeFloatForEntity(entity, tickDelta);
      return Float.isNaN(floatValue) ? entity.method_5705(tickDelta) : floatValue;
   }

   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Inject(method = "update", at = @At("TAIL"))
   private void onCameraUpdate(class_1937 world, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
      FreeCamModule freeCamModule3 = FreeCamModule.getFreeCamModule3();
      if (freeCamModule3 != null && freeCamModule3.testEntity(focusedEntity)) {
         this.method_19327(freeCamModule3.computeDouble(tickDelta), freeCamModule3.computeDouble4(tickDelta), freeCamModule3.computeDouble2(tickDelta));
         this.method_19325(freeCamModule3.getYaw22(), freeCamModule3.getPitch3());
      }
   }

   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getPitch(F)F"))
   private float redirectCameraPitch(class_1297 entity, float tickDelta) {
      if (RotationManager.testEntity(entity)) {
         return RotationManager.computeFloat();
      }

      float floatValue = RotationManager.computeFloatForEntity2(entity, tickDelta);
      return Float.isNaN(floatValue) ? entity.method_5695(tickDelta) : floatValue;
   }
}
