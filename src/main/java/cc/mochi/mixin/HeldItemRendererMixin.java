package cc.mochi262.mixin;

import cc.mochi262.HotbarSwapCoordinator;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ItemInHandRenderer.class, remap = false)
public class HeldItemRendererMixin {
   @WrapOperation(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getMainHandItem()Lnet/minecraft/world/item/ItemStack;")
   )
   private ItemStack mochi$visualMainHand(LocalPlayer player, Operation<ItemStack> original) {
      return HotbarSwapCoordinator.computeItemStackForLivingEntity(player, (ItemStack)original.call(new Object[]{player}));
   }

   @WrapOperation(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale(F)F")
   )
   private float mochi$visualEquipProgress(LocalPlayer player, float baseTime, Operation<Float> original) {
      return HotbarSwapCoordinator.computeFloatForClientPlayerEntity(player, baseTime, (Float)original.call(new Object[]{player, baseTime}));
   }

   @WrapOperation(
      method = "evaluateWhichHandsToRender",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getMainHandItem()Lnet/minecraft/world/item/ItemStack;")
   )
   private static ItemStack mochi$visualHandChoice(LocalPlayer player, Operation<ItemStack> original) {
      return HotbarSwapCoordinator.computeItemStackForLivingEntity(player, (ItemStack)original.call(new Object[]{player}));
   }
}
