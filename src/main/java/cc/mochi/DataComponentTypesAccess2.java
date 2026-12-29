package cc.mochi;

import java.util.Locale;
import net.minecraft.Enchantment;
import net.minecraft.Registry;
import net.minecraft.ResourceKey;
import net.minecraft.Registries;
import net.minecraft.ItemEnchantments;
import net.minecraft.DataComponentType;
import net.minecraft.DataComponents;

public class DataComponentTypesAccess2 {
   public static Locale getROOT() {
      return Locale.ROOT;
   }

   public static DataComponentType<ItemEnchantments> getENCHANTMENTS() {
      return DataComponents.ENCHANTMENTS;
   }

   public static ResourceKey<Registry<Enchantment>> getENCHANTMENT() {
      return Registries.ENCHANTMENT;
   }
}
