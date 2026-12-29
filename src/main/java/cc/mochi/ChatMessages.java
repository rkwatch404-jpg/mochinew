package cc.mochi262;

import java.awt.Color;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;

public final class ChatMessages implements MinecraftAccess {
   private static final MutableComponent mutableText = Component.empty().setStyle(Style.EMPTY.applyFormat(ChatFormatting.GRAY));

   public static void updateState(String string) {
      updateStateForMutableText2(Component.literal(string));
   }

   public static void updateStateForMutableText(MutableComponent mutableText2, boolean booleanValue) {
   }

   public static void updateStateForMutableText2(MutableComponent mutableText2) {
      updateStateForMutableText(mutableText2, true);
   }

   public static void updateState2(String string) {
      updateStateForText3(Component.literal(string));
   }

   public static void updateStateForText(Component text) {
      MutableComponent mutableText2 = text.copy().withColor(MessageSeverity.WARNING.getColor2());
      updateStateForMutableText(mutableText2, true);
   }

   public static void updateStateForText2(Component text) {
      updateStateForMutableText(text.copy().withColor(MessageSeverity.INFO.getColor2()), true);
   }

   public static void updateState3(String string, boolean booleanValue) {
      updateStateForMutableText(Component.literal(string), booleanValue);
   }

   public static void updateStateForText3(Component text) {
      MutableComponent mutableText2 = text.copy().withColor(MessageSeverity.ERROR.getColor2());
      updateStateForMutableText(mutableText2, true);
   }

   private ChatMessages() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void updateState4(String string) {
      updateStateForText(Component.literal(string));
   }

   public static void updateState5(boolean booleanValue) {
      updateStateForMutableText(Component.literal(" "), booleanValue);
   }

   public static MutableComponent getMutableText() {
      return mutableText;
   }

   public static MutableComponent computeMutableText() {
      MutableComponent mutableText2 = getMutableText().copy().append("[");
      String string = MessageSeverityAccess.getCLIENT_NAME().toString();
      Style empty = MessageSeverityAccess.getEMPTY();
      Color color = new Color(0, 191, 255);
      return mutableText2.append(computeMutableTextForStyle(string, empty, color, new Color(0, 255, 127))).append("]").append(" ");
   }

   public static void updateState6(String string) {
      updateStateForText2(Component.literal(string));
   }

   public static void updateState7(String string) {
   }

   public static MutableComponent computeMutableTextForStyle(String string, Style style, Color color, Color color2) {
      MutableComponent mutableText2 = Component.empty();

      for (int intValue = 0; intValue < string.length(); intValue++) {
         float floatValue = (float)intValue / (string.length() - 1);
         Color color3 = ColorAccess6.createColor2(color, color2, floatValue);
         mutableText2.append(
            Component.literal(String.valueOf(string.charAt(intValue))).setStyle(style.withColor(TextColor.fromRgb(color3.getRGB())))
         );
      }

      return mutableText2;
   }
}
