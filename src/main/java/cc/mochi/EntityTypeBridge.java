package cc.mochi262;

import java.lang.reflect.Field;
import net.minecraft.world.entity.EntityType;

/**
 * Temporary 26.2 bridge: EntityType.ARROW / EntityType.TNT_MINECART constants are
 * not resolvable against 26.2 javac (CI #28 evidence). Resolve the static fields
 * by name at runtime; exact constant names must be confirmed from the CI javap
 * slice of net.minecraft.world.entity.EntityType and then hardcoded.
 */
public final class EntityTypeBridge {
   private EntityTypeBridge() {
   }

   public static EntityType<?> get(String... candidateNames) {
      for (Class<?> clazz = EntityType.class;
           clazz != null && clazz != Object.class;
           clazz = clazz.getSuperclass()
      ) {
         for (String name : candidateNames) {
            try {
               Field field = clazz.getDeclaredField(name);
               field.setAccessible(true);
               Object value = field.get(null);
               if (value instanceof EntityType<?> type) {
                  return type;
               }
            } catch (Throwable var6) {
            }
         }
      }

      return null;
   }

   public static EntityType<?> getArrow() {
      return get("ARROW");
   }

   public static EntityType<?> getTntMinecart() {
      return get("TNT_MINECART", "TNT_MINECART_TYPE", "tntMinecart");
   }

   public static double getWidth(EntityType<?> type) {
      return type != null ? type.getWidth() : 0.98;
   }

   public static double getHeight(EntityType<?> type) {
      return type != null ? type.getHeight() : 0.8;
   }
}
