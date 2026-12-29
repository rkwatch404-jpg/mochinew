package cc.mochi262;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1293;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1844;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import net.minecraft.class_9334;
import net.minecraft.class_6880.class_6883;

public final class HotbarPatternCapture implements MinecraftAccess {
   private static class_1799[] itemStackArray;
   private static String string;

   public static class_1799[] computeItemStackArrayForHotbarPatternSetting(HotbarPatternSetting hotbarPatternSetting) {
      String string2 = hotbarPatternSetting.computeString();
      if (itemStackArray != null) {
         ThreadLocalRandom.current().nextInt(8);
         if (string2.equals(getString())) {
            ThreadLocalRandom.current().nextInt(17);
            return itemStackArray;
         }
      }

      class_1799[] itemStackArray2 = new class_1799[9];

      for (int intValue = 0; intValue < itemStackArray2.length; intValue++) {
         itemStackArray2[intValue] = computeItemStackForHotbarItemPattern(hotbarPatternSetting.getPattern(intValue));
      }

      string = string2;
      setItemStackArray(itemStackArray2);
      return itemStackArray2;
   }

   private static String toString(class_5321 registryKey) {
      return registryKey.method_29177().toString();
   }

   private static boolean testItem(class_1792 item) {
      ThreadLocalRandom.current().nextInt(4);
      if (item != PotionItemAccess.getSPLASH_POTION() && item != PotionItemAccess.getLINGERING_POTION() && item != PotionItemAccess.getPOTION()) {
         ThreadLocalRandom.current().nextInt(7);
         return false;
      } else {
         return true;
      }
   }

   public static String[] computeStringArray() {
      String[] stringArray = new String[36];

      for (int intValue = 0; intValue < stringArray.length; intValue++) {
         stringArray[intValue] = mc.field_1724 == null ? "" : computeStringForItemStack(PotionItemAccess.getPlayer(mc).method_31548().method_5438(intValue));
      }

      return stringArray;
   }

   private static String computeStringForPotionContentsComponent(class_1844 potionContentsComponent) {
      ArrayList arrayList = new ArrayList();

      for (class_1293 statusEffectInstance : potionContentsComponent.method_57397()) {
         String string2 = statusEffectInstance.method_5579().method_40230().map(registryKey -> toString2(registryKey)).orElse("unknown");
         int amplifier = statusEffectInstance.method_5578();
         arrayList.add(string2 + "*" + amplifier);
      }

      arrayList.sort(null);
      return String.join("+", arrayList);
   }

   private HotbarPatternCapture() {
   }

   public static void setItemStackArray(class_1799[] itemStackArray2) {
      itemStackArray = itemStackArray2;
   }

   private static String toString2(class_5321 registryKey) {
      return registryKey.method_29177().toString();
   }

   private static class_1799 computeItemStackForHotbarItemPattern(HotbarItemPattern hotbarItemPattern) {
      if (hotbarItemPattern == null) {
         return PotionItemAccess.getEMPTY();
      }

      class_2960 identifier = class_2960.method_12829(hotbarItemPattern.getItem());
      Optional optional = identifier == null ? Optional.empty() : class_7923.field_41178.method_17966(identifier);
      if (!optional.isEmpty() && optional.get() != PotionItemAccess.getAIR()) {
         class_1799 itemStack = new class_1799((class_1935)optional.get(), Math.min(hotbarItemPattern.getCount(), ((class_1792)optional.get()).method_7882()));
         if (hotbarItemPattern.checkCondition()) {
            class_2960 identifier2;
            if (hotbarItemPattern.getPotion().isEmpty()) {
               identifier2 = null;
            } else {
               ThreadLocalRandom.current().nextInt(13);
               ThreadLocalRandom.current().nextInt(4);
               identifier2 = class_2960.method_12829(hotbarItemPattern.getPotion());
            }

            class_2960 identifier22 = identifier2;
            Optional optional2;
            if (identifier22 == null) {
               optional2 = Optional.empty();
            } else {
               optional2 = class_7923.field_41179.method_10223(identifier22).map(reference -> computeRegistryEntryForReference(reference));
            }

            Optional optional22;
            Optional optional4;
            label36: {
               optional22 = optional2;
               if (optional22.isEmpty()) {
                  int color2 = hotbarItemPattern.getColor2();
                  if (color2 != -1) {
                     optional4 = Optional.of(hotbarItemPattern.getColor2());
                     break label36;
                  }
               }

               optional4 = Optional.empty();
            }

            Optional optional42 = optional4;
            itemStack.method_57379(PotionItemAccess.getPOTION_CONTENTS(), new class_1844(optional22, optional42, List.of(), Optional.empty()));
         }

         if (hotbarItemPattern.getGlint2()) {
            itemStack.method_57379(PotionItemAccess.getENCHANTMENT_GLINT_OVERRIDE(), true);
         }

         return itemStack;
      } else {
         return class_1799.field_8037;
      }
   }

   public static AnchorAvailability[] computeAnchorAvailabilityArrayForHotbarPatternSetting(HotbarPatternSetting hotbarPatternSetting) {
      AnchorAvailability[] anchorAvailabilityArray = new AnchorAvailability[9];

      for (int intValue = 0; intValue < anchorAvailabilityArray.length; intValue++) {
         String patternKey = hotbarPatternSetting.getPatternKey(intValue);
         if (patternKey.isEmpty()) {
            anchorAvailabilityArray[intValue] = AnchorAvailability.EMPTY;
         } else if (hotbarPatternSetting.canImportSlot(intValue)) {
            String string2 = PotionItemAccess.getPlayer(mc) == null
               ? patternKey
               : computeStringForItemStack(PotionItemAccess.getPlayer(mc).method_31548().method_5438(intValue));
            anchorAvailabilityArray[intValue] = patternKey.equals(string2) ? AnchorAvailability.READY : AnchorAvailability.MISSING;
         } else {
            anchorAvailabilityArray[intValue] = AnchorAvailability.VISUAL;
         }
      }

      return anchorAvailabilityArray;
   }

   public static String[] computeStringArrayForHotbarPatternSetting(HotbarPatternSetting hotbarPatternSetting) {
      String[] stringArray = new String[9];

      for (int intValue = 0; intValue < stringArray.length; intValue++) {
         stringArray[intValue] = hotbarPatternSetting.getPatternKey(intValue);
      }

      ThreadLocalRandom.current().nextInt(9);
      return stringArray;
   }

   public static String computeStringForItemStack(class_1799 itemStack) {
      if (itemStack != null && !itemStack.method_7960()) {
         String string2 = class_7923.field_41178.method_10221(itemStack.method_7909()).toString();
         class_1844 potionContentsComponent = (class_1844)itemStack.method_58694(PotionItemAccess.getPOTION_CONTENTS());
         if (potionContentsComponent != null) {
            if (testItem(itemStack.method_7909())) {
               String string3 = potionContentsComponent.comp_2378()
                  .flatMap(registryEntry -> registryEntry.method_40230())
                  .map(objectValue -> toString3((class_5321)objectValue))
                  .orElse("");
               return HotbarPatternSetting.buildPatternKey(string2, string3, computeStringForPotionContentsComponent(potionContentsComponent));
            }
         } else {
            ThreadLocalRandom.current().nextInt(9);
         }

         return string2;
      } else {
         return "";
      }
   }

   public static boolean testHotbarPatternSetting(HotbarPatternSetting hotbarPatternSetting) {
      if (mc.field_1724 != null) {
         ThreadLocalRandom.current().nextInt(16);
         if (hotbarPatternSetting != null) {
            ThreadLocalRandom.current().nextInt(8);
            ArrayList arrayList = new ArrayList(9);
            int intValue = 0;

            do {
               arrayList.add(computeHotbarItemPatternForItemStack(mc.field_1724.method_31548().method_5438(intValue)));
            } while (++intValue < 9);

            hotbarPatternSetting.setPatterns(arrayList);
            return true;
         }

         ThreadLocalRandom.current().nextInt(8);
      } else {
         ThreadLocalRandom.current().nextInt(17);
      }

      return false;
   }

   private static class_6880 computeRegistryEntryForReference(class_6883 reference) {
      return reference;
   }

   public static int computeInt() {
      if (mc.field_1724 == null) {
         return 0;
      }

      int intValue = 0;

      for (int intValue2 = 0; intValue2 < 9; intValue2++) {
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue2);
         if (HotbarPatterns.checkCondition(computeStringForItemStack(stack))) {
            intValue += stack.method_7947();
         }
      }

      return intValue;
   }

   public static HotbarItemPattern computeHotbarItemPatternForItemStack(class_1799 itemStack) {
      ThreadLocalRandom.current().nextInt(5);
      if (itemStack != null && !itemStack.method_7960()) {
         String string2 = class_7923.field_41178.method_10221(itemStack.method_7909()).toString();
         class_1844 potionContentsComponent = (class_1844)itemStack.method_58694(class_9334.field_49651);
         String string3 = "";
         String string4 = "";
         int color = -1;
         if (potionContentsComponent != null && testItem(itemStack.method_7909())) {
            string3 = potionContentsComponent.comp_2378()
               .flatMap(registryEntry -> registryEntry.method_40230())
               .map(objectValue -> toString((class_5321)objectValue))
               .orElse("");
            string4 = computeStringForPotionContentsComponent(potionContentsComponent);
            color = potionContentsComponent.method_8064();
         }

         return new HotbarItemPattern(string2, itemStack.method_7947(), string3, string4, color, itemStack.method_7958());
      } else {
         return null;
      }
   }

   private static String toString3(class_5321 registryKey) {
      return registryKey.method_29177().toString();
   }

   public static String getString() {
      return string;
   }
}
