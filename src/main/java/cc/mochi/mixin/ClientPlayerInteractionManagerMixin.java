package cc.mochi262.mixin;

import cc.mochi262.CombatTargetTracker;
import cc.mochi262.CombatTickBudget;
import cc.mochi262.EntityMotionTracker;
import cc.mochi262.HeldItemOverride;
import cc.mochi262.MochiClient;
import cc.mochi262.ModuleLookup;
import cc.mochi262.event.impl.player.AttackEvent;
import cc.mochi262.event.impl.player.BowReleaseEvent;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MultiPlayerGameMode.class, remap = false)
public class ClientPlayerInteractionManagerMixin {
   @Inject(
      method = "piercingAttack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift = Shift.AFTER)
   )
   private void observePiercingAttack(PiercingWeapon weapon, CallbackInfo ci) {
      CombatTickBudget.updateState2();
   }

   @Inject(method = "useItemOn", at = @At("HEAD"))
   private void onInteractBlock(LocalPlayer player, InteractionHand hand, BlockHitResult hitResult, CallbackInfoReturnable<InteractionResult> cir) {
      CombatTickBudget.setBooleanState322();
   }

   @Inject(
      method = "attack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;ensureHasSentCarriedItem()V", shift = Shift.AFTER)
   )
   private void attackEntityInject(Player player, Entity target, CallbackInfo callbackInfo) {
      CombatTickBudget.updateState2();
      HeldItemOverride.updateStateForPlayerEntity(player, target);
      MochiClient.INSTANCE.getMochiEventBus().post(new AttackEvent(target));
      CombatTargetTracker.updateStateForEntity(target);
      EntityMotionTracker.updateStateForEntity2(target);
   }

   @Inject(method = "releaseUsingItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;releaseUsingItem()V"))
   private void observeBowRelease(Player player, CallbackInfo ci) {
      if (MochiClient.INSTANCE != null) {
         MochiClient.INSTANCE.getMochiEventBus().post(new BowReleaseEvent(player));
      }
   }

   @Mixin(value = MultiPlayerGameMode.class, remap = false)
   public interface ClientPlayerInteractionManagerAccessor {
      @Mutable
      @Accessor("destroyDelay")
      void setBlockBreakingCooldown(int var1);

      @Invoker("ensureHasSentCarriedItem")
      void mochi$syncSelectedSlot();
   }
}
