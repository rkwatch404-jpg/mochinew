package cc.mochi262.mixin;

import net.minecraft.world.inventory.Slot;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = AbstractContainerScreen.class, remap = false)
public interface HandledScreenAccessor {
   @Invoker("getHoveredSlot")
   Slot invokeGetSlotAt(double var1, double var3);

   @Accessor("hoveredSlot:Lnet/minecraft/world/inventory/Slot;")
   Slot getFocusedSlot();

   @Accessor("hoveredSlot:Lnet/minecraft/world/inventory/Slot;")
   void setFocusedSlot(Slot var1);

   @Accessor("topPos:I")
   int getY();

   @Accessor("leftPos:I")
   int getX();
}
