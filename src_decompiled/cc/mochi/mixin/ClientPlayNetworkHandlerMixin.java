package cc.mochi.mixin;

import cc.mochi.ModuleLookup;
import cc.mochi.PlayerStatusListener;
import cc.mochi.RenderBackendManager;
import net.minecraft.class_1657;
import net.minecraft.class_2663;
import net.minecraft.class_2724;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_634.class)
public class ClientPlayNetworkHandlerMixin {
   @Inject(method = "onEntityStatus(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)V", at = @At("HEAD"))
   private void mochi$onEntityStatus(class_2663 packet, CallbackInfo ci) {
      class_310 minecraftClient = class_310.method_1551();
      if (minecraftClient.field_1687 != null && packet.method_11470() == 30 && packet.method_11469(minecraftClient.field_1687) instanceof class_1657 var5) {
         for (PlayerStatusListener playerStatusListener : ModuleLookup.computeListForClass(PlayerStatusListener.class)) {
            playerStatusListener.onPlayerStatus(var5);
         }
      }
   }

   @Inject(method = "onPlayerRespawn(Lnet/minecraft/network/packet/s2c/play/PlayerRespawnS2CPacket;)V", at = @At("TAIL"))
   private void mochi$onPlayerRespawn(class_2724 packet, CallbackInfo ci) {
      RenderBackendManager.getINSTANCE().enableBooleanState();
   }
}
