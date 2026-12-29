package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.TickEndEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.render.Render2DEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.mixin.HandledScreenAccessor;
import cc.mochi262.mixin.KeyBindingAccessor;
import cc.mochi262.utils.combat.SystemInputSimulator;
import cc.mochi262.utils.keybinding.simulation.CursorGlide;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import java.util.function.IntToDoubleFunction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_304;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class PotRefillModule extends Module {
   private class_1735 slot;
   private long longState;
   private final DoubleSetting healingThresholdSetting;
   private final KeybindSetting refillKeySetting;
   private long timestampMillis;
   private class_1735 slot2;
   private final Random random;
   private PotionRefillSlotMove potionRefillSlotMove;
   private final DoubleRangeSetting clickDelayMsSetting;
   private long longState2;
   private final Stopwatch stopwatch;
   private int counter;
   private final ChoiceSetting refillMethodSetting;
   private final DoubleSetting cursorSpeedSetting;
   private int intState;
   private int intState2;
   private int intState3;
   private boolean booleanState;
   private boolean booleanState2;
   private final BooleanSetting strictTickPacingSetting;
   private class_1735 slot3;
   private final ChoiceSetting modeSetting;
   private int intState4;
   private final BooleanSetting autoRefillSetting;
   private final BooleanSetting restoreTotemsSetting;
   private final HotbarPatternSetting hotbarPatternSetting = new HotbarPatternSetting("Hotbar Pattern");
   private PotionRefillSlotMove potionRefillSlotMove2;
   private final boolean[] booleanArray2;
   private final CursorGlide cursorGlide;
   private int intState5;
   private String string;
   private PotionRefillState potionRefillState;
   private final BooleanSetting healingFallbackSetting;
   private boolean booleanState3;

   public static CursorGlide getCursorGlide(PotRefillModule potRefillModule) {
      return potRefillModule.cursorGlide;
   }

   public static PotionRefillState getOPENING() {
      return PotionRefillState.OPENING;
   }

   public static Stopwatch getStopwatch(PotRefillModule potRefillModule) {
      return potRefillModule.stopwatch;
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      HotbarSelectionManager.updateState2();
      if (!PlayerStateUtils.isPlayerUnavailable() && MinecraftClientAccess51.getInteractionManager(mc) != null) {
         setIntState3(this, HotbarSelectionManager.checkCondition3() ? this.intState3 + 1 : 0);
         boolean booleanState22 = this.checkCondition3();
         byte byteValue;
         if (booleanState22 && !this.booleanState2) {
            byteValue = 17;
            ThreadLocalRandom.current().nextInt(14);
            byteValue = 1;
         } else {
            byteValue = 0;
         }

         byte byteValue2 = byteValue;
         this.booleanState2 = booleanState22;
         if (getPotionRefillState(this) == PotionRefillState.IDLE && (byteValue2 != 0 || this.checkCondition4())) {
            this.updateState(byteValue2 != 0);
         }

         if (this.potionRefillState != PotionRefillState.IDLE) {
            if (this.booleanState3 == this.equals()) {
               this.updateState7(0L);
            } else {
               byteValue = 18;
               ThreadLocalRandom.current().nextInt(15);
               if (getBooleanState3(this)) {
                  this.updateState5();
               } else {
                  this.updateState3();
               }
            }
         }
      } else {
         this.updateState10();
      }
   }

   public static void setPotionRefillSlotMove2(PotRefillModule potRefillModule, PotionRefillSlotMove potionRefillSlotMove22) {
      potRefillModule.potionRefillSlotMove2 = potionRefillSlotMove22;
   }

   private boolean checkCondition() {
      if (this.potionRefillState != PotionRefillState.IDLE
         && this.potionRefillState != PotionRefillState.SILENT
         && this.potionRefillState != PotionRefillState.OPENING) {
         ThreadLocalRandom.current().nextInt(7);
         if (!getBooleanState3(this) && MinecraftClientAccess51.getPlayer(mc) != null && MinecraftClientAccess51.getInteractionManager(mc) != null) {
            return true;
         }
      }

      return false;
   }

   public static void setIntState5(PotRefillModule potRefillModule, int intState52) {
      potRefillModule.intState5 = intState52;
   }

   public static void setSlot2(PotRefillModule potRefillModule, class_1735 slot22) {
      potRefillModule.slot2 = slot22;
   }

   public static PotionRefillState getPotionRefillState(PotRefillModule potRefillModule) {
      return potRefillModule.potionRefillState;
   }

   public static long getLongState2(PotRefillModule potRefillModule) {
      return potRefillModule.longState2;
   }

   private boolean testInventoryScreen(class_490 inventoryScreen) {
      return !getString(this).equals(HotbarPatternCapture.computeStringForItemStack(((class_1723)inventoryScreen.method_17577()).method_34255()));
   }

   private boolean checkCondition2() {
      int intState42 = getIntState4(this);
      if ((this.intState4 = intState42 + 1) > this.intState) {
         this.updateState7(3000L);
         return false;
      } else {
         ThreadLocalRandom.current().nextInt(7);
         return true;
      }
   }

   public static void setSlot3(PotRefillModule potRefillModule, class_1735 slot32) {
      potRefillModule.slot3 = slot32;
   }

   public static PotionRefillState getRETURN() {
      return PotionRefillState.RETURN;
   }

   private void updateState(boolean booleanValue) {
      Arrays.fill(this.booleanArray2, false);
      this.potionRefillSlotMove = null;
      this.intState5 = 0;
      setCounter(this, 0);
      if (this.hotbarPatternSetting.hasPatterns() && this.computePotionRefillSlotMoveForIntToDoubleFunction(null) != null) {
         setIntState4(this, 0);
         int intValue = this.computeInt();
         setIntState(this, intValue * 3 * 2);
         setBooleanState3(this, !this.equals());
         if (this.booleanState3) {
            if (MinecraftClientAccess51.getCurrentScreen(mc) != null) {
               return;
            }

            this.updateStateForPotionRefillState(PotionRefillState.SILENT, this.computeLong2());
         } else if (mc.field_1755 instanceof class_490) {
            setBooleanState(this, false);
            this.updateStateForPotionRefillState(PotionRefillState.SETTLE, this.computeLong());
         } else if (mc.field_1755 == null) {
            this.updateStateForPotionRefillState(PotionRefillState.OPENING, booleanValue ? 0L : this.computeLong2());
         }
      }
   }

   public static boolean getBooleanState(PotRefillModule potRefillModule) {
      return potRefillModule.booleanState;
   }

   public static void setIntState4(PotRefillModule potRefillModule, int intState42) {
      potRefillModule.intState4 = intState42;
   }

   private long computeLong() {
      return 20L + this.random.nextInt(30);
   }

   public static void setString(PotRefillModule potRefillModule, String string2) {
      potRefillModule.string = string2;
   }

   public static void setBooleanState(PotRefillModule potRefillModule, boolean booleanState4) {
      potRefillModule.booleanState = booleanState4;
   }

   public static PotionRefillState getCLOSING() {
      return PotionRefillState.CLOSING;
   }

   private void updateState2() {
      if (mc.field_1755 instanceof class_490) {
         ThreadLocalRandom.current().nextInt(10);
         setBooleanState(this, false);
         this.updateStateForPotionRefillState(PotionRefillState.SETTLE, this.computeLong());
      } else {
         if (MinecraftClientAccess51.getCurrentScreen(mc) == null && !mc.field_1761.method_2895()) {
            ThreadLocalRandom.current().nextInt(11);
            if (!MinecraftClientAccess51.getPlayer(mc).method_6115() && this.stopwatch.checkCondition(getLongState2(this))) {
               mc.method_1507(new class_490(MinecraftClientAccess51.getPlayer(mc)));
               setBooleanState(this, true);
               this.updateStateForPotionRefillState(PotionRefillState.SETTLE, this.computeLong());
               return;
            }

            return;
         }

         this.updateState7(0L);
      }
   }

   public static Random getRandom(PotRefillModule potRefillModule) {
      return potRefillModule.random;
   }

   public static int getIntState2(PotRefillModule potRefillModule) {
      return potRefillModule.intState2;
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState10();
   }

   public static void setSlot(PotRefillModule potRefillModule, class_1735 slot4) {
      potRefillModule.slot = slot4;
   }

   private void updateState3() {
      if (getPotionRefillState(this) == PotionRefillState.OPENING) {
         this.updateState2();
      } else if (MinecraftClientAccess51.getCurrentScreen(mc) instanceof class_490 currentScreen42) {
         this.updateState6();
         this.counter++;
         this.updateStateForInventoryScreen2(currentScreen42);
      } else {
         this.updateState7(3000L);
      }
   }

   private void updateStateForInventoryScreen(class_490 inventoryScreen) {
      class_1799 cursorStack = ((class_1723)inventoryScreen.method_17577()).method_34255();
      switch (this.potionRefillState) {
         case SETTLE:
         case PLAN:
            if (!getStopwatch(this).checkCondition(this.longState2)) {
               return;
            }

            if (!cursorStack.method_7960()) {
               this.updateState7(3000L);
               return;
            }

            this.updateStateForInventoryScreen5(inventoryScreen);
            break;
         case SOURCE:
            if (!this.slot2.method_7681() || !getString(this).equals(HotbarPatternCapture.computeStringForItemStack(getSlot2(this).method_7677()))) {
               this.updateStateForPotionRefillState(PotionRefillState.PLAN, 0L);
               return;
            }

            this.updateStateForInventoryScreen4(inventoryScreen);
            break;
         case TARGET:
         case RETURN:
            if (cursorStack.method_7960()) {
               this.updateStateForPotionRefillState(PotionRefillState.PLAN, this.computeLong2());
               return;
            }

            this.updateStateForInventoryScreen4(inventoryScreen);
            break;
         case CLOSING:
            if (!this.stopwatch.checkCondition(getLongState2(this))) {
               return;
            }

            if (getBooleanState(this)) {
               if (cursorStack.method_7960()) {
                  MinecraftClientAccess51.getPlayer(mc).method_7346();
               }
            } else {
               ThreadLocalRandom.current().nextInt(5);
            }

            this.updateState8();
      }
   }

   public static PotionRefillState getTARGET() {
      return PotionRefillState.TARGET;
   }

   public static boolean getBooleanState3(PotRefillModule potRefillModule) {
      return potRefillModule.booleanState3;
   }

   private void updateState4() {
      if (this.booleanState) {
         this.slot3 = null;
         PotionRefillState closing = PotionRefillState.CLOSING;
         Random random2 = getRandom(this);
         this.updateStateForPotionRefillState(closing, 60L + random2.nextInt(50));
      } else {
         this.updateState8();
      }
   }

   public static int getIntState4(PotRefillModule potRefillModule) {
      return potRefillModule.intState4;
   }

   private boolean checkCondition3() {
      int keyCode = getRefillKeySetting(this).getKeyCode();
      if (keyCode == -1 || keyCode == 0) {
         return false;
      } else {
         return mc.field_1755 != null && !(mc.field_1755 instanceof class_490) ? false : KeybindUtils.checkCondition2(keyCode);
      }
   }

   public static PotionRefillSlotMove getPotionRefillSlotMove(PotRefillModule potRefillModule) {
      return potRefillModule.potionRefillSlotMove;
   }

   @EventHandler
   private void onTickEnd(TickEndEvent tickEndEvent) {
      if (MinecraftClientAccess51.getPlayer(mc) != null && mc.field_1761 != null && this.potionRefillState == PotionRefillState.SILENT) {
         this.updateState9();
      }
   }

   public static int getIntState5(PotRefillModule potRefillModule) {
      return potRefillModule.intState5;
   }

   public static boolean[] getBooleanArray2(PotRefillModule potRefillModule) {
      return potRefillModule.booleanArray2;
   }

   public static PotionRefillSlotMove getPotionRefillSlotMove2(PotRefillModule potRefillModule) {
      return potRefillModule.potionRefillSlotMove2;
   }

   public static void setCounter(PotRefillModule potRefillModule, int counter2) {
      potRefillModule.counter = counter2;
   }

   private void updateStateForInventoryScreen2(class_490 inventoryScreen) {
      int intValue = 0;

      while (true) {
         ThreadLocalRandom.current().nextInt(7);
         if (intValue >= 4) {
            return;
         }

         PotionRefillState potionRefillState2 = this.potionRefillState;
         this.updateStateForInventoryScreen(inventoryScreen);
         if (getPotionRefillState(this) == potionRefillState2 || !this.checkCondition()) {
            return;
         }

         ThreadLocalRandom.current().nextInt(9);
         intValue++;
      }
   }

   public static String getString(PotRefillModule potRefillModule) {
      return potRefillModule.string;
   }

   private void updateState5() {
      if (mc.field_1755 != null) {
         this.updateState7(0L);
      } else if (this.computePotionRefillSlotMoveForIntToDoubleFunction(null) == null) {
         this.updateState8();
      } else if (mc.field_1724.method_6115() || !this.stopwatch.checkCondition(this.longState2)) {
         HotbarSelectionManager.updateState3(this);
      } else if (this.strictTickPacingSetting.isOn()) {
         HotbarSelectionManager.updateState(this);
      } else {
         ThreadLocalRandom.current().nextInt(8);
      }
   }

   private static boolean isEmpty(class_490 inventoryScreen) {
      return ((class_1723)inventoryScreen.method_17577()).method_34255().method_7960();
   }

   private static boolean testPotionRefillState(PotionRefillState potionRefillState2) {
      if (potionRefillState2 != PotionRefillState.SOURCE) {
         ThreadLocalRandom.current().nextInt(11);
         if (potionRefillState2 != PotionRefillState.TARGET && potionRefillState2 != PotionRefillState.RETURN) {
            return false;
         }
      }

      return true;
   }

   public static void setLongState(PotRefillModule potRefillModule, long longState3) {
      potRefillModule.longState = longState3;
   }

   private void updateStateForPotionRefillState(PotionRefillState potionRefillState2, long longValue) {
      setPotionRefillState(this, potionRefillState2);
      this.longState2 = Math.max(0L, longValue);
      getStopwatch(this).updateTimestampMillis();
   }

   private void updateStateForInventoryScreen3(class_490 inventoryScreen, class_1735 slot4, boolean booleanValue, BooleanSupplier booleanSupplier) {
      if (booleanValue) {
         double scaledCursorX = SystemInputSimulator.getScaledCursorX(inventoryScreen.field_22789);
         double scaledCursorY = SystemInputSimulator.getScaledCursorY(inventoryScreen.field_22790);
         class_11909 click = new class_11909(scaledCursorX, scaledCursorY, new class_11910(0, 0));
         inventoryScreen.method_25402(click, false);
         if (MinecraftClientAccess51.getCurrentScreen(mc) == inventoryScreen) {
            inventoryScreen.method_25406(click);
         }

         HotbarSelectionManager.updateState6();
         if (booleanSupplier.getAsBoolean()) {
            return;
         }

         ThreadLocalRandom.current().nextInt(7);
      }

      InventoryUtils.updateState5(MinecraftClientAccess51.getId(slot4));
   }

   public static PotionRefillState getIDLE() {
      return PotionRefillState.IDLE;
   }

   private int computeInt() {
      int intValue = 0;

      for (int intValue2 = 0; intValue2 < 9; intValue2++) {
         RefillItemKind refillItemKind = HotbarPatterns.computeRefillItemKind(getHotbarPatternSetting(this).getPatternKey(intValue2));
         if (refillItemKind != RefillItemKind.POTION) {
            if (refillItemKind != RefillItemKind.TOTEM) {
               continue;
            }

            ThreadLocalRandom.current().nextInt(16);
         }

         intValue++;
      }

      return Math.max(1, intValue);
   }

   private void updateStateForInventoryScreen4(class_490 inventoryScreen) {
      int intState32;
      label63: {
         intState32 = getIntState3(this);
         if (intState32 < 1) {
            ThreadLocalRandom.current().nextInt(9);
            if (this.counter < 6) {
               intState32 = 0;
               break label63;
            }
         }

         intState32 = 1;
      }

      byte intState322 = (byte)intState32;
      class_1735 slot32 = this.slot3;
      boolean booleanValue = this.testInventoryScreen2(inventoryScreen, slot32);
      if (this.stopwatch.checkCondition(getLongState2(this))
         && intState322 != 0
         && mc.field_1724.field_6012 != getIntState2(this)
         && !HotbarSelectionManager.checkCondition4()) {
         long longValue = System.currentTimeMillis() - this.timestampMillis;
         int intValue = longValue >= 1500L ? 1 : 0;
         if (booleanValue || intValue != 0) {
            if (this.checkCondition2()) {
               setIntState2(this, mc.field_1724.field_6012);
               switch (getPotionRefillState(this)) {
                  case SOURCE:
                     if (getRefillMethodSetting(this).equals("Hotbar Keys")) {
                        label45: {
                           if (booleanValue && this.testInventoryScreen3(inventoryScreen, slot32, getPotionRefillSlotMove2(this).getHotbar())) {
                              if (getString(this).equals(HotbarPatternCapture.computeStringForItemStack(this.slot.method_7677()))) {
                                 break label45;
                              }

                              ThreadLocalRandom.current().nextInt(9);
                           }

                           InventoryUtils.updateState2(slot32.field_7874, getPotionRefillSlotMove2(this).getHotbar());
                        }

                        this.updateStateForPotionRefillState(PotionRefillState.PLAN, this.computeLong2());
                     } else {
                        this.updateStateForInventoryScreen3(inventoryScreen, slot32, booleanValue, () -> testInventoryScreen4(inventoryScreen));
                        this.updateStateForPotionRefillState2(PotionRefillState.TARGET, getSlot(this), this.computeLong2());
                     }
                     break;
                  case TARGET:
                     this.updateStateForInventoryScreen3(inventoryScreen, slot32, booleanValue, () -> this.testInventoryScreen(inventoryScreen));
                     if (((class_1723)inventoryScreen.method_17577()).method_34255().method_7960()) {
                        this.updateStateForPotionRefillState(PotionRefillState.PLAN, this.computeLong2());
                     } else {
                        this.updateStateForPotionRefillState2(PotionRefillState.RETURN, this.slot2, this.computeLong2());
                     }
                     break;
                  case RETURN:
                     this.updateStateForInventoryScreen3(inventoryScreen, slot32, booleanValue, () -> isEmpty(inventoryScreen));
                     this.updateStateForPotionRefillState(PotionRefillState.PLAN, this.computeLong2());
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.updateState10();
      this.longState = 0L;
      this.booleanState2 = this.checkCondition3();
      super.onEnable();
   }

   public static void setBooleanState3(PotRefillModule potRefillModule, boolean booleanState32) {
      potRefillModule.booleanState3 = booleanState32;
   }

   public static KeybindSetting getRefillKeySetting(PotRefillModule potRefillModule) {
      return potRefillModule.refillKeySetting;
   }

   @EventHandler
   private void onRender2D(Render2DEvent render2DEvent) {
      if (this.checkCondition()) {
         class_437 currentScreen2 = MinecraftClientAccess51.getCurrentScreen(mc);
         if (currentScreen2 instanceof class_490) {
            ThreadLocalRandom.current().nextInt(7);
            class_490 currentScreen22 = (class_490)currentScreen2;
            this.updateStateForInventoryScreen2(currentScreen22);
         }
      }

      if (!testPotionRefillState(this.potionRefillState)) {
         getCursorGlide(this).cancel();
         ThreadLocalRandom.current().nextInt(7);
      }
   }

   private boolean checkCondition4() {
      if (this.autoRefillSetting.isOn()
         && System.currentTimeMillis() >= getLongState(this)
         && MinecraftClientAccess51.getCurrentScreen(mc) == null
         && !mc.field_1724.method_6115()) {
         if (this.hotbarPatternSetting.hasPatterns()) {
            if (HotbarPatternCapture.computeInt() < getHealingThresholdSetting(this).intValue()
               && this.computePotionRefillSlotMoveForIntToDoubleFunction(null) != null) {
               return true;
            }
         } else {
            ThreadLocalRandom.current().nextInt(11);
         }
      }

      return false;
   }

   private void updateStateForPotionRefillState2(PotionRefillState potionRefillState2, class_1735 slot32, long longValue) {
      setSlot3(this, slot32);
      this.timestampMillis = System.currentTimeMillis();
      this.updateStateForPotionRefillState(potionRefillState2, longValue);
   }

   private boolean equals() {
      return this.modeSetting.equals("Legit");
   }

   public static void setIntState(PotRefillModule potRefillModule, int intState6) {
      potRefillModule.intState = intState6;
   }

   private void updateStateForInventoryScreen5(class_490 inventoryScreen) {
      double scaledCursorX = SystemInputSimulator.getScaledCursorX(inventoryScreen.field_22789);
      double scaledCursorY = SystemInputSimulator.getScaledCursorY(inventoryScreen.field_22790);
      HandledScreenAccessor inventoryScreen2 = (HandledScreenAccessor)inventoryScreen;
      PotionRefillSlotMove potionRefillSlotMove3 = this.computePotionRefillSlotMoveForIntToDoubleFunction(
         intValue -> computeDoubleForInventoryScreen(inventoryScreen, inventoryScreen2, scaledCursorX, scaledCursorY, intValue)
      );
      if (potionRefillSlotMove3 == null) {
         this.updateState4();
      } else if (this.testPotionRefillSlotMove(potionRefillSlotMove3)) {
         PotionRefillState plan = PotionRefillState.PLAN;
         this.updateStateForPotionRefillState(plan, 0L);
      } else {
         setPotionRefillSlotMove2(this, potionRefillSlotMove3);
         this.slot2 = ((class_1723)inventoryScreen.method_17577()).method_7611(InventoryUtils.computeInt2(potionRefillSlotMove3.getSource()));
         setSlot(this, ((class_1723)inventoryScreen.method_17577()).method_7611(InventoryUtils.computeInt2(potionRefillSlotMove3.getHotbar())));
         setString(this, HotbarPatternCapture.computeStringForItemStack(getSlot2(this).method_7677()));
         PotionRefillState source = PotionRefillState.SOURCE;
         class_1735 slot22 = this.slot2;
         this.updateStateForPotionRefillState2(source, slot22, 0L);
      }
   }

   private boolean checkCondition5(int intValue) {
      return this.booleanArray2[intValue];
   }

   private boolean testPotionRefillSlotMove(PotionRefillSlotMove potionRefillSlotMove3) {
      this.intState5 = potionRefillSlotMove3.equals(getPotionRefillSlotMove(this)) ? getIntState5(this) + 1 : 0;
      setPotionRefillSlotMove(this, potionRefillSlotMove3);
      if (this.intState5 < 2) {
         ThreadLocalRandom.current().nextInt(15);
         return false;
      } else {
         getBooleanArray2(this)[potionRefillSlotMove3.getHotbar()] = true;
         setPotionRefillSlotMove(this, null);
         setIntState5(this, 0);
         return true;
      }
   }

   public static PotionRefillState getPLAN() {
      return PotionRefillState.PLAN;
   }

   public static void setPotionRefillSlotMove(PotRefillModule potRefillModule, PotionRefillSlotMove potionRefillSlotMove3) {
      potRefillModule.potionRefillSlotMove = potionRefillSlotMove3;
   }

   public static void setPotionRefillState(PotRefillModule potRefillModule, PotionRefillState potionRefillState2) {
      potRefillModule.potionRefillState = potionRefillState2;
   }

   public static HotbarPatternSetting getHotbarPatternSetting(PotRefillModule potRefillModule) {
      return potRefillModule.hotbarPatternSetting;
   }

   @Override
   public void onDisable() {
      this.updateState7(0L);
      super.onDisable();
   }

   private void updateState6() {
      class_304 keyBinding = MinecraftClientAccess51.getForwardKey(mc.field_1690);
      keyBinding.method_23481(false);
      mc.field_1690.field_1881.method_23481(false);
      MinecraftClientAccess51.getLeftKey(MinecraftClientAccess51.getOptions(mc)).method_23481(false);
      keyBinding = MinecraftClientAccess51.getRightKey(mc.field_1690);
      keyBinding.method_23481(false);
      keyBinding = MinecraftClientAccess51.getJumpKey(MinecraftClientAccess51.getOptions(mc));
      keyBinding.method_23481(false);
      MinecraftClientAccess51.getOptions(mc).field_1867.method_23481(false);
   }

   private void updateState7(long longValue) {
      if (this.booleanState && MinecraftClientAccess51.getPlayer(mc) != null && mc.field_1755 instanceof class_490) {
         MinecraftClientAccess51.getPlayer(mc).method_7346();
      }

      this.updateState10();
      setLongState(this, System.currentTimeMillis() + longValue);
   }

   private static double computeDoubleForInventoryScreen(
      class_490 inventoryScreen, HandledScreenAccessor handledScreenAccessor, double doubleValue, double doubleValue2, int intValue
   ) {
      class_1735 slot4 = ((class_1723)inventoryScreen.method_17577()).method_7611(InventoryUtils.computeInt2(intValue));
      double doubleValue3 = handledScreenAccessor.getX() + MinecraftClientAccess51.getX(slot4);
      double doubleValue4 = doubleValue3 + 8.0 - doubleValue;
      double doubleValue5 = handledScreenAccessor.getY() + slot4.field_7872 + 8.0 - doubleValue2;
      return doubleValue4 * doubleValue4 + doubleValue5 * doubleValue5;
   }

   private PotionRefillSlotMove computePotionRefillSlotMoveForIntToDoubleFunction(IntToDoubleFunction intToDoubleFunction) {
      if (mc.field_1724 != null && this.hotbarPatternSetting.hasPatterns()) {
         ThreadLocalRandom.current().nextInt(13);
         String[] stringArray = HotbarPatternCapture.computeStringArray();
         String[] stringArray2 = new String[9];
         System.arraycopy(stringArray, 0, stringArray2, 0, stringArray2.length);
         return HotbarPatterns.computePotionRefillSlotMoveForIntToDoubleFunction(
            HotbarPatternCapture.computeStringArrayForHotbarPatternSetting(this.hotbarPatternSetting),
            stringArray2,
            stringArray,
            this.restoreTotemsSetting.isOn(),
            this.healingFallbackSetting.isOn(),
            intToDoubleFunction,
            intValue -> this.checkCondition5(intValue)
         );
      } else {
         return null;
      }
   }

   public static void setLongState2(PotRefillModule potRefillModule, long longState22) {
      potRefillModule.longState2 = longState22;
   }

   public static class_1735 getSlot2(PotRefillModule potRefillModule) {
      return potRefillModule.slot2;
   }

   private void updateState8() {
      byte byteValue = 0;
      boolean[] booleanArray = this.booleanArray2;
      int length = booleanArray.length;

      for (int intValue = 0; intValue < length; intValue++) {
         int intValue2 = booleanArray[intValue] ? 1 : 0;
         byteValue = (byte)(byteValue | intValue2);
      }

      this.updateState10();
      long longValue = System.currentTimeMillis();
      long longValue2;
      if (byteValue != 0) {
         longValue2 = 3976743926497718654L;
         longValue2 = 3000L;
      } else {
         longValue2 = 750L;
      }

      setLongState(this, longValue + longValue2);
   }

   public static PotionRefillState getSOURCE() {
      return PotionRefillState.SOURCE;
   }

   private void updateState9() {
      if (mc.field_1755 == null && !mc.field_1724.method_6115() && this.stopwatch.checkCondition(getLongState2(this))) {
         boolean booleanValue;
         if (this.strictTickPacingSetting.isOn()) {
            if (!HotbarSelectionManager.checkCondition2()) {
               booleanValue = true;
            } else {
               booleanValue = false;
            }
         } else {
            booleanValue = HotbarSelectionManager.checkCondition4();
         }

         boolean booleanValue2 = booleanValue;
         if (!booleanValue2) {
            PotionRefillSlotMove potionRefillSlotMove3 = this.computePotionRefillSlotMoveForIntToDoubleFunction(null);
            if (potionRefillSlotMove3 != null && this.testPotionRefillSlotMove(potionRefillSlotMove3)) {
               ThreadLocalRandom.current().nextInt(5);
               potionRefillSlotMove3 = this.computePotionRefillSlotMoveForIntToDoubleFunction(null);
            }

            if (potionRefillSlotMove3 == null) {
               this.updateState8();
            } else {
               ThreadLocalRandom.current().nextInt(11);
               if (this.checkCondition2()) {
                  InventoryUtils.updateState2(InventoryUtils.computeInt2(potionRefillSlotMove3.getSource()), potionRefillSlotMove3.getHotbar());
                  this.updateStateForPotionRefillState(PotionRefillState.SILENT, this.computeLong2());
               }
            }
         }
      }
   }

   public static PotionRefillState getSILENT() {
      return PotionRefillState.SILENT;
   }

   public static DoubleRangeSetting getClickDelayMsSetting(PotRefillModule potRefillModule) {
      return potRefillModule.clickDelayMsSetting;
   }

   public static ChoiceSetting getRefillMethodSetting(PotRefillModule potRefillModule) {
      return potRefillModule.refillMethodSetting;
   }

   public static DoubleSetting getHealingThresholdSetting(PotRefillModule potRefillModule) {
      return potRefillModule.healingThresholdSetting;
   }

   private boolean testInventoryScreen2(class_490 inventoryScreen, class_1735 slot4) {
      if (slot4 != null && mc.method_22683() != null && MinecraftClientAccess51.getPlayer(mc) != null) {
         byte byteValue = 14;
         ThreadLocalRandom.current().nextInt(12);
         if (MinecraftClientAccess51.getPlayer(mc).field_7512 == inventoryScreen.method_17577()) {
            if (((class_1723)inventoryScreen.method_17577()).field_7761.contains(slot4)) {
               HandledScreenAccessor inventoryScreen2 = (HandledScreenAccessor)inventoryScreen;
               double doubleValue = inventoryScreen2.getX() + MinecraftClientAccess51.getX(slot4);
               double requestX = doubleValue + 8.0;
               double requestY = inventoryScreen2.getY() + MinecraftClientAccess51.getY(slot4) + 8.0;
               CursorGlide cursorGlide2 = getCursorGlide(this);
               int width = inventoryScreen.field_22789;
               int height = inventoryScreen.field_22790;
               double value = this.cursorSpeedSetting.getValue();
               cursorGlide2.glideTo(width, height, requestX, requestY, value, 3.0);
               double scaledCursorX = SystemInputSimulator.getScaledCursorX(inventoryScreen.field_22789);
               double scaledCursorY = SystemInputSimulator.getScaledCursorY(inventoryScreen.field_22790);
               double doubleValue2 = Math.abs(scaledCursorX - requestX);
               if (!(doubleValue2 > 10.0) && !(Math.abs(scaledCursorY - requestY) > 10.0)) {
                  boolean var22;
                  if (inventoryScreen2.invokeGetSlotAt(scaledCursorX, scaledCursorY) == slot4) {
                     var22 = true;
                  } else {
                     var22 = false;
                  }

                  return var22;
               }

               return false;
            }
         } else {
            byteValue = 7;
            ThreadLocalRandom.current().nextInt(4);
         }
      }

      getCursorGlide(this).cancel();
      return false;
   }

   public static long getLongState(PotRefillModule potRefillModule) {
      return potRefillModule.longState;
   }

   private Boolean computeBoolean() {
      byte byteValue;
      if (!this.equals()) {
         byteValue = 1;
      } else {
         byteValue = 0;
      }

      ThreadLocalRandom.current().nextInt(7);
      return byteValue != 0;
   }

   public static void setIntState3(PotRefillModule potRefillModule, int intState32) {
      potRefillModule.intState3 = intState32;
   }

   public static void setIntState2(PotRefillModule potRefillModule, int intState22) {
      potRefillModule.intState2 = intState22;
   }

   private void updateState10() {
      HotbarSelectionManager.updateState3(this);
      getCursorGlide(this).cancel();
      setPotionRefillState(this, PotionRefillState.IDLE);
      setLongState2(this, 0L);
      getStopwatch(this).updateTimestampMillis();
      this.booleanState3 = false;
      this.booleanState = false;
      setPotionRefillSlotMove2(this, null);
      setSlot2(this, null);
      this.slot = null;
      this.slot3 = null;
      this.string = "";
      setIntState4(this, 0);
      this.intState2 = -1;
      Arrays.fill(getBooleanArray2(this), false);
      this.potionRefillSlotMove = null;
      this.intState5 = 0;
   }

   public static int getIntState3(PotRefillModule potRefillModule) {
      return potRefillModule.intState3;
   }

   private boolean testInventoryScreen3(class_490 inventoryScreen, class_1735 slot4, int intValue) {
      class_304 keyBinding = MinecraftClientAccess51.getHotbarKeys(MinecraftClientAccess51.getOptions(mc))[intValue];
      class_306 boundKey = ((KeyBindingAccessor)keyBinding).getBoundKey();
      if (boundKey != null && boundKey.method_1442() != class_307.field_1672 && boundKey.method_1444() >= 0) {
         int intValue2 = boundKey.method_1442() == class_307.field_1668 ? boundKey.method_1444() : -1;
         int code;
         if (boundKey.method_1442() == MinecraftClientAccess51.getSCANCODE()) {
            code = boundKey.method_1444();
         } else {
            code = GLFW.glfwGetKeyScancode(intValue2);
         }

         int code2 = code;
         class_11908 keyInput = new class_11908(intValue2, code2, 0);
         if (keyBinding.method_1417(keyInput)
            && intValue2 != 256
            && !MinecraftClientAccess51.getInventoryKey(MinecraftClientAccess51.getOptions(mc)).method_1417(keyInput)) {
            if (!MinecraftClientAccess51.getDropKey(mc.field_1690).method_1417(keyInput)) {
               ThreadLocalRandom.current().nextInt(13);
               if (!MinecraftClientAccess51.getSwapHandsKey(mc.field_1690).method_1417(keyInput)
                  && !MinecraftClientAccess51.getPickItemKey(MinecraftClientAccess51.getOptions(mc)).method_1417(keyInput)) {
                  for (int intValue3 = 0; intValue3 < intValue; intValue3++) {
                     if (mc.field_1690.field_1852[intValue3].method_1417(keyInput)) {
                        return false;
                     }
                  }

                  ((HandledScreenAccessor)inventoryScreen).setFocusedSlot(slot4);
                  inventoryScreen.method_25404(keyInput);
                  HotbarSelectionManager.updateState6();
                  return true;
               }
            } else {
               ThreadLocalRandom.current().nextInt(4);
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public PotRefillModule() {
      super("Pot Refill", "Refills potions and totems into your imported hotbar pattern", ModuleCategory.PLAYER);
      String[] stringArray = new String[]{"Legit", "Silent"};
      this.modeSetting = new ChoiceSetting("Mode", "Legit", stringArray);
      this.refillMethodSetting = new ChoiceSetting("Refill Method", "Hotbar Keys", "Hotbar Keys", "Pickup");
      this.cursorSpeedSetting = new DoubleSetting("Cursor Speed", 1.0, 100.0, 75.0, 1.0);
      this.clickDelayMsSetting = new DoubleRangeSetting("Click Delay (ms)", 0.0, 400.0, 5.0, 25.0, 1.0);
      this.strictTickPacingSetting = new BooleanSetting("Strict Tick Pacing", true);
      this.restoreTotemsSetting = new BooleanSetting("Restore Totems", true);
      this.healingFallbackSetting = new BooleanSetting("Healing Fallback", true);
      this.autoRefillSetting = new BooleanSetting("Auto Refill", true);
      this.healingThresholdSetting = new DoubleSetting("Healing Threshold", 1.0, 9.0, 3.0, 1.0);
      this.refillKeySetting = new KeybindSetting("Refill Key", -1, false);
      this.random = new Random();
      this.cursorGlide = new CursorGlide();
      this.stopwatch = new Stopwatch();
      this.potionRefillState = PotionRefillState.IDLE;
      this.string = "";
      this.intState2 = -1;
      this.booleanArray2 = new boolean[9];
      Setting[] settingArray = new Setting[]{
         this.hotbarPatternSetting,
         this.modeSetting,
         this.refillMethodSetting,
         this.cursorSpeedSetting,
         this.clickDelayMsSetting,
         this.strictTickPacingSetting,
         this.restoreTotemsSetting,
         this.healingFallbackSetting,
         this.autoRefillSetting,
         this.healingThresholdSetting,
         this.refillKeySetting
      };
      this.addSettings(settingArray);
      this.refillMethodSetting.setVisibility(() -> this.equals());
      this.cursorSpeedSetting.setVisibility(() -> this.equals());
      this.strictTickPacingSetting.setVisibility(() -> this.computeBoolean());
      this.healingThresholdSetting.setVisibility(() -> this.autoRefillSetting.isOn());
      this.hotbarPatternSetting.setTotemImportCondition(() -> this.restoreTotemsSetting.isOn());
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState10();
   }

   private long computeLong2() {
      double lowerValue2 = getClickDelayMsSetting(this).getLowerValue2();
      double upperValue3 = getClickDelayMsSetting(this).getUpperValue3();
      double doubleValue = this.random.nextDouble();
      return Math.round(lowerValue2 + doubleValue * Math.max(0.0, upperValue3 - lowerValue2));
   }

   private static boolean testInventoryScreen4(class_490 inventoryScreen) {
      byte byteValue;
      if (!((class_1723)inventoryScreen.method_17577()).method_34255().method_7960()) {
         byteValue = 1;
         ThreadLocalRandom.current().nextInt(6);
      } else {
         byteValue = 0;
      }

      return byteValue != 0;
   }

   public static class_1735 getSlot(PotRefillModule potRefillModule) {
      return potRefillModule.slot;
   }
}
