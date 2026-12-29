package cc.mochi.event.impl.player;

import cc.mochi.event.types.CancellableEvent;
import net.minecraft.class_1297;

public class AttackEvent extends CancellableEvent {
   class_1297 target;

   public class_1297 getTarget() {
      return this.target;
   }

   public AttackEvent(class_1297 target2) {
      this.target = target2;
   }
}
