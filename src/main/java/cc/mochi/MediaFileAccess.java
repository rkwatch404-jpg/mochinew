package cc.mochi262;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;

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

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return ScreenAccess.getScreen(minecraftClient);
   }

   public static Gui getInGameHud(Minecraft minecraftClient) {
      return minecraftClient.gui;
   }

   public static File getRunDirectory(Minecraft minecraftClient) {
      return minecraftClient.gameDirectory;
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
