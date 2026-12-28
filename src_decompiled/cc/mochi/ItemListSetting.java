package cc.mochi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public final class ItemListSetting extends Setting {
   private final Predicate<class_1792> filter;
   private final List<String> defaults;
   private final Set<String> selectedIds = new LinkedHashSet<>();

   public void toggleItem(class_1792 item) {
      if (item != null) {
         String itemId = getItemId(item);
         if (!getSelectedIds(this).remove(itemId) && this.isAllowed(item)) {
            this.selectedIds.add(itemId);
         }
      }
   }

   public boolean isAllowed(class_1792 item) {
      return item != null && item != class_1802.field_8162 && this.filter.test(item);
   }

   public static Set<String> getSelectedIds(ItemListSetting itemListSetting) {
      return itemListSetting.selectedIds;
   }

   public void deserialize(String string) {
      getSelectedIds(this).clear();
      if (string != null && !string.isBlank()) {
         for (String string2 : string.split(",")) {
            String string3 = string2.trim();
            if (!string3.isEmpty() && class_2960.method_12829(string3) != null) {
               this.selectedIds.add(string3);
            }
         }
      }
   }

   public ItemListSetting(String name, Predicate predicate, class_1792... itemArray) {
      super(name);
      this.filter = predicate == null ? item -> acceptAllItems(item) : predicate;
      ArrayList arrayList = new ArrayList();

      for (class_1792 item2 : itemArray) {
         arrayList.add(getItemId(item2));
      }

      this.defaults = List.copyOf(arrayList);
      this.selectedIds.addAll(this.defaults);
   }

   private static String getItemId(class_1792 item) {
      return RegistriesAccess.getITEM().method_10221(item).toString();
   }

   public boolean contains(class_1792 item) {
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

   private static boolean acceptAllItems(class_1792 item) {
      return true;
   }

   public void removeItem(class_1792 item) {
      if (item != null) {
         getSelectedIds(this).remove(getItemId(item));
      }
   }

   public List getItems() {
      ArrayList arrayList = new ArrayList();

      for (String string : getSelectedIds(this)) {
         class_2960 identifier = class_2960.method_12829(string);
         if (identifier != null && RegistriesAccess.getITEM().method_10250(identifier)) {
            class_1792 item = (class_1792)class_7923.field_41178.method_63535(identifier);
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
