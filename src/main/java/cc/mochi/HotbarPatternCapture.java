package cc.mochi;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.ItemLike;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.Holder.Reference;

public final class HotbarPatternCapture implements MinecraftAccess {
   private static ItemStack[] itemStackArray;
   private static String string;

   public static ItemStack[] computeItemStackArrayForHotbarPatternSetting(HotbarPatternSetting hotbarPatternSetting) {
      String string2 = hotbarPatternSetting.computeString();
      if (itemStackArray != null) {
         ThreadLocalRandom.current().nextInt(8);
         if (string2.equals(getString())) {
            ThreadLocalRandom.current().nextInt(17);
            return itemStackArray;
         }
      }

      ItemStack[] itemStackArray2 = new ItemStack[9];

      for (int intValue = 0; intValue < itemStackArray2.length; intValue++) {
         itemStackArray2[intValue] = computeItemStackForHotbarItemPattern(hotbarPatternSetting.getPattern(intValue));
      }

      string = string2;
      setItemStackArray(itemStackArray2);
      return itemStackArray2;
   }

   private static String toString(ResourceKey registryKey) {
      return registryKey.lambda$create$2().toString();
   }

   private static boolean testItem(Item item) {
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
         stringArray[intValue] = mc.player == null ? "" : computeStringForItemStack(PotionItemAccess.getPlayer(mc).getInventory().lambda$hasAnyOf$0(intValue));
      }

      return stringArray;
   }

   private static String computeStringForPotionContentsComponent(PotionContents potionContentsComponent) {
      ArrayList arrayList = new ArrayList();

      for (MobEffectInstance statusEffectInstance : potionContentsComponent.lambda$static$0()) {
         String string2 = statusEffectInstance.compareTo().unwrapKey().map(registryKey -> toString2(registryKey)).orElse("unknown");
         int amplifier = statusEffectInstance.getAmplifier();
         arrayList.add(string2 + "*" + amplifier);
      }

      arrayList.sort(null);
      return String.join("+", arrayList);
   }

   private HotbarPatternCapture() {
   }

   public static void setItemStackArray(ItemStack[] itemStackArray2) {
      itemStackArray = itemStackArray2;
   }

   private static String toString2(ResourceKey registryKey) {
      return registryKey.lambda$create$2().toString();
   }

   private static ItemStack computeItemStackForHotbarItemPattern(HotbarItemPattern hotbarItemPattern) {
      if (hotbarItemPattern == null) {
         return PotionItemAccess.getEMPTY();
      }

      Identifier identifier = Identifier.validNamespaceChar(hotbarItemPattern.getItem());
      Optional optional = identifier == null ? Optional.empty() : BuiltInRegistries.ITEM.lambda$referenceHolderWithLifecycle$5(identifier);
      if (!optional.isEmpty() && optional.get() != PotionItemAccess.getAIR()) {
         ItemStack itemStack = new ItemStack((ItemLike)optional.get(), Math.min(hotbarItemPattern.getCount(), ((Item)optional.get()).getDefaultMaxStackSize()));
         if (hotbarItemPattern.checkCondition()) {
            Identifier identifier2;
            if (hotbarItemPattern.getPotion().isEmpty()) {
               identifier2 = null;
            } else {
               ThreadLocalRandom.current().nextInt(13);
               ThreadLocalRandom.current().nextInt(4);
               identifier2 = Identifier.validNamespaceChar(hotbarItemPattern.getPotion());
            }

            Identifier identifier22 = identifier2;
            Optional optional2;
            if (identifier22 == null) {
               optional2 = Optional.empty();
            } else {
               optional2 = BuiltInRegistries.POTION.lambda$holderByNameCodec$1(identifier22).map(reference -> computeRegistryEntryForReference(reference));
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
            itemStack.lambda$static$1(PotionItemAccess.getPOTION_CONTENTS(), new PotionContents(optional22, optional42, List.of(), Optional.empty()));
         }

         if (hotbarItemPattern.getGlint2()) {
            itemStack.lambda$static$1(PotionItemAccess.getENCHANTMENT_GLINT_OVERRIDE(), true);
         }

         return itemStack;
      } else {
         return ItemStack.EMPTY;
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
               : computeStringForItemStack(PotionItemAccess.getPlayer(mc).getInventory().lambda$hasAnyOf$0(intValue));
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

   public static String computeStringForItemStack(ItemStack itemStack) {
      if (itemStack != null && !itemStack.lambda$validateStrict$8()) {
         String string2 = BuiltInRegistries.ITEM.lambda$referenceHolderWithLifecycle$5(itemStack.lambda$static$0()).toString();
         PotionContents potionContentsComponent = (PotionContents)itemStack.getOrDefault(PotionItemAccess.getPOTION_CONTENTS());
         if (potionContentsComponent != null) {
            if (testItem(itemStack.lambda$static$0())) {
               String string3 = potionContentsComponent.potion()
                  .flatMap(registryEntry -> registryEntry.unwrapKey())
                  .map(objectValue -> toString3((ResourceKey)objectValue))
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
      if (mc.player != null) {
         ThreadLocalRandom.current().nextInt(16);
         if (hotbarPatternSetting != null) {
            ThreadLocalRandom.current().nextInt(8);
            ArrayList arrayList = new ArrayList(9);
            int intValue = 0;

            do {
               arrayList.add(computeHotbarItemPatternForItemStack(mc.player.getInventory().lambda$hasAnyOf$0(intValue)));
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

   private static Holder computeRegistryEntryForReference(Reference reference) {
      return reference;
   }

   public static int computeInt() {
      if (mc.player == null) {
         return 0;
      }

      int intValue = 0;

      for (int intValue2 = 0; intValue2 < 9; intValue2++) {
         ItemStack stack = mc.player.getInventory().lambda$hasAnyOf$0(intValue2);
         if (HotbarPatterns.checkCondition(computeStringForItemStack(stack))) {
            intValue += stack.getCount();
         }
      }

      return intValue;
   }

   public static HotbarItemPattern computeHotbarItemPatternForItemStack(ItemStack itemStack) {
      ThreadLocalRandom.current().nextInt(5);
      if (itemStack != null && !itemStack.lambda$validateStrict$8()) {
         String string2 = BuiltInRegistries.ITEM.lambda$referenceHolderWithLifecycle$5(itemStack.lambda$static$0()).toString();
         PotionContents potionContentsComponent = (PotionContents)itemStack.getOrDefault(DataComponents.POTION_CONTENTS);
         String string3 = "";
         String string4 = "";
         int color = -1;
         if (potionContentsComponent != null && testItem(itemStack.lambda$static$0())) {
            string3 = potionContentsComponent.potion()
               .flatMap(registryEntry -> registryEntry.unwrapKey())
               .map(objectValue -> toString((ResourceKey)objectValue))
               .orElse("");
            string4 = computeStringForPotionContentsComponent(potionContentsComponent);
            color = potionContentsComponent.getColor();
         }

         return new HotbarItemPattern(string2, itemStack.getCount(), string3, string4, color, itemStack.hasFoil());
      } else {
         return null;
      }
   }

   private static String toString3(ResourceKey registryKey) {
      return registryKey.lambda$create$2().toString();
   }

   public static String getString() {
      return string;
   }
}
