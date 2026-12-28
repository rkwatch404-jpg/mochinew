package cc.mochi;

import java.awt.Color;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_5251;

public final class ChatMessages implements MinecraftAccess {
   private static final class_5250 mutableText = class_2561.method_43473().method_10862(class_2583.field_24360.method_27706(class_124.field_1080));

   public static void updateState(String string) {
      updateStateForMutableText2(class_2561.method_43470(string));
   }

   public static void updateStateForMutableText(class_5250 mutableText2, boolean booleanValue) {
   }

   public static void updateStateForMutableText2(class_5250 mutableText2) {
      updateStateForMutableText(mutableText2, true);
   }

   public static void updateState2(String string) {
      updateStateForText3(class_2561.method_43470(string));
   }

   public static void updateStateForText(class_2561 text) {
      class_5250 mutableText2 = text.method_27661().method_54663(MessageSeverity.WARNING.getColor2());
      updateStateForMutableText(mutableText2, true);
   }

   public static void updateStateForText2(class_2561 text) {
      updateStateForMutableText(text.method_27661().method_54663(MessageSeverity.INFO.getColor2()), true);
   }

   public static void updateState3(String string, boolean booleanValue) {
      updateStateForMutableText(class_2561.method_43470(string), booleanValue);
   }

   public static void updateStateForText3(class_2561 text) {
      class_5250 mutableText2 = text.method_27661().method_54663(MessageSeverity.ERROR.getColor2());
      updateStateForMutableText(mutableText2, true);
   }

   private ChatMessages() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void updateState4(String string) {
      updateStateForText(class_2561.method_43470(string));
   }

   public static void updateState5(boolean booleanValue) {
      updateStateForMutableText(class_2561.method_43470(" "), booleanValue);
   }

   public static class_5250 getMutableText() {
      return mutableText;
   }

   public static class_5250 computeMutableText() {
      class_5250 mutableText2 = getMutableText().method_27661().method_27693("[");
      String string = MessageSeverityAccess.getCLIENT_NAME().toString();
      class_2583 empty = MessageSeverityAccess.getEMPTY();
      Color color = new Color(0, 191, 255);
      return mutableText2.method_10852(computeMutableTextForStyle(string, empty, color, new Color(0, 255, 127))).method_27693("]").method_27693(" ");
   }

   public static void updateState6(String string) {
      updateStateForText2(class_2561.method_43470(string));
   }

   public static void updateState7(String string) {
   }

   public static class_5250 computeMutableTextForStyle(String string, class_2583 style, Color color, Color color2) {
      class_5250 mutableText2 = class_2561.method_43473();

      for (int intValue = 0; intValue < string.length(); intValue++) {
         float floatValue = (float)intValue / (string.length() - 1);
         Color color3 = ColorAccess6.createColor2(color, color2, floatValue);
         mutableText2.method_10852(
            class_2561.method_43470(String.valueOf(string.charAt(intValue))).method_10862(style.method_27703(class_5251.method_27717(color3.getRGB())))
         );
      }

      return mutableText2;
   }
}
