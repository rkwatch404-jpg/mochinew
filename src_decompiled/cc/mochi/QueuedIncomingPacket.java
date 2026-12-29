package cc.mochi;

import net.minecraft.class_2547;
import net.minecraft.class_2596;

public final class QueuedIncomingPacket {
   public final class_2596<?> packet;
   public final int entityId;
   public final long queuedAtMillis;
   public final double x;
   public final class_2547 listener;
   public final double z;
   public final double y;

   public QueuedIncomingPacket(class_2547 listener2, class_2596 packet2, long queuedAtMillis2, int entityId2, double x2, double y2, double z2) {
      this.listener = listener2;
      this.packet = packet2;
      this.queuedAtMillis = queuedAtMillis2;
      this.entityId = entityId2;
      this.x = x2;
      this.y = y2;
      this.z = z2;
   }
}
