package cc.mochi;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.class_2596;

public record OutgoingPacket(class_2596<?> packet, ChannelFutureListener listener) {
   public static class_2596<?> getPacket(OutgoingPacket outgoingPacket) {
      return outgoingPacket.packet;
   }

   public ChannelFutureListener getListener2() {
      return getListener(this);
   }

   public static ChannelFutureListener getListener(OutgoingPacket outgoingPacket) {
      return outgoingPacket.listener;
   }

   public class_2596 getPacket2() {
      return getPacket(this);
   }
}
