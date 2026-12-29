package cc.mochi.mixin;

import cc.mochi.HotbarSwapCoordinator;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_10426;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_10426.class)
public class ArmedEntityRenderStateMixin {
   @WrapOperation(
      method = "updateRenderState",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getMainHandStack()Lnet/minecraft/item/ItemStack;")
   )
   private static class_1799 mochi$visualMainHand(class_1309 entity, Operation<class_1799> original) {
      return HotbarSwapCoordinator.computeItemStackForLivingEntity(entity, (class_1799)original.call(new Object[]{entity}));
   }
}
