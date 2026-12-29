package cc.mochi262.event.impl.world;

import cc.mochi262.event.types.Event;
import net.minecraft.client.multiplayer.ClientLevel;

public class WorldChangeEvent implements Event {
   ClientLevel world;

   public ClientLevel getWorld() {
      return this.world;
   }

   public WorldChangeEvent(ClientLevel world2) {
      this.world = world2;
   }
}
