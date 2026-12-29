package cc.mochi;

import cc.mochi.mixin.KeyBindingAccessor;
import cc.mochi.mixin.MinecraftClientAccessor;
import cc.mochi.utils.keybinding.simulation.SimulatedClicks;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_310;

public final class InventorySynchronization {
   private static volatile long longState = 0L;

   public static void updateStateForMinecraftClient(class_310 minecraftClient) {
      updateStateForMinecraftClient3(minecraftClient, false);
   }

   public static boolean checkCondition() {
      ClickSimulationModule clickSimulationModule = (ClickSimulationModule)ModuleLookup.computeModuleForClass(ClickSimulationModule.class);
      return clickSimulationModule != null && clickSimulationModule.isEnabled() && clickSimulationModule.getValue2();
   }

   public static void updateStateForMinecraftClient2(class_310 minecraftClient) {
      updateStateForMinecraftClient8(minecraftClient, false);
   }

   public static boolean checkCondition2() {
      long longState2 = longState;
      if (longState2 != 0L) {
         long longValue = System.currentTimeMillis() - longState2;
         if (longValue <= 250L) {
            longState = 0L;
            return true;
         }
      }

      return false;
   }

   public static void updateStateForMinecraftClient3(class_310 minecraftClient, boolean booleanValue) {
      if (minecraftClient != null) {
         ThreadLocalRandom.current().nextInt(11);
         if (minecraftClient.field_1690 != null) {
            setLongState2();
            if (!booleanValue && !checkCondition5()) {
               ThreadLocalRandom.current().nextInt(16);
               if (MinecraftClientAccess10.getOptions(minecraftClient).field_1886 instanceof KeyBindingAccessor attackKey2) {
                  attackKey2.setTimesPressed(attackKey2.getTimesPressed() + 1);
               }

               return;
            }

            SimulatedClicks.tap(minecraftClient, 0);
            return;
         }
      }
   }

   public static void updateStateForMinecraftClient4(class_310 minecraftClient) {
      updateStateForMinecraftClient6(minecraftClient, false);
   }

   public static void updateStateForMinecraftClient5(class_310 minecraftClient) {
      updateStateForMinecraftClient7(minecraftClient, false);
   }

   public static boolean checkCondition3() {
      long longState2 = longState;
      if (longState2 != 0L) {
         long longValue = System.currentTimeMillis() - longState2;
         if (longValue <= 250L) {
            return true;
         }
      }

      return false;
   }

   public static boolean checkCondition4() {
      ClickSimulationModule clickSimulationModule = (ClickSimulationModule)ModuleLookup.computeModuleForClass(ClickSimulationModule.class);
      return clickSimulationModule != null && clickSimulationModule.isEnabled();
   }

   public static void setLongState2() {
      setLongState(System.currentTimeMillis());
   }

   public static void updateStateForMinecraftClient6(class_310 minecraftClient, boolean booleanValue) {
      if (minecraftClient != null) {
         if (!booleanValue) {
            if (!checkCondition()) {
               ((MinecraftClientAccessor)minecraftClient).invokeDoItemUse();
               return;
            }

            ThreadLocalRandom.current().nextInt(15);
         }

         SimulatedClicks.tap(minecraftClient, 1);
      }
   }

   public static void updateStateForMinecraftClient7(class_310 minecraftClient, boolean booleanValue) {
      if (minecraftClient != null && minecraftClient.field_1690 != null) {
         if (!booleanValue) {
            if (!checkCondition()) {
               ThreadLocalRandom.current().nextInt(10);
               if (MinecraftClientAccess10.getUseKey(MinecraftClientAccess10.getOptions(minecraftClient)) instanceof KeyBindingAccessor useKey2) {
                  useKey2.setTimesPressed(useKey2.getTimesPressed() + 1);
               } else {
                  ThreadLocalRandom.current().nextInt(17);
               }

               return;
            }

            ThreadLocalRandom.current().nextInt(12);
         }

         SimulatedClicks.tap(minecraftClient, 1);
      }
   }

   public static void updateStateForMinecraftClient8(class_310 minecraftClient, boolean booleanValue) {
      if (minecraftClient != null) {
         setLongState2();
         if (!booleanValue && !checkCondition5()) {
            ((MinecraftClientAccessor)minecraftClient).invokeDoAttack();
            return;
         }

         SimulatedClicks.tap(minecraftClient, 0);
      }
   }

   public static boolean checkCondition5() {
      ClickSimulationModule clickSimulationModule = (ClickSimulationModule)ModuleLookup.computeModuleForClass(ClickSimulationModule.class);
      return clickSimulationModule != null && clickSimulationModule.isEnabled() && clickSimulationModule.getValue();
   }

   public static void setLongState(long longState2) {
      longState = longState2;
   }

   private InventorySynchronization() {
   }
}
