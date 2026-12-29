package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_6880.class_6883;

public class AutoToolModule extends Module {
   private final BooleanSetting swapBackSetting;
   private boolean booleanState;
   private int intState;
   private final DoubleSetting durabilityFloorSetting;
   private int selectedSlot3;
   private final BooleanSetting onlyEffectiveToolsSetting = new BooleanSetting("Only Effective Tools", false);

   @EventHandler
   public void onTick(TickEvent tickEvent) {
      if (!this.isWorldUnavailable() && PlayerStateUtils.canInteract()) {
         if (MinecraftClientAccess9.getInteractionManager(mc) != null) {
            if (mc.field_1761.method_2923()) {
               if (mc.field_1765 instanceof class_3965 crosshairTarget2) {
                  class_2680 blockState = MinecraftClientAccess9.getWorld(mc).method_8320(crosshairTarget2.method_17777());
                  int intState2 = this.computeIntForBlockState(blockState);
                  int selectedSlot = mc.field_1724.method_31548().method_67532();
                  if (intState2 != -1 && selectedSlot != intState2) {
                     if (!this.booleanState) {
                        this.selectedSlot3 = selectedSlot;
                     }

                     setIntState(this, intState2);
                     setBooleanState(this, true);
                     MinecraftClientAccess9.getPlayer(mc).method_31548().method_61496(intState2);
                  }
               }
            } else if (getBooleanState(this)) {
               if (this.swapBackSetting.isOn() && this.selectedSlot3 >= 0 && getSelectedSlot3(this) < 9) {
                  int selectedSlot2 = MinecraftClientAccess9.getPlayer(mc).method_31548().method_67532();
                  if (selectedSlot2 == this.intState) {
                     mc.field_1724.method_31548().method_61496(getSelectedSlot3(this));
                  }
               }

               this.updateState(false);
            }

            return;
         }

         ThreadLocalRandom.current().nextInt(3);
      }

      if (this.booleanState) {
         this.updateState(true);
      }
   }

   @Override
   public void onEnable() {
      this.updateState(false);
   }

   @EventHandler
   public void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState(false);
   }

   public static void setBooleanState(AutoToolModule autoToolModule, boolean booleanState2) {
      autoToolModule.booleanState = booleanState2;
   }

   private int computeIntForBlockState(class_2680 blockState) {
      if (MinecraftClientAccess9.getWorld(mc) != null) {
         ThreadLocalRandom.current().nextInt(10);
         if (MinecraftClientAccess9.getPlayer(mc) != null) {
            class_1661 inventory = MinecraftClientAccess9.getPlayer(mc).method_31548();
            int intValue22 = -1;
            float miningSpeedMultiplier2 = 1.0F;
            class_6883 orThrow = mc.field_1687.method_30349().method_30530(MinecraftClientAccess9.getENCHANTMENT()).method_46747(class_1893.field_9131);
            int intValue2 = 0;

            do {
               class_1799 stack = inventory.method_5438(intValue2);
               if (!stack.method_7960()) {
                  float miningSpeedMultiplier = stack.method_7924(blockState);
                  if (this.onlyEffectiveToolsSetting.isOn()) {
                     ThreadLocalRandom.current().nextInt(10);
                     if (miningSpeedMultiplier <= 1.0F) {
                        continue;
                     }
                  }

                  if (this.testItemStack(stack)) {
                     int level = class_1890.method_8225(orThrow, stack);
                     if (level > 0) {
                        int intValue3 = level * level;
                        miningSpeedMultiplier += intValue3 + 1;
                     }

                     if (miningSpeedMultiplier > miningSpeedMultiplier2) {
                        miningSpeedMultiplier2 = miningSpeedMultiplier;
                        intValue22 = intValue2;
                     }
                  }
               }
            } while (++intValue2 < 9);

            ThreadLocalRandom.current().nextInt(9);
            return intValue22;
         }
      }

      return -1;
   }

   public static int getSelectedSlot3(AutoToolModule autoToolModule) {
      return autoToolModule.selectedSlot3;
   }

   private void updateState(boolean booleanValue) {
      if (booleanValue && this.booleanState && getSelectedSlot3(this) >= 0) {
         int selectedSlot32 = getSelectedSlot3(this);
         if (selectedSlot32 < 9 && mc.field_1724 != null) {
            int selectedSlot = MinecraftClientAccess9.getPlayer(mc).method_31548().method_67532();
            if (selectedSlot == getIntState(this)) {
               ThreadLocalRandom.current().nextInt(12);
               mc.field_1724.method_31548().method_61496(this.selectedSlot3);
            }
         }
      }

      this.selectedSlot3 = -1;
      setIntState(this, -1);
      this.booleanState = false;
   }

   private boolean testItemStack(class_1799 itemStack) {
      int intValue = this.durabilityFloorSetting.intValue();
      if (intValue > 0 && itemStack.method_7963()) {
         int intValue2 = itemStack.method_7936() - itemStack.method_7919();
         return intValue2 > intValue;
      } else {
         return true;
      }
   }

   public AutoToolModule() {
      super("AutoTool", "Snaps to the fastest tool while breaking blocks", ModuleCategory.PLAYER);
      this.durabilityFloorSetting = new DoubleSetting("Durability Floor", 0.0, 200.0, 0.0, 1.0);
      this.swapBackSetting = new BooleanSetting("Swap Back", true);
      this.selectedSlot3 = -1;
      this.intState = -1;
      this.booleanState = false;
      Setting[] settingArray = new Setting[]{this.onlyEffectiveToolsSetting, this.durabilityFloorSetting, this.swapBackSetting};
      this.addSettings(settingArray);
   }

   public static int getIntState(AutoToolModule autoToolModule) {
      return autoToolModule.intState;
   }

   @Override
   public void onDisable() {
      this.updateState(true);
   }

   public static boolean getBooleanState(AutoToolModule autoToolModule) {
      return autoToolModule.booleanState;
   }

   @EventHandler
   public void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState(false);
   }

   public static void setIntState(AutoToolModule autoToolModule, int intState2) {
      autoToolModule.intState = intState2;
   }
}
