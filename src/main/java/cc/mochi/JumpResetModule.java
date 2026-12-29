package cc.mochi262;

import cc.mochi262.event.impl.network.PacketEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.types.TransferOrder;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1282;
import net.minecraft.class_1657;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_8143;
import net.minecraft.class_2338.class_2339;

public class JumpResetModule extends Module {
   private final DoubleSetting chanceSetting = new DoubleSetting("Chance %", 0.0, 100.0, 100.0, 1.0);
   private final DoubleRangeSetting delayMsSetting;
   private final BooleanSetting randomizationSetting = new BooleanSetting("Randomization", true);
   private long longState;

   private void updateState() {
      if (MinecraftClientAccess46.getPlayer(mc) != null && MinecraftClientAccess46.getOptions(mc) != null) {
         KeybindUtils.updateStateForKeyBinding(MinecraftClientAccess46.getJumpKey(mc.field_1690));
      }
   }

   public static BooleanSetting getRandomizationSetting(JumpResetModule jumpResetModule) {
      return jumpResetModule.randomizationSetting;
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      KeybindUtils.updateState2();
   }

   private boolean checkCondition() {
      class_238 boundingBox = mc.field_1724.method_5829();
      class_2338 blockPos = class_2338.method_49637(MinecraftClientAccess46.getMinX(boundingBox), boundingBox.field_1322, boundingBox.field_1321);
      class_2338 blockPos2 = class_2338.method_49637(
         boundingBox.field_1320, MinecraftClientAccess46.getMaxY(boundingBox), MinecraftClientAccess46.getMaxZ(boundingBox)
      );
      class_2339 mutable = new class_2339();

      for (int x = blockPos.method_10263(); x <= blockPos2.method_10263(); x++) {
         for (int y = blockPos.method_10264(); y <= blockPos2.method_10264(); y++) {
            for (int z = blockPos.method_10260(); z <= blockPos2.method_10260(); z++) {
               mutable.method_10103(x, y, z);
               class_2680 blockState = MinecraftClientAccess46.getWorld(mc).method_8320(mutable);
               if (blockState.method_26227().method_15767(class_3486.field_15517)) {
                  ThreadLocalRandom.current().nextInt(6);
                  return true;
               }

               if (blockState.method_26204() == class_2246.field_10343) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean checkCondition2() {
      double value = getChanceSetting(this).getValue();
      if (value >= 100.0) {
         return true;
      }

      if (value <= 0.0) {
         return false;
      }

      ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
      return threadLocalRandom.nextDouble(100.0) < value;
   }

   public JumpResetModule() {
      super("Jump Reset", "Jumps when a player's hit lands to turn knockback into height", ModuleCategory.MOVEMENT);
      this.delayMsSetting = new DoubleRangeSetting("Delay (ms)", 0.0, 1000.0, 0.0, 0.0, 1.0);
      this.longState = 0L;
      Setting[] settingArray = new Setting[]{this.chanceSetting, this.randomizationSetting, this.delayMsSetting};
      this.addSettings(settingArray);
   }

   public static void setLongState(JumpResetModule jumpResetModule, long longState2) {
      jumpResetModule.longState = longState2;
   }

   private long computeLong() {
      double doubleValue = Math.min(this.delayMsSetting.getLowerValue2(), getDelayMsSetting(this).getUpperValue3());
      double doubleValue2 = Math.max(this.delayMsSetting.getLowerValue2(), this.delayMsSetting.getUpperValue3());
      return getRandomizationSetting(this).isOn() && !(doubleValue >= doubleValue2)
         ? Math.max(0L, Math.round(ThreadLocalRandom.current().nextDouble(doubleValue, doubleValue2)))
         : Math.max(0L, Math.round(doubleValue));
   }

   public static DoubleRangeSetting getDelayMsSetting(JumpResetModule jumpResetModule) {
      return jumpResetModule.delayMsSetting;
   }

   private boolean checkCondition3() {
      if (mc.field_1724 != null) {
         if (mc.field_1687 != null) {
            if (!MinecraftClientAccess46.getPlayer(mc).method_5799() && !this.checkCondition()) {
               ThreadLocalRandom.current().nextInt(10);
               return true;
            }

            return false;
         }

         ThreadLocalRandom.current().nextInt(14);
      }

      return false;
   }

   @EventHandler
   private void onPacketEvent(PacketEvent packetEvent) {
      if (packetEvent.getOrder() == TransferOrder.RECEIVE
         && packetEvent.getPacket() instanceof class_8143 packet2
         && MinecraftClientAccess46.getPlayer(mc) != null
         && MinecraftClientAccess46.getWorld(mc) != null
         && packet2.comp_1267() == MinecraftClientAccess46.getPlayer(mc).method_5628()) {
         class_1282 damageSource = packet2.method_49071(mc.field_1687);
         if (damageSource.method_5529() instanceof class_1657 var4 && var4 != mc.field_1724) {
            this.updateState2();
            return;
         }
      }
   }

   private void updateState2() {
      if (this.isEnabled() && MinecraftClientAccess46.getPlayer(mc) != null && mc.field_1687 != null) {
         if (MinecraftClientAccess46.getCurrentScreen(mc) != null) {
            ThreadLocalRandom.current().nextInt(5);
         } else {
            long longValue = System.currentTimeMillis();
            if (longValue >= this.longState) {
               ThreadLocalRandom.current().nextInt(6);
               if (!MinecraftClientAccess46.getPlayer(mc).method_5765()) {
                  if (MinecraftClientAccess46.getPlayer(mc).method_24828()) {
                     if (this.checkCondition3()) {
                        if (this.checkCondition2()) {
                           this.updateState();
                           setLongState(this, longValue + this.computeLong());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static DoubleSetting getChanceSetting(JumpResetModule jumpResetModule) {
      return jumpResetModule.chanceSetting;
   }

   @Override
   public void onDisable() {
      KeybindUtils.updateState();
      setLongState(this, 0L);
   }
}
