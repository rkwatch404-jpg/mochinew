package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;

public class TotemHitModule extends Module {
   private long timestampMillis;
   private final DoubleSetting switchDelaySetting = new DoubleSetting("Switch Delay", 10.0, 100.0, 30.0, 1.0);
   private boolean booleanState;
   private boolean pressed2;
   private int intState = -1;

   public static void setPressed2(TotemHitModule totemHitModule, boolean pressed22) {
      totemHitModule.pressed2 = pressed22;
   }

   @EventHandler
   public void onTick(TickEvent tickEvent) {
      if (!this.isWorldUnavailable()) {
         if (this.booleanState && System.currentTimeMillis() - this.timestampMillis >= this.switchDelaySetting.getValue()) {
            if (getIntState(this) != -1) {
               MinecraftClientAccess37.getPlayer(mc).method_31548().method_61496(this.intState);
               setIntState(this, -1);
            }

            this.booleanState = false;
         }

         boolean pressed = MinecraftClientAccess37.getAttackKey(MinecraftClientAccess37.getOptions(mc)).method_1434();
         if (pressed) {
            if (!getPressed2(this)) {
               if (MinecraftClientAccess37.getPlayer(mc).method_6047().method_7909() == MinecraftClientAccess37.getTOTEM_OF_UNDYING()) {
                  class_239 crosshairTarget = mc.field_1765;
                  if (crosshairTarget != null && crosshairTarget.method_17783() == class_240.field_1331) {
                     class_1297 entity = ((class_3966)crosshairTarget).method_17782();
                     if (entity != null) {
                        ThreadLocalRandom.current().nextInt(15);
                        int intValue = this.computeInt();
                        if (intValue != -1) {
                           setIntState(this, MinecraftClientAccess37.getPlayer(mc).method_31548().method_67532());
                           mc.field_1724.method_31548().method_61496(intValue);
                           AttackActions.testMinecraftClient(mc, "combat.attack.totemhit");
                           this.timestampMillis = System.currentTimeMillis();
                           setBooleanState(this, true);
                        } else {
                           ThreadLocalRandom.current().nextInt(16);
                        }
                     }
                  }
               }
            } else {
               ThreadLocalRandom.current().nextInt(15);
            }
         }

         this.pressed2 = pressed;
      }
   }

   private int computeInt() {
      for (int intValue = 0; intValue < 9; intValue++) {
         if (MinecraftClientAccess37.getPlayer(mc).method_31548().method_5438(intValue).method_31573(MinecraftClientAccess37.getSWORDS())) {
            return intValue;
         }
      }

      return -1;
   }

   public static void setIntState(TotemHitModule totemHitModule, int intState2) {
      totemHitModule.intState = intState2;
   }

   public static int getIntState(TotemHitModule totemHitModule) {
      return totemHitModule.intState;
   }

   public static boolean getPressed2(TotemHitModule totemHitModule) {
      return totemHitModule.pressed2;
   }

   public TotemHitModule() {
      super("Totem Hit", "Switches to sword when attacking with totem", ModuleCategory.COMBAT);
      this.booleanState = false;
      this.timestampMillis = 0L;
      this.pressed2 = false;
      this.addSettings(this.switchDelaySetting);
   }

   @Override
   public void onDisable() {
      if (this.intState != -1) {
         ThreadLocalRandom.current().nextInt(5);
         ThreadLocalRandom.current().nextInt(17);
         MinecraftClientAccess37.getPlayer(mc).method_31548().method_61496(this.intState);
         setIntState(this, -1);
      }

      this.booleanState = false;
      setPressed2(this, false);
   }

   public static void setBooleanState(TotemHitModule totemHitModule, boolean booleanState2) {
      totemHitModule.booleanState = booleanState2;
   }
}
