package cc.mochi262;

public enum PlacementOwner {
   SELF,
   ENEMY,
   UNKNOWN;

   private static final PlacementOwner[] ENUM_VALUES = new PlacementOwner[]{SELF, ENEMY, UNKNOWN};

   private static PlacementOwner[] computePlacementOwnerArray() {
      return new PlacementOwner[]{SELF, getENEMY(), UNKNOWN};
   }

   public static PlacementOwner getENEMY() {
      return ENEMY;
   }

   public static PlacementOwner[] getENUM_VALUES() {
      return ENUM_VALUES;
   }
}
