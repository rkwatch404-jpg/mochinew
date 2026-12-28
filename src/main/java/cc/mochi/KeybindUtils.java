package cc.mochi;

import cc.mochi.mixin.KeyBindingAccessor;
import net.minecraft.class_304;
import net.minecraft.class_3675.class_306;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.glfw.GLFW;

public final class KeybindUtils implements MinecraftAccess {
   private static int age;
   private static class_304 keyBinding;

   public static int computeInt(int intValue) {
      return -100 - Math.max(0, intValue);
   }

   public static String computeString(int intValue) {
      if (intValue == -1 || intValue == 0) {
         return "Unbound";
      }

      if (intValue <= -100) {
         return computeString2(-100 - intValue);
      }

      if (intValue < -1) {
         return computeString2(-(intValue + 1));
      }

      return switch (intValue) {
         case 1 -> "Right Mouse";
         case 2 -> "Middle Mouse";
         case 3 -> "Mouse 4";
         case 4 -> "Mouse 5";
         case 5 -> "Mouse 6";
         case 6 -> "Mouse 7";
         case 7 -> "Mouse 8";
         default -> {
            String string2 = GLFW.glfwGetKeyName(intValue, 0);
            yield string2 != null && !string2.isBlank() ? StringUtils.capitalize(string2) : "None";
         }
         case 32 -> "Space";
         case 39 -> "Apostrophe";
         case 44 -> "Comma";
         case 59 -> "Semicolon";
         case 61 -> "Equals";
         case 91 -> "Left Bracket";
         case 92 -> "Backslash";
         case 93 -> "Right Bracket";
         case 96 -> "Grave Accent";
         case 161 -> "World 1";
         case 162 -> "World 2";
         case 256 -> "Escape";
         case 257 -> "Enter";
         case 258 -> "Tab";
         case 259 -> "Backspace";
         case 260 -> "Insert";
         case 261 -> "Delete";
         case 262 -> "Arrow Right";
         case 263 -> "Arrow Left";
         case 264 -> "Arrow Down";
         case 265 -> "Arrow Up";
         case 266 -> "Page Up";
         case 267 -> "Page Down";
         case 268 -> "Home";
         case 269 -> "End";
         case 280 -> "Caps Lock";
         case 281 -> "Scroll Lock";
         case 282 -> "Num Lock";
         case 283 -> "Print Screen";
         case 284 -> "Pause";
         case 290 -> "F1";
         case 291 -> "F2";
         case 292 -> "F3";
         case 293 -> "F4";
         case 294 -> "F5";
         case 295 -> "F6";
         case 296 -> "F7";
         case 297 -> "F8";
         case 298 -> "F9";
         case 299 -> "F10";
         case 300 -> "F11";
         case 301 -> "F12";
         case 302 -> "F13";
         case 303 -> "F14";
         case 304 -> "F15";
         case 305 -> "F16";
         case 306 -> "F17";
         case 307 -> "F18";
         case 308 -> "F19";
         case 309 -> "F20";
         case 310 -> "F21";
         case 311 -> "F22";
         case 312 -> "F23";
         case 313 -> "F24";
         case 314 -> "F25";
         case 335 -> "Numpad Enter";
         case 340 -> "Left Shift";
         case 341 -> "Left Control";
         case 342 -> "Left Alt";
         case 343 -> "Left Super";
         case 344 -> "Right Shift";
         case 345 -> "Right Control";
         case 346 -> "Right Alt";
         case 347 -> "Right Super";
         case 348 -> "Menu";
      };
   }

   public static boolean checkCondition(int intValue) {
      return mc != null && mc.field_1755 == null ? checkCondition2(intValue) : false;
   }

   public static boolean checkCondition2(int intValue) {
      try {
         if (intValue == -1 || intValue == 0) {
            return false;
         } else if (intValue <= -100) {
            int intValue2 = -100 - intValue;
            return intValue2 >= 0 && intValue2 <= 8 ? GLFW.glfwGetMouseButton(mc.method_22683().method_4490(), intValue2) == 1 : false;
         } else if (intValue < -1) {
            int intValue3 = -(intValue + 1);
            return intValue3 >= 0 && intValue3 <= 8 ? GLFW.glfwGetMouseButton(mc.method_22683().method_4490(), intValue3) == 1 : false;
         } else {
            return intValue > 0 && intValue <= 7
               ? GLFW.glfwGetMouseButton(mc.method_22683().method_4490(), intValue) == 1
               : GLFW.glfwGetKey(mc.method_22683().method_4490(), intValue) == 1;
         }
      } catch (Exception failure) {
         return false;
      }
   }

   private static boolean testKeyBinding(class_304 keyBinding2) {
      if (!(keyBinding2 instanceof KeyBindingAccessor var1)) {
         return false;
      } else {
         class_306 boundKey = var1.getBoundKey();
         return boundKey != null && checkCondition2(boundKey.method_1444());
      }
   }

   private KeybindUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void updateState() {
      class_304 keyBinding2 = keyBinding;
      keyBinding = null;
      if (keyBinding2 != null && !testKeyBinding(keyBinding2)) {
         keyBinding2.method_23481(false);
      }
   }

   public static void updateStateForKeyBinding(class_304 keyBinding2) {
      if (keyBinding2 != null && mc != null && mc.field_1724 != null) {
         keyBinding2.method_23481(true);
         keyBinding = keyBinding2;
         age = mc.field_1724.field_6012;
      }
   }

   private static String computeString2(int intValue) {
      return switch (intValue) {
         case 0 -> "Left Mouse";
         case 1 -> "Right Mouse";
         case 2 -> "Middle Mouse";
         default -> "Mouse " + (intValue + 1);
      };
   }

   public static void updateState2() {
      class_304 keyBinding2 = keyBinding;
      if (keyBinding2 != null && (mc == null || mc.field_1724 == null || mc.field_1724.field_6012 != age)) {
         keyBinding = null;
         if (!testKeyBinding(keyBinding2)) {
            keyBinding2.method_23481(false);
         }
      }
   }
}
