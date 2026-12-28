package cc.mochi;

import cc.mochi.event.impl.network.DisconnectEvent;
import cc.mochi.event.impl.network.PacketEvent;
import cc.mochi.event.impl.player.BowReleaseEvent;
import cc.mochi.event.impl.player.MovementSendEvent;
import cc.mochi.event.impl.player.TickEvent;
import cc.mochi.event.impl.world.WorldChangeEvent;
import cc.mochi.event.types.TransferOrder;
import cc.mochi.mixin.ClientPlayerInteractionManagerMixin;
import cc.mochi.mixin.PersistentProjectileAccessor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1665;
import net.minecraft.class_1688;
import net.minecraft.class_1701;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1753;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_2241;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2604;
import net.minecraft.class_2680;
import net.minecraft.class_2768;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class InstaCartModule extends Module {
   private int intState;
   private class_2338 blockPos;
   private final BooleanSetting safeModeSetting;
   private class_243 vec3d;
   private int intState2;
   private final Queue<ProjectileState> projectileStateQueue;
   private float yaw;
   private boolean booleanState;
   private final BooleanSetting autoReleaseSetting;
   private boolean booleanState2;
   private static final Comparator<InstaCartPlan> comparator = Comparator.<InstaCartPlan>comparingInt(instaCartPlan -> instaCartPlan.getHits2())
      .reversed()
      .thenComparing(Comparator.<InstaCartPlan>comparingDouble(instaCartPlan2 -> instaCartPlan2.getDistance()).reversed())
      .thenComparing(Comparator.<InstaCartPlan>comparingInt(instaCartPlan3 -> computeIntForInstaCartPlan(instaCartPlan3)).reversed());
   private int intState3;
   private final DoubleSetting releaseChargeSetting;
   private RotationProfile rotationProfile;
   private long longState;
   private class_1792 item;
   private class_746 clientPlayerEntity;
   private final Set<Integer> integerSet;
   private final ChoiceSetting aimModeSetting;
   private int intState4;
   private class_243 vec3d2;
   private final InstaCartCycle instaCartCycle;
   private final DoubleSetting doubleSetting;
   private CoverPlacementPlan coverPlacementPlan;
   private CartInterceptPlan cartInterceptPlan;
   private float pitch;
   private final DoubleSetting releaseMarginSetting;
   private boolean booleanState3;
   private final BooleanSetting safeFallbackSetting;
   private class_638 clientWorld;
   private ProjectileLaunch projectileLaunch;
   private class_2338 blockPos2;

   public InstaCartModule() {
      super("InstaCart", "Places a rail and TNT minecart in the path of your Flame arrow, with optional cover", ModuleCategory.COMBAT);
      String[] stringArray = new String[]{"Legit", "Silent"};
      this.aimModeSetting = new ChoiceSetting("Aim Mode", "Silent", stringArray);
      this.doubleSetting = new LegacyRotationSpeedSetting(this, "Rotation Speed", 1.0, 10.0, 10.0, 1.0);
      this.safeModeSetting = new BooleanSetting("Safe Mode", false);
      this.safeFallbackSetting = new BooleanSetting("Safe Fallback", true);
      this.autoReleaseSetting = new BooleanSetting("Auto Release", false);
      this.releaseChargeSetting = new DoubleSetting("Release Charge", 10.0, 100.0, 100.0, 1.0);
      this.releaseMarginSetting = new DoubleSetting("Release Margin", 0.0, 3.0, 1.0, 1.0);
      this.instaCartCycle = new InstaCartCycle();
      this.projectileStateQueue = new ConcurrentLinkedQueue<>();
      this.integerSet = new HashSet<>();
      this.longState = Long.MIN_VALUE;
      this.intState2 = -1;
      this.intState4 = -1;
      this.intState3 = -1;
      this.intState = -1;
      Setting[] settingArray = new Setting[]{
         this.aimModeSetting,
         this.doubleSetting,
         this.safeModeSetting,
         this.safeFallbackSetting,
         this.autoReleaseSetting,
         this.releaseChargeSetting,
         this.releaseMarginSetting
      };
      this.addSettings(settingArray);
      this.safeFallbackSetting.setVisibility(() -> this.safeModeSetting.isOn());
      this.releaseChargeSetting.setVisibility(() -> this.autoReleaseSetting.isOn());
      this.releaseMarginSetting.setVisibility(() -> this.autoReleaseSetting.isOn());
   }

   public static InstaCartCycle getInstaCartCycle(InstaCartModule instaCartModule) {
      return instaCartModule.instaCartCycle;
   }

   public static void setBooleanState2(InstaCartModule instaCartModule, boolean booleanState22) {
      instaCartModule.booleanState2 = booleanState22;
   }

   private void updateStateForInstaCartPlan(InstaCartPlan instaCartPlan, List list, int intValue) {
      this.blockPos2 = instaCartPlan.getCandidate2().getRail2();
      this.blockPos = instaCartPlan.getCandidate2().getSupport2();
      int coverSteps;
      if (instaCartPlan.getCover2() == null && instaCartPlan.getLastOffset() == instaCartPlan.getCartOffset()) {
         ThreadLocalRandom.current().nextInt(15);
         coverSteps = -1;
      } else {
         coverSteps = instaCartPlan.getCoverSteps();
      }

      setIntState4(this, coverSteps);
      BlockAim blockAim = ProjectileAimPlanner.computeBlockAimForWorld3(
         MinecraftClientAccess44.getWorld(mc),
         mc.field_1724,
         ProjectileAimPlanner.createVec3d(MinecraftClientAccess44.getPlayer(mc), computeBoxForList(list, intValue, intValue)),
         getBlockPos(this),
         class_2350.field_11036,
         this.blockPos2,
         getYaw(this)
      );
      class_243 vec3d22;
      if (blockAim != null) {
         vec3d22 = blockAim.getPoint2();
      } else {
         ThreadLocalRandom.current().nextInt(7);
         vec3d22 = instaCartPlan.getCandidate2().getAimPoint2();
      }

      setVec3d2(this, vec3d22);
   }

   static class_310 getMc2() {
      return mc;
   }

   public static void setCoverPlacementPlan(InstaCartModule instaCartModule, CoverPlacementPlan coverPlacementPlan2) {
      instaCartModule.coverPlacementPlan = coverPlacementPlan2;
   }

   private static boolean returnFalse(class_1297 entity) {
      return false;
   }

   public static Queue<ProjectileState> getProjectileStateQueue(InstaCartModule instaCartModule) {
      return instaCartModule.projectileStateQueue;
   }

   private void updateState(boolean booleanValue) {
      ActionSchedulers.updateState4(this);
      if (booleanValue) {
         RotationManager.updateState(this);
      }

      this.instaCartCycle.updateState3();
      setClientPlayerEntity(this, null);
      this.clientWorld = null;
      getIntegerSet(this).clear();
      this.projectileStateQueue.clear();
      this.projectileLaunch = null;
      this.intState2 = -1;
      this.booleanState = false;
      this.blockPos2 = this.blockPos = null;
      setItem(this, null);
      setVec3d(this, null);
      this.vec3d2 = null;
      this.booleanState3 = false;
      setIntState4(this, -1);
      setCoverPlacementPlan(this, null);
      this.cartInterceptPlan = null;
      setRotationProfile(this, null);
      this.intState3 = this.intState = -1;
      setBooleanState2(this, false);
   }

   public static CartInterceptPlan getCartInterceptPlan(InstaCartModule instaCartModule) {
      return instaCartModule.cartInterceptPlan;
   }

   private static class_238 computeBoxForList(List list, int intValue, int intValue2) {
      int intValue3 = list.size();
      intValue3--;
      int intValue4 = intValue2 - intValue;
      return (class_238)list.get(Math.max(0, Math.min(intValue3, intValue4 + 1)));
   }

   public static float getYaw(InstaCartModule instaCartModule) {
      return instaCartModule.yaw;
   }

   public static ProjectileLaunch getProjectileLaunch(InstaCartModule instaCartModule) {
      return instaCartModule.projectileLaunch;
   }

   public static class_2338 getBlockPos2(InstaCartModule instaCartModule) {
      return instaCartModule.blockPos2;
   }

   private String computeStringForList(List list, List list2, int intValue) {
      class_2680 blockState = MinecraftClientAccess44.getWorld(mc).method_8320(getBlockPos2(this));
      if (blockState.method_26204() instanceof class_2241 var5 && !((class_2768)blockState.method_11654(var5.method_9474())).method_11897()) {
         int intValue2 = ProjectilePhysics.computeIntForWorld(mc.field_1687, getClientPlayerEntity(this), (ProjectileLanding)list.get(0), getBlockPos2(this));
         int intValue3 = getInstaCartCycle(this).max2();
         BlockAim blockAim = ProjectileAimPlanner.computeBlockAimForWorld2(
            MinecraftClientAccess44.getWorld(mc),
            mc.field_1724,
            ProjectileAimPlanner.createVec3d(mc.field_1724, computeBoxForList(list2, intValue, intValue)),
            getBlockPos2(this),
            0.0625,
            getYaw(this)
         );
         if (blockAim != null) {
            this.vec3d2 = blockAim.getPoint2();
         }

         int intValue4;
         if (blockAim == null) {
            intValue4 = 1;
         } else {
            intValue4 = this.computeInt(this.yaw, getPitch(this), blockAim.getYaw2(), blockAim.getPitch2());
         }

         int intValue42 = intValue4;
         int intValue6 = intValue3 + 1;
         int intValue7 = ColorInterpolation.computeInt3(intValue, intValue6, intValue3 + 1, intValue42);
         if (!ColorInterpolation.checkCondition(intValue7, intValue2, 0)) {
            return "cart would be late (intercept " + intValue2 + ")";
         }

         if (getInstaCartCycle(this).getBooleanState22() && getIntState4(this) >= 0) {
            intValue4 = ColorInterpolation.computeInt4(intValue7, this.intState4);
            if (!ColorInterpolation.checkCondition(intValue4, intValue2, 0)) {
               if (!this.safeFallbackSetting.isOn()) {
                  return "cover would be late";
               }

               this.instaCartCycle.resetBooleanState();
               setIntState4(this, -1);
            }
         }

         return null;
      } else {
         return "rail missing or sloped";
      }
   }

   public static float getPitch(InstaCartModule instaCartModule) {
      return instaCartModule.pitch;
   }

   private long getCurrentTick22() {
      return ActionSchedulers.getCurrentTick22();
   }

   private void updateState2() {
      if (getAutoReleaseSetting(this).isOn() && this.checkCondition()) {
         if (mc.field_1724.method_6115()) {
            if (MinecraftClientAccess44.getUseKey(mc.field_1690).method_1434()
               && RotationManager.computeVec3d(this) == null
               && this.longState != Long.MIN_VALUE) {
               class_1799 activeItem = MinecraftClientAccess44.getPlayer(mc).method_6030();
               float pullProgress = class_1753.method_7722(mc.field_1724.method_6048());
               if (!(pullProgress < Math.max(0.1F, getReleaseChargeSetting(this).floatValue() / 100.0F)) && this.testItemStack(activeItem, pullProgress)) {
                  ProjectileLaunch projectileLaunch2 = ProjectileAimPlanner.computeProjectileLaunchForEntity(
                     MinecraftClientAccess44.getPlayer(mc), getYaw(this), this.pitch, pullProgress
                  );
                  class_638 world23 = MinecraftClientAccess44.getWorld(mc);
                  class_746 player3 = MinecraftClientAccess44.getPlayer(mc);
                  Predicate predicate = objectValue -> returnFalse((class_1297)objectValue);
                  List list = ProjectileAimPlanner.computeListForWorld2(world23, player3, projectileLaunch2, predicate, 0);
                  if (!this.testList(list)) {
                     return;
                  }

                  MinecraftClientAccess44.getOptions(mc).field_1904.method_23481(false);
                  return;
               }

               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(11);
         }
      }
   }

   public static void setItem(InstaCartModule instaCartModule, class_1792 item2) {
      instaCartModule.item = item2;
   }

   public static void setIntState4(InstaCartModule instaCartModule, int intState42) {
      instaCartModule.intState4 = intState42;
   }

   private static boolean testItem(class_1792 item2, class_1799 itemStack) {
      if (!itemStack.method_7960() && itemStack.method_31574(item2)) {
         ThreadLocalRandom.current().nextInt(10);
         ThreadLocalRandom.current().nextInt(8);
         return true;
      } else {
         return false;
      }
   }

   public static void setVec3d2(InstaCartModule instaCartModule, class_243 vec3d22) {
      instaCartModule.vec3d2 = vec3d22;
   }

   public static int getIntState3(InstaCartModule instaCartModule) {
      return instaCartModule.intState3;
   }

   private void updateState3(long longValue) {
      this.instaCartCycle.updateState(longValue);
   }

   private static boolean returnFalse2(class_1297 entity) {
      return false;
   }

   public static Set<Integer> getIntegerSet(InstaCartModule instaCartModule) {
      return instaCartModule.integerSet;
   }

   private class_3965 computeBlockHitResult() {
      if (this.blockPos2 == null) {
         return null;
      }

      class_3965 blockHitResult = BlockInteractUtils.computeBlockHitResultForBlockPos3(this.blockPos2);
      if (blockHitResult != null
         && BlockInteractUtils.computeHitResult2() instanceof class_3965 hitResult2
         && hitResult2.method_17783() == class_240.field_1332) {
         if (hitResult2.method_17777().equals(this.blockPos2)) {
            class_2680 blockState = MinecraftClientAccess44.getWorld(mc).method_8320(getBlockPos2(this));
            if (blockState.method_26204() instanceof class_2241 block2 && !((class_2768)blockState.method_11654(block2.method_9474())).method_11897()) {
               class_638 world17 = MinecraftClientAccess44.getWorld(mc);
               class_238 box = new class_238(getBlockPos2(this));
               if (world17.method_8333(null, box.method_1014(0.05), entity -> testEntity(entity)).isEmpty()) {
                  return blockHitResult;
               }
            }

            return null;
         }

         ThreadLocalRandom.current().nextInt(3);
      }

      return null;
   }

   public static CoverPlacementPlan getCoverPlacementPlan(InstaCartModule instaCartModule) {
      return instaCartModule.coverPlacementPlan;
   }

   private static boolean testEntity(class_1297 entity) {
      return entity instanceof class_1688;
   }

   public static void setCartInterceptPlan(InstaCartModule instaCartModule, CartInterceptPlan cartInterceptPlan2) {
      instaCartModule.cartInterceptPlan = cartInterceptPlan2;
   }

   private boolean testItemStack(class_1799 itemStack, float floatValue) {
      if (itemStack.method_7909() instanceof class_1753) {
         ThreadLocalRandom.current().nextInt(10);
         if (EnchantmentUtils.testItemStack4(itemStack, MinecraftClientAccess44.getWorld(mc), class_1893.field_9126)) {
            if (floatValue >= 0.1F
               && !mc.field_1724.method_18808(itemStack).method_7960()
               && ProjectileAimPlanner.computeIntForWorld(mc.field_1687, null) >= 0
               && this.computeIntForItem(MinecraftClientAccess44.getTNT_MINECART()) >= 0) {
               if (getSafeModeSetting(this).isOn()
                  && !this.safeFallbackSetting.isOn()
                  && InventoryUtils.computeIntForPredicate2(objectValue -> CartCoverPlanner.testItemStack((class_1799)objectValue)) < 0) {
                  return false;
               }

               return true;
            }
         } else {
            ThreadLocalRandom.current().nextInt(3);
         }
      }

      return false;
   }

   @Override
   public void onEnable() {
      this.updateState(false);
      setLongState(this, Long.MIN_VALUE);
   }

   private InstaCartPlan computeInstaCartPlanForInstaCartPlan(
      InstaCartPlan instaCartPlan, ProjectileLanding projectileLanding, List list, int intValue, int intValue2
   ) {
      RailPlacementCandidate candidate2 = instaCartPlan.getCandidate2();
      int intValue3 = candidate2.computeInt3();
      class_238 box = computeBoxForList(list, intValue, intValue3 - 1);
      double doubleValue = CartCoverPlanner.computeDoubleForWorld(
         MinecraftClientAccess44.getWorld(mc), MinecraftClientAccess44.getPlayer(mc), candidate2.computeVec3d(), box
      );
      if (doubleValue <= 0.0) {
         return instaCartPlan;
      }

      int intValue72 = instaCartPlan.getCartOffset() + 1;
      Object objectValue = null;
      int intValue5 = 0;
      int intValue6 = 0;

      do {
         CartInterceptPlan cartInterceptPlan2 = this.computeCartInterceptPlanForBlockPos(
            candidate2.getRail2(), projectileLanding, intValue3, intValue72, list, intValue, box
         );
         objectValue = CartCoverPlanner.computeCoverPlacementPlanForWorld2(
            MinecraftClientAccess44.getWorld(mc), MinecraftClientAccess44.getPlayer(mc), cartInterceptPlan2, candidate2.getYaw2(), this.computeList()
         );
         if (objectValue == null) {
            return null;
         }

         intValue5 = this.computeInt(
            candidate2.getYaw2(), candidate2.getPitch2(), ((CoverPlacementPlan)objectValue).getYaw2(), ((CoverPlacementPlan)objectValue).getPitch2()
         );
         int intValue7 = ColorInterpolation.computeInt4(instaCartPlan.getCartOffset(), intValue5);
         if (intValue7 == intValue72) {
            break;
         }

         intValue72 = intValue7;
      } while (++intValue6 < 2);

      return !ColorInterpolation.checkCondition(intValue72, intValue3, intValue2)
         ? null
         : new InstaCartPlan(
            candidate2,
            instaCartPlan.getRailOffset2(),
            instaCartPlan.getCartOffset(),
            intValue72,
            candidate2.computeInt2(intValue72, intValue2),
            (CoverPlacementPlan)objectValue,
            intValue5,
            instaCartPlan.getDistance()
         );
   }

   public static Comparator<InstaCartPlan> getComparator() {
      return comparator;
   }

   private boolean checkCondition() {
      if (MinecraftClientAccess44.getPlayer(mc) != null
         && MinecraftClientAccess44.getWorld(mc) != null
         && MinecraftClientAccess44.getInteractionManager(mc) != null
         && MinecraftClientAccess44.getCurrentScreen(mc) == null) {
         ThreadLocalRandom.current().nextInt(11);
         if (!mc.method_1493()) {
            ThreadLocalRandom.current().nextInt(15);
            if (MinecraftClientAccess44.getPlayer(mc).method_5805()
               && !MinecraftClientAccess44.getPlayer(mc).method_5765()
               && mc.field_1761.method_2920() != MinecraftClientAccess44.getSPECTATOR()) {
               return true;
            }
         }
      }

      return false;
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState(true);
      this.longState = Long.MIN_VALUE;
   }

   public static DoubleSetting getReleaseChargeSetting(InstaCartModule instaCartModule) {
      return instaCartModule.releaseChargeSetting;
   }

   public static void setBooleanState3(InstaCartModule instaCartModule, boolean booleanState32) {
      instaCartModule.booleanState3 = booleanState32;
   }

   private void updateStateForList(List list) {
      class_238 box = (class_238)list.get(0);
      int intValue = list.size();
      class_238 box2 = (class_238)list.get(Math.min(1, intValue - 1));
      setVec3d(
         this,
         this.vec3d2
            .method_1023(
               MinecraftClientAccess44.getMinX(box2) - MinecraftClientAccess44.getMinX(box),
               box2.field_1322 - MinecraftClientAccess44.getMinY(box),
               MinecraftClientAccess44.getMinZ(box2) - box.field_1321
            )
      );
      RotationManager.updateStateForActionPriority(this, ActionPriority.HIGH, () -> this.getVec3d(), getRotationProfile(this));
      RotationManager.updateState11(this, this.yaw, this.pitch);
   }

   private String computeStringForList2(List list, List list2, int intValue) {
      ProjectileLanding projectileLanding = (ProjectileLanding)list.get(0);
      int intValue2 = ProjectilePhysics.computeIntForWorld(mc.field_1687, getClientPlayerEntity(this), projectileLanding, this.blockPos2);
      if (intValue2 < 1) {
         ThreadLocalRandom.current().nextInt(11);
         return "arrow no longer meets the cart";
      }

      class_238 box = computeBoxForList(list2, intValue, intValue2 - 1);
      if (CartCoverPlanner.computeDoubleForWorld(
            mc.field_1687, MinecraftClientAccess44.getPlayer(mc), ProjectileAimPlanner.computeVec3dForBlockPos(getBlockPos2(this)), box
         )
         <= 0.0) {
         return "covered";
      }

      int intValue3 = this.instaCartCycle.max2();
      int intValue4 = Math.max(intValue, intValue3 + 1);
      setCartInterceptPlan(this, this.computeCartInterceptPlanForBlockPos(getBlockPos2(this), projectileLanding, intValue2, intValue4, list2, intValue, box));
      CoverPlacementPlan coverPlacementPlan2 = null;
      if (this.coverPlacementPlan != null
         && this.computeIntForItem(getCoverPlacementPlan(this).getItem2()) >= 0
         && CartCoverPlanner.testWorld7(
            MinecraftClientAccess44.getWorld(mc), MinecraftClientAccess44.getPlayer(mc), getCartInterceptPlan(this), this.coverPlacementPlan
         )) {
         coverPlacementPlan2 = CartCoverPlanner.computeCoverPlacementPlanForWorld(
            mc.field_1687, MinecraftClientAccess44.getPlayer(mc), getCoverPlacementPlan(this), this.cartInterceptPlan.getEye(), this.yaw
         );
      }

      if (coverPlacementPlan2 == null) {
         coverPlacementPlan2 = CartCoverPlanner.computeCoverPlacementPlanForWorld2(
            MinecraftClientAccess44.getWorld(mc), MinecraftClientAccess44.getPlayer(mc), getCartInterceptPlan(this), this.yaw, this.computeList()
         );
      }

      if (coverPlacementPlan2 == null) {
         return "no cover";
      }

      this.coverPlacementPlan = coverPlacementPlan2;
      intValue4 = ColorInterpolation.computeInt3(
         intValue, intValue3 + 1, intValue3 + 1, this.computeInt(this.yaw, getPitch(this), coverPlacementPlan2.getYaw2(), coverPlacementPlan2.getPitch2())
      );
      if (!ColorInterpolation.checkCondition(intValue4, intValue2, 0)) {
         return "cover would be late (intercept " + intValue2 + ")";
      }

      this.vec3d2 = coverPlacementPlan2.getAimPoint2();
      return null;
   }

   private class_3965 computeBlockHitResult2() {
      if (this.coverPlacementPlan != null) {
         if (getCartInterceptPlan(this) != null) {
            class_3965 blockHitResult = BlockInteractUtils.computeBlockHitResultForBlockPos2(getCoverPlacementPlan(this).getCell());
            if (CartCoverPlanner.testBlockHitResult(blockHitResult, getCoverPlacementPlan(this))) {
               if (BlockInteractUtils.computeHitResult2() instanceof class_3965 var2) {
                  if (CartCoverPlanner.testBlockHitResult(var2, this.coverPlacementPlan)
                     && CartCoverPlanner.testWorld2(
                        MinecraftClientAccess44.getWorld(mc), MinecraftClientAccess44.getPlayer(mc), this.coverPlacementPlan, blockHitResult
                     )) {
                     class_238 boundingBox = mc.field_1724.method_5829();
                     class_238 box = boundingBox.method_989(
                        mc.field_1724.field_6014 - MinecraftClientAccess44.getPlayer(mc).method_23317(),
                        mc.field_1724.field_6036 - MinecraftClientAccess44.getPlayer(mc).method_23318(),
                        MinecraftClientAccess44.getPlayer(mc).field_5969 - MinecraftClientAccess44.getPlayer(mc).method_23321()
                     );

                     for (class_238 box2 : getCoverPlacementPlan(this).getCollision2()) {
                        if (box2.method_994(boundingBox) || box2.method_994(box)) {
                           return null;
                        }
                     }

                     return blockHitResult;
                  }
               } else {
                  ThreadLocalRandom.current().nextInt(16);
               }
            }

            return null;
         }
      } else {
         ThreadLocalRandom.current().nextInt(11);
      }

      return null;
   }

   public static int getIntState4(InstaCartModule instaCartModule) {
      return instaCartModule.intState4;
   }

   public static BooleanSetting getSafeModeSetting(InstaCartModule instaCartModule) {
      return instaCartModule.safeModeSetting;
   }

   private CartInterceptPlan computeCartInterceptPlanForBlockPos(
      class_2338 blockPos3, ProjectileLanding projectileLanding, int intValue, int intValue2, List list, int intValue3, class_238 box
   ) {
      class_238 box2 = computeBoxForList(list, intValue3, intValue2);
      return new CartInterceptPlan(
         blockPos3,
         projectileLanding.getPath2(),
         intValue,
         intValue2,
         computeBoxForList(list, intValue3, intValue2 - 1),
         box2,
         ProjectileAimPlanner.createVec3d(MinecraftClientAccess44.getPlayer(mc), box2),
         box
      );
   }

   public static void setRotationProfile(InstaCartModule instaCartModule, RotationProfile rotationProfile2) {
      instaCartModule.rotationProfile = rotationProfile2;
   }

   public static int[] getIntArray2() {
      return InstaCartStateSwitchMap.intArray2;
   }

   @Override
   public void onDisable() {
      ActionSchedulers.updateState4(this);
      RotationManager.updateState9(this);
      this.updateState4();
      if (this.booleanState2) {
         if (this.checkCondition2()) {
            MinecraftClientAccess44.getINSTANCE()
               .getMochiEventBus()
               .subscribe(new InventorySnapshot(this.clientPlayerEntity, getClientWorld(this), this.intState, getIntState3(this)));
         }
      } else {
         ThreadLocalRandom.current().nextInt(16);
      }

      this.updateState(false);
   }

   private void updateState4() {
      if (this.booleanState2) {
         if (this.checkCondition2()) {
            ThreadLocalRandom.current().nextInt(12);
            if (InventoryUtils.computeInt() == this.intState) {
               long longState2 = this.longState;
               long currentTick22 = this.getCurrentTick22();
               if (longState2 == currentTick22 - 1L && CombatTickBudget.checkCondition2()) {
                  InventoryUtils.updateState3(this.intState3);
                  ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)mc.field_1761).mochi$syncSelectedSlot();
                  CombatTickBudget.setBooleanState222();
                  setBooleanState2(this, false);
                  return;
               }

               return;
            }
         }

         setBooleanState2(this, false);
      }
   }

   private boolean testList(List list) {
      if (!list.isEmpty() && !list.contains(null)) {
         int intValue = getSafeModeSetting(this).isOn() ? 1 : 0;
         int intValue2 = this.releaseMarginSetting.intValue();
         List list2 = ProjectileAimPlanner.computeListForWorld3(mc.field_1687, mc.field_1724, 82, this.yaw);
         InstaCartPlan instaCartPlan = this.computeInstaCartPlanForList(list, list2, 0, 1, intValue2, intValue != 0, -1);
         if (instaCartPlan == null && intValue != 0 && this.safeFallbackSetting.isOn()) {
            intValue = 0;
            instaCartPlan = this.computeInstaCartPlanForList(list, list2, 0, 1, intValue2, false, -1);
         }

         if (instaCartPlan == null) {
            return false;
         }

         if (instaCartPlan.getHits2() == list.size()) {
            return true;
         }

         int intValue3 = ColorInterpolation.computeInt(computeIntForClientPlayerEntity(mc.field_1724));
         int intValue4 = Math.max(0, instaCartPlan.getCoverSteps());

         for (ProjectileLanding projectileLanding : list) {
            if (this.computeInstaCartPlanForList(List.of(projectileLanding), list2, 0, intValue3, intValue2, intValue != 0, intValue4) == null) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static class_638 getClientWorld(InstaCartModule instaCartModule) {
      return instaCartModule.clientWorld;
   }

   private boolean testBlockHitResult(class_3965 blockHitResult) {
      if (blockHitResult != null) {
         ThreadLocalRandom.current().nextInt(7);
         if (blockHitResult.method_17783() == class_240.field_1332
            && blockHitResult.method_17777().equals(this.blockPos)
            && blockHitResult.method_17780() == MinecraftClientAccess44.getUP()
            && this.blockPos2.equals(BlockInteractUtils.computeBlockPosForBlockHitResult(blockHitResult))) {
            return true;
         }
      }

      return false;
   }

   public static void setPitch(InstaCartModule instaCartModule, float pitch2) {
      instaCartModule.pitch = pitch2;
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState(true);
      this.longState = Long.MIN_VALUE;
   }

   public static boolean getBooleanState(InstaCartModule instaCartModule) {
      return instaCartModule.booleanState;
   }

   public static void setVec3d(InstaCartModule instaCartModule, class_243 vec3d3) {
      instaCartModule.vec3d = vec3d3;
   }

   public static BooleanSetting getAutoReleaseSetting(InstaCartModule instaCartModule) {
      return instaCartModule.autoReleaseSetting;
   }

   private String computeStringForList3(List list, List list2, int intValue) {
      boolean booleanState22 = getInstaCartCycle(this).getBooleanState22();
      InstaCartPlan instaCartPlan = this.computeInstaCartPlanForList(list, list2, intValue, 1, 0, booleanState22, -1);
      if (instaCartPlan == null && getInstaCartCycle(this).getBooleanState22() && this.safeFallbackSetting.isOn()) {
         getInstaCartCycle(this).resetBooleanState();
         instaCartPlan = this.computeInstaCartPlanForList(list, list2, intValue, 1, 0, false, -1);
      }

      if (instaCartPlan == null) {
         return "no rail in time";
      }

      byte byteValue;
      label28: {
         this.updateStateForInstaCartPlan(instaCartPlan, list2, intValue);
         if (!this.projectileLaunch.checkCondition() && instaCartPlan.getHits2() < list.size()) {
            List list3 = list.subList(0, 1);
            int intValue2 = intValue + 1;
            if (this.computeInstaCartPlanForList(
                  list3, list2, intValue, intValue2, 0, getInstaCartCycle(this).getBooleanState22(), Math.max(0, instaCartPlan.getCoverSteps())
               )
               != null) {
               byteValue = 1;
               break label28;
            }
         }

         byteValue = 0;
      }

      setBooleanState3(this, byteValue != 0);
      return null;
   }

   @EventHandler
   private void onAfterMovement(MovementSendEvent.After after) {
      setLongState(this, this.getCurrentTick22());
      this.yaw = after.yaw();
      setPitch(this, after.pitch());
   }

   private static int computeIntForInstaCartPlan(InstaCartPlan instaCartPlan) {
      return instaCartPlan.getCandidate2().computeInt3();
   }

   private class_3965 computeBlockHitResult3() {
      if (this.blockPos2 != null && this.blockPos != null) {
         ThreadLocalRandom.current().nextInt(10);
         if (this.item instanceof class_1747 var1) {
            class_3965 blockHitResult = BlockInteractUtils.computeBlockHitResultForBlockPos2(getBlockPos2(this));
            if (this.testBlockHitResult(blockHitResult) && BlockInteractUtils.computeHitResult2() instanceof class_3965 var3 && this.testBlockHitResult(var3)) {
               class_1750 itemPlacementContext = new class_1750(mc.field_1724, MinecraftClientAccess44.getMAIN_HAND(), this.item.method_7854(), blockHitResult);
               if (itemPlacementContext.method_8037().equals(this.blockPos2)
                  && itemPlacementContext.method_7716()
                  && MinecraftClientAccess44.getWorld(mc).method_8320(this.blockPos2).method_26166(itemPlacementContext)
                  && ProjectileAimPlanner.testWorld(mc.field_1687, this.blockPos2)
                  && mc.field_1687.method_8628(var1.method_7711().method_9564(), this.blockPos2, class_3726.method_16195(mc.field_1724))) {
                  return blockHitResult;
               }

               return null;
            }

            return null;
         }
      }

      return null;
   }

   public static int getIntState(InstaCartModule instaCartModule) {
      return instaCartModule.intState;
   }

   public static void setLongState(InstaCartModule instaCartModule, long longState2) {
      instaCartModule.longState = longState2;
   }

   private InstaCartPlan computeInstaCartPlanForList(List list, List list2, int intValue, int intValue2, int intValue3, boolean booleanValue, int intValue4) {
      if (!list.isEmpty() && list.get(0) != null) {
         class_746 player6 = MinecraftClientAccess44.getPlayer(mc);
         int intValue5 = Math.max(Math.max(1, intValue), intValue2);
         class_238 box = ((class_238)list2.get(0)).method_991(computeBoxForList(list2, intValue, intValue5));
         List list3 = ProjectileAimPlanner.computeListForWorld(
            MinecraftClientAccess44.getWorld(mc),
            player6,
            list,
            ProjectileAimPlanner.createVec3d(player6, computeBoxForList(list2, intValue, intValue5)),
            getYaw(this),
            box
         );
         class_243 center = ((class_238)list2.get(0)).method_1005();
         ArrayList arrayList = new ArrayList();

         for (RailPlacementCandidate railPlacementCandidate : list3) {
            if (ProjectileAimPlanner.computeIntForWorld(mc.field_1687, railPlacementCandidate.getRail2()) >= 0) {
               int intValue6 = this.computeInt(this.yaw, this.pitch, railPlacementCandidate.getYaw2(), railPlacementCandidate.getPitch2());
               int intValue7 = ColorInterpolation.computeInt3(intValue, intValue, intValue5, intValue6);
               int intValue8 = ColorInterpolation.computeInt4(intValue7, 0);
               if (ColorInterpolation.checkCondition(intValue8, railPlacementCandidate.computeInt3(), intValue3)) {
                  arrayList.add(
                     new InstaCartPlan(
                        railPlacementCandidate,
                        intValue7,
                        intValue8,
                        intValue8,
                        railPlacementCandidate.computeInt2(intValue8, intValue3),
                        null,
                        0,
                        railPlacementCandidate.computeVec3d().method_1025(center)
                     )
                  );
               }
            }
         }

         arrayList.sort(getComparator());
         if (booleanValue) {
            ThreadLocalRandom.current().nextInt(5);
            ArrayList arrayList2 = new ArrayList();
            int intValue9 = 0;

            for (InstaCartPlan instaCartPlan2 : arrayList) {
               InstaCartPlan instaCartPlan42;
               if (intValue4 >= 0) {
                  ThreadLocalRandom.current().nextInt(3);
                  int intValue10 = ColorInterpolation.computeInt4(instaCartPlan2.getCartOffset(), intValue4);
                  InstaCartPlan instaCartPlan4;
                  if (ColorInterpolation.checkCondition(intValue10, instaCartPlan2.getCandidate2().computeInt3(), intValue3)) {
                     ThreadLocalRandom.current().nextInt(6);
                     instaCartPlan4 = new InstaCartPlan(
                        instaCartPlan2.getCandidate2(),
                        instaCartPlan2.getRailOffset2(),
                        instaCartPlan2.getCartOffset(),
                        intValue10,
                        instaCartPlan2.getCandidate2().computeInt2(intValue10, intValue3),
                        null,
                        intValue4,
                        instaCartPlan2.getDistance()
                     );
                  } else {
                     instaCartPlan4 = null;
                  }

                  instaCartPlan42 = instaCartPlan4;
               } else {
                  ThreadLocalRandom.current().nextInt(3);
                  int intValue11 = intValue9++;
                  if (intValue11 >= 4) {
                     break;
                  }

                  instaCartPlan42 = this.computeInstaCartPlanForInstaCartPlan(instaCartPlan2, (ProjectileLanding)list.get(0), list2, intValue, intValue3);
               }

               if (instaCartPlan42 != null) {
                  arrayList2.add(instaCartPlan42);
               }
            }

            arrayList2.sort(comparator);
            return arrayList2.isEmpty() ? null : (InstaCartPlan)arrayList2.get(0);
         } else {
            return arrayList.isEmpty() ? null : (InstaCartPlan)arrayList.get(0);
         }
      } else {
         return null;
      }
   }

   public static boolean getBooleanState2(InstaCartModule instaCartModule) {
      return instaCartModule.booleanState2;
   }

   public static class_2338 getBlockPos(InstaCartModule instaCartModule) {
      return instaCartModule.blockPos;
   }

   public static int getIntState2(InstaCartModule instaCartModule) {
      return instaCartModule.intState2;
   }

   private void updateStateForInstaCartState(InstaCartState instaCartState, class_1792 item2, long longState3) {
      if (this.isEnabled()
         && this.getCurrentTick22() == longState3
         && this.checkCondition2()
         && this.checkCondition()
         && this.instaCartCycle.getInstaCartState4() == instaCartState
         && RotationManager.computeVec3d(this) != null
         && !MinecraftClientAccess44.getPlayer(mc).method_6115()
         && InventoryUtils.computeInt() == this.intState
         && InventoryUtils.testItem(getIntState(this), item2)
         && CombatTickBudget.checkCondition4()
         && !CombatTickBudget.getBooleanState5()) {
         class_3965 blockHitResult = this.computeBlockHitResultForInstaCartState(instaCartState);
         if (blockHitResult == null) {
            this.instaCartCycle.updateState(longState3);
         } else {
            class_1269 actionResult = mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, blockHitResult);

            int intValue2 = switch (getIntArray2()[instaCartState.ordinal()]) {
               case 1 -> {
                  if (item2 instanceof class_1747 var8 && MinecraftClientAccess44.getWorld(mc).method_8320(this.blockPos2).method_27852(var8.method_7711())) {
                     yield 1;
                  }

                  yield 0;
               }
               case 3 -> MinecraftClientAccess44.getWorld(mc).method_8320(this.coverPlacementPlan.getCell()) == getCoverPlacementPlan(this).getState() ? 1 : 0;
               default -> 1;
            };
            if (actionResult.method_23665() && intValue2 != 0) {
               mc.field_1724.method_6104(MinecraftClientAccess44.getMAIN_HAND());
               this.instaCartCycle.updateState5(longState3);
            } else {
               this.instaCartCycle.updateState(longState3);
            }
         }
      } else {
         getInstaCartCycle(this).updateState(longState3);
      }
   }

   private void updateState5(String string) {
      ActionSchedulers.updateState4(this);
      if (!this.checkCondition2()) {
         this.updateState(true);
      } else {
         RotationManager.updateState9(this);
         this.instaCartCycle.updateInstaCartState();
         this.updateState4();
      }
   }

   private void updateStateForInstaCartState2(InstaCartState instaCartState, class_1792 item2, long longState3) {
      try {
         this.updateStateForInstaCartState(instaCartState, item2, longState3);
      } catch (RuntimeException failure) {
         this.updateState5("interaction failed");
      }
   }

   public static RotationProfile getRotationProfile(InstaCartModule instaCartModule) {
      return instaCartModule.rotationProfile;
   }

   private static boolean testBlockPos(class_2338 blockPos3, class_1297 entity) {
      return blockPos3 != null && entity instanceof class_1701 && entity.method_24515().equals(blockPos3);
   }

   private boolean checkCondition2() {
      return MinecraftClientAccess44.getPlayer(mc) == this.clientPlayerEntity
         && MinecraftClientAccess44.getWorld(mc) == this.clientWorld
         && this.clientPlayerEntity != null
         && this.clientWorld != null;
   }

   public static class_746 getClientPlayerEntity(InstaCartModule instaCartModule) {
      return instaCartModule.clientPlayerEntity;
   }

   public static void setClientPlayerEntity(InstaCartModule instaCartModule, class_746 clientPlayerEntity2) {
      instaCartModule.clientPlayerEntity = clientPlayerEntity2;
   }

   private int computeInt(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      float floatValue5 = RotationMath.computeFloat2((Double)mc.field_1690.method_42495().method_41753());
      return ColorInterpolation.computeInt5(floatValue, floatValue2, floatValue3, floatValue4, this.computeDouble(), floatValue5);
   }

   private static int computeIntForClientPlayerEntity(class_746 clientPlayerEntity2) {
      class_634 networkHandler = mc.method_1562();
      class_640 playerListEntry;
      if (networkHandler == null) {
         playerListEntry = null;
      } else {
         playerListEntry = networkHandler.method_2871(clientPlayerEntity2.method_5667());
      }

      class_640 playerListEntry2 = playerListEntry;
      return playerListEntry2 == null ? 0 : playerListEntry2.method_2959();
   }

   public static void setProjectileLaunch(InstaCartModule instaCartModule, ProjectileLaunch projectileLaunch2) {
      instaCartModule.projectileLaunch = projectileLaunch2;
   }

   private String computeString() {
      if (getIntState2(this) < 0) {
         return null;
      } else {
         class_1297 entityById = MinecraftClientAccess44.getWorld(mc).method_8469(this.intState2);
         if (entityById == null) {
            return getBooleanState(this) ? "arrow gone" : null;
         } else {
            this.booleanState = true;
            if (!(entityById instanceof class_1665)) {
               return "arrow gone";
            } else {
               ThreadLocalRandom.current().nextInt(11);
               class_1665 entityById2 = (class_1665)entityById;
               if (entityById2.method_31481() || ((PersistentProjectileAccessor)entityById2).mochi$isInGround()) {
                  return "arrow landed";
               } else {
                  return entityById2.field_6012 >= 2 && !entityById2.method_5809() ? "arrow not burning" : null;
               }
            }
         }
      }
   }

   private int computeIntForItem(class_1792 item2) {
      return InventoryUtils.computeIntForPredicate2(objectValue -> testItem(item2, (class_1799)objectValue));
   }

   private void updateState6() {
      ProjectileState projectileState;
      while ((projectileState = this.projectileStateQueue.poll()) != null) {
         if (!getProjectileLaunch(this).checkCondition()
            && projectileState.getOwner() == this.clientPlayerEntity.method_5628()
            && !getIntegerSet(this).contains(projectileState.getId())) {
            if (!(projectileState.getVelocity2().method_1027() < 0.01)) {
               double doubleValue = projectileState.getPosition2().method_1025(getProjectileLaunch(this).getOrigin());
               if (!(doubleValue > 2.25)) {
                  setProjectileLaunch(this, ProjectileAimPlanner.createProjectileLaunch(projectileState.getPosition2(), projectileState.getVelocity2()));
                  setIntState2(this, projectileState.getId());
               }
            } else {
               ThreadLocalRandom.current().nextInt(13);
            }
         }
      }
   }

   @EventHandler
   private void onBowRelease(BowReleaseEvent bowReleaseEvent) {
      if (bowReleaseEvent.player() == MinecraftClientAccess44.getPlayer(mc)
         && getInstaCartCycle(this).getInstaCartState4() == InstaCartState.IDLE
         && this.checkCondition()
         && RotationManager.computeVec3d(this) == null) {
         class_1799 activeItem = mc.field_1724.method_6030();
         float pullProgress = class_1753.method_7722(mc.field_1724.method_6048());
         if (this.testItemStack(activeItem, pullProgress)) {
            long longState2 = this.longState;
            if (longState2 == Long.MIN_VALUE) {
               this.yaw = MinecraftClientAccess44.getPlayer(mc).method_36454();
               this.pitch = mc.field_1724.method_36455();
            }

            ProjectileLaunch projectileLaunch2 = ProjectileAimPlanner.computeProjectileLaunchForEntity(mc.field_1724, getYaw(this), this.pitch, pullProgress);
            List list = ProjectileAimPlanner.computeListForWorld2(
               MinecraftClientAccess44.getWorld(mc),
               MinecraftClientAccess44.getPlayer(mc),
               projectileLaunch2,
               objectValue -> returnFalse2((class_1297)objectValue),
               0
            );
            List list2 = ProjectileAimPlanner.computeListForWorld3(MinecraftClientAccess44.getWorld(mc), mc.field_1724, 82, this.yaw);
            int intValue = getSafeModeSetting(this).isOn() ? 1 : 0;
            InstaCartPlan instaCartPlan = this.computeInstaCartPlanForList(list, list2, 0, 1, 0, intValue != 0, -1);
            if (instaCartPlan == null) {
               if (intValue != 0 && this.safeFallbackSetting.isOn()) {
                  intValue = 0;
                  instaCartPlan = this.computeInstaCartPlanForList(list, list2, 0, 1, 0, false, -1);
               }
            } else {
               ThreadLocalRandom.current().nextInt(13);
            }

            if (instaCartPlan != null) {
               this.clientPlayerEntity = mc.field_1724;
               setClientWorld(this, MinecraftClientAccess44.getWorld(mc));
               this.projectileLaunch = projectileLaunch2;
               this.intState2 = -1;
               this.booleanState = false;
               this.projectileStateQueue.clear();
               this.integerSet.clear();

               for (class_1297 entity : MinecraftClientAccess44.getWorld(mc).method_18112()) {
                  if (entity instanceof class_1665) {
                     this.integerSet.add(entity.method_5628());
                  }
               }

               ThreadLocalRandom.current().nextInt(10);
               this.intState3 = this.intState = InventoryUtils.computeInt();
               setBooleanState2(this, false);
               setCoverPlacementPlan(this, null);
               this.cartInterceptPlan = null;
               RotationProfile rotationProfile2 = RotationProfile.createRotationProfile().withMaxRotationSpeed(this.computeDouble());
               setRotationProfile(
                  this,
                  rotationProfile2.computeRotationProfile10(1.0)
                     .withSilentAim(this.aimModeSetting.equals("Silent"))
                     .computeRotationProfile7(true)
                     .computeRotationProfile4(0.0)
                     .computeRotationProfile3(0.0)
                     .computeRotationProfile9(0L)
               );
               getInstaCartCycle(this).updateState4(this.getCurrentTick22(), intValue != 0);
               this.updateStateForInstaCartPlan(instaCartPlan, list2, 0);
               this.updateStateForList(list2);
            }
         }
      }
   }

   public static void setIntState(InstaCartModule instaCartModule, int intState5) {
      instaCartModule.intState = intState5;
   }

   @EventHandler
   private void onBeforeMovement(MovementSendEvent.Before before) {
      long currentTick22 = this.getCurrentTick22();
      if (getInstaCartCycle(this).checkCondition3() && this.checkCondition2() && getInstaCartCycle(this).checkCondition2(currentTick22)) {
         if (this.checkCondition() && RotationManager.computeVec3d(this) != null) {
            InstaCartState instaCartState4 = this.instaCartCycle.getInstaCartState4();
            if (instaCartState4 == InstaCartState.RAIL) {
               if (this.booleanState3) {
                  return;
               }
            } else {
               ThreadLocalRandom.current().nextInt(16);
            }

            if (instaCartState4 == InstaCartState.RAIL) {
               int intValue = ProjectileAimPlanner.computeIntForWorld(MinecraftClientAccess44.getWorld(mc), getBlockPos2(this));
               class_1792 item2;
               if (intValue < 0) {
                  ThreadLocalRandom.current().nextInt(16);
                  item2 = null;
               } else {
                  item2 = mc.field_1724.method_31548().method_5438(intValue).method_7909();
               }

               setItem(this, item2);
               if (getItem(this) == null) {
                  this.updateState5("missing rail");
                  return;
               }
            }

            class_3965 blockHitResult = this.computeBlockHitResultForInstaCartState(instaCartState4);
            if (blockHitResult == null) {
               return;
            }

            class_1792 item22;
            if (instaCartState4 == InstaCartState.COVER) {
               item22 = getCoverPlacementPlan(this).getItem2();
            } else {
               item22 = instaCartState4 == InstaCartState.CART ? MinecraftClientAccess44.getTNT_MINECART() : this.item;
            }

            class_1792 item222 = item22;
            int intState5 = this.computeIntForItem(item222);
            if (intState5 < 0) {
               String string = String.valueOf(item222);
               this.updateState5("missing " + string);
               return;
            }

            if (mc.field_1724.method_6115()) {
               return;
            }

            if (InventoryUtils.computeInt() != intState5) {
               if (!CombatTickBudget.checkCondition2()) {
                  return;
               }

               InventoryUtils.updateState3(intState5);
               ((ClientPlayerInteractionManagerMixin.ClientPlayerInteractionManagerAccessor)mc.field_1761).mochi$syncSelectedSlot();
               CombatTickBudget.setBooleanState222();
               this.booleanState2 = true;
            }

            setIntState(this, intState5);
            this.instaCartCycle.updateState2(currentTick22);
            ActionSchedulers.schedule2(
               this, () -> this.updateStateForInstaCartState2(instaCartState4, item222, currentTick22), () -> this.updateState3(currentTick22)
            );
            return;
         }

         this.updateState5("rotation lost");
      }
   }

   private class_243 getVec3d() {
      return this.vec3d;
   }

   public static class_1792 getItem(InstaCartModule instaCartModule) {
      return instaCartModule.item;
   }

   private List computeList() {
      ArrayList arrayList = new ArrayList();
      HashSet hashSet = new HashSet();
      int intValue = 0;
      ThreadLocalRandom.current().nextInt(4);

      do {
         ThreadLocalRandom.current().nextInt(6);
         class_1799 stack = mc.field_1724.method_31548().method_5438(intValue);
         if (CartCoverPlanner.testItemStack(stack) && hashSet.add(stack.method_7909())) {
            arrayList.add(stack);
         }
      } while (++intValue < 9);

      return arrayList;
   }

   private Predicate computePredicate() {
      class_2338 blockPos22 = this.blockPos2;
      return objectValue -> testBlockPos(blockPos22, (class_1297)objectValue);
   }

   public static void setIntState2(InstaCartModule instaCartModule, int intState22) {
      instaCartModule.intState2 = intState22;
   }

   @EventHandler
   private void onPacket(PacketEvent packetEvent) {
      if (packetEvent.getOrder() == TransferOrder.RECEIVE && packetEvent.getPacket() instanceof class_2604 packet2) {
         class_1299 entityType = packet2.method_11169();
         if (entityType == class_1299.field_6122 || entityType == class_1299.field_6135) {
            if (this.projectileStateQueue.size() < 32) {
               getProjectileStateQueue(this)
                  .add(
                     new ProjectileState(
                        packet2.method_11167(),
                        packet2.method_11166(),
                        new class_243(packet2.method_11175(), packet2.method_11174(), packet2.method_11176()),
                        packet2.method_73084()
                     )
                  );
            }
         }
      }
   }

   @EventHandler(priority = -100)
   private void onTick(TickEvent tickEvent) {
      if (this.instaCartCycle.getInstaCartState4() == InstaCartState.IDLE) {
         getProjectileStateQueue(this).clear();
         this.updateState2();
      } else {
         if (this.checkCondition2()) {
            if (mc.field_1724.method_5805()) {
               if (getInstaCartCycle(this).getInstaCartState4() == InstaCartState.TAKEBACK) {
                  this.updateState4();
                  if (RotationManager.computeVec3d(this) == null && !getBooleanState2(this)) {
                     this.updateState(false);
                  }

                  return;
               }

               long currentTick22 = this.getCurrentTick22();
               if (!this.instaCartCycle.checkCondition4(currentTick22)) {
                  this.updateState5(this.instaCartCycle.getInstaCartState4() == InstaCartState.HOLD ? "done" : "use did not complete");
                  return;
               }

               if (this.instaCartCycle.getInstaCartState4() == InstaCartState.HOLD) {
                  return;
               }

               if (this.checkCondition() && InventoryUtils.computeInt() == this.intState && !mc.field_1724.method_6115()) {
                  this.updateState6();
                  String string22 = this.computeString();
                  if (string22 != null) {
                     this.updateState5(string22);
                     return;
                  }

                  int intValue = this.instaCartCycle.max(currentTick22);
                  List list = ProjectileAimPlanner.computeListForWorld2(
                     mc.field_1687, this.clientPlayerEntity, getProjectileLaunch(this), this.computePredicate(), intValue
                  );
                  if (!list.isEmpty() && list.get(0) != null) {
                     class_638 world9 = MinecraftClientAccess44.getWorld(mc);
                     List list2 = ProjectileAimPlanner.computeListForWorld3(world9, mc.field_1724, 82, this.yaw);

                     string22 = switch (getIntArray2()[getInstaCartCycle(this).getInstaCartState4().ordinal()]) {
                        case 1 -> this.computeStringForList3(list, list2, intValue);
                        case 2 -> this.computeStringForList(list, list2, intValue);
                        case 3 -> this.computeStringForList2(list, list2, intValue);
                        default -> null;
                     };
                     if (string22 != null) {
                        ThreadLocalRandom.current().nextInt(12);
                        this.updateState5(string22);
                        return;
                     }

                     this.updateStateForList(list2);
                     return;
                  }

                  this.updateState5("arrow no longer reaches a block");
                  return;
               }

               this.updateState5("interrupted");
               return;
            }
         } else {
            ThreadLocalRandom.current().nextInt(17);
         }

         this.updateState(true);
      }
   }

   private class_3965 computeBlockHitResultForInstaCartState(InstaCartState instaCartState) {
      return switch (getIntArray2()[instaCartState.ordinal()]) {
         case 1 -> this.computeBlockHitResult3();
         case 2 -> this.computeBlockHitResult();
         case 3 -> this.computeBlockHitResult2();
         default -> null;
      };
   }

   private double computeDouble() {
      return RotationSpeedScale.toPercentage(this.doubleSetting.getValue()) * 21.6;
   }

   public static void setClientWorld(InstaCartModule instaCartModule, class_638 clientWorld2) {
      instaCartModule.clientWorld = clientWorld2;
   }
}
