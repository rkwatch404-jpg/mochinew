package cc.mochi.mixin;

import cc.mochi.CombatTargetTracker;
import cc.mochi.CombatTickBudget;
import cc.mochi.EntityMotionTracker;
import cc.mochi.HeldItemOverride;
import cc.mochi.MochiClient;
import cc.mochi.ModuleLookup;
import cc.mochi.event.impl.player.AttackEvent;
import cc.mochi.event.impl.player.BowReleaseEvent;
import net.minecraft.PiercingWeapon;
import net.minecraft.InteractionHand;
import net.minecraft.InteractionResult;
import net.minecraft.Entity;
import net.minecraft.Player;
import net.minecraft.BlockHitResult;
import net.minecraft.MultiPlayerGameMode;
import net.minecraft.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public class ClientPlayerInteractionManagerMixin {
   @Inject(
      method = "attackWithPiercingWeapon",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;syncSelectedSlot()V", shift = Shift.AFTER)
   )
   private void observePiercingAttack(PiercingWeapon weapon, CallbackInfo ci) {
      CombatTickBudget.updateState2();
   }

   @Inject(method = "interactBlock", at = @At("HEAD"))
   private void onInteractBlock(LocalPlayer player, InteractionHand hand, BlockHitResult hitResult, CallbackInfoReturnable<InteractionResult> cir) {
      CombatTickBudget.setBooleanState322();
   }

   @Inject(
      method = "attackEntity",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;syncSelectedSlot()V", shift = Shift.AFTER)
   )
   private void attackEntityInject(Player player, Entity target, CallbackInfo callbackInfo) {
      CombatTickBudget.updateState2();
      HeldItemOverride.updateStateForPlayerEntity(player, target);
      MochiClient.INSTANCE.getMochiEventBus().post(new AttackEvent(target));
      CombatTargetTracker.updateStateForEntity(target);
      EntityMotionTracker.updateStateForEntity2(target);
   }

   @Inject(method = "stopUsingItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;stopUsingItem()V"))
   private void observeBowRelease(Player player, CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         MochiClient.INSTANCE.getMochiEventBus().post(new BowReleaseEvent(player));
      }
   }

   @Mixin(MultiPlayerGameMode.class)
   public interface ClientPlayerInteractionManagerAccessor {
      @Mutable
      @Accessor("blockBreakingCooldown")
      void setBlockBreakingCooldown(int var1);

      @Invoker("syncSelectedSlot")
      void mochi$syncSelectedSlot();
   }
}
