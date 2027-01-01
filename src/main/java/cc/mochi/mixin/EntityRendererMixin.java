package cc.mochi262.mixin;

import cc.mochi262.NickModule;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_897.class, remap = false)
public class EntityRendererMixin {
   @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
   private void mochi$nickNametag(class_1297 entity, CallbackInfoReturnable<class_2561> cir) {
      if (entity == class_310.method_1551().field_1724) {
         cir.setReturnValue(NickModule.computeTextForText2((class_2561)cir.getReturnValue()));
      }
   }
}
