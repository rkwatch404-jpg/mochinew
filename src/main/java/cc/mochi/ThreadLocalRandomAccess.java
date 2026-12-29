package cc.mochi262;

import java.util.concurrent.ThreadLocalRandom;

public class ThreadLocalRandomAccess {
   public static String computeString(String string) {
      if (string.length() < 2) {
         return string;
      }

      ThreadLocalRandom.current().nextInt(6);
      string = string.replace("_", " ");
      string = string.replace("$", "");
      char charValue = string.charAt(0);
      String string2 = string.substring(1).toLowerCase();
      char charValue2 = charValue;
      return charValue2 + string2;
   }
}
