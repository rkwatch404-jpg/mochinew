package cc.mochi262;

import cc.mochi262.event.impl.player.AttackEvent;
import cc.mochi262.event.impl.render.Render2DEvent;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1068;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_742;
import net.minecraft.class_8685;

public final class TargetHUDModule extends Module implements HudElement {
   private static final FontFace fontFace2 = FontFace.MEDIUM;
   private class_1309 livingEntity;
   private final BooleanSetting blurSetting;
   private static final FontFace fontFace = FontFace.REGULAR;
   private long timestampMillis;
   private final ColorSetting customColorSetting;
   private class_1657 playerEntity;
   private float floatState;
   private static final Color color = new Color(11, 13, 20);
   private final BooleanSetting camoSetting;
   private final BooleanSetting particlesSetting;
   private static final Color color2 = new Color(174, 185, 230);
   private float floatState2;
   private final DoubleSetting particleCountSetting;
   private final ChoiceSetting colorModeSetting = new ChoiceSetting("Color Mode", "Mochi Theme", "Mochi Theme", "Custom");
   private long longState;
   private final DoubleSetting scaleSetting;
   private final BooleanSetting animationsSetting;
   private long timestampMillis2;
   private final DoubleSetting cornerRadiusSetting;
   private final Deque<TargetHudParticle> targetHudParticleDeque;
   private float floatState3;
   private long timestampMillis3;
   private final HudLayout hudLayout;
   private final DoubleSetting transparencySetting;

   public TargetHUDModule() {
      super("Target HUD", "Displays information about the current combat target", -1, ModuleCategory.RENDER);
      this.customColorSetting = new ColorSetting("Custom Color", new Color(255, 105, 151));
      this.scaleSetting = new DoubleSetting("Scale", 0.8, 1.6, 1.0, 0.05);
      this.cornerRadiusSetting = new DoubleSetting("Corner Radius", 2.0, 16.0, 6.0, 1.0);
      this.transparencySetting = new DoubleSetting("Transparency", 0.0, 255.0, 158.0, 5.0);
      this.animationsSetting = new BooleanSetting("Animations", true);
      this.blurSetting = new BooleanSetting("Blur", true);
      this.camoSetting = new BooleanSetting("Camo", false);
      this.particlesSetting = new BooleanSetting("Particles", true);
      this.particleCountSetting = new DoubleSetting("Particle Count", 5.0, 30.0, 14.0, 1.0);
      this.targetHudParticleDeque = new ArrayDeque<>();
      this.floatState3 = -1.0F;
      this.floatState = 1.0F;
      this.hudLayout = new HudLayout(20.0F, 100.0F, 118.0F, 36.0F);
      this.addSettings(
         this.colorModeSetting,
         this.customColorSetting,
         this.scaleSetting,
         this.cornerRadiusSetting,
         this.transparencySetting,
         this.animationsSetting,
         this.blurSetting,
         this.camoSetting,
         this.particlesSetting,
         this.particleCountSetting
      );
      this.customColorSetting.setVisibility(() -> this.equals());
      this.particleCountSetting.setVisibility(() -> this.particlesSetting.getValue());
   }

   private static void fillRoundedRect(float x, float y, float height, float floatValue, Color color3) {
      HudBloomRenderer.fillRoundedRect(x, y, Math.max(height, floatValue), height, height / 2.0F, color3);
   }

   @EventHandler
   private void onRender2D(Render2DEvent render2DEvent) {
      if (!this.isWorldUnavailable() && mc.field_1724 != null && !GlCapabilities.checkCondition2()) {
         boolean booleanValue = HudEditorScreen.checkCondition3();
         if (!booleanValue) {
            this.hudLayout.updateDragging();
         }

         float floatState32 = this.scaleSetting.floatValue();
         if (this.floatState3 < 0.0F) {
            this.scaleSetting.setValue(this.hudLayout.getWidth() / 118.0F);
            this.floatState3 = this.scaleSetting.floatValue();
         } else if (floatState32 != this.floatState3) {
            this.floatState3 = floatState32;
            this.hudLayout.setWidth(118.0F * floatState32);
            this.hudLayout.setHeight(36.0F * floatState32);
         }

         this.updateState4(this.hudLayout.getWidth(), this.hudLayout.getHeight());
         long timestampMillis22 = System.currentTimeMillis();
         float floatValue = this.computeFloat(timestampMillis22);
         class_1657 playerEntity2 = this.computePlayerEntity();
         if (playerEntity2 != null) {
            this.playerEntity = playerEntity2;
            this.timestampMillis2 = timestampMillis22;
         } else if (this.playerEntity != null) {
            long longValue = timestampMillis22 - this.timestampMillis2;
            if (longValue > 1000L || this.playerEntity.method_31481()) {
               this.playerEntity = null;
            }
         }

         Object livingEntity2 = playerEntity2 != null ? playerEntity2 : this.playerEntity;
         boolean booleanValue2 = livingEntity2 != null || booleanValue;
         if (this.animationsSetting.getValue()) {
            this.floatState2 = class_3532.method_15363(this.floatState2 + (booleanValue2 ? floatValue : -floatValue) / 0.18F, 0.0F, 1.0F);
         } else {
            this.floatState2 = booleanValue2 ? 1.0F : 0.0F;
         }

         if (this.floatState2 <= 0.004F) {
            this.targetHudParticleDeque.clear();
         } else {
            if (livingEntity2 != null) {
               this.livingEntity = (class_1309)livingEntity2;
            } else if (!booleanValue) {
               livingEntity2 = this.livingEntity;
            }

            this.updateStateForRender2DEvent(
               render2DEvent,
               ClickGuiModule.computeThemeSnapshot(),
               (class_1309)livingEntity2,
               this.hudLayout.getX(),
               this.hudLayout.getY(),
               this.hudLayout.getWidth(),
               this.hudLayout.getHeight(),
               floatValue,
               timestampMillis22
            );
         }
      }
   }

   private static Color computeColorForColor(Color color3, Color color4, float floatValue) {
      floatValue = class_3532.method_15363(floatValue, 0.0F, 1.0F);
      return new Color(
         Math.round(color3.getRed() + (color4.getRed() - color3.getRed()) * floatValue),
         Math.round(color3.getGreen() + (color4.getGreen() - color3.getGreen()) * floatValue),
         Math.round(color3.getBlue() + (color4.getBlue() - color3.getBlue()) * floatValue)
      );
   }

   @Override
   public float getFloatConstant() {
      return 36.0F;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.targetHudParticleDeque.clear();
      this.playerEntity = null;
      this.livingEntity = null;
      this.floatState2 = 0.0F;
   }

   private void updateStateForRender2DEvent(
      Render2DEvent render2DEvent,
      ThemeSnapshot themeSnapshot,
      class_1309 livingEntity2,
      float x,
      float y,
      float width,
      float height,
      float floatValue,
      long longValue
   ) {
      float floatValue2 = height / 36.0F;
      float opacity = this.floatState2 * this.floatState2 * (3.0F - 2.0F * this.floatState2);
      float radius = Math.min(this.cornerRadiusSetting.floatValue() * floatValue2, height / 2.0F);
      Color color3 = this.computeColorForThemeSnapshot(themeSnapshot);
      float floatValue3 = class_3532.method_15363(1.0F - (float)(longValue - this.timestampMillis) / 380.0F, 0.0F, 1.0F);
      float floatValue4 = livingEntity2 != null ? Math.max(livingEntity2.method_6063(), 1.0F) : 20.0F;
      float floatValue5 = livingEntity2 != null ? Math.max(0.0F, livingEntity2.method_6032()) + livingEntity2.method_6067() : 20.0F;
      float floatValue6 = class_3532.method_15363(floatValue5 / floatValue4, 0.0F, 1.0F);
      this.floatState = this.floatState + (floatValue6 - this.floatState) * LegacyUiTheme.computeFloat2(floatValue, 12.0F);

      try (UiRenderBackend uiRenderBackend = HudBloomRenderer.computeUiRenderBackendForRender2DEvent(render2DEvent)) {
         HudBloomRenderer.pushTransform();
         HudBloomRenderer.translate(0.0F, (1.0F - opacity) * 4.0F * floatValue2);
         HudBloomRenderer.pushOpacity(opacity);
         if (this.blurSetting.getValue() && HudBloomRenderer.checkCondition() && opacity > 0.7F) {
            BlurQualityAccess.checkCondition(x, y, width, height, radius, ClickGuiModule.floatValue2(), ClickGuiModule.getSelected());
         }

         if (this.camoSetting.getValue() && HudBloomRenderer.checkCondition()) {
            CamouflageRenderer.checkCondition6((float)longValue / 1000.0F, ClickGuiModule.computeColorArrayForThemeSnapshot(themeSnapshot));
            HudBloomRenderer.drawCamouflage(x, y, width, height, radius);
         } else {
            HudBloomRenderer.fillRoundedRect(x, y, width, height, radius, LegacyUiTheme.createColor(color, this.transparencySetting.intValue() / 255.0F));
         }

         float floatValue7 = 6.0F * floatValue2;
         float floatValue8 = 24.0F * floatValue2;
         this.updateStateForThemeSnapshot(themeSnapshot, livingEntity2, x + floatValue7, y + floatValue7, floatValue8, color3, floatValue3, floatValue2);
         float x2 = x + 37.0F * floatValue2;
         float width2 = width - 37.0F * floatValue2 - floatValue7 - 1.5F * floatValue2;
         String text = livingEntity2 != null ? livingEntity2.method_5477().getString() : "Target";
         LegacyUiTheme.drawText(
            LegacyUiTheme.computeStringForFontFace(text, 7.4F * floatValue2, fontFace2, width2),
            x2,
            y + 7.0F * floatValue2,
            7.4F * floatValue2,
            LegacyUiTheme.createColor(Color.WHITE, 0.95F),
            fontFace2
         );
         float y2 = y + 16.5F * floatValue2;
         float height2 = 3.0F * floatValue2;
         HudBloomRenderer.fillRoundedRect(x2, y2, width2, height2, height2 / 2.0F, LegacyUiTheme.createColor(Color.WHITE, 0.1F));
         float floatValue9 = width2 * class_3532.method_15363(this.floatState, 0.0F, 1.0F);
         if (floatValue9 > 0.5F) {
            LegacyUiTheme.updateStateForRunnable(0.5F, () -> fillRoundedRect(x2, y2, height2, floatValue9, color3));
         }

         float size = 5.8F * floatValue2;
         Color color4 = LegacyUiTheme.createColor(Color.WHITE, 0.42F);
         LegacyUiTheme.drawText(String.format(Locale.ROOT, "%.1f HP", floatValue5), x2, y + 23.0F * floatValue2, size, color4, fontFace);
         if (livingEntity2 != null && mc.field_1724 != null) {
            LegacyUiTheme.drawText3(
               String.format(Locale.ROOT, "%.1fm", mc.field_1724.method_5739(livingEntity2)), x2 + width2, y + 23.0F * floatValue2, size, color4, fontFace
            );
         }

         if (this.particlesSetting.getValue()) {
            this.updateState2(longValue, floatValue, 1.0F);
         }

         HudBloomRenderer.popOpacity();
         HudBloomRenderer.popTransform();
      }
   }

   @EventHandler
   private void onAttack(AttackEvent attackEvent) {
      if (!this.isWorldUnavailable() && attackEvent.getTarget() instanceof class_1309 var2) {
         this.timestampMillis = System.currentTimeMillis();
         if (this.particlesSetting.getValue() && mc.field_1724 != null && var2 != mc.field_1724) {
            long timestampMillis32 = System.currentTimeMillis();
            if (this.timestampMillis3 != 0L) {
               class_3532.method_15363((float)(timestampMillis32 - this.timestampMillis3) / 1000.0F, 0.0F, 0.05F);
            }

            this.timestampMillis3 = timestampMillis32;
            int intValue = this.particleCountSetting.intValue();
            ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
            ThemeSnapshot themeSnapshot = ClickGuiModule.computeThemeSnapshot();
            Color color3 = this.computeColorForThemeSnapshot2(themeSnapshot);
            float floatValue = 118.0F * this.scaleSetting.floatValue();
            float floatValue2 = 36.0F * this.scaleSetting.floatValue();
            float x = this.hudLayout.getX();
            float y = this.hudLayout.getY();

            for (int intValue2 = 0; intValue2 < intValue; intValue2++) {
               float floatValue3 = x + (0.55F + threadLocalRandom.nextFloat() * 0.45F) * floatValue;
               float floatValue4 = y + floatValue2 * (0.25F + threadLocalRandom.nextFloat() * 0.5F);
               float floatValue5 = (float)(threadLocalRandom.nextDouble() * Math.PI * 2.0);
               float floatValue6 = 40.0F + threadLocalRandom.nextFloat() * 90.0F;
               float floatValue7 = (float)Math.cos(floatValue5) * floatValue6;
               float floatValue8 = (float)Math.sin(floatValue5) * floatValue6 - 30.0F;
               float floatValue9 = 1.5F + threadLocalRandom.nextFloat() * 2.5F;
               Color color4 = threadLocalRandom.nextBoolean()
                  ? computeColorForColor(color3, themeSnapshot.getGradientEnd2(), threadLocalRandom.nextFloat())
                  : computeColorForColor(color3, Color.WHITE, 0.5F * threadLocalRandom.nextFloat());
               this.targetHudParticleDeque
                  .addLast(new TargetHudParticle(floatValue3, floatValue4, floatValue7, floatValue8, floatValue9, color4, timestampMillis32));
            }

            while (this.targetHudParticleDeque.size() > 220) {
               this.targetHudParticleDeque.removeFirst();
            }
         }
      }
   }

   private Color computeColorForThemeSnapshot(ThemeSnapshot themeSnapshot) {
      return this.colorModeSetting.equals("Custom")
         ? ThemeSnapshot.computeColorForColor(this.customColorSetting.getValue())
         : LegacyUiTheme.computeColorForColor(ThemeSnapshot.computeColorForColor(themeSnapshot.getAccent2()), color2, 0.55F);
   }

   private class_1657 computePlayerEntity() {
      if (mc.field_1724 != null && mc.field_1687 != null) {
         if (mc.field_1692 instanceof class_1657 var1 && var1.method_5805() && var1 != mc.field_1724 && !var1.method_7325()) {
            return var1;
         } else {
            class_1657 playerEntity32 = null;
            double maxValue = Double.MAX_VALUE;

            for (class_1657 playerEntity3 : mc.field_1687.method_18456()) {
               if (playerEntity3 != mc.field_1724 && playerEntity3.method_5805() && !playerEntity3.method_7325()) {
                  double doubleValue = mc.field_1724.method_5739(playerEntity3);
                  if (doubleValue <= 8.0 && doubleValue < maxValue) {
                     playerEntity32 = playerEntity3;
                     maxValue = doubleValue;
                  }
               }
            }

            return playerEntity32;
         }
      } else {
         return null;
      }
   }

   private Color computeColorForThemeSnapshot2(ThemeSnapshot themeSnapshot) {
      return this.colorModeSetting.equals("Custom") ? this.customColorSetting.getValue() : ThemeSnapshot.computeColorForColor(themeSnapshot.getAccent2());
   }

   @Override
   public HudLayout computeHudLayout() {
      return this.hudLayout;
   }

   @Override
   public void updateState() {
      this.hudLayout
         .setAlignmentAndInsets(
            HudHorizontalAlignment.LEFT,
            HudVerticalAlignment.BOTTOM,
            HudLayoutMetrics.computeFloat3(4.0F, CoordinatesModule.class, ArmorModule.class, KeystrokesModule.class),
            4.0F
         );
   }

   @Override
   public void updateState6(boolean booleanValue) {
      HudElement.super.updateState6(booleanValue);
      this.floatState3 = -1.0F;
   }

   private Boolean equals() {
      return this.colorModeSetting.equals("Custom");
   }

   private float computeFloat(long longState2) {
      float floatValue = this.longState == 0L ? 0.016F : (float)(longState2 - this.longState) / 1000.0F;
      this.longState = longState2;
      return class_3532.method_15363(floatValue, 0.0F, 0.05F);
   }

   private class_2960 computeIdentifierForLivingEntity(class_1309 livingEntity2) {
      class_8685 skinTextures;
      if (livingEntity2 instanceof class_742 var3) {
         skinTextures = var3.method_52814();
      } else {
         skinTextures = class_1068.method_4648(livingEntity2.method_5667());
      }

      return skinTextures.comp_1626().comp_3627();
   }

   @Override
   public float getFloatConstant2() {
      return 118.0F;
   }

   private void updateState2(long longValue, float floatValue, float floatValue2) {
      Iterator iterator = this.targetHudParticleDeque.iterator();

      while (iterator.hasNext()) {
         TargetHudParticle targetHudParticle = (TargetHudParticle)iterator.next();
         float floatValue3 = (float)(longValue - targetHudParticle.longState) / 900.0F;
         if (floatValue3 >= 1.0F) {
            iterator.remove();
         } else {
            float floatValue4 = (float)Math.exp(-1.1 * floatValue);
            targetHudParticle.floatState4 *= floatValue4;
            targetHudParticle.floatState3 = targetHudParticle.floatState3 * floatValue4 + 150.0F * floatValue;
            targetHudParticle.floatState2 = targetHudParticle.floatState2 + targetHudParticle.floatState4 * floatValue;
            targetHudParticle.floatState = targetHudParticle.floatState + targetHudParticle.floatState3 * floatValue;
            int intValue = (int)((1.0F - floatValue3) * (1.0F - floatValue3) * 255.0F * floatValue2);
            if (intValue > 0) {
               Color color3 = new Color(targetHudParticle.color.getRed(), targetHudParticle.color.getGreen(), targetHudParticle.color.getBlue(), intValue / 3);
               HudBloomRenderer.fillCircle(targetHudParticle.floatState2, targetHudParticle.floatState, targetHudParticle.floatState5 * 2.2F, color3);
               HudBloomRenderer.fillCircle(
                  targetHudParticle.floatState2,
                  targetHudParticle.floatState,
                  targetHudParticle.floatState5 * (1.0F - floatValue3 * 0.5F),
                  new Color(targetHudParticle.color.getRed(), targetHudParticle.color.getGreen(), targetHudParticle.color.getBlue(), intValue)
               );
               HudBloomRenderer.fillCircle(
                  targetHudParticle.floatState2,
                  targetHudParticle.floatState,
                  Math.max(0.4F, targetHudParticle.floatState5 * 0.4F),
                  new Color(255, 255, 255, intValue / 2)
               );
            }
         }
      }
   }

   private void updateStateForThemeSnapshot(
      ThemeSnapshot themeSnapshot, class_1309 livingEntity2, float x, float y, float floatValue, Color color3, float floatValue2, float floatValue3
   ) {
      float radius = 4.0F * floatValue3;
      class_2960 identifier = livingEntity2 instanceof class_1657 ? this.computeIdentifierForLivingEntity(livingEntity2) : null;
      if (identifier == null) {
         HudBloomRenderer.fillRoundedRect(x, y, floatValue, floatValue, radius, LegacyUiTheme.createColor(color3, 0.85F));
      } else {
         Color color4 = LegacyUiTheme.computeColorForColor(Color.WHITE, ThemeSnapshot.computeColorForColor(themeSnapshot.getDanger()), floatValue2 * 0.55F);
         HudBloomRenderer.drawTextureRegion(identifier, x, y, floatValue, floatValue, 8.0F, 8.0F, 8, 8, 64, 64, radius, color4);
         HudBloomRenderer.drawTextureRegion(identifier, x, y, floatValue, floatValue, 40.0F, 8.0F, 8, 8, 64, 64, radius, color4);
      }
   }

   @Override
   public String computeString() {
      return this.getName();
   }
}
