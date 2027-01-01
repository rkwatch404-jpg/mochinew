package cc.mochi262.mixin;

import cc.mochi262.HotbarSwapCoordinator;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ArmedEntityRenderState.class, remap = false)
public class ArmedEntityRenderStateMixin {
   @WrapOperation(
      method = "extractArmedEntityRenderState",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getItemHeldByArm(Lnet/minecraft/world/entity/HumanoidArm;)Lnet/minecraft/world/item/ItemStack;")
   )
   private static ItemStack mochi$visualMainHand(LivingEntity entity, HumanoidArm arm, Operation<ItemStack> original) {
      ItemStack itemStack = (ItemStack)original.call(new Object[]{entity, arm});
      return arm == entity.getMainArm()
         ? HotbarSwapCoordinator.computeItemStackForLivingEntity(entity, itemStack)
         : itemStack;
   }
}
