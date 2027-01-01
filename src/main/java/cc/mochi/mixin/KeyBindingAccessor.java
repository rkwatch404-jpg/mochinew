package cc.mochi262.mixin;

import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants.Key;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = KeyMapping.class, remap = false)
public interface KeyBindingAccessor {
   @Accessor("clickCount:I")
   int getTimesPressed();

   @Accessor("key:Lcom/mojang/blaze3d/platform/InputConstants$Key;")
   Key getBoundKey();

   @Accessor("clickCount:I")
   void setTimesPressed(int var1);
}
