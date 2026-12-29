package cc.mochi;

import net.minecraft.Minecraft;
import net.minecraft.LocalPlayer;
import net.minecraft.ItemEnchantments;
import net.minecraft.DataComponentType;
import net.minecraft.DataComponents;

public class MinecraftClientAccess42 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static DataComponentType<ItemEnchantments> getENCHANTMENTS() {
      return DataComponents.ENCHANTMENTS;
   }
}
