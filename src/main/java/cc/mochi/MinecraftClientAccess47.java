package cc.mochi;

import net.minecraft.AttackRange;
import net.minecraft.Item;
import net.minecraft.Items;
import net.minecraft.KeyMapping;
import net.minecraft.Minecraft;
import net.minecraft.Options;
import net.minecraft.MultiPlayerGameMode;
import net.minecraft.ClientLevel;
import net.minecraft.LocalPlayer;
import net.minecraft.DataComponentType;
import net.minecraft.DataComponents;
import net.minecraft.HitResult.Type;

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
