package cc.mochi262;

import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.phys.HitResult.Type;

public class MinecraftClientAccess47 {
   public static MultiPlayerGameMode getInteractionManager(Minecraft minecraftClient) {
      return minecraftClient.gameMode;
   }

   public static Type getMISS() {
      return Type.MISS;
   }

   public static Item getMACE() {
      return Items.MACE;
   }

   public static DataComponentType<AttackRange> getATTACK_RANGE() {
      return DataComponents.ATTACK_RANGE;
   }

   public static ClientLevel getWorld(Minecraft minecraftClient) {
      return minecraftClient.level;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static KeyMapping getUseKey(Options gameOptions) {
      return gameOptions.keyUse;
   }
}
