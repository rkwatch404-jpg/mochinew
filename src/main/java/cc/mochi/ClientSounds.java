package cc.mochi262;

import net.minecraft.class_1109;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;

public final class ClientSounds {
   private static void updateStateForSoundEvent(class_3414 soundEvent, float floatValue, float floatValue2) {
      if (ClickGuiModule.getValue8()) {
         class_310 minecraftClient = class_310.method_1551();
         if (minecraftClient != null && minecraftClient.method_1483() != null) {
            try {
               minecraftClient.method_1483().method_4873(class_1109.method_4757(soundEvent, floatValue, floatValue2));
            } catch (RuntimeException var5) {
            }
         }
      }
   }

   public static void updateState() {
      updateStateForSoundEvent((class_3414)class_3417.field_15015.comp_349(), 0.12F, 2.2F);
   }

   private ClientSounds() {
   }

   public static void updateState2() {
      updateStateForSoundEvent((class_3414)class_3417.field_14624.comp_349(), 0.4F, 0.8F);
   }

   public static void updateState3() {
      updateStateForSoundEvent((class_3414)SoundEventsAccess.getBLOCK_NOTE_BLOCK_PLING().comp_349(), 0.28F, 1.9F);
   }

   public static void updateState4() {
      updateStateForSoundEvent((class_3414)class_3417.field_15015.comp_349(), 0.35F, 1.35F);
   }

   public static void updateState5() {
      updateStateForSoundEvent((class_3414)SoundEventsAccess.getUI_BUTTON_CLICK().comp_349(), 0.22F, 1.8F);
   }
}
