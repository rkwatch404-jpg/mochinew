package cc.mochi.event.impl.network;

import cc.mochi.event.types.CancellableEvent;
import cc.mochi.event.types.TransferOrder;
import net.minecraft.class_2596;

public class PacketEvent extends CancellableEvent {
   private class_2596 packet;
   private final TransferOrder order;

   public class_2596 getPacket() {
      return this.packet;
   }

   public PacketEvent(class_2596 packet2, TransferOrder order2) {
      this.packet = packet2;
      this.order = order2;
   }

   public TransferOrder getOrder() {
      return this.order;
   }

   public void setPacket(class_2596 packet2) {
      this.packet = packet2;
   }
}
