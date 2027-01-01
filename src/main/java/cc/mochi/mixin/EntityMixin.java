package cc.mochi262.mixin;

import cc.mochi262.OutlineESPModule;
import net.minecraft.class_1297;
import net.minecraft.class_1313;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_1297.class, remap = false)
public abstract class EntityMixin {
   @Shadow
   protected abstract void method_5623(double var1, boolean var3, class_2680 var4, class_2338 var5);

   @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
   private void onGetTeamColorValue(CallbackInfoReturnable<Integer> cir) {
      OutlineESPModule outlineESPModule = OutlineESPModule.getOutlineESPModule();
      class_1297 entity = (class_1297)this;
      if (outlineESPModule != null && outlineESPModule.isEnabled() && outlineESPModule.testEntity2(entity)) {
         cir.setReturnValue(outlineESPModule.computeIntForEntity(entity));
      }
   }

   @Shadow
   public abstract class_1937 method_73183();

   @Shadow
   public abstract class_2338 method_43260();

   @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
   private void onIsGlowing(CallbackInfoReturnable<Boolean> cir) {
      OutlineESPModule outlineESPModule = OutlineESPModule.getOutlineESPModule();
      if (outlineESPModule != null && outlineESPModule.isEnabled()) {
         class_1297 entity = (class_1297)this;
         if (outlineESPModule.testEntity2(entity)) {
            cir.setReturnValue(true);
         }
      }
   }

   @Inject(method = "move", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;isRemoved()Z"))
   private void onMove(class_1313 type, class_243 movement, CallbackInfo ci) {
      if (this.method_73183().method_8608()) {
         class_2338 blockPos = this.method_43260();
         class_2680 blockState = this.method_73183().method_8320(blockPos);
         this.method_5623(movement.field_1351, this.method_24828(), blockState, blockPos);
      }
   }

   @Shadow
   public abstract boolean method_24828();
}
