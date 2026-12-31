package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.MouseLook;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.UseEffectsComponent;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlayerPhysicsProfile {
   @NotNull
   public static final PlayerPhysicsProfile.Companion REF = new PlayerPhysicsProfile.Companion();
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;
   public final double valueExtra;
   public final boolean flag;
   public final double valueCore;
   public final double valueAux;
   public final double value_8;
   public final int count;
   public final double value_9;
   public final double value_10;
   public final double value_11;
   public final double value_12;
   public final double value_13;
   public final boolean flagAlt;
   public final boolean flagNext;
   public final boolean flagMain;
   public final float amount;
   @Nullable
   public final MouseLook ref;
   public final double value_14;
   public final double value_15;
   public static final double VALUE = 1.0E-7;
   @NotNull
   public static final Identifier IDENTIFIER;
   @NotNull
   public static final PlayerPhysicsProfile REFAlt = new PlayerPhysicsProfile(
      0.1F, 0.3, 0.08, 0.42F, 0.6F, 0.0, false, 0.6F, 1.8F, 0.0, 0, 0.0, 0.0, 0.0, 0.0, 0.0, false, false, false, 0.0F, null, 0.0, 0.0, 8388096, null
   );

   public PlayerPhysicsProfile(
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      boolean bl,
      double j,
      double k,
      double l,
      int m,
      double n,
      double o,
      double p,
      double q,
      double r,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      float s,
      @Nullable MouseLook arg,
      double t,
      double u
   ) {
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.valueMain = g;
      this.valueSub = h;
      this.valueExtra = i;
      this.flag = bl;
      this.valueCore = j;
      this.valueAux = k;
      this.value_8 = l;
      this.count = m;
      this.value_9 = n;
      this.value_10 = o;
      this.value_11 = p;
      this.value_12 = q;
      this.value_13 = r;
      this.flagAlt = bl2;
      this.flagNext = bl3;
      this.flagMain = bl4;
      this.amount = s;
      this.ref = arg;
      this.value_14 = t;
      this.value_15 = u;
   }

   public PlayerPhysicsProfile(
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      boolean bl,
      double j,
      double k,
      double l,
      int m,
      double n,
      double o,
      double p,
      double q,
      double r,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      float s,
      MouseLook arg,
      double t,
      double u,
      int v,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(d, e, f, g, h, i, bl, j, k, ((v & 512) != 0 ? 1.5 : l), ((v & 1024) != 0 ? 7 : m), ((v & 2048) != 0 ? 0.6F : n), ((v & 4096) != 0 ? 1.62F : o), ((v & 8192) != 0 ? 1.27F : p), ((v & 16384) != 0 ? 0.4F : q), ((v & 32768) != 0 ? 0.0 : r), ((v & 65536) != 0 ? false : bl2), ((v & 131072) != 0 ? true : bl3), ((v & 262144) != 0 ? true : bl4), ((v & 524288) != 0 ? 0.2F : s), ((v & 1048576) != 0 ? null : arg), ((v & 2097152) != 0 ? 4.5 : t), ((v & 4194304) != 0 ? Double.POSITIVE_INFINITY : u));
   }

   public final double getDouble_10() {
      return this.value;
   }

   public final double getDouble_13() {
      return this.valueAlt;
   }

   public final double getDouble_17() {
      return this.valueNext;
   }

   public final double getDoubleExtra() {
      return this.valueMain;
   }

   public final double getDouble_16() {
      return this.valueSub;
   }

   public final double getDouble_14() {
      return this.valueExtra;
   }

   public final boolean checkAux() {
      return this.flag;
   }

   public final double getDoubleCore() {
      return this.valueCore;
   }

   public final double getDouble_21() {
      return this.valueAux;
   }

   public final double getDouble_26() {
      return this.value_8;
   }

   public final int getIntAlt() {
      return this.count;
   }

   public final double getDouble_29() {
      return this.value_9;
   }

   public final double getDouble_31() {
      return this.value_10;
   }

   public final double getDoubleEx() {
      return this.value_11;
   }

   public final double getDouble_11() {
      return this.value_12;
   }

   public final double getDoubleNext() {
      return this.value_13;
   }

   public final boolean checkAlt() {
      return this.flagAlt;
   }

   public final boolean checkExtra() {
      return this.flagNext;
   }

   public final boolean check() {
      return this.flagMain;
   }

   public final float getFloat() {
      return this.amount;
   }

   @Nullable
   public final MouseLook getAlt() {
      return this.ref;
   }

   public final double getDouble_27() {
      return this.value_14;
   }

   public final double getDouble_28() {
      return this.value_15;
   }

   public final double getDouble_12() {
      return this.value_10 < 0.4 ? 0.0 : 0.4;
   }

   @NotNull
   public final Rotation computeAlt(@NotNull Rotation arg, @Nullable Rotation arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (arg2 == null) {
         return arg;
      }

      Rotation rot = arg2;
      Rotation rot2 = this.computeNext(arg, rot);
      if (this.ref != null) {
         Rotation rot3 = this.ref.compute(arg, rot2);
         if (rot3 != null) {
            return rot3;
         }
      }

      return rot2;
   }

   public final Rotation computeNext(Rotation arg, Rotation arg2) {
      if (!(Math.abs(this.value_15) <= Double.MAX_VALUE)) {
         return arg2;
      }

      double dVal = RangesKt.coerceIn(Rotation.REF.computeDouble(arg2.getDoubleNext() - arg.getDoubleNext()), -this.value_15, this.value_15);
      double dVal2 = RangesKt.coerceIn(arg2.getDouble() - arg.getDouble(), -this.value_15, this.value_15);
      return new Rotation(arg.getDoubleNext() + dVal, arg.getDouble() + dVal2);
   }

   @NotNull
   public final Rotation compute(@NotNull Rotation arg, @NotNull Rotation arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return new Rotation(Rotation.REF.computeDouble(arg2.getDoubleNext() - arg.getDoubleNext()), arg2.getDouble() - arg.getDouble());
   }

   public final boolean matches(@NotNull PlayerPhysicsProfile arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.matches(this.value, arg.value)
         && this.matches(this.valueAlt, arg.valueAlt)
         && this.matches(this.valueNext, arg.valueNext)
         && this.matches(this.valueMain, arg.valueMain)
         && this.matches(this.valueSub, arg.valueSub)
         && this.matches(this.valueExtra, arg.valueExtra)
         && this.flag == arg.flag
         && this.matches(this.valueCore, arg.valueCore)
         && this.matches(this.valueAux, arg.valueAux)
         && this.matches(this.value_8, arg.value_8)
         && this.count == arg.count
         && this.matches(this.value_9, arg.value_9)
         && this.matches(this.value_10, arg.value_10)
         && this.matches(this.value_11, arg.value_11)
         && this.matches(this.value_12, arg.value_12)
         && this.matches(this.value_13, arg.value_13)
         && this.flagAlt == arg.flagAlt
         && this.flagNext == arg.flagNext
         && this.flagMain == arg.flagMain
         && this.amount == arg.amount
         && Intrinsics.areEqual(this.ref, arg.ref)
         && (this.value_15 == arg.value_15 || this.matches(this.value_15, arg.value_15))
         && this.matches(this.value_14, arg.value_14);
   }

   public final boolean matches(double d, double e) {
      return Math.abs(d - e) <= 1.0E-7 * Math.max(1.0, Math.max(Math.abs(d), Math.abs(e)));
   }

   public final double getDouble_23() {
      return this.value;
   }

   public final double getDouble_25() {
      return this.valueAlt;
   }

   public final double getDoubleSub() {
      return this.valueNext;
   }

   public final double getDoubleAlt() {
      return this.valueMain;
   }

   public final double getDouble() {
      return this.valueSub;
   }

   public final double getDouble_24() {
      return this.valueExtra;
   }

   public final boolean checkSub() {
      return this.flag;
   }

   public final double getDoubleAux() {
      return this.valueCore;
   }

   public final double getDouble_32() {
      return this.valueAux;
   }

   public final double getDouble_30() {
      return this.value_8;
   }

   public final int getInt() {
      return this.count;
   }

   public final double getDoubleMain() {
      return this.value_9;
   }

   public final double getDouble_22() {
      return this.value_10;
   }

   public final double getDouble_19() {
      return this.value_11;
   }

   public final double getDouble_20() {
      return this.value_12;
   }

   public final double getDouble_15() {
      return this.value_13;
   }

   public final boolean checkNext() {
      return this.flagAlt;
   }

   public final boolean checkCore() {
      return this.flagNext;
   }

   public final boolean checkMain() {
      return this.flagMain;
   }

   public final float getFloatAlt() {
      return this.amount;
   }

   @Nullable
   public final MouseLook getNext() {
      return this.ref;
   }

   public final double getDoubleExt() {
      return this.value_14;
   }

   public final double getDouble_18() {
      return this.value_15;
   }

   @NotNull
   public final PlayerPhysicsProfile compute(
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      boolean bl,
      double j,
      double k,
      double l,
      int m,
      double n,
      double o,
      double p,
      double q,
      double r,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      float s,
      @Nullable MouseLook arg,
      double t,
      double u
   ) {
      return new PlayerPhysicsProfile(d, e, f, g, h, i, bl, j, k, l, m, n, o, p, q, r, bl2, bl3, bl4, s, arg, t, u);
   }

   public static PlayerPhysicsProfile compute(
      PlayerPhysicsProfile arg,
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      boolean bl,
      double j,
      double k,
      double l,
      int m,
      double n,
      double o,
      double p,
      double q,
      double r,
      boolean bl2,
      boolean bl3,
      boolean bl4,
      float s,
      MouseLook arg2,
      double t,
      double u,
      int v,
      Object object
   ) {
      if ((v & 1) != 0) {
         d = arg.value;
      }

      if ((v & 2) != 0) {
         e = arg.valueAlt;
      }

      if ((v & 4) != 0) {
         f = arg.valueNext;
      }

      if ((v & 8) != 0) {
         g = arg.valueMain;
      }

      if ((v & 16) != 0) {
         h = arg.valueSub;
      }

      if ((v & 32) != 0) {
         i = arg.valueExtra;
      }

      if ((v & 64) != 0) {
         bl = arg.flag;
      }

      if ((v & 128) != 0) {
         j = arg.valueCore;
      }

      if ((v & 256) != 0) {
         k = arg.valueAux;
      }

      if ((v & 512) != 0) {
         l = arg.value_8;
      }

      if ((v & 1024) != 0) {
         m = arg.count;
      }

      if ((v & 2048) != 0) {
         n = arg.value_9;
      }

      if ((v & 4096) != 0) {
         o = arg.value_10;
      }

      if ((v & 8192) != 0) {
         p = arg.value_11;
      }

      if ((v & 16384) != 0) {
         q = arg.value_12;
      }

      if ((v & 32768) != 0) {
         r = arg.value_13;
      }

      if ((v & 65536) != 0) {
         bl2 = arg.flagAlt;
      }

      if ((v & 131072) != 0) {
         bl3 = arg.flagNext;
      }

      if ((v & 262144) != 0) {
         bl4 = arg.flagMain;
      }

      if ((v & 524288) != 0) {
         s = arg.amount;
      }

      if ((v & 1048576) != 0) {
         arg2 = arg.ref;
      }

      if ((v & 2097152) != 0) {
         t = arg.value_14;
      }

      if ((v & 4194304) != 0) {
         u = arg.value_15;
      }

      return arg.compute(d, e, f, g, h, i, bl, j, k, l, m, n, o, p, q, r, bl2, bl3, bl4, s, arg2, t, u);
   }

   @NotNull
   @Override
   public String toString() {
      return "PlayerPhysicsProfile(movementSpeed="
         + this.value
         + ", sneakSpeedModifier="
         + this.valueAlt
         + ", gravity="
         + this.valueNext
         + ", jumpStrength="
         + this.valueMain
         + ", stepHeight="
         + this.valueSub
         + ", jumpBoostVelocityModifier="
         + this.valueExtra
         + ", slowFalling="
         + this.flag
         + ", width="
         + this.valueCore
         + ", height="
         + this.valueAux
         + ", crouchHeight="
         + this.value_8
         + ", sprintWindowTicks="
         + this.count
         + ", swimmingHeight="
         + this.value_9
         + ", standingEyeHeight="
         + this.value_10
         + ", crouchingEyeHeight="
         + this.value_11
         + ", swimmingEyeHeight="
         + this.value_12
         + ", waterMovementEfficiency="
         + this.value_13
         + ", dolphinsGrace="
         + this.flagAlt
         + ", canSprint="
         + this.flagNext
         + ", canDrown="
         + this.flagMain
         + ", useItemSpeed="
         + this.amount
         + ", look="
         + this.ref
         + ", blockReach="
         + this.value_14
         + ", turnLimitDegreesPerTick="
         + this.value_15
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      num = num * 31 + Double.hashCode(this.valueAlt);
      num = num * 31 + Double.hashCode(this.valueNext);
      num = num * 31 + Double.hashCode(this.valueMain);
      num = num * 31 + Double.hashCode(this.valueSub);
      num = num * 31 + Double.hashCode(this.valueExtra);
      num = num * 31 + Boolean.hashCode(this.flag);
      num = num * 31 + Double.hashCode(this.valueCore);
      num = num * 31 + Double.hashCode(this.valueAux);
      num = num * 31 + Double.hashCode(this.value_8);
      num = num * 31 + Integer.hashCode(this.count);
      num = num * 31 + Double.hashCode(this.value_9);
      num = num * 31 + Double.hashCode(this.value_10);
      num = num * 31 + Double.hashCode(this.value_11);
      num = num * 31 + Double.hashCode(this.value_12);
      num = num * 31 + Double.hashCode(this.value_13);
      num = num * 31 + Boolean.hashCode(this.flagAlt);
      num = num * 31 + Boolean.hashCode(this.flagNext);
      num = num * 31 + Boolean.hashCode(this.flagMain);
      num = num * 31 + Float.hashCode(this.amount);
      num = num * 31 + (this.ref == null ? 0 : this.ref.hashCode());
      num = num * 31 + Double.hashCode(this.value_14);
      return num * 31 + Double.hashCode(this.value_15);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof PlayerPhysicsProfile playerPhysicsProfile)) {
         return false;
      } else if (Double.compare(this.value, playerPhysicsProfile.value) != 0) {
         return false;
      } else if (Double.compare(this.valueAlt, playerPhysicsProfile.valueAlt) != 0) {
         return false;
      } else if (Double.compare(this.valueNext, playerPhysicsProfile.valueNext) != 0) {
         return false;
      } else if (Double.compare(this.valueMain, playerPhysicsProfile.valueMain) != 0) {
         return false;
      } else if (Double.compare(this.valueSub, playerPhysicsProfile.valueSub) != 0) {
         return false;
      } else if (Double.compare(this.valueExtra, playerPhysicsProfile.valueExtra) != 0) {
         return false;
      } else if (this.flag != playerPhysicsProfile.flag) {
         return false;
      } else if (Double.compare(this.valueCore, playerPhysicsProfile.valueCore) != 0) {
         return false;
      } else if (Double.compare(this.valueAux, playerPhysicsProfile.valueAux) != 0) {
         return false;
      } else if (Double.compare(this.value_8, playerPhysicsProfile.value_8) != 0) {
         return false;
      } else if (this.count != playerPhysicsProfile.count) {
         return false;
      } else if (Double.compare(this.value_9, playerPhysicsProfile.value_9) != 0) {
         return false;
      } else if (Double.compare(this.value_10, playerPhysicsProfile.value_10) != 0) {
         return false;
      } else if (Double.compare(this.value_11, playerPhysicsProfile.value_11) != 0) {
         return false;
      } else if (Double.compare(this.value_12, playerPhysicsProfile.value_12) != 0) {
         return false;
      } else if (Double.compare(this.value_13, playerPhysicsProfile.value_13) != 0) {
         return false;
      } else if (this.flagAlt != playerPhysicsProfile.flagAlt) {
         return false;
      } else if (this.flagNext != playerPhysicsProfile.flagNext) {
         return false;
      } else if (this.flagMain != playerPhysicsProfile.flagMain) {
         return false;
      } else if (Float.compare(this.amount, playerPhysicsProfile.amount) != 0) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, playerPhysicsProfile.ref)) {
         return false;
      } else {
         return Double.compare(this.value_14, playerPhysicsProfile.value_14) != 0 ? false : Double.compare(this.value_15, playerPhysicsProfile.value_15) == 0;
      }
   }

   static {
      Identifier id = Identifier.ofVanilla("sprinting");
      Intrinsics.checkNotNullExpressionValue(id, "");
      IDENTIFIER = id;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final PlayerPhysicsProfile get() {
         return PlayerPhysicsProfile.REFAlt;
      }

      public final boolean matches(ClientPlayerEntity clientPlayerEntity) {
         boolean flag2 = clientPlayerEntity.isUsingItem()
            && !((UseEffectsComponent)clientPlayerEntity.getActiveOrMainHandStack().getOrDefault(DataComponentTypes.USE_EFFECTS, UseEffectsComponent.DEFAULT))
               .canSprint();
         return !clientPlayerEntity.hasBlindnessEffect()
            && (clientPlayerEntity.getHungerManager().canSprint() || clientPlayerEntity.getAbilities().allowFlying)
            && !flag2;
      }

      @NotNull
      public final PlayerPhysicsProfile compute(@NotNull ClientPlayerEntity clientPlayerEntity) {
         Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
         double flag2 = clientPlayerEntity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED);
         EntityAttributeInstance entityAttributeInstance = clientPlayerEntity.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
         boolean flag3 = entityAttributeInstance != null ? entityAttributeInstance.hasModifier(PlayerPhysicsProfile.IDENTIFIER) : false;
         EntityDimensions entityDimensions = clientPlayerEntity.getDimensions(EntityPose.STANDING);
         Intrinsics.checkNotNullExpressionValue(entityDimensions, "");
         EntityDimensions entityDimensions2 = entityDimensions;
         entityDimensions = clientPlayerEntity.getDimensions(EntityPose.CROUCHING);
         Intrinsics.checkNotNullExpressionValue(entityDimensions, "");
         EntityDimensions entityDimensions3 = entityDimensions;
         entityDimensions = clientPlayerEntity.getDimensions(EntityPose.SWIMMING);
         Intrinsics.checkNotNullExpressionValue(entityDimensions, "");
         EntityDimensions entityDimensions4 = entityDimensions;
         double dVal = flag3 ? flag2 / 1.300000011920929 : flag2;
         double dVal2 = clientPlayerEntity.getAttributeValue(EntityAttributes.SNEAKING_SPEED);
         double dVal3 = clientPlayerEntity.getAttributeValue(EntityAttributes.GRAVITY);
         double dVal4 = clientPlayerEntity.getAttributeValue(EntityAttributes.JUMP_STRENGTH);
         double dVal5 = clientPlayerEntity.getStepHeight();
         double dVal6 = clientPlayerEntity.getJumpBoostVelocityModifier();
         boolean flag4 = clientPlayerEntity.hasStatusEffect(StatusEffects.SLOW_FALLING);
         double dVal7 = entityDimensions2.width();
         double dVal8 = entityDimensions2.height();
         double dVal9 = entityDimensions3.height();
         Object obj = MinecraftClient.getInstance().options.getSprintWindow().getValue();
         Intrinsics.checkNotNullExpressionValue(obj, "");
         return new PlayerPhysicsProfile(
            dVal,
            dVal2,
            dVal3,
            dVal4,
            dVal5,
            dVal6,
            flag4,
            dVal7,
            dVal8,
            dVal9,
            ((Number)obj).intValue(),
            entityDimensions4.height(),
            entityDimensions2.eyeHeight(),
            entityDimensions3.eyeHeight(),
            entityDimensions4.eyeHeight(),
            clientPlayerEntity.getAttributeValue(EntityAttributes.WATER_MOVEMENT_EFFICIENCY),
            clientPlayerEntity.hasStatusEffect(StatusEffects.DOLPHINS_GRACE),
            this.matches(clientPlayerEntity),
            !clientPlayerEntity.getAbilities().invulnerable
               && !clientPlayerEntity.hasStatusEffect(StatusEffects.WATER_BREATHING)
               && !clientPlayerEntity.hasStatusEffect(StatusEffects.CONDUIT_POWER),
            ((UseEffectsComponent)clientPlayerEntity.getActiveOrMainHandStack().getOrDefault(DataComponentTypes.USE_EFFECTS, UseEffectsComponent.DEFAULT))
               .speedMultiplier(),
            null,
            clientPlayerEntity.getBlockInteractionRange(),
            0.0,
            5242880,
            null
         );
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
