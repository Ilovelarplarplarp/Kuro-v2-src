package kuro.util.timer;

import java.util.Optional;
import java.util.Random;
import java.util.function.Function;
import net.minecraft.client.MinecraftClient;

public class TimerComponent2 {
   public final MinecraftClient Bl = MinecraftClient.getInstance();
   public Optional<TimerComponent3> Bm = Optional.empty();
   public Optional<TimerComponent3> Bn = Optional.empty();
   public Optional<TimerComponent4> Bo;
   public Optional<Runnable> Bp;
   public long Bq;
   public boolean Br = false;
   public boolean Bs = false;
   public TimerComponent2.Mode Bt = TimerComponent2.Mode.BE;
   public TimerComponent2.Mode2 Bu = TimerComponent2.Mode2.values()[new Random().nextInt(TimerComponent2.Mode2.values().length - 1)];
   public boolean Bv = false;

   public TimerComponent2(TimerComponent3 arg, TimerComponent3 arg2, long l, TimerComponent2.Mode arg3, Runnable runnable) {
      this.Bm = Optional.of(arg);
      this.Bn = Optional.ofNullable(arg2);
      this.Bo = Optional.of(new TimerComponent4(arg2));
      this.Bq = l;
      this.Bt = arg3;
      this.Bp = Optional.ofNullable(runnable);
   }

   public TimerComponent2(TimerComponent3 arg, TimerComponent4 arg2, long l, TimerComponent2.Mode arg3, Runnable runnable) {
      this.Bm = Optional.of(arg);
      this.Bq = l;
      this.Bo = Optional.ofNullable(arg2);
      this.Bt = arg3;
      this.Bp = Optional.ofNullable(runnable);
   }

   public TimerComponent2(TimerComponent3 arg, long l, Runnable runnable) {
      this.Bn = Optional.ofNullable(arg);
      this.Bo = Optional.of(new TimerComponent4(arg));
      this.Bq = l;
      this.Bp = Optional.ofNullable(runnable);
   }

   public TimerComponent2(TimerComponent3 arg, long l, TimerComponent2.Mode arg2, Runnable runnable) {
      this.Bn = Optional.ofNullable(arg);
      this.Bo = Optional.of(new TimerComponent4(arg));
      this.Bq = l;
      this.Bt = arg2;
      this.Bp = Optional.ofNullable(runnable);
   }

   public TimerComponent2(TimerComponent4 arg, long l, Runnable runnable) {
      this.Bq = l;
      this.Bo = Optional.ofNullable(arg);
      this.Bp = Optional.ofNullable(runnable);
   }

   public TimerComponent2(TimerComponent4 arg, long l, TimerComponent2.Mode arg2, Runnable runnable) {
      this.Bq = l;
      this.Bo = Optional.ofNullable(arg);
      this.Bt = arg2;
      this.Bp = Optional.ofNullable(runnable);
   }

   public MinecraftClient getMinecraftClient() {
      return this.Bl;
   }

   public Optional<TimerComponent3> getOptionalMain() {
      return this.Bm;
   }

   public TimerComponent2 computeNext(Optional<TimerComponent3> optional) {
      this.Bm = optional;
      return this;
   }

   public Optional<TimerComponent3> getOptionalNext() {
      return this.Bn;
   }

   public TimerComponent2 computeMain(Optional<TimerComponent3> optional) {
      this.Bn = optional;
      return this;
   }

   public Optional<TimerComponent4> getOptional() {
      return this.Bo;
   }

   public TimerComponent2 computeAlt(Optional<TimerComponent4> optional) {
      this.Bo = optional;
      return this;
   }

   public Optional<Runnable> getOptionalAlt() {
      return this.Bp;
   }

   public TimerComponent2 compute(Optional<Runnable> optional) {
      this.Bp = optional;
      return this;
   }

   public long getLong() {
      return this.Bq;
   }

   public TimerComponent2 compute(long l) {
      this.Bq = l;
      return this;
   }

   public boolean checkNext() {
      return this.Br;
   }

   public TimerComponent2 compute(boolean bl) {
      this.Br = bl;
      return this;
   }

   public boolean checkAlt() {
      return this.Bs;
   }

   public TimerComponent2 computeAlt(boolean bl) {
      this.Bs = bl;
      return this;
   }

   public TimerComponent2.Mode getAlt() {
      return this.Bt;
   }

   public TimerComponent2 compute(TimerComponent2.Mode arg) {
      this.Bt = arg;
      return this;
   }

   public boolean check() {
      return this.Bv;
   }

   public TimerComponent2 computeNext(boolean bl) {
      this.Bv = bl;
      return this;
   }

   public TimerComponent2 compute(TimerComponent4 arg) {
      this.Bo = Optional.of(arg);
      return this;
   }

   public TimerComponent2 compute(TimerComponent2.Mode2 arg) {
      this.Bu = arg;
      return this;
   }

   public TimerComponent2.Mode2 get() {
      return this.Bu;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException cloneNotSupportedException) {
         throw new RuntimeException(cloneNotSupportedException);
      }
   }

   public enum Mode {
      BD,
      BE;
   }

   public enum Mode2 {
      Bw(float_ -> (float)Math.sin(float_.floatValue() * Math.PI / 2.0)),
      Bx(float_ -> (float)(-(Math.cos(float_.floatValue() * Math.PI) - 1.0) / 2.0)),
      By(float_ -> 1.0F - (1.0F - float_) * (1.0F - float_)),
      Bz(float_ -> 1.0F - (1.0F - float_) * (1.0F - float_) * (1.0F - float_)),
      BA(float_ -> (float)Math.sqrt(1.0F - (float_ - 1.0F) * (float_ - 1.0F)));

      public final Function<Float, Float> BB;

      Mode2(Function<Float, Float> function) {
         this.BB = function;
      }

      public float computeFloat(float f) {
         return this.BB.apply(f);
      }
   }
}
