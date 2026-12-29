package cc.mochi262;

import net.minecraft.world.item.Item;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;

public class RegistriesAccess {
   public static DefaultedRegistry<Item> getITEM() {
      return BuiltInRegistries.ITEM;
   }
}
