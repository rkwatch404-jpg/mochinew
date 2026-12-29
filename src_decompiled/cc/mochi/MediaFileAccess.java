package cc.mochi;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_437;

public class MediaFileAccess {
   public static StandardOpenOption getCREATE() {
      return StandardOpenOption.CREATE;
   }

   public static Locale getROOT() {
      return Locale.ROOT;
   }

   public static Charset getUTF_8() {
      return StandardCharsets.UTF_8;
   }

   public static class_437 getCurrentScreen(class_310 minecraftClient) {
      return minecraftClient.field_1755;
   }

   public static class_329 getInGameHud(class_310 minecraftClient) {
      return minecraftClient.field_1705;
   }

   public static File getRunDirectory(class_310 minecraftClient) {
      return minecraftClient.field_1697;
   }

   public static StandardOpenOption getTRUNCATE_EXISTING() {
      return StandardOpenOption.TRUNCATE_EXISTING;
   }

   public static String getSeparator() {
      return File.separator;
   }

   public static XorText getCLIENT_NAME() {
      return ClientText.CLIENT_NAME;
   }

   public static StandardCopyOption getREPLACE_EXISTING() {
      return StandardCopyOption.REPLACE_EXISTING;
   }

   public static StandardOpenOption getWRITE() {
      return StandardOpenOption.WRITE;
   }
}
