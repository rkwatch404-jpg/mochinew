package cc.mochi.mixin;

import cc.mochi.HotbarSwapCoordinator;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1799;
import net.minecraft.class_746;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_759.class)
public class HeldItemRendererMixin {
   @WrapOperation(
      method = "updateHeldItems",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getMainHandStack()Lnet/minecraft/item/ItemStack;")
   )
   private class_1799 mochi$visualMainHand(class_746 player, Operation<class_1799> original) {
      return HotbarSwapCoordinator.computeItemStackForLivingEntity(player, (class_1799)original.call(new Object[]{player}));
   }

   @WrapOperation(
      method = "updateHeldItems",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getHandEquippingProgress(F)F")
   )
   private float mochi$visualEquipProgress(class_746 player, float baseTime, Operation<Float> original) {
      return HotbarSwapCoordinator.computeFloatForClientPlayerEntity(player, baseTime, (Float)original.call(new Object[]{player, baseTime}));
   }

   @WrapOperation(
      method = "getHandRenderType",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getMainHandStack()Lnet/minecraft/item/ItemStack;")
   )
   private static class_1799 mochi$visualHandChoice(class_746 player, Operation<class_1799> original) {
      return HotbarSwapCoordinator.computeItemStackForLivingEntity(player, (class_1799)original.call(new Object[]{player}));
   }
}
