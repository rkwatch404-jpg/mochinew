package cc.mochi262.utils.platform;

import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.win32.StdCallLibrary;

interface OverlayWindowManager$User32Ext extends StdCallLibrary {
   OverlayWindowManager$User32Ext INSTANCE = (OverlayWindowManager$User32Ext)Native.load("user32", OverlayWindowManager$User32Ext.class);

   long SetWindowLongPtrW(HWND var1, int var2, long var3);

   boolean SetWindowPos(HWND var1, HWND var2, int var3, int var4, int var5, int var6, int var7);

   int GetWindowLongW(HWND var1, int var2);

   HWND GetWindow(HWND var1, int var2);

   int SetWindowLongW(HWND var1, int var2, int var3);
}
