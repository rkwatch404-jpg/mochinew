package cc.mochi262.mixin;

import cc.mochi262.IncomingPacketQueue;
import cc.mochi262.MochiClient;
import cc.mochi262.OutgoingPacketQueue;
import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.network.PacketEvent;
import cc.mochi262.event.types.TransferOrder;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.ProtocolInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Connection.class, remap = false)
public class MixinClientConnection {
   @Inject(
      method = "Lnet/minecraft/network/Connection;genericsFtw(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void captureHeldInbound(Packet<?> packet, PacketListener listener, CallbackInfo ci) {
      if (MochiClient.INSTANCE != null && IncomingPacketQueue.getINSTANCE().testPacketListener(listener, packet)) {
         ci.cancel();
      }
   }

   @Unique
   private static void postPacketEvent(Packet<?> packet, TransferOrder order, CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         PacketEvent packetEvent = new PacketEvent(packet, order);
         MochiClient.INSTANCE.getMochiEventBus().post(packetEvent);
         if (packetEvent.isCancelled()) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = "Lnet/minecraft/network/Connection;channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;genericsFtw(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V"
      ),
      cancellable = true
   )
   private static void receivePacketEventInject(ChannelHandlerContext channelHandlerContext, Packet<?> packet, CallbackInfo ci) {
      postPacketEvent(packet, TransferOrder.RECEIVE, ci);
   }

   @Inject(method = "doSendPacket", at = @At("HEAD"), cancellable = true)
   private void sendPacketEventInject(Packet<?> packet, ChannelFutureListener callbacks, boolean flush, CallbackInfo ci) {
      postPacketEvent(packet, TransferOrder.SEND, ci);
   }

   @Inject(method = "Lnet/minecraft/network/Connection;send(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("HEAD"), cancellable = true)
   private void holdOutboundInject(Packet<?> packet, ChannelFutureListener callbacks, boolean flush, CallbackInfo ci) {
      if (OutgoingPacketQueue.getINSTANCE2().testClientConnection2((Connection)(Object)this, packet, callbacks, flush)) {
         ci.cancel();
      }
   }

   @Inject(method = "setupOutboundProtocol", at = @At("HEAD"))
   private void releaseHeldBeforeTransitionInject(ProtocolInfo<?> state, CallbackInfo ci) {
      OutgoingPacketQueue.getINSTANCE2().updateStateForClientConnection((Connection)(Object)this);
   }

   @Inject(method = "handleDisconnection", at = @At("HEAD"))
   private void handleDisconnectionInject(CallbackInfo ci) {
      OutgoingPacketQueue.getINSTANCE2().updateState3();
      if (MochiClient.INSTANCE != null) {
         MochiClient.INSTANCE.getMochiEventBus().post(new DisconnectEvent());
      }
   }
}
