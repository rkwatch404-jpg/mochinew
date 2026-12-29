package cc.mochi262;

public interface DragHandler {
   void drag(double var1, double var3);

   default void release(double doubleValue, double doubleValue2) {
   }
}
