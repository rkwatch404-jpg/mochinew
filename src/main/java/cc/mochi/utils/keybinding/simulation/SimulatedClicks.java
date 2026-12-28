package cc.mochi.utils.keybinding.simulation;

import cc.mochi.event.impl.player.TickEndEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;

public final class SimulatedClicks {
   private static final int BUTTONS = 3;
   private static final SimulatedClicks INSTANCE = new SimulatedClicks();
   private static final boolean[] HELD = new boolean[3];

   public static boolean rightOn(class_310 minecraftClient, class_2338 blockPos) {
      if (blockPos != null && canSimulate(minecraftClient)) {
         return minecraftClient.field_1765 instanceof class_3965 var2 && var2.method_17783() == class_240.field_1332
            ? var2.method_17777().equals(blockPos) && tap(minecraftClient, 1)
            : false;
      } else {
         return false;
      }
   }

   public static void releaseAll() {
      for (int intValue = 0; intValue < 3; intValue++) {
         release(intValue);
      }
   }

   private static boolean isButton(int intValue) {
      return intValue >= 0 && intValue < 3;
   }

   public static boolean canSimulate(class_310 minecraftClient) {
      return minecraftClient != null && minecraftClient.field_1755 == null && minecraftClient.field_1724 != null;
   }

   public static boolean tap(class_310 minecraftClient, int intValue) {
      if (canSimulate(minecraftClient) && isButton(intValue)) {
         ClickSimulator.tap(intValue);
         return true;
      } else {
         return false;
      }
   }

   @EventHandler
   private void onTickEnd(TickEndEvent tickEndEvent) {
      releaseAll();
   }

   public static boolean leftOn(class_310 minecraftClient, class_1297 entity) {
      return entity != null && canSimulate(minecraftClient)
         ? minecraftClient.field_1765 instanceof class_3966 var2 && var2.method_17782() == entity && tap(minecraftClient, 0)
         : false;
   }

   public static boolean isHeld(int intValue) {
      return isButton(intValue) && HELD[intValue];
   }

   public static boolean hold(class_310 minecraftClient, int intValue) {
      if (canSimulate(minecraftClient) && isButton(intValue)) {
         if (HELD[intValue]) {
            release(intValue);
         }

         if (!ClickSimulator.isNative()) {
            ClickSimulator.tap(intValue);
            return true;
         } else {
            ClickSimulator.press(intValue);
            HELD[intValue] = true;
            return true;
         }
      } else {
         return false;
      }
   }

   private SimulatedClicks() {
   }

   public static boolean rightOn(class_310 minecraftClient, class_3965 blockHitResult) {
      if (blockHitResult != null && canSimulate(minecraftClient)) {
         return minecraftClient.field_1765 instanceof class_3965 var2 && var2.method_17783() == class_240.field_1332
            ? var2.method_17777().equals(blockHitResult.method_17777()) && var2.method_17780() == blockHitResult.method_17780() && tap(minecraftClient, 1)
            : false;
      } else {
         return false;
      }
   }

   public static void release(int intValue) {
      if (isButton(intValue) && HELD[intValue]) {
         HELD[intValue] = false;
         if (ClickSimulator.isNative()) {
            ClickSimulator.release(intValue);
         }
      }
   }

   public static SimulatedClicks get() {
      return INSTANCE;
   }
}
