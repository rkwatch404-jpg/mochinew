package cc.mochi262;

import java.awt.Color;

public enum MessageSeverity {
   INFO(Color.GREEN),
   WARNING(Color.ORANGE),
   ERROR(Color.RED);

   private static final MessageSeverity[] ENUM_VALUES = new MessageSeverity[]{INFO, WARNING, ERROR};
   private final int color;
   private final String name;

   public static MessageSeverity[] getENUM_VALUES() {
      return ENUM_VALUES;
   }

   public static int getColor(MessageSeverity messageSeverity) {
      return messageSeverity.color;
   }

   MessageSeverity(Color color2) {
      this.color = color2.getRGB();
      this.name = ThreadLocalRandomAccess.computeString(this.name());
   }

   public int getColor2() {
      return getColor(this);
   }

   public String getName() {
      return this.name;
   }

   private static MessageSeverity[] computeMessageSeverityArray() {
      return new MessageSeverity[]{INFO, WARNING, ERROR};
   }
}
