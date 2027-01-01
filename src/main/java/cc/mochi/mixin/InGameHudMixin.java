package cc.mochi262.mixin;

import cc.mochi262.ClientGuiScreen;
import cc.mochi262.GlCapabilities;
import cc.mochi262.HotbarSwapCoordinator;
import cc.mochi262.HudBloomRenderer;
import cc.mochi262.MochiClient;
import cc.mochi262.RenderUtils;
import cc.mochi262.StreamRenderLayers;
import cc.mochi262.UiViewport;
import cc.mochi262.event.impl.render.Render2DEvent;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.opengl.GlStateManager;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import net.minecraft.class_758.class_4596;
import org.slf4j.Logger;
import org.slf4j.helpers.NOPLogger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_329.class, remap = false)
public class InGameHudMixin {
   private static final Logger LOGGER = NOPLogger.NOP_LOGGER;
   private static boolean flushFailureLogged;

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void hideVanillaHudOnGui(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
      if (isClickGuiOpen() && !GlCapabilities.checkCondition4()) {
         ci.cancel();
      }
   }

   @WrapOperation(
      method = "tick()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerInventory;getSelectedStack()Lnet/minecraft/item/ItemStack;")
   )
   private class_1799 mochi$visualSelectedStack(class_1661 inventory, Operation<class_1799> original) {
      return HotbarSwapCoordinator.computeItemStackForPlayerInventory(inventory, (class_1799)original.call(new Object[]{inventory}));
   }

   @WrapOperation(method = "renderHotbar", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerInventory;getSelectedSlot()I"))
   private int mochi$visualSelectedSlot(class_1661 inventory, Operation<Integer> original) {
      return HotbarSwapCoordinator.computeIntForPlayerInventory(inventory, (Integer)original.call(new Object[]{inventory}));
   }

   private static boolean isClickGuiOpen() {
      class_310 minecraftClient = class_310.method_1551();
      class_437 currentScreen = minecraftClient.field_1755;
      return currentScreen instanceof ClientGuiScreen;
   }

   private static void flushVanillaHud() {
      if (!HudBloomRenderer.checkCondition2() || StreamRenderLayers.getBooleanState2()) {
         class_310 minecraftClient = class_310.method_1551();
         if (minecraftClient != null && minecraftClient.field_1773 != null) {
            try {
               class_757 gameRenderer = minecraftClient.field_1773;
               GameRendererAccessor gameRenderer2 = (GameRendererAccessor)gameRenderer;
               gameRenderer2.getGuiRenderer().method_70890(gameRenderer2.getFogRenderer().method_71109(class_4596.field_60101));
            } catch (Throwable failure) {
               if (!flushFailureLogged) {
                  flushFailureLogged = true;
                  LOGGER.error(
                     "Could not submit the vanilla HUD ahead of the Mochi HUD; HUD elements may render beneath the vanilla scoreboard and boss bar", failure
                  );
               }
            }
         }
      }
   }

   @Inject(method = "render", at = @At("TAIL"))
   private void onRender(class_332 context, class_9779 tickCounter, CallbackInfo ci) {
      RenderUtils.resetBooleanState();
      RenderUtils.enableBooleanState();
      GlStateManager._disableDepthTest();
      GlStateManager._enableBlend();
      GlStateManager._blendFuncSeparate(770, 771, 1, 0);
      GlStateManager._disableCull();
      StreamRenderLayers.checkCondition3();
      flushVanillaHud();
      if (!isClickGuiOpen()) {
         HudBloomRenderer.updateState2();
         StreamRenderLayers.updateState4();

         try {
            MochiClient.INSTANCE.getMochiEventBus().post(new Render2DEvent(context, UiViewport.getWidth(), UiViewport.getHeight()));
         } finally {
            StreamRenderLayers.updateState9();
            HudBloomRenderer.updateState();
         }
      }

      GlStateManager._enableDepthTest();
      GlStateManager._enableCull();
   }
}
