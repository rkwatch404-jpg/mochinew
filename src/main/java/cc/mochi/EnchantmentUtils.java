package cc.mochi;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_1937;
import net.minecraft.class_2378;
import net.minecraft.class_5321;
import net.minecraft.class_5455;
import net.minecraft.class_6880;
import net.minecraft.class_7924;
import net.minecraft.class_9304;
import net.minecraft.class_9334;

public final class EnchantmentUtils {
   private static Boolean contains(String string, class_5321 registryKey) {
      return registryKey.method_29177().method_12832().toLowerCase(DataComponentTypesAccess2.getROOT()).contains(string);
   }

   public static int computeIntForItemStack(class_1799 itemStack, class_5321 registryKey) {
      if (itemStack != null && !itemStack.method_7960() && registryKey != null) {
         class_9304 itemEnchantmentsComponent = (class_9304)itemStack.method_58694(DataComponentTypesAccess2.getENCHANTMENTS());
         if (itemEnchantmentsComponent == null) {
            return 0;
         }

         for (class_6880 registryEntry : itemEnchantmentsComponent.method_57534()) {
            if (registryKey.equals(registryEntry.method_40230().orElse(null))) {
               ThreadLocalRandom.current().nextInt(13);
               return itemEnchantmentsComponent.method_57536(registryEntry);
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   public static boolean testItemStack(class_1799 itemStack, class_1937 world, class_1887 enchantment) {
      if (itemStack != null) {
         if (world != null) {
            if (enchantment != null) {
               class_9304 itemEnchantmentsComponent = (class_9304)itemStack.method_58694(DataComponentTypesAccess2.getENCHANTMENTS());
               if (itemEnchantmentsComponent == null) {
                  ThreadLocalRandom.current().nextInt(9);
                  return false;
               }

               label135: {
                  class_6880 entry;
                  try {
                     class_2378 orThrow = world.method_30349().method_30530(class_7924.field_41265);
                     entry = orThrow.method_47983(enchantment);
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
                           if (itemEnchantmentsComponent.method_57536(entry) > 0) {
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
                           Method method = world.method_30349().getClass().getMethod("get", class_5321.class);
                           class_5455 registryManager = world.method_30349();
                           class_2378 registry = (class_2378)method.invoke(registryManager, class_7924.field_41265);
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
                           .getMethod("getLevel", class_1887.class)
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

   public static int computeIntForItemStack2(class_1799 itemStack) {
      return computeIntForItemStack(itemStack, class_1893.field_50157);
   }

   public static boolean testItemStack2(class_1799 itemStack, class_1937 world, class_6880 registryEntry) {
      if (itemStack != null && world != null) {
         if (registryEntry != null) {
            byte byteValue = 16;
            ThreadLocalRandom.current().nextInt(15);
            class_9304 itemEnchantmentsComponent = (class_9304)itemStack.method_58694(DataComponentTypesAccess2.getENCHANTMENTS());
            if (itemEnchantmentsComponent == null) {
               byteValue = 14;
               ThreadLocalRandom.current().nextInt(10);
               return false;
            }

            boolean var5;
            if (itemEnchantmentsComponent.method_57536(registryEntry) > 0) {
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

   public static boolean testItemStack3(class_1799 itemStack, class_1937 world, String string) {
      if (itemStack != null) {
         ThreadLocalRandom.current().nextInt(14);
         if (!itemStack.method_7960() && string != null && !string.isBlank()) {
            class_9304 itemEnchantmentsComponent = (class_9304)itemStack.method_58694(class_9334.field_49633);
            if (itemEnchantmentsComponent == null) {
               return false;
            }

            String string2 = string.toLowerCase(DataComponentTypesAccess2.getROOT());

            for (class_6880 registryEntry : itemEnchantmentsComponent.method_57534()) {
               if (registryEntry.method_40230().map(objectValue -> contains(string2, (class_5321)objectValue)).orElse(false)) {
                  return true;
               }

               if (((class_1887)registryEntry.comp_349()).comp_2686().getString().toLowerCase(Locale.ROOT).contains(string2)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public static boolean testItemStack4(class_1799 itemStack, class_1937 world, class_5321 registryKey) {
      if (itemStack != null && world != null && registryKey != null) {
         class_9304 itemEnchantmentsComponent = (class_9304)itemStack.method_58694(class_9334.field_49633);
         if (itemEnchantmentsComponent == null) {
            return false;
         }

         label83: {
            class_2378 orThrow;
            class_1887 enchantment;
            try {
               orThrow = world.method_30349().method_30530(DataComponentTypesAccess2.getENCHANTMENT());
               enchantment = (class_1887)orThrow.method_29107(registryKey);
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
                     class_6880 entry = orThrow.method_47983(enchantment);
                     if (entry == null) {
                        break label70;
                     }

                     if (itemEnchantmentsComponent.method_57536(entry) > 0) {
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
            Class objectValue2 = world.method_30349().getClass();
            Class[] classArray = new Class[]{class_5321.class};
            Method method = objectValue2.getMethod("get", classArray);
            class_5455 registryManager = world.method_30349();
            objectValue = method.invoke(registryManager, class_7924.field_41265);
            objectValue2 = objectValue.getClass();
            classArray = new Class[]{class_5321.class};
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
            return testItemStack2(itemStack, world, (class_6880)objectValue6);
         } catch (Throwable failure6) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static int computeIntForItemStack3(class_1799 itemStack) {
      return computeIntForItemStack(itemStack, class_1893.field_50158);
   }
}
