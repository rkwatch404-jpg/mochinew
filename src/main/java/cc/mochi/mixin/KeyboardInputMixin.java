package cc.mochi262.mixin;

import cc.mochi262.FreeCamModule;
import cc.mochi262.MovementInputOverride;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_743;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_743.class, remap = false)
public class KeyboardInputMixin {
   @Inject(method = "tick", at = @At("TAIL"))
   private void onTick(CallbackInfo ci) {
      if (!FreeCamModule.checkCondition4()) {
         class_746 player = class_310.method_1551().field_1724;
         if (player != null && player.field_3913 == this) {
            MovementInputOverride.updateStateForInput((class_744)this, player.method_36454());
         }
      } else {
         class_744 input = (class_744)this;
         input.field_54155 = new class_10185(false, false, false, false, false, false, false);
         ((InputAccessor)input).setMovementVector(class_241.field_1340);
      }
   }
}
