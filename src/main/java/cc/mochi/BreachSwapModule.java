package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_3966;
import net.minecraft.class_7924;
import net.minecraft.class_9362;
import net.minecraft.class_6880.class_6883;

public class BreachSwapModule extends Module implements AttackInputBlocker, AttackTargetBlocker {
   private int intState;
   private int intState2;
   private class_1309 livingEntity;
   private final DoubleRangeSetting switchDelayTicksSetting;
   private long timestampMillis;
   private double y;
   private boolean booleanState;
   private final BooleanSetting swordOnlySetting;
   private boolean booleanState2;
   private final DoubleSetting maxFallHeightSetting;
   private int intState3;
   private int intState4;
   private final BooleanSetting ignoreShieldsSetting;
   private final BooleanSetting onlyCritsSetting = new BooleanSetting("Only Crits", true);

   @Override
   public void onEnable() {
      this.updateState2();
      setY(this, mc.field_1724 != null ? mc.field_1724.method_23318() : 0.0);
   }

   @Override
   public void onDisable() {
      if (mc.field_1724 != null && this.intState4 != -1) {
         this.updateState(this.intState4);
      }

      this.updateState2();
   }

   private boolean checkCondition() {
      if (mc.field_1724.method_24828()) {
         return true;
      }

      byte byteValue;
      if (MinecraftClientAccess13.getPlayer(mc).method_23318() - this.y <= this.maxFallHeightSetting.getValue()) {
         byteValue = 1;
      } else {
         byteValue = 0;
         ThreadLocalRandom.current().nextInt(12);
      }

      return byteValue != 0;
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (MinecraftClientAccess13.getPlayer(mc) != null) {
         if (CombatActionCoordinator.checkCondition()) {
            this.updateState2();
         } else if (!AutoStunModule.booleanState) {
            if (MinecraftClientAccess13.getPlayer(mc).method_24828()) {
               this.y = MinecraftClientAccess13.getPlayer(mc).method_23318();
            }

            if (getBooleanState2(this)) {
               if (System.currentTimeMillis() - this.timestampMillis >= 1L) {
                  this.updateState(this.intState);
                  if (getLivingEntity(this) != null && this.livingEntity.method_5805()) {
                     ThreadLocalRandom.current().nextInt(9);
                     MinecraftClientAccess13.setCrosshairTarget(mc, new class_3966(this.livingEntity));
                  }

                  if (!AttackActions.testMinecraftClient(mc, "combat.attack.breachswap")) {
                     if (this.intState4 != -1) {
                        this.updateState(this.intState4);
                     }

                     this.updateState2();
                     return;
                  }

                  ThreadLocalRandom.current().nextInt(3);
                  this.booleanState2 = false;
                  this.booleanState = true;
                  setTimestampMillis(this, System.currentTimeMillis());
                  setIntState2(this, 0);
               }
            } else if (getBooleanState(this)) {
               setIntState2(this, getIntState2(this) + 1);
               if (getIntState2(this) >= this.intState3) {
                  this.updateState(this.intState4);
                  this.updateState2();
               }
            }
         }
      }
   }

   public static void setTimestampMillis(BreachSwapModule breachSwapModule, long timestampMillis2) {
      breachSwapModule.timestampMillis = timestampMillis2;
   }

   private void updateState(int intValue) {
      if (intValue >= 0) {
         ThreadLocalRandom.current().nextInt(14);
         if (intValue < 9 && mc.field_1724.method_31548().method_67532() != intValue) {
            MinecraftClientAccess13.getPlayer(mc).method_31548().method_61496(intValue);
         }
      } else {
         ThreadLocalRandom.current().nextInt(6);
      }
   }

   public static class_1309 getLivingEntity(BreachSwapModule breachSwapModule) {
      return breachSwapModule.livingEntity;
   }

   private int computeInt() {
      class_6883 orThrow = mc.field_1687.method_30349().method_30530(class_7924.field_41265).method_46747(class_1893.field_50158);

      for (int intValue = 0; intValue < 9; intValue++) {
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue);
         class_1792 item = stack.method_7909();
         if (item instanceof class_9362) {
            if (class_1890.method_8225(orThrow, stack) > 0) {
               return intValue;
            }
         } else {
            ThreadLocalRandom.current().nextInt(5);
         }
      }

      return -1;
   }

   public static void setY(BreachSwapModule breachSwapModule, double y2) {
      breachSwapModule.y = y2;
   }

   @Override
   public boolean shouldBlockAttackTarget(class_1297 entity) {
      if (CombatActionCoordinator.checkCondition()) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(15);
      if (MinecraftClientAccess13.getBooleanState()) {
         return false;
      }

      if (MinecraftClientAccess13.getPlayer(mc) != null && MinecraftClientAccess13.getWorld(mc) != null) {
         if (!this.booleanState) {
            if (!this.booleanState2) {
               ThreadLocalRandom.current().nextInt(5);
               if (entity instanceof class_1309 entity2) {
                  return this.testLivingEntity(entity2);
               }

               return false;
            }

            ThreadLocalRandom.current().nextInt(8);
         }

         return true;
      } else {
         return false;
      }
   }

   public static void setIntState3(BreachSwapModule breachSwapModule, int intState32) {
      breachSwapModule.intState3 = intState32;
   }

   public static boolean getBooleanState2(BreachSwapModule breachSwapModule) {
      return breachSwapModule.booleanState2;
   }

   public static boolean getBooleanState(BreachSwapModule breachSwapModule) {
      return breachSwapModule.booleanState;
   }

   private void updateState2() {
      this.booleanState2 = false;
      setBooleanState(this, false);
      this.intState4 = -1;
      this.intState = -1;
      this.livingEntity = null;
      setTimestampMillis(this, 0L);
      setIntState3(this, 0);
      this.intState2 = 0;
   }

   public static void setIntState4(BreachSwapModule breachSwapModule, int intState42) {
      breachSwapModule.intState4 = intState42;
   }

   public static int getIntState2(BreachSwapModule breachSwapModule) {
      return breachSwapModule.intState2;
   }

   public boolean checkCondition2() {
      if (!getBooleanState(this) && !getBooleanState2(this)) {
         ThreadLocalRandom.current().nextInt(9);
         return false;
      } else {
         return true;
      }
   }

   public static void setBooleanState(BreachSwapModule breachSwapModule, boolean booleanState3) {
      breachSwapModule.booleanState = booleanState3;
   }

   public static void setIntState2(BreachSwapModule breachSwapModule, int intState22) {
      breachSwapModule.intState2 = intState22;
   }

   private boolean checkCondition3() {
      if (mc.field_1724.field_6017 > 0.0) {
         if (!MinecraftClientAccess13.getPlayer(mc).method_24828()) {
            if (!MinecraftClientAccess13.getPlayer(mc).method_6101()
               && !MinecraftClientAccess13.getPlayer(mc).method_5799()
               && !MinecraftClientAccess13.getPlayer(mc).method_3144()
               && !MinecraftClientAccess13.getPlayer(mc).method_5624()) {
               return true;
            }
         } else {
            ThreadLocalRandom.current().nextInt(13);
         }
      }

      return false;
   }

   @Override
   public boolean shouldBlockAttackInput() {
      if (CombatActionCoordinator.checkCondition()) {
         return false;
      }

      if (MinecraftClientAccess13.getBooleanState()) {
         return false;
      }

      ThreadLocalRandom.current().nextInt(12);
      if (MinecraftClientAccess13.getPlayer(mc) != null && mc.field_1687 != null && !this.booleanState && !this.booleanState2) {
         if (MinecraftClientAccess13.getCrosshairTarget(mc) instanceof class_3966 var1) {
            if (var1.method_17782() instanceof class_1309 entity2) {
               return this.testLivingEntity(entity2);
            }

            ThreadLocalRandom.current().nextInt(4);
         }

         return false;
      } else {
         return false;
      }
   }

   public static DoubleRangeSetting getSwitchDelayTicksSetting(BreachSwapModule breachSwapModule) {
      return breachSwapModule.switchDelayTicksSetting;
   }

   private boolean testLivingEntity(class_1309 livingEntity2) {
      if (this.ignoreShieldsSetting.isOn() && livingEntity2.method_6039()) {
         return false;
      }

      class_1799 mainHandStack = MinecraftClientAccess13.getPlayer(mc).method_6047();
      if (this.swordOnlySetting.isOn()) {
         ThreadLocalRandom.current().nextInt(5);
         if (!mainHandStack.method_31573(MinecraftClientAccess13.getSWORDS())) {
            return false;
         }
      }

      if (this.onlyCritsSetting.isOn() && !this.checkCondition3()) {
         return false;
      }

      if (!this.checkCondition()) {
         return false;
      }

      int intState5 = this.computeInt();
      if (intState5 == -1) {
         return false;
      }

      setIntState4(this, this.getSelectedSlot());
      this.intState = intState5;
      this.livingEntity = livingEntity2;
      this.booleanState2 = true;
      this.timestampMillis = System.currentTimeMillis();
      int intValue = (int)Math.round(this.switchDelayTicksSetting.getLowerValue2());
      int intValue2 = (int)Math.round(getSwitchDelayTicksSetting(this).getUpperValue3());
      int intState32;
      if (intValue >= intValue2) {
         ThreadLocalRandom.current().nextInt(17);
         intState32 = intValue;
      } else {
         intState32 = ThreadLocalRandom.current().nextInt(intValue, intValue2 + 1);
      }

      this.intState3 = intState32;
      return true;
   }

   public BreachSwapModule() {
      super("Breach Swap", "Switches to a Breach enchanted mace when attacking", ModuleCategory.COMBAT);
      this.ignoreShieldsSetting = new BooleanSetting("Ignore Shields", true);
      this.swordOnlySetting = new BooleanSetting("Sword Only", true);
      this.switchDelayTicksSetting = new DoubleRangeSetting("Switch Delay (Ticks)", 0.0, 10.0, 1.0, 5.0, 1.0);
      this.maxFallHeightSetting = new DoubleSetting("Max Fall Height", 0.0, 5.0, 1.5, 0.1);
      this.intState4 = -1;
      this.intState = -1;
      this.addSetting(this.onlyCritsSetting);
      this.addSetting(this.ignoreShieldsSetting);
      this.addSetting(this.swordOnlySetting);
      this.addSetting(this.switchDelayTicksSetting);
      this.addSetting(this.maxFallHeightSetting);
   }

   private int getSelectedSlot() {
      return mc.field_1724.method_31548().method_67532();
   }
}
