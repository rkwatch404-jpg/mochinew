package cc.mochi.mixin;

import cc.mochi.IncomingPacketQueue;
import cc.mochi.MochiClient;
import cc.mochi.OutgoingPacketQueue;
import cc.mochi.event.impl.network.DisconnectEvent;
import cc.mochi.event.impl.network.PacketEvent;
import cc.mochi.event.types.TransferOrder;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import net.minecraft.class_9127;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_2535.class)
public class MixinClientConnection {
   @Inject(
      method = "handlePacket(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void captureHeldInbound(class_2596<?> packet, class_2547 listener, CallbackInfo ci) {
      if (MochiClient.INSTANCE != null && IncomingPacketQueue.getINSTANCE().testPacketListener(listener, packet)) {
         ci.cancel();
      }
   }

   @Unique
   private static void postPacketEvent(class_2596<?> packet, TransferOrder order, CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         PacketEvent packetEvent = new PacketEvent(packet, order);
         MochiClient.INSTANCE.getMochiEventBus().post(packetEvent);
         if (packetEvent.isCancelled()) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = "channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/packet/Packet;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/ClientConnection;handlePacket(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;)V"
      ),
      cancellable = true
   )
   private static void receivePacketEventInject(ChannelHandlerContext channelHandlerContext, class_2596<?> packet, CallbackInfo ci) {
      postPacketEvent(packet, TransferOrder.RECEIVE, ci);
   }

   @Inject(method = "sendInternal", at = @At("HEAD"), cancellable = true)
   private void sendPacketEventInject(class_2596<?> packet, ChannelFutureListener callbacks, boolean flush, CallbackInfo ci) {
      postPacketEvent(packet, TransferOrder.SEND, ci);
   }

   @Inject(method = "send(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("HEAD"), cancellable = true)
   private void holdOutboundInject(class_2596<?> packet, ChannelFutureListener callbacks, boolean flush, CallbackInfo ci) {
      if (OutgoingPacketQueue.getINSTANCE2().testClientConnection2((class_2535)this, packet, callbacks, flush)) {
         ci.cancel();
      }
   }

   @Inject(method = "transitionOutbound", at = @At("HEAD"))
   private void releaseHeldBeforeTransitionInject(class_9127<?> state, CallbackInfo ci) {
      OutgoingPacketQueue.getINSTANCE2().updateStateForClientConnection((class_2535)this);
   }

   @Inject(method = "handleDisconnection", at = @At("HEAD"))
   private void handleDisconnectionInject(CallbackInfo ci) {
      OutgoingPacketQueue.getINSTANCE2().updateState3();
      if (MochiClient.INSTANCE != null) {
         MochiClient.INSTANCE.getMochiEventBus().post(new DisconnectEvent());
      }
   }
}
