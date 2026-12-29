package cc.mochi262.event.impl.player;

import cc.mochi262.event.types.Event;
import net.minecraft.world.phys.Vec3;

public final class MovementSendEvent {
   private MovementSendEvent() {
   }

   public record After(float yaw, float pitch, Vec3 sentEye) implements Event {
      public After(float floatValue, float floatValue2) {
         this(floatValue, floatValue2, null);
      }
   }

   public record Before(float yaw, float pitch, Vec3 lastEye) implements Event {
      public Before(float floatValue, float floatValue2) {
         this(floatValue, floatValue2, null);
      }
   }
}
