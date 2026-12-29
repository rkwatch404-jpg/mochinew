package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.mixin.MinecraftClientAccessor;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_746;

public final class AutoMLGModule extends Module {
   private boolean booleanState;
   private class_746 clientPlayerEntity;
   private int intState;
   private float pitch;
   private final BooleanSetting pickUpSetting;
   private final DoubleSetting fallDistanceSetting = new DoubleSetting("Fall Distance", 3.0, 40.0, 8.0, 1.0);
   private int intState2;
   private int intState3;
   private int counter;

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState();
   }

   private void updateState() {
      if (getClientPlayerEntity(this) != null && this.clientPlayerEntity == mc.field_1724) {
         if (getIntState2(this) >= 0) {
            ThreadLocalRandom.current().nextInt(12);
            if (this.intState3 >= 0 && mc.field_1724.method_31548().method_67532() == getIntState32(this)) {
               MinecraftClientAccess5.getPlayer(mc).method_31548().method_61496(this.intState2);
            }
         }

         if (getBooleanState(this)) {
            mc.field_1724.method_36457(getPitch(this));
         }
      }

      this.intState = 0;
      setCounter(this, 0);
      this.intState2 = -1;
      this.intState3 = -1;
      this.clientPlayerEntity = null;
      setBooleanState(this, false);
   }

   public static int getIntState2(AutoMLGModule autoMLGModule) {
      return autoMLGModule.intState2;
   }

   private void updateState2() {
      this.counter++;
      if (mc.field_1724.method_24828() || mc.field_1724.method_5799()) {
         int counter2 = getCounter(this);
         if (counter2 >= 3) {
            InventoryUtils.updateStateForItem(MinecraftClientAccess5.getBUCKET());
            int selectedSlot = MinecraftClientAccess5.getPlayer(mc).method_31548().method_67532();
            int selectedSlot2;
            if (selectedSlot != this.intState2 && mc.field_1724.method_31548().method_5438(selectedSlot).method_31574(class_1802.field_8550)) {
               ThreadLocalRandom.current().nextInt(14);
               selectedSlot2 = selectedSlot;
            } else {
               selectedSlot2 = -1;
            }

            this.intState3 = selectedSlot2;
            ((MinecraftClientAccessor)mc).invokeDoItemUse();
            this.intState = 3;
         }
      }
   }

   public static float getPitch(AutoMLGModule autoMLGModule) {
      return autoMLGModule.pitch;
   }

   public static void setIntState2(AutoMLGModule autoMLGModule, int intState22) {
      autoMLGModule.intState2 = intState22;
   }

   public static class_746 getClientPlayerEntity(AutoMLGModule autoMLGModule) {
      return autoMLGModule.clientPlayerEntity;
   }

   public static BooleanSetting getPickUpSetting(AutoMLGModule autoMLGModule) {
      return autoMLGModule.pickUpSetting;
   }

   public static void setCounter(AutoMLGModule autoMLGModule, int counter2) {
      autoMLGModule.counter = counter2;
   }

   private void updateState3() {
      if (!this.booleanState) {
         mc.field_1724.method_36457(89.5F);
         setBooleanState(this, true);
      } else if (MinecraftClientAccess5.getPlayer(mc).method_24828()) {
         setIntState(this, 3);
      } else {
         int intValue = this.computeInt();
         setCounter(this, this.counter + 1);
         if (intValue <= 2 && this.counter % 2 == 0) {
            InventoryUtils.updateStateForItem(class_1802.field_8705);
            int selectedSlot = mc.field_1724.method_31548().method_67532();
            this.intState3 = selectedSlot != getIntState2(this)
                  && mc.field_1724.method_31548().method_5438(selectedSlot).method_31574(MinecraftClientAccess5.getWATER_BUCKET())
               ? selectedSlot
               : -1;
            ((MinecraftClientAccessor)mc).invokeDoItemUse();
            this.intState = getPickUpSetting(this).getValue() ? 2 : 3;
            this.counter = 0;
         }
      }
   }

   public static void setIntState3(AutoMLGModule autoMLGModule, int intState32) {
      autoMLGModule.intState3 = intState32;
   }

   public static int getIntState(AutoMLGModule autoMLGModule) {
      return autoMLGModule.intState;
   }

   public static int getCounter(AutoMLGModule autoMLGModule) {
      return autoMLGModule.counter;
   }

   public static void setBooleanState(AutoMLGModule autoMLGModule, boolean booleanState2) {
      autoMLGModule.booleanState = booleanState2;
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      if (worldChangeEvent.getWorld() != MinecraftClientAccess5.getWorld(mc)) {
         this.updateState();
      }
   }

   @Override
   public void onDisable() {
      this.updateState();
      super.onDisable();
   }

   private int computeInt() {
      if (this.isWorldUnavailable()) {
         return 6;
      }

      class_2338 blockPos = MinecraftClientAccess5.getPlayer(mc).method_24515();
      int intValue = 1;

      do {
         class_2338 blockPos2 = blockPos.method_10087(intValue);
         if (!MinecraftClientAccess5.getWorld(mc).method_8320(blockPos2).method_26215()) {
            return intValue;
         }
      } while (++intValue <= 6);

      ThreadLocalRandom.current().nextInt(14);
      return 7;
   }

   public static int getIntState32(AutoMLGModule autoMLGModule) {
      return autoMLGModule.intState3;
   }

   public AutoMLGModule() {
      super("Auto MLG", "Places water before landing", -1, ModuleCategory.MOVEMENT);
      this.pickUpSetting = new BooleanSetting("Pick Up", true);
      this.intState2 = -1;
      this.intState3 = -1;
      Setting[] settingArray = new Setting[]{this.fallDistanceSetting, this.pickUpSetting};
      this.addSettings(settingArray);
   }

   public static void setIntState(AutoMLGModule autoMLGModule, int intState4) {
      autoMLGModule.intState = intState4;
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      label29:
      if (!this.isWorldUnavailable()) {
         if (getClientPlayerEntity(this) != null) {
            ThreadLocalRandom.current().nextInt(12);
            if (getClientPlayerEntity(this) != mc.field_1724) {
               break label29;
            }

            ThreadLocalRandom.current().nextInt(13);
         }

         if (getIntState(this) == 0) {
            ThreadLocalRandom.current().nextInt(8);
            this.updateState4();
         } else {
            int intState4 = getIntState(this);
            if (intState4 == 1) {
               this.updateState3();
            } else if (this.intState == 2) {
               this.updateState2();
            } else if (this.intState == 3) {
               this.updateState();
            }
         }

         return;
      }

      this.updateState();
   }

   public static boolean getBooleanState(AutoMLGModule autoMLGModule) {
      return autoMLGModule.booleanState;
   }

   private void updateState4() {
      if (!MinecraftClientAccess5.getPlayer(mc).method_24828()
         && !MinecraftClientAccess5.getPlayer(mc).method_5799()
         && !(mc.field_1724.field_6017 < this.fallDistanceSetting.getValue())) {
         double y = MinecraftClientAccess5.getPlayer(mc).method_18798().field_1351;
         if (!(y >= -0.6) && InventoryUtils.testItem4(class_1802.field_8705)) {
            this.clientPlayerEntity = mc.field_1724;
            setIntState2(this, mc.field_1724.method_31548().method_67532());
            this.pitch = mc.field_1724.method_36455();
            InventoryUtils.updateStateForItem(class_1802.field_8705);
            int selectedSlot = mc.field_1724.method_31548().method_67532();
            setIntState3(
               this,
               selectedSlot != getIntState2(this)
                     && mc.field_1724.method_31548().method_5438(selectedSlot).method_31574(MinecraftClientAccess5.getWATER_BUCKET())
                  ? selectedSlot
                  : -1
            );
            this.intState = 1;
            setCounter(this, 0);
            this.booleanState = false;
         }
      }
   }
}
