package cc.mochi262.utils.keybinding.simulation;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;

interface ClickSimulator$MacInput$CoreGraphics extends Library {
   ClickSimulator$MacInput$CoreGraphics INSTANCE = (ClickSimulator$MacInput$CoreGraphics)Native.load("CoreGraphics", ClickSimulator$MacInput$CoreGraphics.class);

   void CFRelease(Pointer var1);

   Pointer CGEventCreateMouseEvent(Pointer var1, int var2, Pointer var3, int var4);

   Pointer CGEventCreateKeyboardEvent(Pointer var1, short var2, boolean var3);

   void CGEventPost(int var1, Pointer var2);
}
