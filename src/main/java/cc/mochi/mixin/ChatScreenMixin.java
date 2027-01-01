package cc.mochi262.mixin;

import cc.mochi262.MochiClient;
import cc.mochi262.event.impl.chat.ChatEvent;
import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ChatScreen.class, remap = false)
public class ChatScreenMixin {
   @Inject(method = "handleChatInput", at = @At("HEAD"), cancellable = true)
   private void onSendMessage(String chatText, boolean addToHistory, CallbackInfo ci) {
      ChatEvent chatEvent = new ChatEvent(chatText);
      MochiClient.INSTANCE.getMochiEventBus().post(chatEvent);
      if (chatEvent.isCancelled()) {
         ci.cancel();
      }
   }
}
