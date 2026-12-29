package cc.mochi.mixin;

import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants.Key;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyMapping.class)
public interface KeyBindingAccessor {
   @Accessor("timesPressed")
   int getTimesPressed();

   @Accessor("boundKey")
   Key getBoundKey();

   @Accessor("timesPressed")
   void setTimesPressed(int var1);
}
