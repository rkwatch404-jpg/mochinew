package cc.mochi.mixin;

import cc.mochi.ModuleLookup;
import cc.mochi.PlayerStatusListener;
import cc.mochi.RenderBackendManager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ClientPlayNetworkHandlerMixin {
   @Inject(method = "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleEntityEvent(Lnet/minecraft/network/protocol/game/ClientboundEntityEventPacket;)V", at = @At("HEAD"))
   private void mochi$onEntityStatus(ClientboundEntityEventPacket packet, CallbackInfo ci) {
      Minecraft minecraftClient = Minecraft.getInstance();
      if (minecraftClient.level != null && packet.getEventId() == 30 && packet.getEntity(minecraftClient.level) instanceof Player var5) {
         for (PlayerStatusListener playerStatusListener : ModuleLookup.computeListForClass(PlayerStatusListener.class)) {
            playerStatusListener.onPlayerStatus(var5);
         }
      }
   }

   @Inject(method = "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleRespawn(Lnet/minecraft/network/protocol/game/ClientboundRespawnPacket;)V", at = @At("TAIL"))
   private void mochi$onPlayerRespawn(ClientboundRespawnPacket packet, CallbackInfo ci) {
      RenderBackendManager.getINSTANCE().enableBooleanState();
   }
}
