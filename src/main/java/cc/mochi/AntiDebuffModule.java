package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_746;

public class AntiDebuffModule extends Module {
   private static AntiDebuffModule antiDebuffModule;

   public static boolean checkCondition() {
      AntiDebuffModule antiDebuffModule2 = antiDebuffModule;
      return antiDebuffModule2 != null && antiDebuffModule2.isEnabled();
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (!this.isWorldUnavailable()) {
         class_746 player = mc.field_1724;
         if (player instanceof class_746) {
            player.field_44911 = 0.0F;
            player.field_44912 = 0.0F;
            return;
         }
      }
   }

   public AntiDebuffModule() {
      super("Anti Debuff", "Removes blindness darkness and nausea visuals.", ModuleCategory.RENDER);
      antiDebuffModule = this;
   }
}
