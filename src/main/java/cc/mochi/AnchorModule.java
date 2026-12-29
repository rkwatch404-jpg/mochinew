package cc.mochi262;

import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.mixin.MinecraftClientAccessor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_4969;

public abstract class AnchorModule extends Module {
   private static final List<AnchorModule> anchorModuleList = new CopyOnWriteArrayList<>();
   private final Map<class_2338, Long> longByBlockPos;
   protected int intState;
   protected final DoubleSetting fillDelayMsSetting;
   protected final DoubleSetting explodeDelayMsSetting;
   private final Set<class_2338> blockPosSet;
   protected int selectedSlot;
   protected long timestampMillis;
   public static boolean booleanState = false;
   protected class_2338 blockPos;
   protected final BooleanSetting swapBackSetting;
   protected final BooleanSetting onlyOwnAnchorsSetting;
   protected class_243 vec3d;
   protected int counter;
   protected final BooleanSetting useTotemSetting = new BooleanSetting("Use Totem", true);
   protected int counter2;
   protected int intState2;
   protected class_2338 blockPos2;

   private void updateState() {
      if (!(this.computeLong() < getFillDelayMsSetting(this).getValue())) {
         class_3965 blockHitResult = this.computeBlockHitResult();
         if (blockHitResult != null) {
            int intState22 = this.computeIntForItem(MinecraftClientAccess23.getGLOWSTONE());
            if (intState22 != -1) {
               this.updateState3(intState22);
               if (this.checkCondition()) {
                  this.timestampMillis = System.currentTimeMillis();
               }
            }
         }
      }
   }

   protected abstract boolean isSilentAimEnabled();

   public static List<AnchorModule> getAnchorModuleList() {
      return anchorModuleList;
   }

   private class_243 getVec3d() {
      return this.vec3d;
   }

   protected void updateState2() {
      if (MinecraftClientAccess23.getPlayer(mc) != null) {
         if (this.selectedSlot != -1 && MinecraftClientAccess23.getPlayer(mc).method_31548().method_67532() == getIntState22(this)) {
            MinecraftClientAccess23.getPlayer(mc).method_31548().method_61496(this.selectedSlot);
         }
      } else {
         ThreadLocalRandom.current().nextInt(13);
      }

      setSelectedSlot(this, -1);
      this.intState2 = -1;
   }

   protected void updateState3(int intState22) {
      if (mc.field_1724 != null && intState22 >= 0 && intState22 < 9) {
         mc.field_1724.method_31548().method_61496(intState22);
         setIntState2(this, intState22);
      }
   }

   public static class_2338 getBlockPos2(AnchorModule anchorModule) {
      return anchorModule.blockPos2;
   }

   protected class_2350 computeDirection() {
      double doubleValue = MinecraftClientAccess23.getPlayer(mc).method_23317() - (this.blockPos2.method_10263() + 0.5);
      double doubleValue2 = mc.field_1724.method_23321() - (getBlockPos2(this).method_10260() + 0.5);
      if (Math.abs(doubleValue) > Math.abs(doubleValue2)) {
         return doubleValue > 0.0 ? class_2350.field_11034 : class_2350.field_11039;
      } else {
         return doubleValue2 > 0.0 ? MinecraftClientAccess23.getSOUTH() : class_2350.field_11043;
      }
   }

   public static int getSelectedSlot(AnchorModule anchorModule) {
      return anchorModule.selectedSlot;
   }

   public static int getCounter2(AnchorModule anchorModule) {
      return anchorModule.counter2;
   }

   protected void updateStateForBlockPos(class_2338 blockPos22) {
      this.blockPos2 = blockPos22;
      int selectedSlot2 = getSelectedSlot(this);
      if (selectedSlot2 == -1 && MinecraftClientAccess23.getPlayer(mc) != null) {
         this.selectedSlot = MinecraftClientAccess23.getPlayer(mc).method_31548().method_67532();
      }

      this.timestampMillis = 0L;
      setCounter2(this, 0);
      this.updateStateForBlockPos2(blockPos22);
   }

   private int computeInt() {
      if (MinecraftClientAccess23.getPlayer(mc) == null) {
         return -1;
      }

      int intValue = 0;

      do {
         class_1799 stack = MinecraftClientAccess23.getPlayer(mc).method_31548().method_5438(intValue);
         if (stack.method_31573(class_3489.field_42611) || stack.method_31573(class_3489.field_42612)) {
            return intValue;
         }
      } while (++intValue < 9);

      return this.selectedSlot != -1 ? this.selectedSlot : mc.field_1724.method_31548().method_67532();
   }

   protected class_243 computeVec3dForBlockPos(class_2338 blockPos3, class_2350 direction) {
      double doubleValue = blockPos3.method_10263() + 0.5;
      double doubleValue2 = direction.method_10148();
      doubleValue += doubleValue2 * 0.49;
      doubleValue2 = blockPos3.method_10264();
      doubleValue2 += 0.5;
      double offsetY = direction.method_10164();
      doubleValue2 += offsetY * 0.49;
      double doubleValue3 = blockPos3.method_10260() + 0.5;
      double offsetZ = direction.method_10165();
      return new class_243(doubleValue, doubleValue2, doubleValue3 + offsetZ * 0.49);
   }

   public static BooleanSetting getUseTotemSetting(AnchorModule anchorModule) {
      return anchorModule.useTotemSetting;
   }

   protected abstract double computeDouble();

   public void updateStateForBlockHitResult(class_3965 blockHitResult) {
      if (!MinecraftClientAccess23.getBooleanState() && MinecraftClientAccess23.getPlayer(mc) != null) {
         if (mc.field_1687 != null) {
            class_2338 blockPos3 = blockHitResult.method_17777();
            this.longByBlockPos.remove(blockPos3);
            if (mc.field_1687.method_8320(blockPos3).method_27852(MinecraftClientAccess23.getRESPAWN_ANCHOR())) {
               getBlockPosSet(this).add(blockPos3);
               if (getBlockPos2(this) == null) {
                  this.updateStateForBlockPos(blockPos3);
               }

               return;
            }

            if (mc.field_1724.method_6047().method_7909() == class_1802.field_23141) {
               class_2680 blockState = mc.field_1687.method_8320(blockPos3);
               class_2338 blockPos32;
               if (blockState.method_45474()) {
                  blockPos32 = blockPos3;
               } else {
                  blockPos32 = blockPos3.method_10093(blockHitResult.method_17780());
               }

               class_2338 blockPos5 = blockPos32;
               this.longByBlockPos.remove(blockPos5);
               getBlockPosSet(this).add(blockPos5);
               this.blockPos = blockPos5;
               this.counter = 0;
            }

            return;
         }

         ThreadLocalRandom.current().nextInt(9);
      }
   }

   protected AnchorModule(String name, String description, double doubleValue) {
      super(name, description, ModuleCategory.COMBAT);
      this.onlyOwnAnchorsSetting = new BooleanSetting("Only Own Anchors", true);
      this.swapBackSetting = new BooleanSetting("Swap Back", true);
      this.blockPos2 = null;
      this.blockPos = null;
      this.counter = 0;
      this.timestampMillis = 0L;
      this.counter2 = 0;
      this.selectedSlot = -1;
      this.vec3d = null;
      this.intState2 = -1;
      this.intState = 0;
      this.blockPosSet = new HashSet<>();
      this.longByBlockPos = new HashMap<>();
      this.fillDelayMsSetting = new DoubleSetting("Fill Delay (ms)", 0.0, 500.0, doubleValue, 1.0);
      this.explodeDelayMsSetting = new DoubleSetting("Explode Delay (ms)", 0.0, 500.0, doubleValue, 1.0);
      Setting[] settingArray = new Setting[]{
         this.useTotemSetting, this.fillDelayMsSetting, this.explodeDelayMsSetting, this.onlyOwnAnchorsSetting, this.swapBackSetting
      };
      this.addSettings(settingArray);
      anchorModuleList.add(this);
   }

   @Override
   public void onEnable() {
      this.updateState11();
      this.updateState5();
   }

   protected void updateState4() {
      if (this.swapBackSetting.isOn()) {
         this.updateState2();
      }

      if (getBlockPos2(this) != null) {
         this.updateStateForBlockPos3(this.blockPos2);
      }

      this.updateState9();
      this.updateState5();
      setIntState(this, this.computeInt2());
   }

   public static float computeFloat() {
      return RotationManager.computeFloat2();
   }

   public static class_239 computeHitResult() {
      return BlockInteractUtils.computeHitResult3(computeFloat(), computeFloat4());
   }

   protected boolean checkCondition() {
      return this.testBlockPos(null, null);
   }

   public static class_243 getVec3d2(AnchorModule anchorModule) {
      return anchorModule.vec3d;
   }

   protected void updateState5() {
      this.blockPos2 = null;
      this.blockPos = null;
      setCounter(this, 0);
      this.selectedSlot = -1;
      this.timestampMillis = 0L;
      this.counter2 = 0;
      this.vec3d = null;
      setIntState2(this, -1);
      setIntState(this, 0);
      this.updateState10();
   }

   protected void updateStateForBlockPos2(class_2338 blockPos3) {
   }

   public static long getTimestampMillis(AnchorModule anchorModule) {
      return anchorModule.timestampMillis;
   }

   public static void setIntState2(AnchorModule anchorModule, int intState22) {
      anchorModule.intState2 = intState22;
   }

   public static DoubleSetting getFillDelayMsSetting(AnchorModule anchorModule) {
      return anchorModule.fillDelayMsSetting;
   }

   public static void setCounter2(AnchorModule anchorModule, int counter22) {
      anchorModule.counter2 = counter22;
   }

   public static Set<class_2338> getBlockPosSet(AnchorModule anchorModule) {
      return anchorModule.blockPosSet;
   }

   public static int getIntState(AnchorModule anchorModule) {
      return anchorModule.intState;
   }

   protected RotationProfile computeRotationProfile() {
      RotationProfile rotationProfile = RotationProfile.createRotationProfile().withMaxRotationSpeed(this.computeDouble() * 60.0);
      return rotationProfile.computeRotationProfile10(0.5).withSilentAim(this.isSilentAimEnabled());
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      ThreadLocalRandom.current().nextInt(9);
      if (worldChangeEvent.getWorld() != mc.field_1687) {
         this.onDisable();
      }
   }

   public static void setIntState(AnchorModule anchorModule, int intState3) {
      anchorModule.intState = intState3;
   }

   protected float computeFloat2() {
      if (this.isAimEnabled()) {
         ThreadLocalRandom.current().nextInt(6);
         if (this.isSilentAimEnabled() || RotationManager.checkCondition4()) {
            return RotationManager.computeFloat7();
         }
      }

      float pitch;
      if (mc.field_1724 != null) {
         pitch = mc.field_1724.method_36455();
      } else {
         ThreadLocalRandom.current().nextInt(12);
         pitch = 0.0F;
      }

      return pitch;
   }

   protected void updateState6() {
   }

   public static boolean checkCondition2() {
      for (AnchorModule anchorModule : getAnchorModuleList()) {
         if (anchorModule.isEnabled()
            && (
               anchorModule.blockPos2 != null
                  || anchorModule.blockPos != null
                  || anchorModule.checkCondition5()
                  || getIntState(anchorModule) > 0
                  || RotationManager.computeVec3d(anchorModule) != null
            )) {
            return true;
         }
      }

      return false;
   }

   protected float computeFloat3() {
      if (this.isAimEnabled()) {
         if (this.isSilentAimEnabled() || RotationManager.checkCondition4()) {
            return RotationManager.computeFloat2();
         }

         ThreadLocalRandom.current().nextInt(8);
      }

      float yaw;
      if (MinecraftClientAccess23.getPlayer(mc) != null) {
         yaw = mc.field_1724.method_36454();
      } else {
         ThreadLocalRandom.current().nextInt(7);
         yaw = 0.0F;
      }

      return yaw;
   }

   @Override
   public void onDisable() {
      this.updateState2();
      this.updateState11();
      this.updateState5();
      this.blockPosSet.clear();
      this.longByBlockPos.clear();
   }

   protected int computeIntForItem(class_1792 item) {
      int intValue = 0;

      while (mc.field_1724.method_31548().method_5438(intValue).method_7909() != item) {
         if (++intValue >= 9) {
            ThreadLocalRandom.current().nextInt(16);
            return -1;
         }
      }

      return intValue;
   }

   private class_243 getVec3d3() {
      return this.vec3d;
   }

   public static float computeFloat4() {
      return RotationManager.computeFloat7();
   }

   private boolean testBlockPos(class_2338 blockPos3, class_3965 blockHitResult) {
      if (MinecraftClientAccess23.getPlayer(mc) == null) {
         return false;
      }

      if (this.isAimEnabled() && RotationManager.computeVec3d(this) == null) {
         return false;
      }

      class_239 crosshairTarget = MinecraftClientAccess23.getCrosshairTarget(mc);

      label116: {
         label115: {
            label123: {
               Throwable throwable;
               label124: {
                  class_239 hitResult;
                  try {
                     booleanState = true;
                     hitResult = BlockInteractUtils.computeHitResult3(
                        MinecraftClientAccess23.getPlayer(mc).method_36454(), MinecraftClientAccess23.getPlayer(mc).method_36455()
                     );
                     if (!(hitResult instanceof class_3965)) {
                        break label123;
                     }
                  } catch (Throwable failure) {
                     throwable = failure;
                     break label124;
                  }

                  class_3965 hitResult2;
                  try {
                     hitResult2 = (class_3965)hitResult;
                  } catch (Throwable failure2) {
                     throwable = failure2;
                     break label124;
                  }

                  label125: {
                     label126: {
                        label127: {
                           try {
                              if (blockPos3 == null) {
                                 break label127;
                              }
                           } catch (Throwable failure3) {
                              throwable = failure3;
                              break label124;
                           }

                           try {
                              if (!blockPos3.equals(BlockInteractUtils.computeBlockPosForBlockHitResult(hitResult2))) {
                                 break label116;
                              }
                           } catch (Throwable failure4) {
                              throwable = failure4;
                              break label124;
                           }

                           try {
                              if (blockHitResult == null) {
                                 break label116;
                              }
                           } catch (Throwable failure5) {
                              throwable = failure5;
                              break label124;
                           }

                           try {
                              if (!hitResult2.method_17777().equals(blockHitResult.method_17777())) {
                                 break label125;
                              }
                           } catch (Throwable failure6) {
                              throwable = failure6;
                              break label124;
                           }

                           try {
                              if (hitResult2.method_17780() != blockHitResult.method_17780()) {
                                 break label116;
                              }
                              break label126;
                           } catch (Throwable failure7) {
                              throwable = failure7;
                              break label124;
                           }
                        }

                        try {
                           if (getBlockPos2(this) == null) {
                              break label115;
                           }
                        } catch (Throwable failure8) {
                           throwable = failure8;
                           break label124;
                        }

                        try {
                           if (!this.blockPos2.equals(hitResult2.method_17777())) {
                              break label115;
                           }
                        } catch (Throwable failure9) {
                           throwable = failure9;
                           break label124;
                        }
                     }

                     try {
                        ((MinecraftClientAccessor)mc).setCrosshairTarget(hitResult2);
                        ((MinecraftClientAccessor)mc).invokeDoItemUse();
                     } catch (Throwable failure10) {
                        throwable = failure10;
                        break label124;
                     }

                     booleanState = false;
                     ((MinecraftClientAccessor)mc).setCrosshairTarget(crosshairTarget);
                     return true;
                  }

                  ThreadLocalRandom.current().nextInt(8);
                  break label116;
               }

               Throwable throwable2;
               while (true) {
                  try {
                     throwable2 = throwable;
                     break;
                  } catch (Throwable failure11) {
                     throwable = failure11;
                  }
               }

               MinecraftClientAccess23.setBooleanState(false);
               ((MinecraftClientAccessor)mc).setCrosshairTarget(crosshairTarget);
               throw UncheckedExceptions.rethrow(throwable2);
            }

            MinecraftClientAccess23.setBooleanState(false);
            ((MinecraftClientAccessor)mc).setCrosshairTarget(crosshairTarget);
            return false;
         }

         booleanState = false;
         ((MinecraftClientAccessor)mc).setCrosshairTarget(crosshairTarget);
         return false;
      }

      booleanState = false;
      ((MinecraftClientAccessor)mc).setCrosshairTarget(crosshairTarget);
      return false;
   }

   protected class_243 computeVec3dForBlockPos2(class_2338 blockPos3) {
      double doubleValue = blockPos3.method_10263() + 0.5;
      double doubleValue2 = blockPos3.method_10264() + 0.5;
      double z = blockPos3.method_10260();
      return new class_243(doubleValue, doubleValue2, z + 0.5);
   }

   public static class_2338 getBlockPos(AnchorModule anchorModule) {
      return anchorModule.blockPos;
   }

   protected boolean checkCondition3() {
      return true;
   }

   public static void setCounter(AnchorModule anchorModule, int counter3) {
      anchorModule.counter = counter3;
   }

   protected boolean checkCondition4() {
      return false;
   }

   public static void setSelectedSlot(AnchorModule anchorModule, int selectedSlot2) {
      anchorModule.selectedSlot = selectedSlot2;
   }

   protected AnchorModule(String name, String description) {
      this(name, description, 50.0);
   }

   protected class_3965 computeBlockHitResult() {
      class_3965 blockHitResult;
      if (this.blockPos2 == null) {
         ThreadLocalRandom.current().nextInt(6);
         blockHitResult = null;
      } else {
         ThreadLocalRandom.current().nextInt(5);
         blockHitResult = BlockInteractUtils.computeBlockHitResultForBlockPos3(getBlockPos2(this));
      }

      return blockHitResult;
   }

   protected boolean testBlockPos2(class_2338 blockPos3, class_3965 blockHitResult) {
      return this.testBlockPos(blockPos3, blockHitResult);
   }

   protected boolean checkCondition5() {
      return false;
   }

   protected int computeInt2() {
      return 10;
   }

   protected long computeLong() {
      return System.currentTimeMillis() - getTimestampMillis(this);
   }

   protected class_2338 computeBlockPosForBlockHitResult(class_3965 blockHitResult) {
      if (blockHitResult == null) {
         ThreadLocalRandom.current().nextInt(10);
         return null;
      }

      class_2338 blockPos3 = blockHitResult.method_17777();
      if (!mc.field_1687.method_8320(blockPos3).method_27852(MinecraftClientAccess23.getRESPAWN_ANCHOR())) {
         return null;
      }

      Long objectValue = this.longByBlockPos.get(blockPos3);
      if (objectValue != null) {
         if (System.currentTimeMillis() < objectValue) {
            return null;
         }

         this.longByBlockPos.remove(blockPos3);
      }

      return this.onlyOwnAnchorsSetting.isOn() && !getBlockPosSet(this).contains(blockPos3) ? null : blockPos3;
   }

   protected void updateState7() {
      ThreadLocalRandom.current().nextInt(7);
      if (this.isAimEnabled() && getBlockPos2(this) != null) {
         class_243 vec3d2 = this.computeVec3d();
         this.vec3d = vec3d2;
         RotationManager.updateStateForActionPriority(this, ActionPriority.HIGH, () -> this.getVec3d(), this.computeRotationProfile());
      } else {
         this.vec3d = null;
         RotationManager.updateState(this);
      }
   }

   private void updateState8() {
      double doubleValue = Math.max(50.0, getExplodeDelayMsSetting(this).getValue());
      if (!(this.computeLong() < doubleValue)) {
         class_3965 blockHitResult = this.computeBlockHitResult();
         if (blockHitResult != null) {
            int intState22 = this.computeInt3();
            if (intState22 != -1) {
               this.updateState3(intState22);
               if (this.checkCondition()) {
                  this.counter2++;
                  this.timestampMillis = System.currentTimeMillis();
               }
            }
         }
      }
   }

   public static boolean checkCondition6() {
      Iterator iterator = anchorModuleList.iterator();

      while (true) {
         if (!iterator.hasNext()) {
            ThreadLocalRandom.current().nextInt(8);
            return false;
         }

         AnchorModule anchorModule = (AnchorModule)iterator.next();
         if (anchorModule.isEnabled()) {
            if (anchorModule.isSilentAimEnabled()) {
               if (getBlockPos2(anchorModule) != null) {
                  break;
               }

               ThreadLocalRandom.current().nextInt(8);
               if (getVec3d2(anchorModule) != null) {
                  break;
               }
            }

            if (RotationManager.checkCondition4()) {
               break;
            }
         } else {
            ThreadLocalRandom.current().nextInt(7);
         }
      }

      return true;
   }

   @EventHandler
   private void onTickEvent(TickEvent tickEvent) {
      if (getIntState(this) > 0) {
         this.intState--;
      }

      if (MinecraftClientAccess23.getPlayer(mc) != null && MinecraftClientAccess23.getWorld(mc) != null && !MinecraftClientAccess23.getPlayer(mc).method_6115()
         )
       {
         if (!this.checkCondition4()) {
            int counter22 = getCounter2(this);
            if (counter22 >= 1) {
               if (this.swapBackSetting.isOn()) {
                  this.updateState2();
               }

               if (getBlockPos2(this) != null) {
                  this.updateStateForBlockPos3(this.blockPos2);
               }

               this.updateState9();
               this.updateState5();
               setIntState(this, this.computeInt2());
               return;
            }
         }

         if (this.intState <= 0 && (!this.checkCondition3() || !RotationManager.checkCondition())) {
            if (getBlockPos2(this) == null) {
               if (this.blockPos != null) {
                  int counter3 = this.counter++;
                  if (counter3 < 10) {
                     if (MinecraftClientAccess23.getWorld(mc).method_8320(getBlockPos(this)).method_27852(class_2246.field_23152)) {
                        ThreadLocalRandom.current().nextInt(5);
                        this.updateStateForBlockPos(this.blockPos);
                        this.blockPos = null;
                     }
                  } else {
                     this.blockPos = null;
                  }
               }

               if (this.blockPos2 == null) {
                  class_2338 blockPos22 = this.computeBlockPosForBlockHitResult(InteractionActions.computeBlockHitResultForMinecraftClient(mc));
                  if (blockPos22 == null) {
                     this.updateState11();
                     return;
                  }

                  this.updateStateForBlockPos(blockPos22);
               }
            }

            if (!mc.field_1687.method_8320(this.blockPos2).method_27852(MinecraftClientAccess23.getRESPAWN_ANCHOR())) {
               this.updateState4();
               return;
            }

            if (this.checkCondition4()) {
               this.updateState6();
               return;
            }

            this.updateState7();
            if (this.isAimEnabled() && RotationManager.computeVec3d(this) == null) {
               return;
            }

            int intValue = (Integer)MinecraftClientAccess23.getWorld(mc).method_8320(this.blockPos2).method_11654(class_4969.field_23153);
            if (intValue <= 0) {
               this.updateState();
            } else {
               this.updateState8();
            }

            return;
         }
      }
   }

   public static DoubleSetting getExplodeDelayMsSetting(AnchorModule anchorModule) {
      return anchorModule.explodeDelayMsSetting;
   }

   protected class_243 computeVec3d() {
      class_243 eyePos = MinecraftClientAccess23.getPlayer(mc).method_33571();
      class_2350 up = class_2350.field_11036;
      class_243 vec3d2 = this.computeVec3dForBlockPos(this.blockPos2, up);
      return eyePos.method_1025(vec3d2) <= 18.0625 ? vec3d2 : this.computeVec3dForBlockPos(getBlockPos2(this), this.computeDirection());
   }

   protected void updateState9() {
      this.vec3d = null;
      RotationManager.updateState9(this);
   }

   protected void updateStateForBlockPos3(class_2338 blockPos3) {
      if (blockPos3 != null) {
         Map longByBlockPos2 = this.longByBlockPos;
         long longValue = System.currentTimeMillis();
         longByBlockPos2.put(blockPos3, longValue + 2500L);
         this.blockPosSet.remove(blockPos3);
      }
   }

   protected void updateState10() {
   }

   protected abstract boolean isAimEnabled();

   protected class_3965 computeBlockHitResultForBlockPos(class_2338 blockPos3, class_2350 direction) {
      double doubleValue = blockPos3.method_10263() + 0.5 + direction.method_10148() * 0.49;
      double doubleValue2 = blockPos3.method_10264() + 0.5 + direction.method_10164() * 0.49;
      double doubleValue3 = blockPos3.method_10260() + 0.5;
      double offsetZ = direction.method_10165();
      class_243 vec3d2 = new class_243(doubleValue, doubleValue2, doubleValue3 + offsetZ * 0.49);
      return new class_3965(vec3d2, direction, blockPos3, false);
   }

   protected int computeInt3() {
      int intValue = getUseTotemSetting(this).isOn() ? this.computeIntForItem(MinecraftClientAccess23.getTOTEM_OF_UNDYING()) : -1;
      ThreadLocalRandom.current().nextInt(15);
      int intValue2 = intValue;
      if (intValue2 != -1) {
         return intValue2;
      }

      int intValue3 = this.computeIntForItem(class_1802.field_23141);
      if (intValue3 != -1) {
         ThreadLocalRandom.current().nextInt(5);
         return intValue3;
      }

      int intValue4 = this.computeInt();
      if (intValue4 != -1
         && MinecraftClientAccess23.getPlayer(mc) != null
         && MinecraftClientAccess23.getPlayer(mc).method_31548().method_5438(intValue4).method_7909() != MinecraftClientAccess23.getGLOWSTONE()) {
         return intValue4;
      }

      if (mc.field_1724 != null) {
         int intValue5 = 0;

         do {
            if (MinecraftClientAccess23.getPlayer(mc).method_31548().method_5438(intValue5).method_7909() != MinecraftClientAccess23.getGLOWSTONE()) {
               return intValue5;
            }
         } while (++intValue5 < 9);
      }

      return -1;
   }

   protected void updateStateForVec3d(class_243 vec3d2) {
      if (this.isAimEnabled()) {
         if (vec3d2 != null) {
            RotationManager.updateStateForActionPriority(this, ActionPriority.HIGH, () -> this.getVec3d3(), this.computeRotationProfile());
            RotationManager.updateState2(1.0F);
            return;
         }
      } else {
         ThreadLocalRandom.current().nextInt(6);
      }

      ThreadLocalRandom.current().nextInt(13);
   }

   protected void updateState11() {
      this.vec3d = null;
      RotationManager.updateState(this);
   }

   public static int getIntState22(AnchorModule anchorModule) {
      return anchorModule.intState2;
   }
}
