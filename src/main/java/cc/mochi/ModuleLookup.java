package cc.mochi262;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class ModuleLookup {
   private ModuleLookup() {
   }

   public static boolean checkCondition(String string) {
      Module module = computeModule(string);
      if (module != null) {
         ThreadLocalRandom.current().nextInt(6);
         if (module.isEnabled()) {
            ThreadLocalRandom.current().nextInt(16);
            return true;
         }
      } else {
         ThreadLocalRandom.current().nextInt(3);
      }

      return false;
   }

   public static <T> T computeModuleForClass(Class<T> objectValue) {
      ModuleManager moduleManager;
      label42: {
         label41: {
            try {
               if (MochiClient.INSTANCE == null) {
                  break label41;
               }
            } catch (Throwable failure) {
               return null;
            }

            try {
               moduleManager = MochiClient.INSTANCE.getModuleManager();
               break label42;
            } catch (Throwable failure2) {
               return null;
            }
         }

         try {
            moduleManager = null;
         } catch (Throwable failure3) {
            return null;
         }
      }

      ModuleManager moduleManager2;
      try {
         moduleManager2 = moduleManager;
         if (moduleManager2 == null) {
            return null;
         }
      } catch (Throwable failure4) {
         return null;
      }

      try {
         return (T)moduleManager2.findFirst(objectValue).orElse(null);
      } catch (Throwable failure5) {
         return null;
      }
   }

   public static Module computeModule(String string) {
      if (string != null && !string.isBlank()) {
         ModuleManager moduleManager;
         label79: {
            label78: {
               try {
                  if (MochiClient.INSTANCE != null) {
                     break label78;
                  }
               } catch (Throwable failure) {
                  return null;
               }

               try {
                  moduleManager = null;
                  break label79;
               } catch (Throwable failure2) {
                  return null;
               }
            }

            try {
               moduleManager = MochiClient.INSTANCE.getModuleManager();
            } catch (Throwable failure3) {
               return null;
            }
         }

         label85: {
            ModuleManager moduleManager2;
            try {
               moduleManager2 = moduleManager;
               if (moduleManager2 == null) {
                  break label85;
               }
            } catch (Throwable failure4) {
               return null;
            }

            Iterator iterator;
            try {
               iterator = moduleManager2.getModules().iterator();
            } catch (Throwable failure5) {
               return null;
            }

            while (true) {
               Module module;
               label63: {
                  try {
                     if (iterator.hasNext()) {
                        module = (Module)iterator.next();
                        if (!string.equalsIgnoreCase(module.getName())) {
                           continue;
                        }
                        break label63;
                     }
                  } catch (Throwable failure6) {
                     return null;
                  }

                  try {
                     return null;
                  } catch (Throwable failure7) {
                     return null;
                  }
               }

               try {
                  return module;
               } catch (Throwable failure8) {
                  return null;
               }
            }
         }

         try {
            return null;
         } catch (Throwable failure9) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static <T> List<T> computeListForClass(Class<T> objectValue) {
      ModuleManager moduleManager;
      label46: {
         label45: {
            try {
               if (MochiClient.INSTANCE == null) {
                  break label45;
               }
            } catch (Throwable failure) {
               return List.of();
            }

            try {
               moduleManager = MochiClient.INSTANCE.getModuleManager();
               break label46;
            } catch (Throwable failure2) {
               return List.of();
            }
         }

         try {
            moduleManager = null;
         } catch (Throwable failure3) {
            return List.of();
         }
      }

      label39: {
         ModuleManager moduleManager2;
         try {
            moduleManager2 = moduleManager;
            if (moduleManager2 == null) {
               break label39;
            }
         } catch (Throwable failure4) {
            return List.of();
         }

         try {
            return moduleManager2.toList(objectValue);
         } catch (Throwable failure5) {
            return List.of();
         }
      }

      try {
         return List.of();
      } catch (Throwable failure6) {
         return List.of();
      }
   }
}
