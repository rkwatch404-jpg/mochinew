package cc.mochi262;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class ItemStackAccess {
   public static boolean testItemStack(class_1799 itemStack) {
      return itemStack.method_7960()
         ? false
         : itemStack.method_7909() == class_1802.field_8463
            || itemStack.method_7909() == ItemsAccess.getENCHANTED_GOLDEN_APPLE()
            || itemStack.method_7909() == class_1802.field_8229
            || itemStack.method_7909() == ItemsAccess.getCOOKED_BEEF()
            || itemStack.method_7909() == ItemsAccess.getCOOKED_PORKCHOP()
            || itemStack.method_7909() == class_1802.field_8544
            || itemStack.method_7909() == class_1802.field_8347
            || itemStack.method_7909() == class_1802.field_8752
            || itemStack.method_7909() == class_1802.field_8509
            || itemStack.method_7909() == class_1802.field_8373
            || itemStack.method_7909() == ItemsAccess.computeItem()
            || itemStack.method_7909() == class_1802.field_8179
            || itemStack.method_7909() == ItemsAccess.getPOTATO()
            || itemStack.method_7909() == class_1802.field_8512
            || itemStack.method_7909() == class_1802.field_8497
            || itemStack.method_7909() == ItemsAccess.getSWEET_BERRIES()
            || itemStack.method_7909() == class_1802.field_28659
            || itemStack.method_7909() == ItemsAccess.getCHORUS_FRUIT()
            || itemStack.method_7909() == ItemsAccess.getDRIED_KELP()
            || itemStack.method_7909() == class_1802.field_20417
            || itemStack.method_7909() == class_1802.field_8208
            || itemStack.method_7909() == class_1802.field_8308
            || itemStack.method_7909() == class_1802.field_8515
            || itemStack.method_7909() == class_1802.field_8766
            || itemStack.method_7909() == ItemsAccess.getPUMPKIN_PIE()
            || itemStack.method_7909() == class_1802.field_17534;
   }
}
