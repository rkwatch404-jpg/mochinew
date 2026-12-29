package cc.mochi262;

public class NotificationEventSwitchMap {
   static final int[] intArray = new int[NotificationEvent.values().length];

   static {
      try {
         intArray[NotificationEvent.MODULE_ENABLED.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         intArray[NotificationEvent.FRIEND_ADDED.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         intArray[NotificationEvent.MODULE_DISABLED.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }

      try {
         intArray[NotificationEvent.FRIEND_REMOVED.ordinal()] = 4;
      } catch (NoSuchFieldError var2) {
      }

      try {
         intArray[NotificationEvent.BUFF_EXPIRED.ordinal()] = 5;
      } catch (NoSuchFieldError var1) {
      }
   }
}
