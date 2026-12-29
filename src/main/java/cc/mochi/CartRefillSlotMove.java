package cc.mochi262;

public record CartRefillSlotMove(int hotbar, int source) {
   public int getSource() {
      return this.source;
   }

   public int getHotbar() {
      return this.hotbar;
   }
}
