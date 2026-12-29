package cc.mochi262;

import java.awt.Color;

public record ColoredKeyValue(String key, String value, Color color) {
   public ColoredKeyValue(String string, String string2) {
      this(string, string2, null);
   }

   public String getKey() {
      return this.key;
   }

   public String getValue() {
      return this.value;
   }

   public Color getColor() {
      return this.color;
   }
}
