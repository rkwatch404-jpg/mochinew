package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1799;
import net.minecraft.class_304;
import net.minecraft.class_3489;
import org.lwjgl.glfw.GLFW;

public class RightClickShieldModule extends Module {
   private final ChoiceSetting weaponTypeSetting;
   private final DoubleSetting delaySetting;
   private long longState;
   private boolean booleanState;
   private static RightClickShieldModule rightClickShieldModule;
   private int intState;
   private int selectedSlot2;

   public static boolean getBooleanState(RightClickShieldModule rightClickShieldModule2) {
      return rightClickShieldModule2.booleanState;
   }

   public static int getSelectedSlot2(RightClickShieldModule rightClickShieldModule2) {
      return rightClickShieldModule2.selectedSlot2;
   }

   public static void setLongState(RightClickShieldModule rightClickShieldModule2, long longState2) {
      rightClickShieldModule2.longState = longState2;
   }

   @EventHandler
   public void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState2(false);
   }

   private int computeInt() {
      if (MinecraftClientAccess19.getPlayer(mc) == null) {
         return -1;
      }

      int intValue = 0;

      do {
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue);
         if (stack != null && !stack.method_7960() && stack.method_31574(MinecraftClientAccess19.getSHIELD())) {
            return intValue;
         }
      } while (++intValue < 9);

      return -1;
   }

   private boolean testItemStack(class_1799 itemStack) {
      if (itemStack != null && !itemStack.method_7960()) {
         String selected = getWeaponTypeSetting(this).getSelected();
         switch (selected.hashCode()) {
            case -1805429194:
               if (selected.equals("Swords")) {
                  ThreadLocalRandom.current().nextInt(17);
                  return itemStack.method_31573(class_3489.field_42611);
               }

               byte byteValue = 15;
               ThreadLocalRandom.current().nextInt(8);
               break;
            case 2054981:
               if (selected.equals("Axes")) {
                  return itemStack.method_31573(class_3489.field_42612);
               }
               break;
            case 2076577:
               if (selected.equals("Both")) {
                  if (!itemStack.method_31573(class_3489.field_42611)) {
                     if (!itemStack.method_31573(class_3489.field_42612)) {
                        return false;
                     }
                  } else {
                     ThreadLocalRandom.current().nextInt(12);
                  }

                  ThreadLocalRandom.current().nextInt(17);
                  return true;
               }
               break;
            case 305440280:
               if (selected.equals("All Weapons")) {
                  if (!itemStack.method_31573(MinecraftClientAccess19.getSWORDS())
                     && !itemStack.method_31573(MinecraftClientAccess19.getAXES())
                     && !itemStack.method_31574(MinecraftClientAccess19.getMACE())
                     && !itemStack.method_31574(MinecraftClientAccess19.getTRIDENT())) {
                     return false;
                  }

                  return true;
               }
         }

         return itemStack.method_31573(MinecraftClientAccess19.getSWORDS()) || itemStack.method_31573(MinecraftClientAccess19.getAXES());
      } else {
         return false;
      }
   }

   private boolean checkCondition() {
      if (mc != null && mc.method_22683() != null && mc.field_1755 == null) {
         long handle = mc.method_22683().method_4490();
         int intValue = GLFW.glfwGetMouseButton(handle, 1);
         byte byteValue;
         if (intValue == 1) {
            byteValue = 1;
         } else {
            byteValue = 0;
         }

         byte byteValue2 = byteValue;
         if (MinecraftClientAccess19.getOptions(mc) != null
            && MinecraftClientAccess19.getUseKey(MinecraftClientAccess19.getOptions(mc)) != null
            && MinecraftClientAccess19.getUseKey(mc.field_1690).method_1434()) {
            byteValue = 5;
            ThreadLocalRandom.current().nextInt(3);
            byteValue = 1;
         } else {
            byteValue = 0;
            ThreadLocalRandom.current().nextInt(16);
         }

         byte byteValue3 = byteValue;
         return byteValue2 != 0 || byteValue3 != 0;
      } else {
         return false;
      }
   }

   @EventHandler
   public void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState2(false);
   }

   public RightClickShieldModule() {
      super("RightClickShield", "Raises hotbar shield when right-clicking with a weapon", ModuleCategory.COMBAT);
      String[] stringArray = new String[]{"Both", "Swords", "Axes", "All Weapons"};
      this.weaponTypeSetting = new ChoiceSetting("Weapon Type", "Both", stringArray);
      this.delaySetting = new DoubleSetting("Delay", 0.0, 100.0, 0.0, 5.0);
      this.booleanState = false;
      this.selectedSlot2 = -1;
      this.intState = -1;
      this.longState = 0L;
      rightClickShieldModule = this;
      Setting[] settingArray = new Setting[]{this.weaponTypeSetting, this.delaySetting};
      this.addSettings(settingArray);
   }

   public static boolean checkCondition2() {
      return rightClickShieldModule != null && getRightClickShieldModule().isEnabled() && getBooleanState(getRightClickShieldModule());
   }

   public static long getLongState(RightClickShieldModule rightClickShieldModule2) {
      return rightClickShieldModule2.longState;
   }

   private void updateState() {
      if (!this.isWorldUnavailable() && PlayerStateUtils.canInteract()) {
         boolean booleanValue = this.checkCondition();
         if (!booleanValue) {
            if (getBooleanState(this)) {
               this.updateState2(true);
            } else {
               this.longState = 0L;
            }
         } else {
            class_1799 offHandStack = MinecraftClientAccess19.getPlayer(mc).method_6079();
            if (offHandStack != null && !offHandStack.method_7960() && offHandStack.method_31574(MinecraftClientAccess19.getSHIELD())) {
               if (this.booleanState) {
                  this.updateState2(true);
               }
            } else {
               int selectedSlot = mc.field_1724.method_31548().method_67532();
               class_1799 mainHandStack = MinecraftClientAccess19.getPlayer(mc).method_6047();
               if (this.booleanState) {
                  if (mainHandStack != null && !mainHandStack.method_7960() && mainHandStack.method_31574(MinecraftClientAccess19.getSHIELD())) {
                     if (mc.field_1690 != null && MinecraftClientAccess19.getOptions(mc).field_1904 != null) {
                        ThreadLocalRandom.current().nextInt(17);
                        class_304 useKey = MinecraftClientAccess19.getUseKey(MinecraftClientAccess19.getOptions(mc));
                        useKey.method_23481(true);
                     }
                  } else {
                     this.updateState2(true);
                  }
               } else if (!this.testItemStack(mainHandStack)) {
                  setLongState(this, 0L);
               } else {
                  int intState2 = this.computeInt();
                  if (intState2 == -1) {
                     ThreadLocalRandom.current().nextInt(10);
                     setLongState(this, 0L);
                  } else {
                     long longState3 = System.currentTimeMillis();
                     double value = this.delaySetting.getValue();
                     if (value > 0.0) {
                        long longState2 = getLongState(this);
                        if (longState2 == 0L) {
                           setLongState(this, longState3);
                           return;
                        }

                        if (longState3 - getLongState(this) < this.delaySetting.getValue()) {
                           return;
                        }
                     }

                     this.selectedSlot2 = selectedSlot;
                     this.intState = intState2;
                     setBooleanState(this, true);
                     this.longState = 0L;
                     mc.field_1724.method_31548().method_61496(this.intState);
                     if (mc.field_1690 != null && MinecraftClientAccess19.getUseKey(MinecraftClientAccess19.getOptions(mc)) != null) {
                        mc.field_1690.field_1904.method_23481(true);
                     }
                  }
               }
            }
         }
      } else {
         if (getBooleanState(this)) {
            this.updateState2(true);
         }
      }
   }

   public static RightClickShieldModule getRightClickShieldModule() {
      return rightClickShieldModule;
   }

   @Override
   public void onDisable() {
      this.updateState2(true);
   }

   public static ChoiceSetting getWeaponTypeSetting(RightClickShieldModule rightClickShieldModule2) {
      return rightClickShieldModule2.weaponTypeSetting;
   }

   @EventHandler
   public void onTick(TickEvent tickEvent) {
      this.updateState();
   }

   public boolean checkCondition3() {
      return this.isEnabled() && getBooleanState(this);
   }

   @Override
   public void onEnable() {
      this.updateState3(false);
   }

   public static void setBooleanState(RightClickShieldModule rightClickShieldModule2, boolean booleanState2) {
      rightClickShieldModule2.booleanState = booleanState2;
   }

   private void updateState2(boolean booleanValue) {
      if (this.booleanState) {
         this.booleanState = false;
         setLongState(this, 0L);
         if (mc.field_1690 != null && MinecraftClientAccess19.getOptions(mc).field_1904 != null && mc.method_22683() != null) {
            long handle = mc.method_22683().method_4490();
            byte byteValue;
            if (GLFW.glfwGetMouseButton(handle, 1) == 1) {
               byteValue = 1;
            } else {
               byteValue = 0;
            }

            byte byteValue2 = byteValue;
            if (byteValue2 == 0) {
               MinecraftClientAccess19.getOptions(mc).field_1904.method_23481(false);
            }
         }

         if (booleanValue) {
            int selectedSlot22 = 6;
            ThreadLocalRandom.current().nextInt(3);
            if (this.selectedSlot2 >= 0) {
               selectedSlot22 = getSelectedSlot2(this);
               if (selectedSlot22 < 9) {
                  ThreadLocalRandom.current().nextInt(14);
                  if (MinecraftClientAccess19.getPlayer(mc) != null) {
                     int selectedSlot = MinecraftClientAccess19.getPlayer(mc).method_31548().method_67532();
                     if (selectedSlot == this.intState) {
                        MinecraftClientAccess19.getPlayer(mc).method_31548().method_61496(getSelectedSlot2(this));
                     }
                  }
               }
            }
         }

         this.selectedSlot2 = -1;
         this.intState = -1;
      }
   }

   private void updateState3(boolean booleanValue) {
      this.updateState2(booleanValue);
   }
}
