package cc.mochi.event.impl.player;

import cc.mochi.event.types.Event;
import net.minecraft.class_243;

public final class MovementSendEvent {
   private MovementSendEvent() {
   }

   public record After(float yaw, float pitch, class_243 sentEye) implements Event {
      public After(float floatValue, float floatValue2) {
         this(floatValue, floatValue2, null);
      }
   }

   public record Before(float yaw, float pitch, class_243 lastEye) implements Event {
      public Before(float floatValue, float floatValue2) {
         this(floatValue, floatValue2, null);
      }
   }
}
