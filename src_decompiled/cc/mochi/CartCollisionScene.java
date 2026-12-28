package cc.mochi;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2482;
import net.minecraft.class_2680;

public record CartCollisionScene(class_2338 rail, class_2338 slab, class_2680 slabState, class_238 cart, List<class_238> playerBoxes) {
   boolean testBlockPos(class_2338 blockPos) {
      class_238 box = new class_238(blockPos);

      for (class_238 box2 : getPlayerBoxes(this)) {
         if (box.method_994(box2)) {
            return true;
         }
      }

      return false;
   }

   public static class_2338 getSlab(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.slab;
   }

   public static class_238 getCart(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.cart;
   }

   public static class_2338 getRail(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.rail;
   }

   public static class_2680 getSlabState(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.slabState;
   }

   public class_238 getCart2() {
      return getCart(this);
   }

   public List getPlayerBoxes3() {
      return getPlayerBoxes(this);
   }

   class_238 computeBoxForWorld(class_1937 world) {
      if (getSlab(this) != null && !(world.method_8320(this.slab).method_26204() instanceof class_2482)) {
         double x = getSlab(this).method_10263();
         double y = getSlab(this).method_10264();
         double z = getSlab(this).method_10260();
         double doubleValue = this.slab.method_10263() + 1;
         double y2 = getSlab(this).method_10264();
         y2 += 0.5;
         int z2 = getSlab(this).method_10260();
         return new class_238(x, y, z, doubleValue, y2, z2 + 1);
      } else {
         return null;
      }
   }

   public class_2680 getSlabState2() {
      return this.slabState;
   }

   public class_2338 getSlab72() {
      return getSlab(this);
   }

   public class_2338 getRail2() {
      return getRail(this);
   }

   class_2680 computeBlockStateForWorld(class_1937 world, class_2338 blockPos) {
      if (blockPos.equals(this.rail)) {
         return BlocksAccess.getRAIL().method_9564();
      } else if (getSlab(this) != null && blockPos.equals(this.slab)) {
         ThreadLocalRandom.current().nextInt(4);
         return getSlabState(this);
      } else {
         return world.method_8320(blockPos);
      }
   }

   public static List<class_238> getPlayerBoxes(CartCollisionScene cartCollisionScene) {
      return cartCollisionScene.playerBoxes;
   }
}
