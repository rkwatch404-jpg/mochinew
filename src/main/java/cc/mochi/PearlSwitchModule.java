package cc.mochi262;

import cc.mochi262.event.impl.combat.PearlThrowEvent;
import cc.mochi262.event.impl.player.ItemUseEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.mixin.MinecraftClientAccessor;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_239.class_240;

public class PearlSwitchModule extends Module {
   private long longState;
   private final BooleanSetting swordSetting = new BooleanSetting("Sword", true);
   private int intState;
   private int intState2;
   private long timestampMillis;
   private final BooleanSetting totemSetting = new BooleanSetting("Totem", true);
   private final DoubleRangeSetting randomizationMsSetting = new DoubleRangeSetting("Randomization (ms)", 0.0, 100.0, 0.0, 10.0, 1.0);

   public static void setTimestampMillis(PearlSwitchModule pearlSwitchModule, long timestampMillis2) {
      pearlSwitchModule.timestampMillis = timestampMillis2;
   }

   public static int getIntState2(PearlSwitchModule pearlSwitchModule) {
      return pearlSwitchModule.intState2;
   }

   private boolean testItemStack(class_1799 itemStack) {
      if (itemStack.method_7960()) {
         return false;
      }

      if (this.swordSetting.isOn() && itemStack.method_31573(PearlItemAccess.getSWORDS())) {
         return true;
      }

      if (getTotemSetting(this).isOn()) {
         ThreadLocalRandom.current().nextInt(3);
         if (itemStack.method_31574(PearlItemAccess.getTOTEM_OF_UNDYING())) {
            return true;
         }
      }

      return false;
   }

   public static BooleanSetting getTotemSetting(PearlSwitchModule pearlSwitchModule) {
      return pearlSwitchModule.totemSetting;
   }

   @EventHandler
   private void onItemUse(ItemUseEvent itemUseEvent) {
      if (!this.isWorldUnavailable() && getIntState(this) == 0) {
         if (mc.field_1765 != null && mc.field_1765.method_17783() == class_240.field_1332) {
            ThreadLocalRandom.current().nextInt(13);
            return;
         }

         if (this.testItemStack(mc.field_1724.method_6047()) && !this.checkCondition()) {
            int intValue = this.computeInt();
            if (intValue != -1) {
               itemUseEvent.cancel();
               setIntState2(this, mc.field_1724.method_31548().method_67532());
               PearlItemAccess.getPlayer(mc).method_31548().method_61496(intValue);
               setLongState(this, this.computeLong());
               this.timestampMillis = System.currentTimeMillis();
               setIntState(this, 1);
            }
         }
      }
   }

   @Override
   public void onEnable() {
      setIntState(this, 0);
      this.intState2 = -1;
   }

   public static void setIntState2(PearlSwitchModule pearlSwitchModule, int intState22) {
      pearlSwitchModule.intState2 = intState22;
   }

   public static void setIntState(PearlSwitchModule pearlSwitchModule, int intState3) {
      pearlSwitchModule.intState = intState3;
   }

   public static int getIntState(PearlSwitchModule pearlSwitchModule) {
      return pearlSwitchModule.intState;
   }

   public static long getLongState(PearlSwitchModule pearlSwitchModule) {
      return pearlSwitchModule.longState;
   }

   public static DoubleRangeSetting getRandomizationMsSetting(PearlSwitchModule pearlSwitchModule) {
      return pearlSwitchModule.randomizationMsSetting;
   }

   private boolean checkCondition() {
      class_1799 offHandStack = PearlItemAccess.getPlayer(mc).method_6079();
      if (offHandStack.method_7960()) {
         return false;
      } else if (offHandStack.method_7976() != PearlItemAccess.getNONE()) {
         return true;
      } else if (offHandStack.method_7967()) {
         return true;
      } else {
         return ItemStackAccess.testItemStack(offHandStack)
            ? true
            : offHandStack.method_31574(PearlItemAccess.getENDER_PEARL())
               || offHandStack.method_31574(class_1802.field_8543)
               || offHandStack.method_31574(class_1802.field_8803)
               || offHandStack.method_31574(PearlItemAccess.getSPLASH_POTION())
               || offHandStack.method_31574(PearlItemAccess.getLINGERING_POTION())
               || offHandStack.method_31574(PearlItemAccess.getWATER_BUCKET())
               || offHandStack.method_31574(PearlItemAccess.getBUCKET());
      }
   }

   @Override
   public void onDisable() {
      if (getIntState2(this) != -1 && PearlItemAccess.getPlayer(mc) != null) {
         PearlItemAccess.getPlayer(mc).method_31548().method_61496(this.intState2);
      }

      ThreadLocalRandom.current().nextInt(9);
      this.intState2 = -1;
      setIntState(this, 0);
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (PearlItemAccess.getPlayer(mc) != null) {
         if (this.intState == 1) {
            if (System.currentTimeMillis() - getTimestampMillis(this) < getLongState(this)) {
               return;
            }

            int intValue = this.computeInt();
            if (intValue != -1 && PearlItemAccess.getPlayer(mc).method_31548().method_67532() != intValue) {
               mc.field_1724.method_31548().method_61496(intValue);
            }

            MochiClient.INSTANCE.getMochiEventBus().post(new PearlThrowEvent());
            this.invokeDoItemUse();
            setTimestampMillis(this, System.currentTimeMillis());
            this.intState = 2;
         } else if (getIntState(this) == 2) {
            long longValue = System.currentTimeMillis() - getTimestampMillis(this);
            if (longValue >= 50L) {
               this.updateState();
            }
         }
      }
   }

   public static long getTimestampMillis(PearlSwitchModule pearlSwitchModule) {
      return pearlSwitchModule.timestampMillis;
   }

   private void updateState() {
      if (getIntState2(this) != -1 && mc.field_1724.method_31548().method_67532() != this.intState2) {
         PearlItemAccess.getPlayer(mc).method_31548().method_61496(getIntState2(this));
      }

      setIntState2(this, -1);
      this.intState = 0;
   }

   private int computeInt() {
      for (int intValue = 0; intValue < 9; intValue++) {
         ThreadLocalRandom.current().nextInt(13);
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue);
         if (!stack.method_7960()) {
            if (stack.method_31574(class_1802.field_8634)) {
               return intValue;
            }
         } else {
            ThreadLocalRandom.current().nextInt(17);
         }
      }

      return -1;
   }

   private void invokeDoItemUse() {
      ((MinecraftClientAccessor)mc).invokeDoItemUse();
   }

   public static void setLongState(PearlSwitchModule pearlSwitchModule, long longState2) {
      pearlSwitchModule.longState = longState2;
   }

   public PearlSwitchModule() {
      super("Pearl Switch", "Right click with a sword or totem to swap to a pearl, throw it, then swap back.", ModuleCategory.MOVEMENT);
      this.intState = 0;
      this.intState2 = -1;
      this.timestampMillis = 0L;
      this.longState = 0L;
      Setting[] settingArray = new Setting[]{this.swordSetting, this.totemSetting, this.randomizationMsSetting};
      this.addSettings(settingArray);
   }

   private long computeLong() {
      long longValue2 = Math.max(0L, (long)this.randomizationMsSetting.getLowerValue2());
      long longValue3 = Math.max(0L, (long)getRandomizationMsSetting(this).getUpperValue3());
      if (longValue3 < longValue2) {
         long longValue = longValue2;
         longValue2 = longValue3;
         longValue3 = longValue;
      } else {
         ThreadLocalRandom.current().nextInt(3);
      }

      return longValue3 == longValue2 ? longValue2 : longValue2 + (long)(Math.random() * (longValue3 - longValue2 + 1L));
   }
}
