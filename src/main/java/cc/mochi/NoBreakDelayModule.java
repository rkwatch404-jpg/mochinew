package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.mixin.ClientPlayerInteractionManagerMixin;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;

public class NoBreakDelayModule extends Module {
   public NoBreakDelayModule() {
      super("No Break Delay", "Removes the delay between breaking blocks.", ModuleCategory.PLAYER);
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (mc.field_1724 != null) {
         ThreadLocalRandom.current().nextInt(7);
         if (mc.field_1761 != null) {
            if (MinecraftClientAccess45.getInteractionManager(mc) instanceof ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor interactionManager2
               )
             {
               interactionManager2.setBlockBreakingCooldown(0);
            }

            return;
         }
      }
   }
}
