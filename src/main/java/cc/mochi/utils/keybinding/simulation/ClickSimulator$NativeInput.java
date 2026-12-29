package cc.mochi262.utils.keybinding.simulation;

import com.mojang.blaze3d.platform.InputConstants.Key;

interface ClickSimulator$NativeInput {
   void keyDown(Key var1);

   void down(int var1);

   void keyUp(Key var1);

   void up(int var1);

   void tap(int var1);

   void keyTap(Key var1);
}
