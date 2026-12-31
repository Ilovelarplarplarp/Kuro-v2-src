package kuro.neo.lambda.interaction.managers.rotating;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.mixin.InputAccessor;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.config.blocks.RotationConfig;
import kuro.neo.lambda.event.EventFlow;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.lambda.event.listener.SafeListener;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RotationManager {
   @NotNull
   public static final RotationManager REF = new RotationManager();
   @Nullable
   public static Object obj;
   @Nullable
   public static Function0<Boolean> function0;
   @NotNull
   public static final MouseHand REFAlt = new MouseHand(System.nanoTime());
   public static long longVal;
   @Nullable
   public static IRotationRequest ref;
   @NotNull
   public static Rotation refAlt = Rotation.REF.get();
   @NotNull
   public static Rotation refNext = Rotation.REF.get();
   @NotNull
   public static Rotation refMain = Rotation.REF.get();
   public static boolean flag;
   @Nullable
   public static Float floatVal;
   @Nullable
   public static Float floatValAlt;
   public static boolean flagAlt;
   public static boolean flagNext;
   public static float amount;
   public static float amountAlt;
   public static float amountNext;
   public static float amountMain;
   public static float amountSub = Float.NaN;
   public static float amountExtra = Float.NaN;
   public static float amountCore = Float.NaN;
   public static float amountAux = Float.NaN;
   public static boolean flagMain;
   public static float amount_8;
   public static float amount_9;
   public static float amount_10;
   public static float amount_11;
   public static float amount_12;
   public static float amount_13;

   @Nullable
   public final IRotationRequest getExtra() {
      return ref;
   }

   @NotNull
   public static final Rotation getNext() {
      return refAlt;
   }

   @NotNull
   public static final Rotation getSub() {
      return refNext;
   }

   @NotNull
   public static final Rotation get() {
      return refMain;
   }

   public final Float getFloatEx() {
      IRotationRequest iRotationRequest = ref;
      if (iRotationRequest != null && iRotationRequest.get().get() != RotationMode2.REF) {
         return iRotationRequest.getDouble() != null ? refAlt.getFloatAlt() : null;
      } else {
         return null;
      }
   }

   public final Float getFloatSub() {
      IRotationRequest iRotationRequest = ref;
      if (iRotationRequest != null && iRotationRequest.get().get() != RotationMode2.REF) {
         return iRotationRequest.getDoubleAlt() != null ? refAlt.getFloat() : null;
      } else {
         return null;
      }
   }

   public final void updateAux() {
      flag = true;
      floatVal = this.getFloatEx();
      floatValAlt = this.getFloatSub();
   }

   @JvmStatic
   @Nullable
   public static final Float getFloatExt() {
      return flag ? floatVal : REF.getFloatEx();
   }

   @JvmStatic
   public static final void updateCore() {
      REF.updateAux();
      if (ref != null) {
         IRotationRequest iRotationRequest = ref;
         ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
         if (player2 != null) {
            ClientPlayerEntity player3 = player2;
            flagNext = iRotationRequest.get().get() == RotationMode2.REFNext;
            if (!flagAlt) {
               flagAlt = true;
               amount = player3.getYaw();
               amountAlt = player3.getPitch();
               amountNext = player3.headYaw;
               amountMain = player3.bodyYaw;
               player3.lastHeadYaw = player3.headYaw;
               player3.lastBodyYaw = player3.bodyYaw;
            }

            if (iRotationRequest.getDouble() != null) {
               player3.setYaw(refAlt.getFloatAlt());
               player3.headYaw = refAlt.getFloatAlt();
               player3.bodyYaw = refAlt.getFloatAlt();
            }

            if (iRotationRequest.getDoubleAlt() != null) {
               player3.setPitch(refAlt.getFloat());
            }
         }
      }
   }

   @JvmStatic
   @Nullable
   public static final Float getFloat_10() {
      return flag ? floatValAlt : REF.getFloatSub();
   }

   public final void updateAlt() {
      flag = false;
      floatVal = null;
      floatValAlt = null;
   }

   @Nullable
   public final Float getFloatExtra() {
      return getFloatExt();
   }

   @Nullable
   public final Float getFloatMain() {
      return getFloat_10();
   }

   @JvmStatic
   public static final boolean check() {
      return Math.abs(MathHelper.wrapDegrees(refAlt.getFloatAlt() - refNext.getFloatAlt())) > 1.0E-5F
         || Math.abs(refAlt.getFloat() - refNext.getFloat()) > 1.0E-5F;
   }

   @JvmStatic
   public static final boolean checkNext() {
      return getFloatExt() != null;
   }

   @Nullable
   public static final Float getFloatNext() {
      return getFloatExt();
   }

   @Nullable
   public static final Float getFloat() {
      return ref == null ? null : (Float.isNaN(amountCore) ? refAlt.getFloatAlt() : amountCore);
   }

   @Nullable
   public static final Float getFloatCore() {
      return getFloat_10();
   }

   @JvmStatic
   @Nullable
   public static final Float getFloatAux() {
      if (ref == null) {
         return null;
      } else {
         IRotationRequest iRotationRequest = ref;
         if (iRotationRequest.get().get() == RotationMode2.REFNext) {
            return null;
         } else {
            return iRotationRequest.getDouble() != null ? refAlt.getFloatAlt() : null;
         }
      }
   }

   public final void applyAlt(@NotNull Object object) {
      Intrinsics.checkNotNullParameter(object, "");
      obj = object;
   }

   public final void apply(@NotNull Object object) {
      Intrinsics.checkNotNullParameter(object, "");
      if (obj == object) {
         obj = null;
         updateMain();
      }
   }

   @JvmStatic
   public static final void update_11() {
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      if (player2 != null) {
         ClientPlayerEntity player3 = player2;
         REF.updateAux();
         if (ref != null) {
            IRotationRequest iRotationRequest = ref;
            flagNext = iRotationRequest.get().get() == RotationMode2.REFNext;
            if (!flagAlt) {
               flagAlt = true;
               amount = player3.getYaw();
               amountAlt = player3.getPitch();
               amountNext = player3.headYaw;
               amountMain = player3.bodyYaw;
               player3.lastHeadYaw = player3.headYaw;
               player3.lastBodyYaw = player3.bodyYaw;
               if (iRotationRequest.getDouble() != null) {
                  player3.setYaw(refAlt.getFloatAlt());
                  player3.headYaw = refAlt.getFloatAlt();
                  player3.bodyYaw = refAlt.getFloatAlt();
               }

               if (iRotationRequest.getDoubleAlt() != null) {
                  player3.setPitch(refAlt.getFloat());
               }
            }
         }
      }
   }

   @JvmStatic
   public static final void updateExt() {
      if (flagAlt) {
         flagAlt = false;
         boolean flag2 = flagNext;
         flagNext = false;
         ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
         if (player2 != null) {
            ClientPlayerEntity player3 = player2;
            if (!flag2) {
               player3.setYaw(amount);
               player3.setPitch(amountAlt);
            }

            if (ref != null) {
               player3.headYaw = refAlt.getFloatAlt();
               player3.bodyYaw = flag2 ? amountMain : refAlt.getFloatAlt();
            } else if (flag2) {
               player3.headYaw = player3.getYaw();
               player3.bodyYaw = amountMain;
            } else {
               player3.headYaw = amountNext;
               player3.bodyYaw = amountMain;
            }
         }
      }
   }

   @JvmStatic
   public static final void applyAlt(@NotNull ClientPlayerEntity clientPlayerEntity) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      if (ref != null) {
         float fVal = REF.computeFloat(clientPlayerEntity.headYaw, refAlt.getFloatAlt());
         REF.apply(clientPlayerEntity);
         clientPlayerEntity.headYaw = fVal;
         clientPlayerEntity.bodyYaw = amountSub;
         clientPlayerEntity.lastHeadYaw = amountAux;
         clientPlayerEntity.lastBodyYaw = amountExtra;
      }
   }

   public final void apply(ClientPlayerEntity clientPlayerEntity) {
      RotationMode2 rotationMode2;
      label49: {
         if (ref != null) {
            RotationConfig rotationConfig = ref.get();
            if (rotationConfig != null) {
               rotationMode2 = rotationConfig.get();
               break label49;
            }
         }

         rotationMode2 = null;
      }

      if (rotationMode2 == RotationMode2.REFNext) {
         amountExtra = clientPlayerEntity.lastBodyYaw;
         amountSub = clientPlayerEntity.bodyYaw;
      } else {
         float fVal = Float.isNaN(amountCore) ? refAlt.getFloatAlt() : amountCore;
         float fVal2 = Float.isNaN(amountSub) ? clientPlayerEntity.bodyYaw : amountSub;
         if (Float.isNaN(fVal2)) {
            fVal2 = fVal;
         }

         float fVal3 = fVal2;
         double dVal = clientPlayerEntity.getX() - clientPlayerEntity.lastRenderX;
         double dVal2 = clientPlayerEntity.getZ() - clientPlayerEntity.lastRenderZ;
         if (dVal * dVal + dVal2 * dVal2 > 0.0025000002) {
            float fVal4 = (float)(Math.atan2(dVal2, dVal) * 57.295776 - 90.0);
            float fVal5 = Math.abs(MathHelper.wrapDegrees(fVal - fVal4));
            if (fVal5 > 95.0F && fVal5 < 265.0F) {
               fVal4 -= 180.0F;
            }

            fVal3 = fVal4;
         }

         float fVal6 = fVal2 + MathHelper.wrapDegrees(fVal3 - fVal2) * 0.3F;
         float fVal7 = MathHelper.wrapDegrees(fVal - fVal6);
         if (Math.abs(fVal7) > 50.0F) {
            fVal6 += fVal7 - Math.signum(fVal7) * 50.0F;
         }

         amountExtra = Float.isNaN(amountSub) ? fVal6 : amountSub;
         amountSub = MathHelper.wrapDegrees(fVal6);
      }
   }

   @JvmStatic
   public static final float getFloatAlt() {
      return amountSub;
   }

   public final float computeFloat(float f, float g) {
      if (Float.isNaN(amountCore)) {
         amountCore = f;
         amountAux = f;
      }

      float fVal = MathHelper.wrapDegrees(g - amountCore);
      amountAux = amountCore;
      if (Math.abs(fVal) <= 1.5F) {
         return amountCore;
      }

      float fVal2 = RangesKt.coerceIn(fVal * 0.55F, -25.0F, 25.0F);
      amountCore = MathHelper.wrapDegrees(amountCore + fVal2);
      return amountCore;
   }

   @JvmStatic
   public static final boolean matches(@NotNull ClientPlayerEntity clientPlayerEntity) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      if (ref == null) {
         return false;
      }

      amount_8 = clientPlayerEntity.getYaw();
      amount_9 = clientPlayerEntity.lastYaw;
      amount_10 = clientPlayerEntity.headYaw;
      amount_11 = clientPlayerEntity.lastHeadYaw;
      amount_12 = clientPlayerEntity.bodyYaw;
      amount_13 = clientPlayerEntity.lastBodyYaw;
      flagMain = true;
      float fVal = Float.isNaN(amountCore) ? refAlt.getFloatAlt() : amountCore;
      float fVal2 = Float.isNaN(amountAux) ? fVal : amountAux;
      float fVal3 = Float.isNaN(amountSub) ? fVal : amountSub;
      clientPlayerEntity.headYaw = fVal;
      clientPlayerEntity.lastHeadYaw = fVal2;
      clientPlayerEntity.bodyYaw = fVal3;
      clientPlayerEntity.lastBodyYaw = Float.isNaN(amountExtra) ? fVal3 : amountExtra;
      return true;
   }

   @JvmStatic
   public static final void applyNext(@NotNull ClientPlayerEntity clientPlayerEntity) {
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      if (flagMain) {
         flagMain = false;
         clientPlayerEntity.setYaw(amount_8);
         clientPlayerEntity.lastYaw = amount_9;
         clientPlayerEntity.headYaw = amount_10;
         clientPlayerEntity.lastHeadYaw = amount_11;
         clientPlayerEntity.bodyYaw = amount_12;
         clientPlayerEntity.lastBodyYaw = amount_13;
      }
   }

   @JvmStatic
   public static final void updateMain() {
      ref = null;
      amountSub = Float.NaN;
      amountExtra = Float.NaN;
      amountCore = Float.NaN;
      amountAux = Float.NaN;
      REFAlt.update();
      if (flagAlt) {
         updateExt();
      }

      flag = false;
      floatVal = null;
      floatValAlt = null;
   }

   public final boolean matches(@NotNull Object object) {
      Intrinsics.checkNotNullParameter(object, "");
      return obj == object;
   }

   public final void apply(@NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      RotationManager.function0 = function0;
   }

   public final boolean checkAlt() {
      return function0 != null ? (Boolean)function0.invoke() : false;
   }

   public final void apply(@NotNull Object object, @NotNull Function1<? super RotationManager, Unit> function1) {
      Intrinsics.checkNotNullParameter(object, "");
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag2 = false;
      function1.invoke(this);
   }

   public final void apply(@NotNull IRotationRequest arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ref = arg;
      REFAlt.update();
      this.update_12();
   }

   public final MouseLook getAlt() {
      double dVal;
      boolean flag2;
      MouseLook mouseLook;
      MouseLook.Companion companion;
      label20: {
         companion = MouseLook.REF;
         Object obj2 = Lambda.REF.getMinecraftClient().options.getMouseSensitivity().getValue();
         Intrinsics.checkNotNullExpressionValue(obj2, "");
         dVal = ((Number)obj2).doubleValue();
         if (Lambda.REF.getMinecraftClient().options.getPerspective().isFirstPerson()) {
            ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
            if (player2 != null ? player2.isUsingItem() : false) {
               flag2 = true;
               break label20;
            }
         }

         flag2 = false;
      }

      double dVal2 = companion.computeDouble(dVal, flag2);
      Object obj3 = Lambda.REF.getMinecraftClient().options.getInvertMouseX().getValue();
      Intrinsics.checkNotNullExpressionValue(obj3, "");
      boolean flag3 = (Boolean)obj3;
      Object obj4 = Lambda.REF.getMinecraftClient().options.getInvertMouseY().getValue();
      Intrinsics.checkNotNullExpressionValue(obj4, "");
      mouseLook = new MouseLook(dVal2, flag3, (Boolean)obj4);
      return mouseLook;
   }

   public final void update_12() {
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      if (player2 != null) {
         ClientPlayerEntity player3 = player2;
         IRotationRequest iRotationRequest = ref;
         if (iRotationRequest == null) {
            refAlt = new Rotation(player3.getYaw(), player3.getPitch());
         } else {
            Rotation rot = refAlt;
            Double dObj = iRotationRequest.getDouble();
            double dVal = dObj != null ? dObj : rot.getDoubleNext();
            Double dObj2 = iRotationRequest.getDoubleAlt();
            Rotation rot2 = new Rotation(dVal, dObj2 != null ? dObj2 : rot.getDouble());
            Rotation rot3;
            if (iRotationRequest.check()) {
               REFAlt.update();
               rot3 = rot2;
            } else {
               RotationConfig rotationConfig = iRotationRequest.get();
               MouseHand.Limits limits = new MouseHand.Limits(rotationConfig.getDoubleAlt(), rotationConfig.getDoubleNext(), rotationConfig.getDouble());
               MouseHand.Step step = REFAlt.compute(rot, rot2, this.getAlt(), limits, longVal);
               REFAlt.apply(step);
               rot3 = this.getAlt().compute(rot, step.getIntAlt(), step.getInt());
            }

            Rotation rot4 = rot3;
            refAlt = new Rotation(
               iRotationRequest.getDouble() != null ? rot4.getDoubleNext() : rot.getDoubleNext(), iRotationRequest.getDoubleAlt() != null ? rot4.getDouble() : rot.getDouble()
            );
            if (!iRotationRequest.check() && this.getAlt().matches(refAlt, rot2)) {
               ref = null;
               REFAlt.update();
            }
         }
      }
   }

   @JvmStatic
   public static final void updateNext() {
      refMain = refNext;
      refNext = refAlt;
      REFAlt.update();
      REF.updateAlt();
   }

   @JvmStatic
   public static final void apply(@NotNull Input input) {
      Intrinsics.checkNotNullParameter(input, "");
      Float fObj = REF.getFloatExtra();
      if (fObj != null) {
         float fVal = fObj;
         ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
         if (player2 != null) {
            ClientPlayerEntity player3 = player2;
            float fVal2 = input.getMovementInput().y;
            float fVal3 = input.getMovementInput().x;
            if (fVal2 != 0.0F || fVal3 != 0.0F) {
               float fVal4 = player3.getYaw();
               double dVal = Math.toRadians(fVal) + Math.atan2(-fVal3, fVal2);
               double dVal2 = dVal - Math.toRadians(fVal4);
               double dVal3 = Math.hypot(fVal2, fVal3);
               float fVal5 = (float)(Math.cos(dVal2) * dVal3);
               float fVal6 = (float)(-Math.sin(dVal2) * dVal3);
               ((InputAccessor)input).kuroSetMoveVector(new Vec2f(fVal6, fVal5).normalize());
               input.playerInput = new PlayerInput(
                  fVal5 > 0.0F, fVal5 < 0.0F, fVal6 > 0.0F, fVal6 < 0.0F, input.playerInput.jump(), input.playerInput.sneak(), input.playerInput.sprint()
               );
            }
         }
      }
   }

   static {
      SafeListener.Companion companion = SafeListener.REF;
      Function0 function02 = SafeListener.Companion.Part3.REF;
      boolean flag2 = false;
      SafeListener safeListener = new SafeListener(((Number)function02.invoke()).intValue(), new RotationManager$Part());
      EventFlow.REF.apply(TickEvent.Pre.class, safeListener.getInt(), ev -> { safeListener.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
   }

   public static final long getLong() { return longVal; }
   public static final void apply(long value) { longVal = value; }
   public static final MouseHand getMain() { return REFAlt; }
   public static final void apply(Rotation value) { refAlt = value; }
   public static final void apply(RotationManager self) { self.update_12(); }
   public static final void applyAlt(RotationManager self) { self.updateAlt(); }
}
