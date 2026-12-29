package cc.mochi262;

public class MochiClientAccess {
   public static MochiClient getINSTANCE() {
      return MochiClient.INSTANCE;
   }

   public static ConfirmationDialog getConfirmationDialog(ModuleBrowser moduleBrowser) {
      return moduleBrowser.confirmationDialog;
   }
}
