package cc.mochi262;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;

public class MinecraftClientAccess42 {
   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static DataComponentType<ItemEnchantments> getENCHANTMENTS() {
      return DataComponents.ENCHANTMENTS;
   }
}
