package cc.mochi;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.core.Holder.Reference;

public class SoundEventsAccess {
   public static Reference<SoundEvent> getBLOCK_NOTE_BLOCK_PLING() {
      return SoundEvents.NOTE_BLOCK_PLING;
   }

   public static Reference<SoundEvent> getUI_BUTTON_CLICK() {
      return SoundEvents.UI_BUTTON_CLICK;
   }
}
