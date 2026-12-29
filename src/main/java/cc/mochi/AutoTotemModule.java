package cc.mochi262;

import cc.mochi262.event.impl.network.PacketEvent;
import cc.mochi262.event.impl.player.TickEndEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.render.Render2DEvent;
import cc.mochi262.event.types.TransferOrder;
import cc.mochi262.mixin.HandledScreenAccessor;
import cc.mochi262.utils.combat.SystemInputSimulator;
import cc.mochi262.utils.keybinding.simulation.ClickSimulator;
import cc.mochi262.utils.keybinding.simulation.CursorMovementSimulator;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2663;
import net.minecraft.class_465;
import net.minecraft.class_490;
import net.minecraft.class_640;
import org.lwjgl.glfw.GLFW;

public class AutoTotemModule extends Module {
   private final BooleanSetting strictTickPacingSetting;
   private final DoubleSetting silentRetriesSetting;
   private final CursorMovementSimulator cursorMovementSimulator;
   private final ChoiceSetting cursorModeSetting;
   private final DoubleSetting fumbleDelayMsSetting;
   private int intState;
   private final HotbarSlotSetting hotbarSlotSetting;
   private final ChoiceSetting openModeSetting;
   private long longState;
   private final BooleanSetting legitFallbackSetting;
   private final BooleanSetting autoCloseSetting;
   private final BooleanSetting autoOpenInvSetting;
   private final BooleanSetting clickSimSetting;
   private boolean booleanState;
   private final Stopwatch stopwatch;
   private int intState2;
   private final BooleanSetting hotbarSetting;
   private final DoubleSetting cursorSpeedSetting;
   private final DoubleSetting retryDelayMsSetting;
   private final BooleanSetting debugMessagesSetting;
   private final Random random;
   private boolean booleanState2;
   private final DoubleSetting fastDelayMsSetting;
   private long longState2;
   private long longState3;
   private final BooleanSetting simCursorSetting;
   private class_1735 slot;
   private final DoubleSetting fumbleChanceSetting;

   public static Random getRandom(AutoTotemModule autoTotemModule) {
      return autoTotemModule.random;
   }

   public static HotbarSlotSetting getHotbarSlotSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.hotbarSlotSetting;
   }

   public static void setIntState(AutoTotemModule autoTotemModule, int intState3) {
      autoTotemModule.intState = intState3;
   }

   private Boolean valueOf() {
      return !this.equals();
   }

   @EventHandler
   private void onTickEndEvent(TickEndEvent tickEndEvent) {
      if (this.intState2 == 4) {
         if (mc.field_1724 != null) {
            if (this.strictTickPacingSetting.isOn() && !HotbarSelectionManager.checkCondition2()) {
               return;
            }

            if (InventoryPlayerAccess.getCurrentScreen(mc) == null) {
               this.updateState8();
            } else if (mc.field_1755 instanceof class_490 var2 && getSlot(this) != null && this.testHandledScreen2(var2, getSlot(this))) {
               this.updateState2(3, 60 + getRandom(this).nextInt(60));
            }

            return;
         }

         ThreadLocalRandom.current().nextInt(10);
      }
   }

   public static void setLongState3(AutoTotemModule autoTotemModule, long longState32) {
      autoTotemModule.longState3 = longState32;
   }

   public static BooleanSetting getClickSimSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.clickSimSetting;
   }

   private boolean equals() {
      return getOpenModeSetting(this).equals("Silent");
   }

   private Boolean computeBoolean() {
      byte byteValue;
      if (!this.equals()) {
         byteValue = 1;
         ThreadLocalRandom.current().nextInt(16);
      } else {
         byteValue = 0;
      }

      return byteValue != 0;
   }

   private void updateState() {
      if (!PlayerStateUtils.isPlayerUnavailable() && InventoryPlayerAccess.getInteractionManager(mc) != null) {
         if (InventoryPlayerAccess.getCurrentScreen(mc) == null) {
            this.updateState4();
         } else if (mc.field_1755 instanceof class_490 currentScreen2) {
            this.updateStateForHandledScreen(currentScreen2);
         } else {
            HotbarSelectionManager.updateState3(this);
            this.updateState6();
         }
      } else {
         HotbarSelectionManager.updateState3(this);
         this.updateState6();
      }
   }

   public static CursorMovementSimulator getCursorMovementSimulator(AutoTotemModule autoTotemModule) {
      return autoTotemModule.cursorMovementSimulator;
   }

   private boolean testHandledScreen(class_465 handledScreen, class_1735 slot2) {
      if (!getSimCursorSetting(this).isOn()) {
         ThreadLocalRandom.current().nextInt(11);
         getCursorMovementSimulator(this).cancel();
         return true;
      }

      ThreadLocalRandom.current().nextInt(16);
      if (this.testHandledScreen3(handledScreen, slot2) && mc.method_22683() != null) {
         HandledScreenAccessor handledScreen2 = (HandledScreenAccessor)handledScreen;
         double doubleValue = handledScreen2.getX() + InventoryPlayerAccess.getX(slot2) + 8.0;
         double doubleValue2 = handledScreen2.getY() + InventoryPlayerAccess.getY(slot2);
         double doubleValue3 = doubleValue2 + 8.0;
         if (!getCursorMovementSimulator(this)
            .moveToScaled(
               handledScreen.field_22789,
               handledScreen.field_22790,
               doubleValue,
               doubleValue3,
               this.cursorSpeedSetting.getValue(),
               this.cursorModeSetting.getSelected()
            )) {
            return false;
         }

         double scaledCursorX = SystemInputSimulator.getScaledCursorX(handledScreen.field_22789);
         double scaledCursorY = SystemInputSimulator.getScaledCursorY(handledScreen.field_22790);
         if (handledScreen2.getFocusedSlot() == slot2) {
            double doubleValue4 = Math.abs(scaledCursorX - doubleValue);
            if (doubleValue4 <= 10.0 && Math.abs(scaledCursorY - doubleValue3) <= 10.0) {
               return true;
            }
         }

         return false;
      } else {
         getCursorMovementSimulator(this).cancel();
         return false;
      }
   }

   public static int getIntState(AutoTotemModule autoTotemModule) {
      return autoTotemModule.intState;
   }

   private void updateState2(int intState22, long longValue) {
      this.intState2 = intState22;
      this.longState2 = Math.max(0L, longValue);
      getStopwatch(this).updateTimestampMillis();
   }

   private static boolean isOf(class_1799 itemStack) {
      return itemStack.method_31574(class_1802.field_8288);
   }

   private void updateState3() {
      if (!this.booleanState2) {
         if (getDebugMessagesSetting(this).isOn()) {
            this.booleanState2 = true;
            ChatMessages.updateState4("AutoTotem: the server ignored the silent swap, using the inventory instead.");
            return;
         }

         ThreadLocalRandom.current().nextInt(15);
      }
   }

   public static void setLongState(AutoTotemModule autoTotemModule, long longState4) {
      autoTotemModule.longState = longState4;
   }

   public static DoubleSetting getSilentRetriesSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.silentRetriesSetting;
   }

   private void updateState4() {
      if (this.checkCondition4()) {
         HotbarSelectionManager.updateState3(this);
         this.updateState6();
      } else if (!this.checkCondition2()) {
         ThreadLocalRandom.current().nextInt(7);
         HotbarSelectionManager.updateState3(this);
         this.updateState6();
      } else if (!this.equals()) {
         this.updateState5(false);
      } else {
         ThreadLocalRandom.current().nextInt(17);
         if (getIntState(this) >= this.silentRetriesSetting.intValue()) {
            if (!this.legitFallbackSetting.isOn()) {
               HotbarSelectionManager.updateState3(this);
               this.updateState6();
            } else {
               this.updateState3();
               this.updateState5(true);
            }
         } else {
            switch (getIntState2(this)) {
               case 0:
                  if (this.computeInt() < 0) {
                     this.updateState6();
                     return;
                  }

                  long longValue = 832511365944333811L;
                  longValue = 832511365944333811L;
                  long longValue2 = 622590302L;
                  int intValue = 622590302;
                  int intValue2 = 622590298;
                  byte byteValue = 4;
                  intValue = 622590302;
                  int intValue3 = 622590298;
                  this.updateState2(4, this.computeLong2());
                  return;
               case 1:
               case 2:
               case 3:
               case 6:
               default:
                  this.updateState6();
                  break;
               case 4:
                  HotbarSelectionManager.updateState(this);
                  ThreadLocalRandom.current().nextInt(16);
                  return;
               case 5:
                  if (this.checkCondition4()) {
                     this.updateState10();
                     return;
                  }

                  if (!this.checkCondition3()) {
                     return;
                  }

                  long longValue3 = -6150436293652969885L;
                  longValue3 = -6150436293652969885L;
                  long longValue4 = 2860497754L;
                  int intValue4 = -1434469542;
                  int intValue5 = -1434469541;
                  intValue4 = -1434469541;
                  int intValue6 = -1434469541;
                  intValue4 = -1434469542;
                  int intValue7 = 1434469540;
                  setIntState(this, this.intState + 1);
                  if (this.intState >= getSilentRetriesSetting(this).intValue()) {
                     this.updateState6();
                     return;
                  }

                  this.updateState2(7, Math.round(this.retryDelayMsSetting.getValue()));
                  return;
               case 7:
                  ThreadLocalRandom.current().nextInt(11);
                  if (!this.checkCondition3()) {
                     return;
                  }

                  setIntState22(this, 0);
                  return;
            }
         }
      }
   }

   public static boolean getBooleanState(AutoTotemModule autoTotemModule) {
      return autoTotemModule.booleanState;
   }

   private static boolean isOf2(class_1799 itemStack) {
      return itemStack.method_31574(InventoryPlayerAccess.getTOTEM_OF_UNDYING());
   }

   @Override
   public void onDisable() {
      HotbarSelectionManager.updateState3(this);
      this.updateState6();
      super.onDisable();
   }

   public static class_1735 getSlot(AutoTotemModule autoTotemModule) {
      return autoTotemModule.slot;
   }

   public static void setSlot(AutoTotemModule autoTotemModule, class_1735 slot2) {
      autoTotemModule.slot = slot2;
   }

   private class_1735 computeSlotForHandledScreen(class_465 handledScreen, class_1735 slot2) {
      if (slot2 != null && slot2.method_7681() && slot2.method_7677().method_31574(class_1802.field_8288)) {
         ThreadLocalRandom.current().nextInt(12);
         if (!this.isOn() || slot2.method_34266() != this.hotbarSlotSetting.getSlotIndex()) {
            return slot2;
         }
      }

      return this.computeSlotForHandledScreen2(handledScreen);
   }

   public static BooleanSetting getSimCursorSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.simCursorSetting;
   }

   private static boolean isOf3(class_1799 itemStack) {
      return itemStack.method_31574(class_1802.field_8288);
   }

   public static void setIntState22(AutoTotemModule autoTotemModule, int intState22) {
      autoTotemModule.intState2 = intState22;
   }

   public static BooleanSetting getDebugMessagesSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.debugMessagesSetting;
   }

   public static long getLongState3(AutoTotemModule autoTotemModule) {
      return autoTotemModule.longState3;
   }

   private boolean checkCondition() {
      if (mc.method_22683() == null) {
         return false;
      }

      long handle = mc.method_22683().method_4490();
      return GLFW.glfwGetWindowAttrib(handle, 131073) == 1;
   }

   public static ChoiceSetting getOpenModeSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.openModeSetting;
   }

   public static BooleanSetting getHotbarSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.hotbarSetting;
   }

   public static long getLongState2(AutoTotemModule autoTotemModule) {
      return autoTotemModule.longState2;
   }

   private long computeLong() {
      int latency = 0;
      if (mc.method_1562() != null) {
         class_640 playerListEntry = mc.method_1562().method_2871(InventoryPlayerAccess.getPlayer(mc).method_5667());
         if (playerListEntry != null) {
            latency = playerListEntry.method_2959();
         }
      }

      return Math.max(200L, Math.min(1000L, 150L + latency));
   }

   public AutoTotemModule() {
      super("Auto Totem", "Keeps a totem in your offhand or a chosen hotbar slot", ModuleCategory.PLAYER);
      String[] stringArray = new String[]{"Silent", "Legit"};
      this.openModeSetting = new ChoiceSetting("Open Mode", "Silent", stringArray);
      this.hotbarSetting = new BooleanSetting("Hotbar", false);
      this.hotbarSlotSetting = new HotbarSlotSetting("Hotbar Slot", 1);
      this.silentRetriesSetting = new DoubleSetting("Silent Retries", 0.0, 5.0, 2.0, 1.0);
      this.retryDelayMsSetting = new DoubleSetting("Retry Delay (ms)", 0.0, 500.0, 120.0, 5.0);
      this.legitFallbackSetting = new BooleanSetting("Legit Fallback", true);
      this.strictTickPacingSetting = new BooleanSetting("Strict Tick Pacing", true);
      this.autoOpenInvSetting = new BooleanSetting("Auto Open Inv", true);
      this.autoCloseSetting = new BooleanSetting("Auto Close", true);
      this.clickSimSetting = new BooleanSetting("ClickSim", false);
      this.simCursorSetting = new BooleanSetting("SimCursor", false);
      this.cursorSpeedSetting = new DoubleSetting("Cursor Speed", 1.0, 100.0, 18.0, 1.0);
      stringArray = new String[]{"Smooth", "Heuristic", "Instant"};
      this.cursorModeSetting = new ChoiceSetting("Cursor Mode", "Smooth", stringArray);
      this.fastDelayMsSetting = new DoubleSetting("Fast Delay (ms)", 0.0, 300.0, 67.0, 1.0);
      this.fumbleDelayMsSetting = new DoubleSetting("Fumble Delay (ms)", 0.0, 800.0, 325.0, 1.0);
      this.fumbleChanceSetting = new DoubleSetting("Fumble Chance %", 0.0, 100.0, 55.0, 1.0);
      this.debugMessagesSetting = new BooleanSetting("Debug Messages", false);
      this.random = new Random();
      this.cursorMovementSimulator = new CursorMovementSimulator();
      this.stopwatch = new Stopwatch();
      this.intState2 = 0;
      Setting[] settingArray = new Setting[]{this.openModeSetting, this.hotbarSetting, this.hotbarSlotSetting};
      this.addSettings(settingArray);
      Setting[] settingArray2 = new Setting[]{this.silentRetriesSetting, this.retryDelayMsSetting, this.legitFallbackSetting, this.strictTickPacingSetting};
      this.addSettings(settingArray2);
      Setting[] settingArray3 = new Setting[]{
         this.autoOpenInvSetting, this.autoCloseSetting, this.clickSimSetting, this.simCursorSetting, this.cursorSpeedSetting, this.cursorModeSetting
      };
      this.addSettings(settingArray3);
      this.addSettings(this.fastDelayMsSetting, this.fumbleDelayMsSetting, this.fumbleChanceSetting, this.debugMessagesSetting);
      this.hotbarSlotSetting.setVisibility(() -> this.hotbarSetting.isOn());
      this.silentRetriesSetting.setVisibility(() -> this.equals());
      this.retryDelayMsSetting.setVisibility(() -> this.equals());
      this.legitFallbackSetting.setVisibility(() -> this.equals());
      this.autoOpenInvSetting.setVisibility(() -> this.valueOf());
      this.autoCloseSetting.setVisibility(() -> this.computeBoolean());
      this.cursorSpeedSetting.setVisibility(() -> this.simCursorSetting.isOn());
      this.cursorModeSetting.setVisibility(() -> this.simCursorSetting.isOn());
   }

   private boolean isOn() {
      return getHotbarSetting(this).isOn();
   }

   public static void setBooleanState2(AutoTotemModule autoTotemModule, boolean booleanState22) {
      autoTotemModule.booleanState2 = booleanState22;
   }

   private boolean checkCondition2() {
      ThreadLocalRandom.current().nextInt(3);
      int intValue = InventoryUtils.computeIntForPredicate(objectValue -> isOf2((class_1799)objectValue));
      return intValue != -1;
   }

   public static Stopwatch getStopwatch(AutoTotemModule autoTotemModule) {
      return autoTotemModule.stopwatch;
   }

   private boolean checkCondition3() {
      return getStopwatch(this).checkCondition(getLongState2(this));
   }

   public static DoubleSetting getFumbleChanceSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.fumbleChanceSetting;
   }

   @Override
   public void onEnable() {
      setIntState(this, 0);
      setBooleanState2(this, false);
      setLongState(this, 0L);
      this.longState3 = 0L;
      this.updateState6();
      super.onEnable();
   }

   private void updateState5(boolean booleanValue) {
      switch (this.intState2) {
         case 0:
         case 3:
         case 6:
            if (!booleanValue && !getAutoOpenInvSetting(this).isOn()) {
               this.updateState6();
               return;
            }

            this.updateState2(1, this.computeLong2());
            break;
         case 1:
            if (!this.checkCondition3()) {
               return;
            }

            long longValue = -1972723289528930733L;
            longValue = -1972723289528930733L;
            long longValue2 = 2753325874L;
            int intValue = -1541641422;
            int intValue2 = -1541641421;
            byte byteValue = 0;
            intValue = -1541641422;
            int intValue3 = -1541641421;
            this.booleanState = true;
            mc.method_1507(new class_490(mc.field_1724));
            this.updateState2(2, 0L);
            break;
         case 2:
            if (!this.checkCondition3()) {
               return;
            }

            this.updateState6();
            break;
         case 4:
         case 5:
         default:
            this.updateState6();
      }
   }

   private long computeLong2() {
      byte byteValue;
      if (this.random.nextInt(100) < (int)getFumbleChanceSetting(this).getValue()) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      byte byteValue2 = byteValue;
      double doubleValue = byteValue2 != 0 ? getFumbleDelayMsSetting(this).getValue() : this.fastDelayMsSetting.getValue();
      double doubleValue2;
      if (byteValue2 != 0) {
         doubleValue2 = 50.0;
      } else {
         doubleValue2 = 20.0;
      }

      double doubleValue22 = doubleValue2;
      long longValue = Math.round(doubleValue + getRandom(this).nextGaussian() * doubleValue22);
      return Math.max(1L, Math.min(longValue, 1500L));
   }

   private boolean testHandledScreen2(class_465 handledScreen, class_1735 slot2) {
      if (getSimCursorSetting(this).isOn() && !this.testHandledScreen(handledScreen, slot2)) {
         return false;
      }

      byte byteValue;
      if (!this.isOn()) {
         byteValue = 1;
      } else {
         byteValue = 20;
         ThreadLocalRandom.current().nextInt(17);
         byteValue = 0;
      }

      byte byteValue2 = byteValue;
      if (byteValue2 != 0 && getClickSimSetting(this).isOn() && this.checkCondition()) {
         ClickSimulator.tapKey(InventoryPlayerAccess.getSwapHandsKey(InventoryPlayerAccess.getOptions(mc)));
         HotbarSelectionManager.updateState6();
         return true;
      }

      if (this.isOn()) {
         InventoryUtils.updateState2(slot2.field_7874, getHotbarSlotSetting(this).getSlotIndex());
      } else {
         InventoryUtils.updateState(InventoryPlayerAccess.getId(slot2));
      }

      return true;
   }

   public static int getIntState2(AutoTotemModule autoTotemModule) {
      return autoTotemModule.intState2;
   }

   private boolean testHandledScreen3(class_465 handledScreen, class_1735 slot2) {
      if (mc.field_1724 != null && mc.field_1755 == handledScreen && mc.field_1724.field_7512 == handledScreen.method_17577()) {
         ThreadLocalRandom.current().nextInt(5);
         if (slot2 != null
            && InventoryPlayerAccess.getSlots(handledScreen.method_17577()).contains(slot2)
            && slot2.method_7681()
            && slot2.method_7677().method_31574(class_1802.field_8288)) {
            return true;
         }
      }

      return false;
   }

   private void updateState6() {
      HotbarSelectionManager.updateState3(this);
      this.cursorMovementSimulator.cancel();
      this.intState2 = 0;
      this.longState2 = 0L;
      getStopwatch(this).updateTimestampMillis();
      this.slot = null;
      this.booleanState = false;
   }

   private int computeInt() {
      int intValue = InventoryUtils.computeIntForPredicate(objectValue -> isOf((class_1799)objectValue));
      return intValue < 0 ? -1 : InventoryUtils.computeInt2(intValue);
   }

   private boolean checkCondition4() {
      return this.isOn()
         ? InventoryUtils.testItem(this.hotbarSlotSetting.getSlotIndex(), class_1802.field_8288)
         : InventoryUtils.testItem3(class_1802.field_8288);
   }

   public static BooleanSetting getAutoOpenInvSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.autoOpenInvSetting;
   }

   private void updateState7() {
      HotbarSelectionManager.updateState3(this);
      if (getBooleanState(this) && this.autoCloseSetting.isOn()) {
         this.updateState2(6, 100 + getRandom(this).nextInt(100));
      } else {
         this.updateState6();
      }
   }

   private void updateState8() {
      int intValue = this.computeInt();
      if (intValue < 0) {
         this.updateState6();
      } else {
         ThreadLocalRandom.current().nextInt(15);
         if (this.isOn()) {
            InventoryUtils.updateState2(intValue, getHotbarSlotSetting(this).getSlotIndex());
         } else {
            InventoryUtils.updateState(intValue);
         }

         this.updateState2(5, this.computeLong());
      }
   }

   private void updateState9() {
      if (getBooleanState(this)) {
         if (mc.field_1724 != null && mc.field_1755 != null) {
            ThreadLocalRandom.current().nextInt(13);
            mc.field_1724.method_7346();
         }
      } else {
         ThreadLocalRandom.current().nextInt(13);
      }
   }

   private class_1735 computeSlotForHandledScreen2(class_465 handledScreen) {
      boolean on = this.simCursorSetting.isOn();
      double doubleValue;
      if (on) {
         doubleValue = SystemInputSimulator.getScaledCursorX(handledScreen.field_22789);
      } else {
         doubleValue = 0.0;
      }

      double doubleValue2 = doubleValue;
      if (on) {
         doubleValue = SystemInputSimulator.getScaledCursorY(handledScreen.field_22790);
      } else {
         doubleValue = 0.0;
      }

      double doubleValue3 = doubleValue;
      return InventoryUtils.computeSlotForHandledScreen(handledScreen, objectValue -> isOf3((class_1799)objectValue), doubleValue2, doubleValue3, on);
   }

   private void updateState10() {
      long longState4 = System.currentTimeMillis();
      long longValue2 = longState4 - getLongState(this);
      byte byteValue;
      if (longValue2 < 3000L) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      byte byteValue2 = byteValue;
      longValue2 = longState4 - getLongState3(this);
      byte byteValue3;
      if (longValue2 < 3000L) {
         byteValue3 = 1;
      } else {
         byteValue3 = 0;
      }

      int intState3;
      label23: {
         byte byteValue32 = byteValue3;
         if (byteValue2 != 0) {
            if (byteValue32 == 0) {
               intState3 = getIntState(this) + 1;
               break label23;
            }

            ThreadLocalRandom.current().nextInt(15);
         }

         intState3 = 0;
      }

      this.intState = intState3;
      setLongState(this, longState4);
      this.updateState6();
   }

   @EventHandler
   private void onRender2D(Render2DEvent render2DEvent) {
      int intState22 = getIntState2(this);
      if (intState22 == 4
         && this.simCursorSetting.isOn()
         && mc.field_1755 instanceof class_490 var2
         && this.slot != null
         && ((class_1723)var2.method_17577()).field_7761.contains(this.slot)) {
         ThreadLocalRandom.current().nextInt(11);
         if (getSlot(this).method_7681()
            && getSlot(this).method_7677().method_31574(InventoryPlayerAccess.getTOTEM_OF_UNDYING())
            && !PlayerStateUtils.isPlayerUnavailable()) {
            this.testHandledScreen(var2, this.slot);
            return;
         }
      }

      getCursorMovementSimulator(this).cancel();
   }

   public static long getLongState(AutoTotemModule autoTotemModule) {
      return autoTotemModule.longState;
   }

   @EventHandler
   private void onPacketEvent(PacketEvent packetEvent) {
      if (packetEvent.getOrder() == TransferOrder.RECEIVE && InventoryPlayerAccess.getPlayer(mc) != null) {
         if (packetEvent.getPacket() instanceof class_2663 var2) {
            if (var2.method_11470() == 35) {
               class_1297 entity = var2.method_11469(mc.field_1687);
               if (entity != null && entity.equals(mc.field_1724)) {
                  setLongState3(this, System.currentTimeMillis());
               }
            }
         }
      }
   }

   public static DoubleSetting getFumbleDelayMsSetting(AutoTotemModule autoTotemModule) {
      return autoTotemModule.fumbleDelayMsSetting;
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      HotbarSelectionManager.updateState2();
      this.updateState();
   }

   private void updateStateForHandledScreen(class_465 handledScreen) {
      if (!handledScreen.method_17577().method_34255().method_7960()) {
         HotbarSelectionManager.updateState3(this);
         setSlot(this, null);
         this.updateState2(3, 200L);
      } else {
         switch (getIntState2(this)) {
            case 0:
            case 1:
            case 2:
               if (this.checkCondition4()) {
                  this.updateState7();
                  return;
               }

               byte byteValue = 13;
               ThreadLocalRandom.current().nextInt(8);
               if (!this.checkCondition2()) {
                  this.updateState6();
                  return;
               }

               this.updateState2(3, getRandom(this).nextInt(50));
               break;
            case 3:
               if (!this.checkCondition3()) {
                  return;
               }

               if (this.checkCondition4()) {
                  this.updateState7();
                  return;
               }

               class_1735 slot2 = this.computeSlotForHandledScreen2(handledScreen);
               if (slot2 == null) {
                  this.updateState6();
                  return;
               }

               setSlot(this, slot2);
               long longValue = 2786715607052543387L;
               longValue = 2786715607052543387L;
               long longValue2 = 2704604528L;
               int intValue = -1590362768;
               int intValue2 = -1590362764;
               byte byteValue2 = 0;
               intValue = -1590362768;
               int intValue3 = -1590362764;
               this.updateState2(4, this.computeLong2());
               break;
            case 4:
               this.slot = this.computeSlotForHandledScreen(handledScreen, getSlot(this));
               if (getSlot(this) == null) {
                  this.updateState6();
                  return;
               }

               if (!this.testHandledScreen(handledScreen, getSlot(this))) {
                  return;
               }

               HotbarSelectionManager.updateState(this);
               break;
            case 5:
            default:
               this.updateState6();
               break;
            case 6:
               if (!this.checkCondition3()) {
                  return;
               }

               this.updateState9();
               this.updateState6();
         }
      }
   }
}
