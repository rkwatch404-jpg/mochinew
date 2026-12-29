package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_418;

public class AutoRespawnModule extends Module {
   private int counter;
   private final DoubleSetting delayTicksSetting = new DoubleSetting("Delay (ticks)", 0.0, 40.0, 0.0, 1.0);

   public AutoRespawnModule() {
      super("Auto Respawn", "Respawns you automatically after death.", ModuleCategory.PLAYER);
      this.addSetting(this.delayTicksSetting);
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      ThreadLocalRandom.current().nextInt(15);
      if (MinecraftClientAccess3.getPlayer(mc) != null) {
         ThreadLocalRandom.current().nextInt(13);
         if (!(mc.field_1755 instanceof class_418)) {
            setCounter(this, 0);
         } else if (this.counter++ >= getDelayTicksSetting(this).intValue()) {
            setCounter(this, 0);
            mc.field_1724.method_7331();
            mc.method_1507(null);
         }
      }
   }

   public static void setCounter(AutoRespawnModule autoRespawnModule, int counter2) {
      autoRespawnModule.counter = counter2;
   }

   public static DoubleSetting getDelayTicksSetting(AutoRespawnModule autoRespawnModule) {
      return autoRespawnModule.delayTicksSetting;
   }

   @Override
   public void onDisable() {
      this.counter = 0;
   }
}
