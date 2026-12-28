package cc.mochi.event.impl.world;

import cc.mochi.event.types.Event;
import net.minecraft.class_638;

public class WorldChangeEvent implements Event {
   class_638 world;

   public class_638 getWorld() {
      return this.world;
   }

   public WorldChangeEvent(class_638 world2) {
      this.world = world2;
   }
}
