package cc.mochi;

import net.minecraft.Item;
import net.minecraft.DefaultedRegistry;
import net.minecraft.BuiltInRegistries;

public class RegistriesAccess {
   public static DefaultedRegistry<Item> getITEM() {
      return BuiltInRegistries.ITEM;
   }
}
