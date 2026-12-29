package cc.mochi262;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

/**
 * 26.2 screen accessor. The screen state moved from Minecraft to Gui in 26.2
 * ("The named setter moved from Minecraft to Gui in 26.2", UI-Utils-26x-CevAPI
 * McCompat.java), and the exact accessor differs across 26.x, so resolve it the
 * same way that mod does: scan Gui first, then Minecraft, for a Screen-typed
 * field named "screen" or a no-arg getter named screen/getScreen.
 */
public final class ScreenAccess {
   private ScreenAccess() {
   }

   public static Screen getScreen(Minecraft minecraftClient) {
      if (minecraftClient == null) {
         return null;
      }

      try {
         Object gui = minecraftClient.gui;
         Screen screen = findScreen(gui);
         if (screen != null) {
            return screen;
         }
      } catch (Throwable var3) {
      }

      return findScreen(minecraftClient);
   }

   private static Screen findScreen(Object holder) {
      if (holder == null) {
         return null;
      } else {
         for (Class<?> clazz = holder.getClass();
              clazz != null && clazz != Object.class;
              clazz = clazz.getSuperclass()
         ) {
            try {
               Field field = clazz.getDeclaredField("screen");
               field.setAccessible(true);
               Object value = field.get(holder);
               if (value instanceof Screen screen) {
                  return screen;
               }
            } catch (Throwable var6) {
            }
         }

         for (Class<?> clazz = holder.getClass();
              clazz != null && clazz != Object.class;
              clazz = clazz.getSuperclass()
         ) {
            for (Method method : clazz.getDeclaredMethods()) {
               if (method.getParameterCount() == 0
                  && (method.getName().equals("screen") || method.getName().equals("getScreen"))
               ) {
                  try {
                     method.setAccessible(true);
                     Object value = method.invoke(holder);
                     if (value instanceof Screen screen) {
                        return screen;
                     }
                  } catch (Throwable var7) {
                  }
               }
            }
         }

         return null;
      }
   }
}
