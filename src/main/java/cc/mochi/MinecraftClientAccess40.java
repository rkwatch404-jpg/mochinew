package cc.mochi262;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class MinecraftClientAccess40 {
   public static double getZ(Vec3 vec3d) {
      return vec3d.z;
   }

   public static ResourceKey<Enchantment> getKNOCKBACK() {
      return Enchantments.KNOCKBACK;
   }

   public static HitResult.Type getENTITY() {
      return HitResult.Type.ENTITY;
   }

   public static CombatActionOwner getKNOCKBACK3() {
      return CombatActionOwner.KNOCKBACK;
   }

   public static boolean getInvulnerable(Abilities playerAbilities) {
      return playerAbilities.invulnerable;
   }

   public static Boolean getTRUE() {
      return Boolean.TRUE;
   }

   public static LocalPlayer getPlayer(Minecraft minecraftClient) {
      return minecraftClient.player;
   }

   public static double getX(Vec3 vec3d) {
      return vec3d.x;
   }

   public static Screen getCurrentScreen(Minecraft minecraftClient) {
      return ScreenAccess.getScreen(minecraftClient);
   }

   public static TagKey<Item> getAXES() {
      return ItemTags.AXES;
   }

   public static ActionPriority getHIGH() {
      return ActionPriority.HIGH;
   }

   public static TagKey<Item> getSWORDS() {
      return ItemTags.SWORDS;
   }

   public static Holder<MobEffect> getLEVITATION() {
      return MobEffects.LEVITATION;
   }

   public static Holder<MobEffect> getSLOW_FALLING() {
      return MobEffects.SLOW_FALLING;
   }

   public static boolean getAllowFlying(Abilities playerAbilities) {
      return playerAbilities.mayfly;
   }

   public static MultiPlayerGameMode getInteractionManager(Minecraft minecraftClient) {
      return minecraftClient.gameMode;
   }

   public static GameType getSPECTATOR() {
      return GameType.SPECTATOR;
   }

   public static Holder<Attribute> getATTACK_KNOCKBACK() {
      return Attributes.ATTACK_KNOCKBACK;
   }
}
