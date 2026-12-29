package cc.mochi262.utils.keybinding.simulation;

import cc.mochi262.ScreenAccess;

import cc.mochi262.event.impl.player.TickEndEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class SimulatedClicks {
   private static final int BUTTONS = 3;
   private static final SimulatedClicks INSTANCE = new SimulatedClicks();
   private static final boolean[] HELD = new boolean[3];

   public static boolean rightOn(Minecraft minecraftClient, BlockPos blockPos) {
      if (blockPos != null && canSimulate(minecraftClient)) {
         return minecraftClient.hitResult instanceof BlockHitResult var2 && var2.getType() == Type.BLOCK
            ? var2.getBlockPos().equals(blockPos) && tap(minecraftClient, 1)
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

   public static boolean canSimulate(Minecraft minecraftClient) {
      return minecraftClient != null && ScreenAccess.getScreen(minecraftClient) == null && minecraftClient.player != null;
   }

   public static boolean tap(Minecraft minecraftClient, int intValue) {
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

   public static boolean leftOn(Minecraft minecraftClient, Entity entity) {
      return entity != null && canSimulate(minecraftClient)
         ? minecraftClient.hitResult instanceof EntityHitResult var2 && var2.getEntity() == entity && tap(minecraftClient, 0)
         : false;
   }

   public static boolean isHeld(int intValue) {
      return isButton(intValue) && HELD[intValue];
   }

   public static boolean hold(Minecraft minecraftClient, int intValue) {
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

   public static boolean rightOn(Minecraft minecraftClient, BlockHitResult blockHitResult) {
      if (blockHitResult != null && canSimulate(minecraftClient)) {
         return minecraftClient.hitResult instanceof BlockHitResult var2 && var2.getType() == Type.BLOCK
            ? var2.getBlockPos().equals(blockHitResult.getBlockPos()) && var2.getDirection() == blockHitResult.getDirection() && tap(minecraftClient, 1)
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
