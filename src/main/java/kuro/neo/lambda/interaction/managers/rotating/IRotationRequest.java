package kuro.neo.lambda.interaction.managers.rotating;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.config.blocks.RotationConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IRotationRequest {
   @NotNull
   IRotationRequest.Companion REF = IRotationRequest.Companion.REF;

   @Nullable
   Double getDouble();

   @Nullable
   Double getDoubleAlt();

   boolean check();

   int getInt();

   void apply(int i);

   @NotNull
   RotationConfig get();

   @NotNull
   IRotationRequest getAlt();

   final class Builder {
      @Nullable
      public Double doubleVal;
      @Nullable
      public Double doubleValAlt;
      public boolean flag;
      @NotNull
      public RotationConfig ref = RotationConfig.Instant.REF;

      public final void applyAlt(double d) {
         this.doubleVal = d;
      }

      public final void apply(double d) {
         this.doubleValAlt = d;
      }

      public final void apply(@NotNull Rotation arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.doubleVal = arg.getDoubleNext();
         this.doubleValAlt = arg.getDouble();
      }

      public final void apply(double d, double e) {
         this.doubleVal = d;
         this.doubleValAlt = e;
      }

      public final void apply(@NotNull RotationConfig arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
      }

      public final void update() {
         this.flag = true;
      }

      @NotNull
      public final IRotationRequest get() {
         return new IRotationRequest.Builder.Part(this);
      }

      public static final class Part implements IRotationRequest {
      public kuro.neo.lambda.interaction.managers.rotating.IRotationRequest.Builder ref;

         public int count;

         public Part(IRotationRequest.Builder arg) {
            this.ref = arg;
         }

         @Override
         public Double getDouble() {
            return this.ref.doubleVal;
         }

         @Override
         public Double getDoubleAlt() {
            return this.ref.doubleValAlt;
         }

         @Override
         public boolean check() {
            return this.ref.flag;
         }

         @Override
         public int getInt() {
            return this.count;
         }

         @Override
         public void apply(int i) {
            this.count = i;
         }

         @Override
         public RotationConfig get() {
            return this.ref.ref;
         }

         @Override
         public IRotationRequest getAlt() {
            RotationManager.REF.apply(this);
            return this;
         }
      }
   }

   final class Companion {
      public static final kuro.neo.lambda.interaction.managers.rotating.IRotationRequest.Companion REF = new kuro.neo.lambda.interaction.managers.rotating.IRotationRequest.Companion();

      @NotNull
      public final IRotationRequest compute(@NotNull Function1<? super IRotationRequest.Builder, Unit> function1) {
         Intrinsics.checkNotNullParameter(function1, "");
         boolean flag2 = false;
         IRotationRequest.Builder builder = new IRotationRequest.Builder();
         function1.invoke(builder);
         return builder.get();
      }
   }
}
