package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.TickEndEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.render.Render2DEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.mixin.HandledScreenAccessor;
import cc.mochi262.utils.combat.SystemInputSimulator;
import cc.mochi262.utils.keybinding.simulation.CursorGlide;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.IntToDoubleFunction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1802;
import net.minecraft.class_490;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;

public final class AutoCartRefillModule extends Module {
   private long longState;
   private CartRefillState cartRefillState;
   private final ChoiceSetting modeSetting;
   private String string;
   private int age;
   private final HotbarPatternSetting hotbarPatternSetting = new HotbarPatternSetting("Hotbar Pattern");
   private long longState2;
   private CartRefillSlotMove cartRefillSlotMove;
   private class_746 clientPlayerEntity;
   private boolean booleanState;
   private final DoubleSetting cursorSpeedSetting;
   private final int[] intArray;
   private long longState3;
   private long longState4;
   private long longState5;
   private final CursorGlide cursorGlide;
   private class_638 clientWorld;
   private class_490 inventoryScreen;
   private class_490 inventoryScreen2;

   public static class_746 getClientPlayerEntity(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.clientPlayerEntity;
   }

   public static void setClientPlayerEntity(AutoCartRefillModule autoCartRefillModule, class_746 clientPlayerEntity2) {
      autoCartRefillModule.clientPlayerEntity = clientPlayerEntity2;
   }

   @EventHandler
   private void onTickEnd(TickEndEvent tickEndEvent) {
      if (getCartRefillState(this) == CartRefillState.SILENT) {
         if (this.checkCondition3() && nanoTime() >= this.longState4 && HotbarSelectionManager.checkCondition2()) {
            ThreadLocalRandom.current().nextInt(15);
            if (!CombatTickBudget.checkCondition() && !getClientPlayerEntity(this).method_6115() && !RotationManager.getBooleanState()) {
               CartRefillSlotMove cartRefillSlotMove2 = this.computeCartRefillSlotMoveForIntToDoubleFunction(null);
               if (cartRefillSlotMove2 == null) {
                  ThreadLocalRandom.current().nextInt(14);
                  this.updateState2(500L);
                  return;
               }

               if (!this.testCartRefillSlotMove(cartRefillSlotMove2)) {
                  return;
               }

               if (InventoryUtils.checkCondition(cartRefillSlotMove2.getSource(), cartRefillSlotMove2.getHotbar())) {
                  this.updateStateForCartRefillSlotMove(cartRefillSlotMove2);
               }

               return;
            }
         }
      } else {
         ThreadLocalRandom.current().nextInt(5);
      }
   }

   private CartRefillSlotMove computeCartRefillSlotMoveForIntToDoubleFunction(IntToDoubleFunction intToDoubleFunction) {
      return MinecraftClientAccess31.getPlayer(mc) != null && getHotbarPatternSetting(this).hasPatterns()
         ? CartRefillPlanner.computeCartRefillSlotMoveForIntToDoubleFunction(
            HotbarPatternCapture.computeStringArrayForHotbarPatternSetting(this.hotbarPatternSetting),
            HotbarPatternCapture.computeStringArray(),
            intToDoubleFunction,
            intValue -> this.checkCondition(intValue)
         )
         : null;
   }

   public static void setLongState2(AutoCartRefillModule autoCartRefillModule, long longState22) {
      autoCartRefillModule.longState2 = longState22;
   }

   public static void setCartRefillSlotMove(AutoCartRefillModule autoCartRefillModule, CartRefillSlotMove cartRefillSlotMove2) {
      autoCartRefillModule.cartRefillSlotMove = cartRefillSlotMove2;
   }

   public static ChoiceSetting getModeSetting(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.modeSetting;
   }

   public static void setInventoryScreen(AutoCartRefillModule autoCartRefillModule, class_490 inventoryScreen3) {
      autoCartRefillModule.inventoryScreen = inventoryScreen3;
   }

   public static class_638 getClientWorld(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.clientWorld;
   }

   public static CartRefillState getCartRefillState(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.cartRefillState;
   }

   public static class_490 getInventoryScreen(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.inventoryScreen;
   }

   public static class_490 getInventoryScreen2(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.inventoryScreen2;
   }

   public AutoCartRefillModule() {
      super("Auto Cart Refill", "Restores TNT minecarts to their imported hotbar slots", ModuleCategory.PLAYER);
      String[] stringArray = new String[]{"Legit", "Silent"};
      this.modeSetting = new ChoiceSetting("Mode", "Legit", stringArray);
      this.cursorSpeedSetting = new DoubleSetting("Cursor Speed", 1.0, 100.0, 75.0, 1.0);
      this.cursorGlide = new CursorGlide();
      this.intArray = new int[9];
      this.cartRefillState = CartRefillState.IDLE;
      this.longState2 = -1L;
      this.hotbarPatternSetting.setPredicate(objectValue -> equals((HotbarItemPattern)objectValue));
      this.hotbarPatternSetting.setImportLabel("Import from Hotbar");
      this.cursorSpeedSetting.setVisibility(() -> this.equals2());
      Setting[] settingArray = new Setting[]{this.hotbarPatternSetting, this.modeSetting, this.cursorSpeedSetting};
      this.addSettings(settingArray);
   }

   public static CartRefillSlotMove getCartRefillSlotMove(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.cartRefillSlotMove;
   }

   @EventHandler
   private void onRender(Render2DEvent render2DEvent) {
      setLongState(this, getLongState(this) + 1L);
      if (getCartRefillState(this) != CartRefillState.HOVER) {
         ThreadLocalRandom.current().nextInt(10);
      } else {
         int intValue = 18;
         ThreadLocalRandom.current().nextInt(11);
         if (!this.checkCondition3()) {
            this.updateState2(1000L);
         } else if (nanoTime() >= this.longState4 && !getClientPlayerEntity(this).method_6115() && !CombatTickBudget.checkCondition()) {
            HandledScreenAccessor inventoryScreen22 = (HandledScreenAccessor)getInventoryScreen2(this);
            double scaledCursorX = SystemInputSimulator.getScaledCursorX(getInventoryScreen2(this).field_22789);
            double scaledCursorY = SystemInputSimulator.getScaledCursorY(getInventoryScreen2(this).field_22790);
            IntToDoubleFunction intToDoubleFunction = intValue2 -> this.computeDoubleForHandledScreenAccessor(
               inventoryScreen22, scaledCursorX, scaledCursorY, intValue2
            );
            CartRefillSlotMove cartRefillSlotMove2 = this.cartRefillSlotMove != null && this.testCartRefillSlotMove(this.cartRefillSlotMove)
               ? this.cartRefillSlotMove
               : this.computeCartRefillSlotMoveForIntToDoubleFunction(intToDoubleFunction);
            if (cartRefillSlotMove2 == null) {
               this.updateState2(500L);
               return;
            }

            if (!cartRefillSlotMove2.equals(getCartRefillSlotMove(this))) {
               this.cursorGlide.cancel();
               setLongState2(this, -1L);
               this.cartRefillSlotMove = cartRefillSlotMove2;
            }

            class_1735 slot = ((class_1723)this.inventoryScreen2.method_17577()).method_7611(InventoryUtils.computeInt2(cartRefillSlotMove2.getSource()));
            if (slot.field_7871 == getClientPlayerEntity(this).method_31548() && slot.method_7674(this.clientPlayerEntity)) {
               intValue = inventoryScreen22.getX() + MinecraftClientAccess31.getX(slot);
               double requestX = intValue + 8;
               double requestY = inventoryScreen22.getY() + slot.field_7872 + 8;
               boolean booleanValue = getCursorGlide(this)
                  .glideTo(this.inventoryScreen2.field_22789, this.inventoryScreen2.field_22790, requestX, requestY, this.cursorSpeedSetting.getValue(), 0.5);
               double scaledCursorX2 = SystemInputSimulator.getScaledCursorX(getInventoryScreen2(this).field_22789);
               double scaledCursorY2 = SystemInputSimulator.getScaledCursorY(this.inventoryScreen2.field_22790);
               if (booleanValue && inventoryScreen22.invokeGetSlotAt(scaledCursorX2, scaledCursorY2) == slot) {
                  long longState22 = getLongState2(this);
                  if (longState22 < 0L) {
                     inventoryScreen22.setFocusedSlot(slot);
                     setLongState2(this, getLongState(this));
                     return;
                  }

                  if (this.longState > this.longState2 && HotbarSelectionManager.checkCondition2() && this.testCartRefillSlotMove(cartRefillSlotMove2)) {
                     if (!InventoryUtils.testInventoryScreen(this.inventoryScreen2, slot, cartRefillSlotMove2.getHotbar())) {
                        ThreadLocalRandom.current().nextInt(6);
                        this.intArray[cartRefillSlotMove2.getHotbar()] = 2;
                        this.cartRefillSlotMove = null;
                        setLongState2(this, -1L);
                        this.cursorGlide.cancel();
                        return;
                     }

                     this.updateStateForCartRefillSlotMove(cartRefillSlotMove2);
                     return;
                  }

                  return;
               }

               setLongState2(this, -1L);
               return;
            }

            this.updateState2(1000L);
            return;
         }
      }
   }

   private void updateStateForCartRefillSlotMove(CartRefillSlotMove cartRefillSlotMove2) {
      setCartRefillSlotMove(this, cartRefillSlotMove2);
      this.age = getClientPlayerEntity(this).field_6012;
      class_640 playerListEntry;
      if (mc.method_1562() == null) {
         playerListEntry = null;
      } else {
         playerListEntry = mc.method_1562().method_2871(this.clientPlayerEntity.method_5667());
      }

      class_640 playerListEntry2 = playerListEntry;
      int intValue;
      if (playerListEntry2 == null) {
         intValue = 0;
      } else {
         intValue = Math.max(0, playerListEntry2.method_2959());
      }

      int intValue2 = intValue;
      long longValue = nanoTime();
      long longValue2 = Math.min(1000, Math.max(75, intValue2 + 50));
      this.longState4 = longValue + longValue2 * 1000000L;
      this.cartRefillState = CartRefillState.VERIFY;
      getCursorGlide(this).cancel();
      HotbarSelectionManager.updateState3(this);
   }

   public static HotbarPatternSetting getHotbarPatternSetting(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.hotbarPatternSetting;
   }

   public static CartRefillState getHOVER() {
      return CartRefillState.HOVER;
   }

   private boolean checkCondition(int intValue) {
      return this.intArray[intValue] >= 2;
   }

   private boolean checkCondition2() {
      if (mc.field_1724 != null && mc.field_1687 != null && MinecraftClientAccess31.getInteractionManager(mc) != null) {
         ThreadLocalRandom.current().nextInt(13);
         ThreadLocalRandom.current().nextInt(11);
         if (MinecraftClientAccess31.getPlayer(mc).method_5805() && !MinecraftClientAccess31.getPlayer(mc).method_7325() && !mc.method_1493()) {
            return true;
         }
      }

      return false;
   }

   private Boolean equals2() {
      return getModeSetting(this).equals("Legit");
   }

   @EventHandler(priority = -200)
   private void onTick(TickEvent tickEvent) {
      HotbarSelectionManager.updateState2();
      if (!this.checkCondition2()) {
         this.updateState2(500L);
      } else {
         if (getCartRefillState(this) == CartRefillState.IDLE) {
            if (nanoTime() < this.longState5
               || mc.field_1724.method_6115()
               || CombatTickBudget.checkCondition()
               || RotationManager.getBooleanState()
               || this.computeCartRefillSlotMoveForIntToDoubleFunction(null) == null) {
               return;
            }

            this.updateState();
         }

         if (getCartRefillState(this) != CartRefillState.IDLE) {
            if (this.checkCondition3()) {
               long longValue = nanoTime() - this.longState3;
               if (longValue <= 30000000000L) {
                  if (!this.booleanState) {
                     HotbarSelectionManager.updateState(this);
                  }

                  if (getCartRefillState(this) == CartRefillState.VERIFY) {
                     if (nanoTime() < getLongState4(this)) {
                        return;
                     }

                     if (this.clientPlayerEntity.field_6012 <= getAge(this)) {
                        return;
                     }

                     if (!InventoryUtils.testItem(getCartRefillSlotMove(this).getHotbar(), MinecraftClientAccess31.getTNT_MINECART())) {
                        this.intArray[getCartRefillSlotMove(this).getHotbar()]++;
                     }

                     setCartRefillSlotMove(this, null);
                     setLongState2(this, -1L);
                     getCursorGlide(this).cancel();
                     this.cartRefillState = this.booleanState ? CartRefillState.SILENT : CartRefillState.HOVER;
                  }

                  if (!mc.field_1724.method_6115() && !CombatTickBudget.checkCondition() && (!this.booleanState || !RotationManager.getBooleanState())) {
                     if (this.computeCartRefillSlotMoveForIntToDoubleFunction(null) == null) {
                        this.updateState2(500L);
                        return;
                     }

                     HotbarSelectionManager.updateState(this);
                     return;
                  }

                  HotbarSelectionManager.updateState3(this);
                  return;
               }
            }

            this.updateState2(1000L);
         }
      }
   }

   public static long getLongState4(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.longState4;
   }

   public static long getLongState2(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.longState2;
   }

   private static boolean equals(HotbarItemPattern hotbarItemPattern) {
      return "minecraft:tnt_minecart".equals(hotbarItemPattern.getItem());
   }

   public static void setClientWorld(AutoCartRefillModule autoCartRefillModule, class_638 clientWorld2) {
      autoCartRefillModule.clientWorld = clientWorld2;
   }

   private void updateState() {
      boolean booleanState2 = this.modeSetting.equals("Silent");
      if (booleanState2) {
         if (!InventoryUtils.checkCondition3()) {
            return;
         }
      } else if (MinecraftClientAccess31.getCurrentScreen(mc) != null && !(MinecraftClientAccess31.getCurrentScreen(mc) instanceof class_490)) {
         return;
      }

      if (!booleanState2) {
         ThreadLocalRandom.current().nextInt(14);
         if (mc.field_1755 == null) {
            if (mc.field_1724.method_68878()) {
               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(7);
         }
      }

      setClientPlayerEntity(this, mc.field_1724);
      setClientWorld(this, MinecraftClientAccess31.getWorld(mc));
      this.booleanState = booleanState2;
      this.string = getHotbarPatternSetting(this).computeString();
      Arrays.fill(getIntArray(this), 0);
      this.longState3 = nanoTime();
      this.longState4 = this.longState3 + 70000000L;
      if (booleanState2) {
         setCartRefillState(this, CartRefillState.SILENT);
      } else {
         if (mc.field_1755 == null) {
            setInventoryScreen(this, new class_490(getClientPlayerEntity(this)));
            mc.method_1507(this.inventoryScreen);
         }

         if (!(mc.field_1755 instanceof class_490 var2)) {
            this.updateState2(1000L);
            return;
         }

         setInventoryScreen22(this, var2);
         this.cartRefillState = CartRefillState.HOVER;
      }
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState2(0L);
   }

   public static CursorGlide getCursorGlide(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.cursorGlide;
   }

   private static long nanoTime() {
      return System.nanoTime();
   }

   @Override
   public void onDisable() {
      this.updateState2(0L);
   }

   public static void setInventoryScreen22(AutoCartRefillModule autoCartRefillModule, class_490 inventoryScreen22) {
      autoCartRefillModule.inventoryScreen2 = inventoryScreen22;
   }

   private boolean checkCondition3() {
      if (this.checkCondition2()
         && MinecraftClientAccess31.getPlayer(mc) == this.clientPlayerEntity
         && mc.field_1687 == getClientWorld(this)
         && this.booleanState == this.modeSetting.equals("Silent")
         && this.string.equals(getHotbarPatternSetting(this).computeString())
         && getClientPlayerEntity(this).field_7512 == getClientPlayerEntity(this).field_7498
         && getClientPlayerEntity(this).field_7498.method_34255().method_7960()) {
         if (this.booleanState) {
            ThreadLocalRandom.current().nextInt(14);
            if (mc.field_1755 == null) {
               return true;
            }
         } else if (MinecraftClientAccess31.getCurrentScreen(mc) == this.inventoryScreen2) {
            return true;
         }
      }

      return false;
   }

   public static int[] getIntArray(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.intArray;
   }

   public static void setLongState(AutoCartRefillModule autoCartRefillModule, long longState6) {
      autoCartRefillModule.longState = longState6;
   }

   private void updateState2(long longValue) {
      HotbarSelectionManager.updateState3(this);
      this.cursorGlide.cancel();
      if (getInventoryScreen(this) != null && MinecraftClientAccess31.getPlayer(mc) == getClientPlayerEntity(this)) {
         ThreadLocalRandom.current().nextInt(6);
         if (MinecraftClientAccess31.getWorld(mc) == this.clientWorld
            && MinecraftClientAccess31.getCurrentScreen(mc) == getInventoryScreen(this)
            && ((class_1723)getInventoryScreen(this).method_17577()).method_34255().method_7960()) {
            this.clientPlayerEntity.method_7346();
         }
      }

      this.cartRefillState = CartRefillState.IDLE;
      setClientPlayerEntity(this, null);
      this.clientWorld = null;
      setInventoryScreen(this, null);
      this.inventoryScreen2 = null;
      setString(this, null);
      setCartRefillSlotMove(this, null);
      this.longState2 = -1L;
      Arrays.fill(this.intArray, 0);
      long longValue2 = nanoTime();
      setLongState5(this, longValue2 + longValue * 1000000L);
   }

   public static long getLongState(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.longState;
   }

   public static CartRefillState getVERIFY() {
      return CartRefillState.VERIFY;
   }

   public static void setString(AutoCartRefillModule autoCartRefillModule, String string2) {
      autoCartRefillModule.string = string2;
   }

   public static int getAge(AutoCartRefillModule autoCartRefillModule) {
      return autoCartRefillModule.age;
   }

   @Override
   public void onEnable() {
      this.updateState2(0L);
   }

   private boolean testCartRefillSlotMove(CartRefillSlotMove cartRefillSlotMove2) {
      if (cartRefillSlotMove2 != null
         && this.hotbarPatternSetting.canImportSlot(cartRefillSlotMove2.getHotbar())
         && !InventoryUtils.testItem(cartRefillSlotMove2.getHotbar(), class_1802.field_8069)) {
         ThreadLocalRandom.current().nextInt(12);
         if (getClientPlayerEntity(this).method_31548().method_5438(cartRefillSlotMove2.getSource()).method_31574(MinecraftClientAccess31.getTNT_MINECART())) {
            return true;
         }
      }

      return false;
   }

   public static CartRefillState getIDLE() {
      return CartRefillState.IDLE;
   }

   public static void setCartRefillState(AutoCartRefillModule autoCartRefillModule, CartRefillState cartRefillState2) {
      autoCartRefillModule.cartRefillState = cartRefillState2;
   }

   private double computeDoubleForHandledScreenAccessor(HandledScreenAccessor handledScreenAccessor, double doubleValue, double doubleValue2, int intValue) {
      class_1735 slot = ((class_1723)getInventoryScreen2(this).method_17577()).method_7611(InventoryUtils.computeInt2(intValue));
      double doubleValue3 = handledScreenAccessor.getX() + MinecraftClientAccess31.getX(slot) + 8 - doubleValue;
      double doubleValue4 = handledScreenAccessor.getY() + MinecraftClientAccess31.getY(slot) + 8 - doubleValue2;
      return doubleValue3 * doubleValue3 + doubleValue4 * doubleValue4;
   }

   public static void setLongState5(AutoCartRefillModule autoCartRefillModule, long longState52) {
      autoCartRefillModule.longState5 = longState52;
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState2(0L);
   }
}
