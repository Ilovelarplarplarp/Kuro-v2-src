package kuro.module.render;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.util.Identifier;

public final class RenderComponent4 {
   public static final Map<Integer, RenderComponent4.Entry> CO = new ConcurrentHashMap<>();
   public static final Map<Integer, RemovalReason> CP = new ConcurrentHashMap<>();
   public static RenderComponent4.Entry CQ;
   public static final int CR = 1515847680;
   public static int CS;

   public static void apply(int i) {
      if (i == 1515847680) {
         CS = 0;
      }
   }

   public static int computeInt(int i) {
      return i != 1515847680 ? i : 1515847680 | CS++ >> 2 & 32767;
   }

   public static boolean check() {
      return false;
   }

   public static void apply(LivingEntity livingEntity, int i, float f, float g, int j) {
      CO.put(livingEntity.getId(), new RenderComponent4.Entry(livingEntity, System.currentTimeMillis(), f, i, g, j));
   }

   public static void apply(ClientWorld clientWorld, int i) {
      if (CO.containsKey(i)) {
         applyAlt(clientWorld, i);
      }
   }

   public static RenderComponent4.Entry compute(Entity entity) {
      return CO.isEmpty() ? null : CO.get(entity.getId());
   }

   public static boolean matches(int i, RemovalReason removalReason) {
      if (!CO.containsKey(i)) {
         return false;
      }

      CP.put(i, removalReason);
      return true;
   }

   public static void applyAlt(ClientWorld clientWorld) {
      long longVal = System.currentTimeMillis();
      CO.values().removeIf(arg -> {
         if ((float)(longVal - arg.CUAlt()) < arg.CXAlt()) {
            return false;
         }

         applyAlt(clientWorld, arg.CTAlt().getId());
         return true;
      });
   }

   public static void apply(ClientWorld clientWorld) {
      for (Integer numObj : CO.keySet()) {
         applyAlt(clientWorld, numObj);
      }

      CO.clear();
      CP.clear();
   }

   public static void applyAlt(ClientWorld clientWorld, int i) {
      CO.remove(i);
      RemovalReason removalReason2 = CP.remove(i);
      if (removalReason2 != null && clientWorld != null) {
         clientWorld.removeEntity(i, removalReason2);
      }
   }

   public static void update() {
   }

   public static Object computeObject(Identifier identifier, RenderComponent4.Entry arg) {
      return null;
   }

   public interface Contract {
      RenderComponent4.Entry kuro$death();

      void kuro$death(RenderComponent4.Entry arg);
   }

   public record Entry(LivingEntity CT, long CU, float CV, int CW, float CX, int CY) {

      public float computeFloat(long l) {
         return Math.clamp((float)(l - this.CU) / this.CV, 0.0F, 1.0F);
      }

      public LivingEntity CTAlt() {
         return this.CT;
      }

      public long CUAlt() {
         return this.CU;
      }

      public float CXAlt() {
         return this.CV;
      }

      public int CYAlt() {
         return this.CW;
      }

      public float getFloat() {
         return this.CX;
      }

      public int getInt() {
         return this.CY;
      }
   }
}
