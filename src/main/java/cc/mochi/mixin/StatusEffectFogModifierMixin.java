package cc.mochi262.mixin;

import cc.mochi262.AntiDebuffModule;
import net.minecraft.class_1297;
import net.minecraft.class_5636;
import net.minecraft.class_7286;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_7286.class, remap = false)
public class StatusEffectFogModifierMixin {
   @Inject(method = "shouldApply", at = @At("HEAD"), cancellable = true)
   private void onShouldApply(class_5636 type, class_1297 entity, CallbackInfoReturnable<Boolean> cir) {
      if (AntiDebuffModule.checkCondition()) {
         cir.setReturnValue(false);
      }
   }
}
