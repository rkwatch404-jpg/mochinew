package cc.mochi262;

import cc.mochi262.utils.platform.OverlayWindowManager;
import net.minecraft.class_437;

public final class GlCapabilities {
   public static boolean checkCondition() {
      return testRenderPass(RenderPass.NOTIFICATIONS);
   }

   public static boolean checkCondition2() {
      return testRenderPass(RenderPass.ISLAND_HUD);
   }

   public static boolean checkCondition3() {
      return testRenderPass(RenderPass.HUD_TEXT);
   }

   public static boolean returnFalse22() {
      return returnFalse2(RenderPass.SCREENS);
   }

   static boolean returnFalse() {
      return false;
   }

   public static void updateStateForScreen(class_437 screen, Runnable runnable, Runnable runnable2) {
      if (!StreamRenderLayers.checkCondition5() || !StreamRenderLayers.checkCondition3()) {
         runnable.run();
      } else if (screen instanceof ClientGuiScreen && returnFalse22()) {
         StreamRenderLayers.updateStateForRunnable3(runnable, runnable2);
      } else {
         StreamRenderLayers.updateStateForRunnable(runnable, runnable2);
      }
   }

   static boolean returnFalse2(RenderPass renderPass) {
      return false;
   }

   private GlCapabilities() {
   }

   private static boolean testRenderPass(RenderPass renderPass) {
      boolean booleanValue = returnFalse2(renderPass);
      if (!StreamRenderLayers.checkCondition5()) {
         return booleanValue;
      }

      StreamRenderLayers.updateState13(booleanValue);
      return false;
   }

   public static boolean checkCondition4() {
      return returnFalse22() && StreamRenderLayers.checkCondition5();
   }

   public static boolean checkCondition5() {
      return testRenderPass(RenderPass.WORLD_ESP);
   }

   public static void updateState() {
      StreamRenderLayers.updateState7();
      OverlayWindowManager.endFrame();
   }
}
