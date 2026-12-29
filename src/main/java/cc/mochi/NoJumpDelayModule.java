package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.mixin.LivingEntityAccessor;
import meteordevelopment.orbit.EventHandler;

public class NoJumpDelayModule extends Module {
   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (!this.isWorldUnavailable()) {
         ((LivingEntityAccessor)mc.field_1724).setJumpingCooldown(0);
      }
   }

   public NoJumpDelayModule() {
      super("No Jump Delay", "Removes the vanilla jump cooldown.", ModuleCategory.MOVEMENT);
   }
}
