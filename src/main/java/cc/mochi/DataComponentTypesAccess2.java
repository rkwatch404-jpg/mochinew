package cc.mochi262;

import java.util.Locale;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;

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
