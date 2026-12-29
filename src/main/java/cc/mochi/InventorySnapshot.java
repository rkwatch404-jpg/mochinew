package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.mixin.ClientPlayerInteractionManagerMixin;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class InventorySnapshot {
   private final class_746 clientPlayerEntity;
   private final int intState;
   private final class_638 clientWorld;
   private final int intState2;

   private void unsubscribe() {
      MinecraftClientAccess30.getINSTANCE().getMochiEventBus().unsubscribe(this);
   }

   public InventorySnapshot(class_746 clientPlayerEntity2, class_638 clientWorld2, int intState22, int intState3) {
      this.clientPlayerEntity = clientPlayerEntity2;
      this.clientWorld = clientWorld2;
      this.intState2 = intState22;
      this.intState = intState3;
   }

   public static class_746 getClientPlayerEntity(InventorySnapshot inventorySnapshot) {
      return inventorySnapshot.clientPlayerEntity;
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.unsubscribe();
   }

   public static int getIntState2(InventorySnapshot inventorySnapshot) {
      return inventorySnapshot.intState2;
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.unsubscribe();
   }

   @EventHandler(priority = -100)
   private void onTick(TickEvent tickEvent) {
      if (MinecraftClientAccess30.getPlayer(InstaCartModule.getMc2()) != this.clientPlayerEntity
         || MinecraftClientAccess30.getWorld(InstaCartModule.getMc2()) != this.clientWorld
         || InventoryUtils.computeInt() != getIntState2(this)) {
         this.unsubscribe();
      } else if (InstaCartModule.getMc2().field_1761 != null) {
         if (!getClientPlayerEntity(this).method_6115() && CombatTickBudget.checkCondition2()) {
            InventoryUtils.updateState3(this.intState);
            ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)InstaCartModule.getMc2().field_1761).mochi$syncSelectedSlot();
            CombatTickBudget.setBooleanState222();
            this.unsubscribe();
         }
      }
   }
}
