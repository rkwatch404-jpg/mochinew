package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.mixin.MinecraftClientAccessor;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3489;
import net.minecraft.class_3965;

public final class KeyAnchorModule extends Module {
   private boolean booleanState;
   private boolean booleanState2;
   private boolean booleanState3;
   private boolean booleanState4;
   private final DoubleSetting delayMSSetting;
   private final DoubleSetting restoreDelayMsSetting;
   private final KeybindSetting activationKeySetting = new KeybindSetting("Activation Key", 88, false);
   private int intState;
   private long longState;
   private final Stopwatch stopwatch;

   public static void setIntState(KeyAnchorModule keyAnchorModule, int intState2) {
      keyAnchorModule.intState = intState2;
   }

   private boolean testSetting(Setting setting) {
      return setting instanceof KeybindSetting && !setting.equals(this.activationKeySetting);
   }

   public static int getIntState(KeyAnchorModule keyAnchorModule) {
      return keyAnchorModule.intState;
   }

   public static void setLongState(KeyAnchorModule keyAnchorModule, long longState2) {
      keyAnchorModule.longState = longState2;
   }

   public static Stopwatch getStopwatch(KeyAnchorModule keyAnchorModule) {
      return keyAnchorModule.stopwatch;
   }

   private void updateState() {
      if (MinecraftClientAccess22.getCrosshairTarget(mc) instanceof class_3965 crosshairTarget2) {
         class_2338 blockPos = crosshairTarget2.method_17777();
         class_2680 blockState = mc.field_1687.method_8320(blockPos);
         if (!blockState.method_26215()) {
            if (blockState.method_26204() != MinecraftClientAccess22.getRESPAWN_ANCHOR()) {
               class_2338 blockPos2 = blockPos.method_10093(crosshairTarget2.method_17780());
               if (this.testBlockPos(blockPos2)) {
                  ThreadLocalRandom.current().nextInt(14);
                  if (!this.booleanState3 && this.testItem(class_1802.field_23141)) {
                     this.booleanState3 = true;
                     ((MinecraftClientAccessor)mc).invokeDoItemUse();
                  }
               }
            } else {
               int intValue = (Integer)blockState.method_11654(MinecraftClientAccess22.getCHARGES());
               if (intValue > 0) {
                  if (this.testItem(class_1802.field_8288) || this.checkCondition()) {
                     ((MinecraftClientAccessor)mc).invokeDoItemUse();
                     this.updateState3();
                     setBooleanState3(this, true);
                  }
               } else if (this.testItem(class_1802.field_8801)) {
                  ((MinecraftClientAccessor)mc).invokeDoItemUse();
                  setBooleanState3(this, true);
               }
            }
         }
      }
   }

   public static KeybindSetting getActivationKeySetting(KeyAnchorModule keyAnchorModule) {
      return keyAnchorModule.activationKeySetting;
   }

   private void updateState2() {
      if (getBooleanState2(this)) {
         if (this.intState != -1) {
            mc.field_1724.method_31548().method_61496(getIntState(this));
         }

         this.booleanState2 = false;
         setIntState(this, -1);
         setBooleanState(this, false);
         this.longState = 0L;
      }
   }

   @Override
   public void onDisable() {
      this.updateState2();
      super.onDisable();
   }

   public static boolean getBooleanState4(KeyAnchorModule keyAnchorModule) {
      return keyAnchorModule.booleanState4;
   }

   private void updateState3() {
      if (getIntState(this) != -1) {
         this.booleanState = true;
         setLongState(this, System.currentTimeMillis() + this.restoreDelayMsSetting.intValue());
      }
   }

   public static boolean getBooleanState2(KeyAnchorModule keyAnchorModule) {
      return keyAnchorModule.booleanState2;
   }

   public static void setBooleanState(KeyAnchorModule keyAnchorModule, boolean booleanState5) {
      keyAnchorModule.booleanState = booleanState5;
   }

   @Override
   public void onEnable() {
      this.booleanState4 = false;
      this.booleanState2 = false;
      this.intState = -1;
      this.booleanState3 = false;
      setBooleanState(this, false);
      this.longState = 0L;
      getStopwatch(this).updateTimestampMillis();
      super.onEnable();
   }

   public static void setBooleanState3(KeyAnchorModule keyAnchorModule, boolean booleanState32) {
      keyAnchorModule.booleanState3 = booleanState32;
   }

   public static void setBooleanState2(KeyAnchorModule keyAnchorModule, boolean booleanState22) {
      keyAnchorModule.booleanState2 = booleanState22;
   }

   private boolean testBlockPos(class_2338 blockPos) {
      if (mc.field_1687 != null) {
         if (mc.field_1724 != null) {
            double doubleValue = MinecraftClientAccess22.getPlayer(mc).method_73189().method_1022(class_243.method_24953(blockPos));
            if (doubleValue > 4.5) {
               return false;
            }

            if (!mc.field_1687.method_8320(blockPos).method_26215()) {
               return false;
            }

            ThreadLocalRandom.current().nextInt(9);
            class_2338 blockPos2 = MinecraftClientAccess22.getPlayer(mc).method_24515();
            return !blockPos.equals(blockPos2) && !blockPos.equals(blockPos2.method_10084());
         }

         ThreadLocalRandom.current().nextInt(13);
      }

      return false;
   }

   private void updateState4() {
      if (this.intState != -1) {
         MinecraftClientAccess22.getPlayer(mc).method_31548().method_61496(getIntState(this));
      }
   }

   public KeyAnchorModule() {
      super("Key Anchor", "Automatically places and explodes respawn anchors for PvP", -1, ModuleCategory.COMBAT);
      this.delayMSSetting = new DoubleSetting("Delay (MS)", 1.0, 500.0, 50.0, 1.0);
      this.restoreDelayMsSetting = new DoubleSetting("Restore Delay (ms)", 0.0, 1000.0, 100.0, 1.0);
      this.stopwatch = new Stopwatch();
      this.booleanState4 = false;
      this.booleanState2 = false;
      this.intState = -1;
      this.booleanState3 = false;
      this.booleanState = false;
      this.longState = 0L;
      Setting[] settingArray = new Setting[]{this.activationKeySetting, this.delayMSSetting, this.restoreDelayMsSetting};
      this.addSettings(settingArray);
      this.getSettings().removeIf(objectValue -> this.testSetting((Setting)objectValue));
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (!this.isWorldUnavailable() && this.isEnabled() && mc.field_1755 == null) {
         boolean booleanState42 = KeybindUtils.checkCondition2(getActivationKeySetting(this).getKeyCode());
         if (booleanState42 && !getBooleanState4(this)) {
            ThreadLocalRandom.current().nextInt(13);
            this.updateState5();
         } else if (!booleanState42 && this.booleanState4) {
            this.updateState2();
         } else if (!booleanState42) {
            setBooleanState3(this, false);
         }

         setBooleanState4(this, booleanState42);
         if (getBooleanState2(this) && getStopwatch(this).checkCondition(this.delayMSSetting.intValue())) {
            this.updateState();
            getStopwatch(this).updateTimestampMillis();
         }

         if (this.booleanState) {
            ThreadLocalRandom.current().nextInt(16);
            if (System.currentTimeMillis() >= this.longState) {
               this.updateState4();
               this.booleanState = false;
            }
         }
      }
   }

   public static void setBooleanState4(KeyAnchorModule keyAnchorModule, boolean booleanState42) {
      keyAnchorModule.booleanState4 = booleanState42;
   }

   @Override
   public int getKeyCode() {
      return -1;
   }

   private boolean testItem(class_1792 item) {
      int intValue = 0;

      do {
         class_1799 stack = MinecraftClientAccess22.getPlayer(mc).method_31548().method_5438(intValue);
         if (!stack.method_7960() && stack.method_7909() == item) {
            MinecraftClientAccess22.getPlayer(mc).method_31548().method_61496(intValue);
            return true;
         }
      } while (++intValue < 9);

      return false;
   }

   private boolean checkCondition() {
      int intValue = 0;

      do {
         ThreadLocalRandom.current().nextInt(14);
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue);
         if (!stack.method_7960() && stack.method_31573(class_3489.field_42611)) {
            mc.field_1724.method_31548().method_61496(intValue);
            return true;
         }
      } while (++intValue < 9);

      return false;
   }

   private void updateState5() {
      if (!this.booleanState2) {
         setBooleanState2(this, true);
         setIntState(this, mc.field_1724.method_31548().method_67532());
         this.booleanState3 = false;
         getStopwatch(this).updateTimestampMillis();
      }
   }
}
