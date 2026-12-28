package cc.mochi.mixin;

import cc.mochi.AnchorModuleAccess;
import cc.mochi.AutoComboModule;
import cc.mochi.CombatTargetTracker;
import cc.mochi.CombatTickBudget;
import cc.mochi.EntityMotionTracker;
import cc.mochi.HeldItemOverride;
import cc.mochi.MochiClient;
import cc.mochi.ModuleLookup;
import cc.mochi.event.impl.player.AttackEvent;
import cc.mochi.event.impl.player.BowReleaseEvent;
import net.minecraft.class_12125;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_636.class)
public class ClientPlayerInteractionManagerMixin {
   @Inject(
      method = "attackWithPiercingWeapon",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;syncSelectedSlot()V", shift = Shift.AFTER)
   )
   private void observePiercingAttack(class_12125 weapon, CallbackInfo ci) {
      CombatTickBudget.updateState2();
   }

   @Inject(method = "interactBlock", at = @At("HEAD"))
   private void onInteractBlock(class_746 player, class_1268 hand, class_3965 hitResult, CallbackInfoReturnable<class_1269> cir) {
      CombatTickBudget.setBooleanState322();
      AnchorModuleAccess.updateStateForHitResult(hitResult);
   }

   @Inject(
      method = "attackEntity",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;syncSelectedSlot()V", shift = Shift.AFTER)
   )
   private void attackEntityInject(class_1657 player, class_1297 target, CallbackInfo callbackInfo) {
      CombatTickBudget.updateState2();
      HeldItemOverride.updateStateForPlayerEntity(player, target);
      MochiClient.INSTANCE.getMochiEventBus().post(new AttackEvent(target));
      CombatTargetTracker.updateStateForEntity(target);
      EntityMotionTracker.updateStateForEntity2(target);
      AutoComboModule autoComboModule = (AutoComboModule)ModuleLookup.computeModuleForClass(AutoComboModule.class);
      if (autoComboModule != null && autoComboModule.isEnabled()) {
         autoComboModule.updateStateForEntity(target);
      }
   }

   @Inject(method = "stopUsingItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;stopUsingItem()V"))
   private void observeBowRelease(class_1657 player, CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         MochiClient.INSTANCE.getMochiEventBus().post(new BowReleaseEvent(player));
      }
   }

   @Mixin(class_636.class)
   public interface ClientPlayerInteractionManagerAccessor {
      @Mutable
      @Accessor("blockBreakingCooldown")
      void setBlockBreakingCooldown(int var1);

      @Invoker("syncSelectedSlot")
      void mochi$syncSelectedSlot();
   }
}
