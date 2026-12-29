package cc.mochi262.event.impl.render;

import cc.mochi262.event.types.Event;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class Render2DEvent implements Event {
   private int width;
   private int height;
   private GuiGraphicsExtractor context;

   public GuiGraphicsExtractor getContext() {
      return this.context;
   }

   public void setHeight(int height2) {
      this.height = height2;
   }

   public void setContext(GuiGraphicsExtractor context2) {
      this.context = context2;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public Render2DEvent(GuiGraphicsExtractor context2, int width2, int height2) {
      this.context = context2;
      this.width = width2;
      this.height = height2;
   }

   public void setWidth(int width2) {
      this.width = width2;
   }
}
