package cc.mochi;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.component.DataComponents;

public final class EnchantmentUtils {
   private static Boolean contains(String string, ResourceKey registryKey) {
      return registryKey.lambda$create$2().lambda$read$0().toLowerCase(DataComponentTypesAccess2.getROOT()).contains(string);
   }

   public static int computeIntForItemStack(ItemStack itemStack, ResourceKey registryKey) {
      if (itemStack != null && !itemStack.lambda$validateStrict$8() && registryKey != null) {
         ItemEnchantments itemEnchantmentsComponent = (ItemEnchantments)itemStack.getOrDefault(DataComponentTypesAccess2.getENCHANTMENTS());
         if (itemEnchantmentsComponent == null) {
            return 0;
         }

         for (Holder registryEntry : itemEnchantmentsComponent.lambda$static$0()) {
            if (registryKey.equals(registryEntry.unwrapKey().orElse(null))) {
               ThreadLocalRandom.current().nextInt(13);
               return itemEnchantmentsComponent.lambda$static$0(registryEntry);
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   public static boolean testItemStack(ItemStack itemStack, Level world, Enchantment enchantment) {
      if (itemStack != null) {
         if (world != null) {
            if (enchantment != null) {
               ItemEnchantments itemEnchantmentsComponent = (ItemEnchantments)itemStack.getOrDefault(DataComponentTypesAccess2.getENCHANTMENTS());
               if (itemEnchantmentsComponent == null) {
                  ThreadLocalRandom.current().nextInt(9);
                  return false;
               }

               label135: {
                  Holder entry;
                  try {
                     Registry orThrow = world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
                     entry = orThrow.lambda$referenceHolderWithLifecycle$4(enchantment);
                     if (entry == null) {
                        break label135;
                     }
                  } catch (Throwable failure) {
                     break label135;
                  }

                  byte byteValue;
                  label122: {
                     label121: {
                        try {
                           if (itemEnchantmentsComponent.lambda$static$0(entry) > 0) {
                              break label121;
                           }
                        } catch (Throwable failure2) {
                           break label135;
                        }

                        try {
                           byteValue = 0;
                           break label122;
                        } catch (Throwable failure3) {
                           break label135;
                        }
                     }

                     try {
                        byteValue = 1;
                     } catch (Throwable failure4) {
                        break label135;
                     }
                  }

                  try {
                     return byteValue != 0;
                  } catch (Throwable failure5) {
                  }
               }

               label109: {
                  byte byteValue2;
                  label108: {
                     label107: {
                        Integer integer;
                        try {
                           Method method = world.registryAccess().getClass().getMethod("get", ResourceKey.class);
                           RegistryAccess registryManager = world.registryAccess();
                           Registry registry = (Registry)method.invoke(registryManager, Registries.ENCHANTMENT);
                           Class objectValue = registry.getClass();
                           Class[] classArray = new Class[]{Object.class};
                           Method method2 = objectValue.getMethod("getEntry", classArray);
                           Object[] objectValue2 = new Object[]{enchantment};
                           Object objectValue3 = method2.invoke(registry, objectValue2);
                           Method method3 = itemEnchantmentsComponent.getClass().getMethod("getLevel", objectValue3.getClass());
                           integer = (Integer)method3.invoke(itemEnchantmentsComponent, objectValue3);
                           if (integer == null) {
                              break label107;
                           }
                        } catch (Throwable failure6) {
                           break label109;
                        }

                        try {
                           if (integer > 0) {
                              byteValue2 = 1;
                              break label108;
                           }
                        } catch (Throwable failure7) {
                           break label109;
                        }
                     }

                     try {
                        byteValue2 = 0;
                     } catch (Throwable failure8) {
                        break label109;
                     }
                  }

                  try {
                     return byteValue2 != 0;
                  } catch (Throwable var19) {
                  }
               }

               byte byteValue3;
               label94: {
                  label93: {
                     Integer integer2;
                     try {
                        integer2 = (Integer)itemEnchantmentsComponent.getClass()
                           .getMethod("getLevel", Enchantment.class)
                           .invoke(itemEnchantmentsComponent, enchantment);
                        if (integer2 == null) {
                           break label93;
                        }
                     } catch (Throwable failure10) {
                        return false;
                     }

                     try {
                        if (integer2 > 0) {
                           byteValue3 = 1;
                           break label94;
                        }
                     } catch (Throwable failure11) {
                        return false;
                     }
                  }

                  try {
                     byteValue3 = 0;
                  } catch (Throwable failure12) {
                     return false;
                  }
               }

               try {
                  return byteValue3 != 0;
               } catch (Throwable failure13) {
                  return false;
               }
            }
         } else {
            ThreadLocalRandom.current().nextInt(7);
         }
      }

      return false;
   }

   public static int computeIntForItemStack2(ItemStack itemStack) {
      return computeIntForItemStack(itemStack, Enchantments.DENSITY);
   }

   public static boolean testItemStack2(ItemStack itemStack, Level world, Holder registryEntry) {
      if (itemStack != null && world != null) {
         if (registryEntry != null) {
            byte byteValue = 16;
            ThreadLocalRandom.current().nextInt(15);
            ItemEnchantments itemEnchantmentsComponent = (ItemEnchantments)itemStack.getOrDefault(DataComponentTypesAccess2.getENCHANTMENTS());
            if (itemEnchantmentsComponent == null) {
               byteValue = 14;
               ThreadLocalRandom.current().nextInt(10);
               return false;
            }

            boolean var5;
            if (itemEnchantmentsComponent.lambda$static$0(registryEntry) > 0) {
               var5 = true;
            } else {
               var5 = false;
            }

            return var5;
         }

         ThreadLocalRandom.current().nextInt(9);
      }

      return false;
   }

   public static boolean testItemStack3(ItemStack itemStack, Level world, String string) {
      if (itemStack != null) {
         ThreadLocalRandom.current().nextInt(14);
         if (!itemStack.lambda$validateStrict$8() && string != null && !string.isBlank()) {
            ItemEnchantments itemEnchantmentsComponent = (ItemEnchantments)itemStack.getOrDefault(DataComponents.ENCHANTMENTS);
            if (itemEnchantmentsComponent == null) {
               return false;
            }

            String string2 = string.toLowerCase(DataComponentTypesAccess2.getROOT());

            for (Holder registryEntry : itemEnchantmentsComponent.lambda$static$0()) {
               if (registryEntry.unwrapKey().map(objectValue -> contains(string2, (ResourceKey)objectValue)).orElse(false)) {
                  return true;
               }

               if (((Enchantment)registryEntry.direct()).description().getString().toLowerCase(Locale.ROOT).contains(string2)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public static boolean testItemStack4(ItemStack itemStack, Level world, ResourceKey registryKey) {
      if (itemStack != null && world != null && registryKey != null) {
         ItemEnchantments itemEnchantmentsComponent = (ItemEnchantments)itemStack.getOrDefault(DataComponents.ENCHANTMENTS);
         if (itemEnchantmentsComponent == null) {
            return false;
         }

         label83: {
            Registry orThrow;
            Enchantment enchantment;
            try {
               orThrow = world.registryAccess().lookupOrThrow(DataComponentTypesAccess2.getENCHANTMENT());
               enchantment = (Enchantment)orThrow.lambda$holderByNameCodec$1(registryKey);
               if (enchantment == null) {
                  break label83;
               }
            } catch (Throwable failure) {
               break label83;
            }

            label70: {
               byte byteValue;
               label69: {
                  try {
                     Holder entry = orThrow.lambda$referenceHolderWithLifecycle$4(enchantment);
                     if (entry == null) {
                        break label70;
                     }

                     if (itemEnchantmentsComponent.lambda$static$0(entry) > 0) {
                        byteValue = 1;
                        break label69;
                     }
                  } catch (Throwable failure2) {
                     break label83;
                  }

                  try {
                     byteValue = 0;
                  } catch (Throwable failure3) {
                     break label83;
                  }
               }

               try {
                  return byteValue != 0;
               } catch (Throwable failure4) {
                  break label83;
               }
            }

            ThreadLocalRandom.current().nextInt(10);
         }

         Object objectValue;
         Optional optional;
         try {
            Class objectValue2 = world.registryAccess().getClass();
            Class[] classArray = new Class[]{ResourceKey.class};
            Method method = objectValue2.getMethod("get", classArray);
            RegistryAccess registryManager = world.registryAccess();
            objectValue = method.invoke(registryManager, Registries.ENCHANTMENT);
            objectValue2 = objectValue.getClass();
            classArray = new Class[]{ResourceKey.class};
            Method method2 = objectValue2.getMethod("getOrEmpty", classArray);
            Object objectValue3 = method2.invoke(objectValue, registryKey);
            optional = (Optional)objectValue3;
            if (!optional.isPresent()) {
               return false;
            }
         } catch (Throwable failure5) {
            return false;
         }

         try {
            Object objectValue4 = optional.get();
            Class objectValue5 = objectValue.getClass();
            Class[] classArray2 = new Class[]{Object.class};
            Object objectValue6 = objectValue5.getMethod("getEntry", classArray2).invoke(objectValue, objectValue4);
            return testItemStack2(itemStack, world, (Holder)objectValue6);
         } catch (Throwable failure6) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static int computeIntForItemStack3(ItemStack itemStack) {
      return computeIntForItemStack(itemStack, Enchantments.BREACH);
   }
}
