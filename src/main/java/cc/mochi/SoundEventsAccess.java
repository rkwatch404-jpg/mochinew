package cc.mochi;

import net.minecraft.SoundEvent;
import net.minecraft.SoundEvents;
import net.minecraft.Holder.Reference;

public class SoundEventsAccess {
   public static Reference<SoundEvent> getBLOCK_NOTE_BLOCK_PLING() {
      return SoundEvents.NOTE_BLOCK_PLING;
   }

   public static Reference<SoundEvent> getUI_BUTTON_CLICK() {
      return SoundEvents.UI_BUTTON_CLICK;
   }
}
