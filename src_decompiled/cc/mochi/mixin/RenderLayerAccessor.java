package cc.mochi.mixin;

import net.minecraft.class_12247;
import net.minecraft.class_1921;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(class_1921.class)
public interface RenderLayerAccessor {
   @Accessor("renderSetup")
   class_12247 mochi$getRenderSetup();

   @Accessor("name")
   String mochi$getName();
}
