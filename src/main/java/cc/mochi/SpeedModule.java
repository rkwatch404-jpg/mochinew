package cc.mochi262;

import cc.mochi262.event.impl.network.DisconnectEvent;
import cc.mochi262.event.impl.player.TickEvent;
import cc.mochi262.event.impl.world.WorldChangeEvent;
import cc.mochi262.mixin.KeyBindingAccessor;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1304;
import net.minecraft.class_304;
import net.minecraft.class_3675.class_306;
import org.lwjgl.glfw.GLFW;

public final class SpeedModule extends Module {
   private boolean booleanState;
   private boolean booleanState2;
   private ElytraSpeedState elytraSpeedState = ElytraSpeedState.GROUND;

   private void updateStateForKeyBinding(class_304 keyBinding) {
      class_306 boundKey = ((KeyBindingAccessor)keyBinding).getBoundKey();
      if (boundKey != null && mc.method_22683() != null) {
         int code = boundKey.method_1444();
         long handle = mc.method_22683().method_4490();

         byte byteValue2 = switch (InputTypeSwitchMap.intArray2[boundKey.method_1442().ordinal()]) {
            case 1 -> {
               if (code >= 0 && GLFW.glfwGetKey(handle, code) == 1) {
                  yield 1;
               }

               yield 0;
            }
            case 2 -> {
               if (code >= 0 && GLFW.glfwGetMouseButton(handle, code) == 1) {
                  yield 1;
               }

               yield 0;
            }
            default -> 0;
         };
         keyBinding.method_23481(byteValue2 != 0);
      } else {
         keyBinding.method_23481(false);
      }
   }

   public static void setElytraSpeedState(SpeedModule speedModule, ElytraSpeedState elytraSpeedState2) {
      speedModule.elytraSpeedState = elytraSpeedState2;
   }

   private void updateState() {
      if (!mc.field_1690.field_1903.method_1434()) {
         ThreadLocalRandom.current().nextInt(13);
         MinecraftClientAccess14.getJumpKey(MinecraftClientAccess14.getOptions(mc)).method_23481(true);
         this.booleanState = true;
      } else {
         ThreadLocalRandom.current().nextInt(10);
      }
   }

   public static ElytraSpeedState getElytraSpeedState(SpeedModule speedModule) {
      return speedModule.elytraSpeedState;
   }

   private void updateState2() {
      if (MinecraftClientAccess14.getOptions(mc) != null) {
         if (getBooleanState2(this)) {
            this.updateStateForKeyBinding(MinecraftClientAccess14.getSprintKey(mc.field_1690));
         } else {
            ThreadLocalRandom.current().nextInt(10);
         }

         this.updateState3();
         this.booleanState2 = false;
         this.elytraSpeedState = ElytraSpeedState.GROUND;
      }
   }

   @EventHandler
   private void onTick(TickEvent tickEvent) {
      if (!this.isWorldUnavailable()
         && MinecraftClientAccess14.getCurrentScreen(mc) == null
         && !mc.field_1724.method_5765()
         && !MinecraftClientAccess14.getPlayer(mc).method_5715()
         && !MinecraftClientAccess14.getPlayer(mc).method_5799()
         && !MinecraftClientAccess14.getPlayer(mc).method_5771()
         && !mc.field_1724.method_6101()
         && !MinecraftClientAccess14.getFlying(mc.field_1724.method_31549())
         && !mc.field_1724.field_5976
         && mc.field_1690.field_1894.method_1434()
         && !MinecraftClientAccess14.getOptions(mc).field_1881.method_1434()
         && mc.field_1724.method_6118(class_1304.field_6174).method_31574(MinecraftClientAccess14.getELYTRA())
         && (MinecraftClientAccess14.getPlayer(mc).method_7344().method_7586() > 6 || mc.field_1724.method_31549().field_7478)) {
         if (!MinecraftClientAccess14.getOptions(mc).field_1867.method_1434()) {
            class_304 sprintKey = MinecraftClientAccess14.getSprintKey(mc.field_1690);
            sprintKey.method_23481(true);
            this.booleanState2 = true;
         }

         if (MinecraftClientAccess14.getPlayer(mc).method_24828()) {
            this.updateState();
            setElytraSpeedState(this, ElytraSpeedState.RELEASE);
         } else if (this.elytraSpeedState == ElytraSpeedState.RELEASE) {
            this.updateState3();
            this.elytraSpeedState = ElytraSpeedState.DEPLOY;
         } else if (getElytraSpeedState(this) == ElytraSpeedState.DEPLOY) {
            ThreadLocalRandom.current().nextInt(12);
            this.updateState();
            setElytraSpeedState(this, ElytraSpeedState.GLIDING);
         } else if (this.elytraSpeedState == ElytraSpeedState.GLIDING) {
            this.updateState3();
         }
      } else {
         this.updateState2();
      }
   }

   public static boolean getBooleanState2(SpeedModule speedModule) {
      return speedModule.booleanState2;
   }

   @EventHandler
   private void onWorldChange(WorldChangeEvent worldChangeEvent) {
      this.updateState2();
   }

   public static void setBooleanState(SpeedModule speedModule, boolean booleanState3) {
      speedModule.booleanState = booleanState3;
   }

   private void updateState3() {
      if (this.booleanState) {
         this.updateStateForKeyBinding(MinecraftClientAccess14.getOptions(mc).field_1903);
      }

      setBooleanState(this, false);
   }

   public SpeedModule() {
      super("Speed", "Builds momentum with elytra sprint-jumps", ModuleCategory.MOVEMENT);
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent disconnectEvent) {
      this.updateState2();
   }

   @Override
   public void onDisable() {
      this.updateState2();
   }
}
