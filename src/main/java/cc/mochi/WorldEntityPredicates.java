package cc.mochi262;

import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_638;

public final class WorldEntityPredicates implements MinecraftAccess {
   private static boolean testEntity(class_1297 entity) {
      return entity instanceof class_1542;
   }

   public static boolean testBlockPos(class_2338 blockPos) {
      return testBlockPos2(blockPos, MinecraftClientAccess27.getRESPAWN_ANCHOR())
         ? (Integer)mc.field_1687.method_8320(blockPos).method_11654(MinecraftClientAccess27.getCHARGES()) != 0
         : false;
   }

   public static boolean testBlockPos2(class_2338 blockPos, class_2248 block) {
      return mc.field_1687.method_8320(blockPos).method_26204() == block;
   }

   public static boolean testBlockPos3(class_2338 blockPos) {
      class_2338 blockPos2 = blockPos.method_10084();
      if (!MinecraftClientAccess27.getWorld(mc).method_22347(blockPos2)) {
         return false;
      }

      double x = blockPos2.method_10263();
      double y = blockPos2.method_10264();
      double z = blockPos2.method_10260();
      class_638 world2 = MinecraftClientAccess27.getWorld(mc);
      double doubleValue = x + 1.0;
      List otherEntities = world2.method_8335(null, new class_238(x, y, z, doubleValue, y + 1.0, z + 1.0));
      otherEntities.removeIf(objectValue -> testEntity((class_1297)objectValue));
      return otherEntities.isEmpty();
   }
}
