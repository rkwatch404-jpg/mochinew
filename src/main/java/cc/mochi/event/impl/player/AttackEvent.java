package cc.mochi262.event.impl.player;

import cc.mochi262.event.types.CancellableEvent;
import net.minecraft.world.entity.Entity;

public class AttackEvent extends CancellableEvent {
   Entity target;

   public Entity getTarget() {
      return this.target;
   }

   public AttackEvent(Entity target2) {
      this.target = target2;
   }
}
