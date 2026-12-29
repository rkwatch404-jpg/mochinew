package cc.mochi262;

final class UncheckedExceptions {
   private UncheckedExceptions() {
   }

   static RuntimeException rethrow(Throwable error) {
      return throwAny(error);
   }

   private static <E extends Throwable, R> R throwAny(Throwable error) throws E {
      throw (E)error;
   }
}
