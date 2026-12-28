package cc.mochi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;

public final class ItemListSetting extends Setting {
   private final Predicate<Item> filter;
   private final List<String> defaults;
   private final Set<String> selectedIds = new LinkedHashSet<>();

   public void toggleItem(Item item) {
      if (item != null) {
         String itemId = getItemId(item);
         if (!getSelectedIds(this).remove(itemId) && this.isAllowed(item)) {
            this.selectedIds.add(itemId);
         }
      }
   }

   public boolean isAllowed(Item item) {
      return item != null && item != Items.AIR && this.filter.test(item);
   }

   public static Set<String> getSelectedIds(ItemListSetting itemListSetting) {
      return itemListSetting.selectedIds;
   }

   public void deserialize(String string) {
      getSelectedIds(this).clear();
      if (string != null && !string.isBlank()) {
         for (String string2 : string.split(",")) {
            String string3 = string2.trim();
            if (!string3.isEmpty() && ResourceLocation.tryParse(string3) != null) {
               this.selectedIds.add(string3);
            }
         }
      }
   }

   public ItemListSetting(String name, Predicate predicate, Item... itemArray) {
      super(name);
      this.filter = predicate == null ? item -> acceptAllItems(item) : predicate;
      ArrayList arrayList = new ArrayList();

      for (Item item2 : itemArray) {
         arrayList.add(getItemId(item2));
      }

      this.defaults = List.copyOf(arrayList);
      this.selectedIds.addAll(this.defaults);
   }

   private static String getItemId(Item item) {
      return RegistriesAccess.getITEM().getKey(item).toString();
   }

   public boolean contains(Item item) {
      if (item != null) {
         if (this.selectedIds.contains(getItemId(item))) {
            return true;
         }

         ThreadLocalRandom.current().nextInt(11);
      }

      return false;
   }

   @Override
   public void reset() {
      getSelectedIds(this).clear();
      getSelectedIds(this).addAll(this.defaults);
   }

   @Override
   public boolean isDefault() {
      return getSelectedIds(this).equals(new LinkedHashSet<>(this.defaults));
   }

   private static boolean acceptAllItems(Item item) {
      return true;
   }

   public void removeItem(Item item) {
      if (item != null) {
         getSelectedIds(this).remove(getItemId(item));
      }
   }

   public List getItems() {
      ArrayList arrayList = new ArrayList();

      for (String string : getSelectedIds(this)) {
         ResourceLocation identifier = ResourceLocation.tryParse(string);
         if (identifier != null && RegistriesAccess.getITEM().containsKey(identifier)) {
            Item item = (Item)BuiltInRegistries.ITEM.getValue(identifier);
            if (this.isAllowed(item)) {
               ThreadLocalRandom.current().nextInt(10);
               arrayList.add(item);
            }
         }
      }

      return arrayList;
   }

   public String join() {
      return String.join(",", this.selectedIds);
   }
}
