package cc.mochi262.mixin;

import cc.mochi262.ScreenAccess;

import cc.mochi262.MochiClient;
import cc.mochi262.Module;
import cc.mochi262.event.impl.input.KeyInputEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = KeyboardHandler.class, remap = false)
public class KeyboardMixin {
   @Unique
   private static final boolean FORCE_GUI = Boolean.getBoolean("mochi.dev.forceGui");
   @Shadow
   @Final
   private Minecraft minecraft;

   @Inject(method = "keyPress", at = @At("HEAD"))
   private void onPress(long window, int action, KeyEvent keyInput, CallbackInfo ci) {
      if (window == this.minecraft.getWindow().handle() && ScreenAccess.getScreen(minecraft) == null) {
         int intValue = keyInput.key();
         if (intValue == -1 || intValue == 0) {
            return;
         }

         MochiClient.INSTANCE.getMochiEventBus().post(new KeyInputEvent(intValue, action));

         for (Module module : MochiClient.INSTANCE.moduleManager.getModules()) {
            if (intValue == module.getKeyCode()) {
               if (module.getKeybind().isHoldMode()) {
                  if (action == 1 && !module.isEnabled()) {
                     module.setEnabled(true);
                  } else if (action == 0 && module.isEnabled()) {
                     module.setEnabled(false);
                  }
               } else if (action == 1) {
                  module.toggle();
               }
            }
         }
      }
   }
}
