package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_304;
import net.minecraft.class_7172;

public final class SprintModule extends Module {
   public SprintModule() {
      super("Sprint", "Makes you automatically sprint", -1, ModuleCategory.MOVEMENT);
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (this.isWorldUnavailable()) {
         ThreadLocalRandom.current().nextInt(16);
      } else {
         if ((Boolean)mc.field_1690.method_42450().method_41753()) {
            class_7172 sprintToggled = mc.field_1690.method_42450();
            sprintToggled.method_41748(false);
         } else {
            ThreadLocalRandom.current().nextInt(11);
         }

         class_304 sprintKey = GameOptionsAccess2.getSprintKey(GameOptionsAccess2.getOptions(mc));
         sprintKey.method_23481(true);
      }
   }
}
