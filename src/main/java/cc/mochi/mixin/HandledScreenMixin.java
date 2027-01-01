package cc.mochi262.mixin;

import cc.mochi262.ModuleLookup;
import cc.mochi262.MouseTweaksModule;
import net.minecraft.class_11909;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_465.class, remap = false)
public abstract class HandledScreenMixin {
   @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true)
   private void mochi$mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount, CallbackInfoReturnable<Boolean> cir) {
      MouseTweaksModule enabledModule = this.getEnabledModule();
      if (enabledModule != null && enabledModule.testHandledScreen2((class_465)this, mouseX, mouseY, verticalAmount)) {
         cir.setReturnValue(true);
      }
   }

   private MouseTweaksModule getEnabledModule() {
      MouseTweaksModule mouseTweaksModule = (MouseTweaksModule)ModuleLookup.computeModuleForClass(MouseTweaksModule.class);
      return mouseTweaksModule != null && mouseTweaksModule.isEnabled() ? mouseTweaksModule : null;
   }

   @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true)
   private void mochi$mouseDragged(class_11909 click, double deltaX, double deltaY, CallbackInfoReturnable<Boolean> cir) {
      MouseTweaksModule enabledModule = this.getEnabledModule();
      if (enabledModule != null
         && enabledModule.testHandledScreen4((class_465)this, click.comp_4798(), click.comp_4799(), click.method_74245(), click.comp_4797())) {
         cir.setReturnValue(true);
      }
   }

   @Inject(method = "mouseReleased", at = @At("HEAD"))
   private void mochi$mouseReleased(class_11909 click, CallbackInfoReturnable<Boolean> cir) {
      MouseTweaksModule enabledModule = this.getEnabledModule();
      if (enabledModule != null && enabledModule.testHandledScreen3((class_465)this, click.method_74245())) {
         cir.setReturnValue(true);
      }
   }

   @Inject(method = "mouseClicked", at = @At("HEAD"))
   private void mochi$mouseClicked(class_11909 click, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
      MouseTweaksModule enabledModule = this.getEnabledModule();
      if (enabledModule != null) {
         enabledModule.updateStateForHandledScreen5((class_465)this, click.comp_4798(), click.comp_4799(), click.method_74245());
      }
   }
}
