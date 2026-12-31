package kuro.core.time;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kuro.core.anim.AnimComponent;
import kuro.core.color.ColorComponent2;
import kuro.core.color.ColorComponent3;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class TimeComponent3 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public static boolean matches(KeyBinding keyBinding) {
      return ColorComponent2.matches(keyBinding);
   }

   public static void applyAlt(KeyBinding keyBinding, boolean bl) {
      if (keyBinding != null) {
         ColorComponent3.get().apply(keyBinding, bl);
         keyBinding.setPressed(bl);
      }
   }

   public static void apply(KeyBinding keyBinding, boolean bl) {
      if (keyBinding != null) {
         if (bl) {
            if (!keyBinding.isPressed()) {
               applyAlt(keyBinding, true);
            }
         } else if (keyBinding.isPressed()) {
            applyAlt(keyBinding, false);
         }
      }
   }

   public static void applyAlt(boolean bl) {
      apply(MC.options.jumpKey, bl);
   }

   public static void update() {
      GameOptions gameOptions = MC.options;
      applyAlt(gameOptions.leftKey, false);
      applyAlt(gameOptions.rightKey, false);
      applyAlt(gameOptions.forwardKey, false);
      applyAlt(gameOptions.backKey, false);
   }

   public static void updateAlt() {
      apply(true);
   }

   public static void apply(boolean bl) {
      GameOptions gameOptions = MC.options;
      update();
      if (bl) {
         applyAlt(gameOptions.sprintKey, false);
      }

      applyAlt(gameOptions.sneakKey, false);
      applyAlt(gameOptions.jumpKey, false);
   }

   public static void updateNext() {
      applyNext(true);
   }

   public static void applyNext(boolean bl) {
      GameOptions gameOptions = MC.options;
      applyAlt(gameOptions.leftKey, matches(gameOptions.leftKey));
      applyAlt(gameOptions.rightKey, matches(gameOptions.rightKey));
      applyAlt(gameOptions.forwardKey, matches(gameOptions.forwardKey));
      applyAlt(gameOptions.backKey, matches(gameOptions.backKey));
      if (bl) {
         applyAlt(gameOptions.sprintKey, matches(gameOptions.sprintKey));
      }

      applyAlt(gameOptions.sneakKey, matches(gameOptions.sneakKey));
      applyAlt(gameOptions.jumpKey, matches(gameOptions.jumpKey));
      ColorComponent3.get().update();
   }

   public static boolean check() {
      GameOptions gameOptions = MC.options;
      return matches(gameOptions.leftKey) || matches(gameOptions.rightKey) || matches(gameOptions.forwardKey) || matches(gameOptions.backKey);
   }

   public static void apply(double d, double e, List<KeyBinding> list, boolean bl) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         apply(d, e, list, bl, computeDouble(player2));
      }
   }

   public static void apply(double d, double e, List<KeyBinding> list, boolean bl, double f) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         GameOptions gameOptions = MC.options;
         ArrayList list2 = new ArrayList<>(List.of(f, (f + 90.0) % 360.0, (f + 180.0) % 360.0, (f + 270.0) % 360.0));
         ArrayList list3 = new ArrayList<>(List.of(gameOptions.forwardKey, gameOptions.rightKey, gameOptions.backKey, gameOptions.leftKey));

         for (KeyBinding keyBinding2 : list) {
            int num = list3.indexOf(keyBinding2);
            if (num >= 0) {
               list2.remove(num);
               list3.remove(num);
            }
         }

         Vec3d vec = player2.getVelocity();
         double[] dValArr = new double[]{player2.getX() + vec.x, player2.getZ() + vec.z};
         double dVal = computeDouble(player2, dValArr, new double[]{0.0, 0.0}, d, e);
         boolean[] flagArr = new boolean[list3.size()];

         for (int num2 = 0; num2 < list3.size(); num2++) {
            double[] dValArr2 = compute(player2, (Double)list2.get(num2), (KeyBinding)list3.get(num2));
            double dVal2 = computeDouble(player2, dValArr, dValArr2, d, e);
            if (dVal2 < dVal) {
               flagArr[num2] = true;
               dValArr = new double[]{dValArr[0] + dValArr2[0], dValArr[1] + dValArr2[1]};
               dVal = dVal2;
            }
         }

         if (bl && !matches(player2, dValArr)) {
            Arrays.fill(flagArr, false);
         }

         for (int num3 = 0; num3 < list3.size(); num3++) {
            KeyBinding keyBinding3 = (KeyBinding)list3.get(num3);
            if (flagArr[num3] && !keyBinding3.isPressed()) {
               applyAlt(keyBinding3, true);
            } else if (!flagArr[num3] && keyBinding3.isPressed()) {
               applyAlt(keyBinding3, false);
            }
         }
      }
   }

   public static double computeDouble(ClientPlayerEntity clientPlayerEntity) {
      return AnimComponent.REF.getFloatMain();
   }

   public static double[] compute(ClientPlayerEntity clientPlayerEntity, double d, KeyBinding keyBinding) {
      double dVal = computeDouble(clientPlayerEntity, keyBinding);
      double dVal2 = Math.toRadians(d);
      return new double[]{dVal * -Math.sin(dVal2), dVal * Math.cos(dVal2)};
   }

   public static double computeDouble(ClientPlayerEntity clientPlayerEntity, double[] ds, double[] es, double d, double e) {
      double dVal = clientPlayerEntity.getX() + d;
      double dVal2 = clientPlayerEntity.getZ() + e;
      return Math.hypot(dVal - (ds[0] + es[0]), dVal2 - (ds[1] + es[1]));
   }

   public static double computeDouble(ClientPlayerEntity clientPlayerEntity, KeyBinding keyBinding) {
      double dVal = 0.2;
      if (clientPlayerEntity.isSneaking() && clientPlayerEntity.isOnGround()) {
         dVal = 0.06;
      } else if (clientPlayerEntity.isSprinting() && keyBinding == MC.options.forwardKey) {
         dVal = 0.3;
      }

      if (!clientPlayerEntity.isOnGround()) {
         dVal *= 0.02;
      }

      return dVal;
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, double[] ds) {
      Box box = clientPlayerEntity.getBoundingBox()
         .offset(ds[0] - clientPlayerEntity.getX(), 0.0, ds[1] - clientPlayerEntity.getZ())
         .expand(-0.15, 0.0, -0.15)
         .offset(clientPlayerEntity.getVelocity().x, -1.0, clientPlayerEntity.getVelocity().z);
      return !MC.world.isSpaceEmpty(clientPlayerEntity, box);
   }
}
