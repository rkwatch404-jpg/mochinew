package cc.mochi262;

public enum HazardKind {
   VOID,
   FALL,
   COBWEB,
   LAVA,
   FIRE,
   SOUL_FIRE,
   CAMPFIRE,
   SOUL_CAMPFIRE,
   MAGMA,
   CACTUS,
   BERRY_BUSH,
   WITHER_ROSE,
   POWDER_SNOW,
   DRIPSTONE;

   private static HazardKind[] computeHazardKindArray() {
      return new HazardKind[]{
         VOID, FALL, COBWEB, LAVA, FIRE, SOUL_FIRE, CAMPFIRE, SOUL_CAMPFIRE, MAGMA, CACTUS, BERRY_BUSH, WITHER_ROSE, POWDER_SNOW, DRIPSTONE
      };
   }
}
