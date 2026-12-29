package cc.mochi262;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public record KnockbackSimulationInput(
   AABB box,
   Vec3 velocity,
   Vec3 attacker,
   boolean grounded,
   double resistance,
   double bonus,
   double gravity,
   double safeFall,
   double fallDistance,
   boolean fallsHurt,
   int leadTicks
) {
   public boolean getGrounded() {
      return this.grounded;
   }

   public static AABB getBox(KnockbackSimulationInput knockbackSimulationInput) {
      return knockbackSimulationInput.box;
   }

   public double getFallDistance22() {
      return getFallDistance(this);
   }

   public double getBonus() {
      return this.bonus;
   }

   public static double getResistance(KnockbackSimulationInput knockbackSimulationInput) {
      return knockbackSimulationInput.resistance;
   }

   public double getGravity() {
      return this.gravity;
   }

   KnockbackSimulationInput createKnockbackSimulationInput(Vec3 vec3d) {
      return new KnockbackSimulationInput(
         this.box,
         vec3d,
         this.attacker,
         this.grounded,
         this.resistance,
         this.bonus,
         getGravity2(this),
         this.safeFall,
         getFallDistance(this),
         this.fallsHurt,
         this.leadTicks
      );
   }

   public static boolean getFallsHurt(KnockbackSimulationInput knockbackSimulationInput) {
      return knockbackSimulationInput.fallsHurt;
   }

   public Vec3 getVelocity() {
      return this.velocity;
   }

   public static Vec3 getAttacker(KnockbackSimulationInput knockbackSimulationInput) {
      return knockbackSimulationInput.attacker;
   }

   public static int getLeadTicks(KnockbackSimulationInput knockbackSimulationInput) {
      return knockbackSimulationInput.leadTicks;
   }

   public AABB getBox2() {
      return getBox(this);
   }

   public static double getFallDistance(KnockbackSimulationInput knockbackSimulationInput) {
      return knockbackSimulationInput.fallDistance;
   }

   public boolean getFallsHurt2() {
      return getFallsHurt(this);
   }

   public double getSafeFall() {
      return this.safeFall;
   }

   public double getResistance2() {
      return getResistance(this);
   }

   public Vec3 getAttacker2() {
      return getAttacker(this);
   }

   public static double getGravity2(KnockbackSimulationInput knockbackSimulationInput) {
      return knockbackSimulationInput.gravity;
   }

   public int getLeadTicks2() {
      return getLeadTicks(this);
   }
}
