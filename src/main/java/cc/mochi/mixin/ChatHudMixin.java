package cc.mochi262.mixin;

import cc.mochi262.NickModule;
import net.minecraft.class_2561;
import net.minecraft.class_338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = class_338.class, remap = false)
public class ChatHudMixin {
   @ModifyVariable(method = "addMessage(Lnet/minecraft/text/Text;)V", at = @At("HEAD"), argsOnly = true)
   private class_2561 mochi$nickChat(class_2561 message) {
      return NickModule.computeTextForText2(message);
   }
}
