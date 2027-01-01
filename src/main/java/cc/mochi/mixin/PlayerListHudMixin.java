package cc.mochi262.mixin;

import cc.mochi262.NickModule;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_355;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_355.class, remap = false)
public class PlayerListHudMixin {
   @Inject(method = "getPlayerName", at = @At("RETURN"), cancellable = true)
   private void mochi$nickTabList(class_640 entry, CallbackInfoReturnable<class_2561> cir) {
      class_310 minecraftClient = class_310.method_1551();
      if (minecraftClient.field_1724 != null && entry.method_2966().id().equals(minecraftClient.field_1724.method_5667())) {
         cir.setReturnValue(NickModule.computeTextForText2((class_2561)cir.getReturnValue()));
      }
   }
}
