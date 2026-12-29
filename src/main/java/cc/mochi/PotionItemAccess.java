package cc.mochi;

import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.Items;
import net.minecraft.PotionContents;
import net.minecraft.Minecraft;
import net.minecraft.LocalPlayer;
import net.minecraft.DataComponentType;
import net.minecraft.DataComponents;

public class PotionItemAccess {
   public static ItemStack getEMPTY() {
      return ItemStack.EMPTY;
   }

   public static Item getSPLASH_POTION() {
      return Items.SPLASH_POTION;
   }

   public static DataComponentType<PotionContents> getPOTION_CONTENTS() {
      return DataComponents.POTION_CONTENTS;
   }

   public static AnchorAvailability getREADY() {
      return AnchorAvailability.READY;
   }

   public static Item getAIR() {
      return Items.AIR;
   }

   public static AnchorAvailability getEMPTY2() {
      return AnchorAvailability.EMPTY;
   }

   public static DataComponentType<Boolean> getENCHANTMENT_GLINT_OVERRIDE() {
      return DataComponents.ENCHANTMENT_GLINT_OVERRIDE;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static Item getPOTION() {
      return Items.POTION;
   }

   public static Item getLINGERING_POTION() {
      return Items.LINGERING_POTION;
   }

   public static AnchorAvailability getMISSING() {
      return AnchorAvailability.MISSING;
   }
}
