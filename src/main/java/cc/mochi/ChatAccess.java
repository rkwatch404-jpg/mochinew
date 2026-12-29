package cc.mochi262;

import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;

/**
 * 26.2 bridge: the ChatComponent holder moved (Gui.getChat() is gone;
 * javap of the 26.2 Gui/Minecraft shows no ChatComponent accessor or field).
 * Locate the live instance reflectively: scan Gui, then Minecraft, then the
 * current screen for a ChatComponent-typed field.
 */
public final class ChatAccess {
   private ChatAccess() {
   }

   public static ChatComponent getChatComponent(Minecraft minecraftClient) {
      try {
         if (minecraftClient == null) {
            return null;
         }

         Object[] holders = new Object[]{minecraftClient.gui, minecraftClient, ScreenAccess.getScreen(minecraftClient)};

         for (Object holder : holders) {
            if (holder == null) {
               continue;
            }

            for (Class<?> type = holder.getClass(); type != null; type = type.getSuperclass()) {
               for (Field field : type.getDeclaredFields()) {
                  if (field.getType() == ChatComponent.class) {
                     field.setAccessible(true);
                     return (ChatComponent)field.get(holder);
                  }
               }
            }
         }

         return null;
      } catch (Throwable failure) {
         return null;
      }
   }
}
