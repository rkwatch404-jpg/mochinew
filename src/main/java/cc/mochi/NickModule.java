package cc.mochi262;

import net.minecraft.class_2561;
import net.minecraft.class_2588;
import net.minecraft.class_5250;
import net.minecraft.class_7417;
import net.minecraft.class_8828;

public class NickModule extends Module {
   private final BooleanSetting nickSetting = new BooleanSetting("Nick", false);
   private final StringSetting nicknameSetting = new StringSetting("Nickname", ClientText.CLIENT_NAME.toString());

   private class_2561 computeTextForText(class_2561 text, String string, String string2) {
      if (text != null && text.getString().contains(string)) {
         class_7417 content = text.method_10851();
         class_5250 mutableText;
         if (content instanceof class_8828 content2) {
            mutableText = class_2561.method_43470(content2.comp_737().replace(string, string2));
         } else if (content instanceof class_2588 content3) {
            Object[] args = content3.method_11023();
            Object[] objectValue = new Object[args.length];

            for (int intValue = 0; intValue < args.length; intValue++) {
               objectValue[intValue] = args[intValue] instanceof class_2561 var11 ? this.computeTextForText(var11, string, string2) : args[intValue];
            }

            mutableText = class_2561.method_43469(content3.method_11022(), objectValue);
         } else {
            mutableText = text.method_27662();
         }

         mutableText.method_10862(text.method_10866());

         for (class_2561 text2 : text.method_10855()) {
            mutableText.method_10852(this.computeTextForText(text2, string, string2));
         }

         return mutableText;
      } else {
         return text;
      }
   }

   public static class_2561 computeTextForText2(class_2561 text) {
      NickModule nickModule = (NickModule)ModuleLookup.computeModuleForClass(NickModule.class);
      if (nickModule != null && nickModule.isEnabled() && getNickSetting(nickModule).getValue() && text != null) {
         String username = mc.method_1548().method_1676();
         String value3 = nickModule.nicknameSetting.getValue3();
         return username != null && !username.isEmpty() && value3 != null && !value3.isEmpty() && !username.equals(value3)
            ? nickModule.computeTextForText(text, username, value3)
            : text;
      } else {
         return text;
      }
   }

   public static BooleanSetting getNickSetting(NickModule nickModule) {
      return nickModule.nickSetting;
   }

   public NickModule() {
      super("Nick", "Replaces your username in chat, nametags and the tab list.", ModuleCategory.PLAYER);
      Setting[] settingArray = new Setting[]{this.nickSetting, this.nicknameSetting};
      this.addSettings(settingArray);
   }
}
