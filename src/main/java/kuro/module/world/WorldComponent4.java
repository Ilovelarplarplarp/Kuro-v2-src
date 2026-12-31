package kuro.module.world;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kuro.render.fx.FxComponent;
import kuro.render.fx.FxComponent2;
import kuro.render.fx.FxComponent3;
import kuro.render.fx.FxComponent4;
import kuro.render.gl.GlComponent2;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

public final class WorldComponent4 extends FxComponent4 {
   public final kuro.core.world.WorldComponent12 ref = this.compute("Style", "Ribbons", "Sparks", "Cards", "Monogram", "Crypto");
   public final kuro.core.world.WorldComponent6 refAlt = this.compute("Color");
   public final kuro.core.world.WorldComponent10 refNext = this.compute("Length", 1.5, 0.4, 5.0);
   public final kuro.core.world.WorldComponent10 refMain = this.compute("Size", 1.0, 0.4, 2.5);
   public final kuro.core.world.WorldComponent8 refSub = this.compute("You", true);
   public final kuro.core.world.WorldComponent8 refExtra = this.compute("Other Players", true);
   public final kuro.core.world.WorldComponent10 refCore = this.compute("Range", 32.0, 4.0, 64.0);
   public final Map<UUID, WorldComponent4.Part> map = new HashMap<>();
   public final List<WorldComponent4.Entry2> list = new ArrayList<>();

   public WorldComponent4() {
      super("Trails", "Ribbons, sparks, cards, monograms or coins trailing behind players");
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.map.clear();
      this.list.clear();
   }

   public boolean matches(PlayerEntity playerEntity) {
      if (!playerEntity.isAlive() || playerEntity.isSpectator()) {
         return false;
      } else {
         return playerEntity == this.mc.player
            ? this.refSub.getBoolean() && !this.mc.options.getPerspective().isFirstPerson()
            : this.refExtra.getBoolean() && playerEntity.squaredDistanceTo(this.mc.player) <= this.refCore.getDoubleMain() * this.refCore.getDoubleMain();
      }
   }

   @Override
   public void updateMain() {
      float fVal = this.refNext.getFloat();
      FxComponent.Entry mapEntry = FxComponent.compute(this.refAlt.getInteger() | 0xFF000000);
      this.map.keySet().removeIf(uUID -> this.mc.world.getPlayerByUuid(uUID) == null);

      for (PlayerEntity player2 : this.mc.world.getPlayers()) {
         if (!this.matches(player2)) {
            this.map.remove(player2.getUuid());
         } else {
            WorldComponent4.Part part = this.map.computeIfAbsent(player2.getUuid(), uUID -> new WorldComponent4.Part());
            Vec3d vec = player2.getEntityPos();
            WorldComponent4.Entry mapEntry2 = part.deque.peekLast();
            double dVal = mapEntry2 == null ? 1.0 : vec.squaredDistanceTo(mapEntry2.value, mapEntry2.valueAlt, mapEntry2.valueNext);
            if (dVal > 4.0E-4) {
               part.deque.addLast(new WorldComponent4.Entry(vec.x, vec.y, vec.z, this.getFloatAlt()));
            }

            while (!part.deque.isEmpty() && this.getFloatAlt() - part.deque.peekFirst().amount > fVal) {
               part.deque.removeFirst();
            }

            if (!(dVal < 0.0025000000000000005)) {
               float fVal2 = player2.getHeight();
               float fVal3 = player2.getWidth();
               switch (this.ref.getTextMain()) {
                  case "Sparks":
                     for (int num = 0; num < 2; num++) {
                        this.compute(vec.x + (Math.random() - 0.5) * fVal3, vec.y + Math.random() * fVal2, vec.z + (Math.random() - 0.5) * fVal3)
                           .compute((Math.random() - 0.5) * 0.4, 0.15 + Math.random() * 0.3, (Math.random() - 0.5) * 0.4)
                           .computeNext(-0.25)
                           .compute(1.4)
                           .computeSub(0.45)
                           .computeAlt(fVal)
                           .computeAlt(0.07 * this.refMain.getDoubleMain(), 0.0)
                           .compute(mapEntry.getIntAlt(), mapEntry.getIntNext())
                           .compute(Math.random() < 0.3 ? FxComponent2.Mode.aBB : FxComponent2.Mode.aBz);
                     }
                     break;
                  case "Cards":
                  case "Monogram":
                  case "Crypto":
                     if (part.vec3d == null || !(vec.squaredDistanceTo(part.vec3d) < 0.81)) {
                        part.vec3d = vec;
                        float fVal4 = (float)Math.random();
                        this.list
                           .add(
                              new WorldComponent4.Entry2(
                                 vec.x + (fVal4 - 0.5) * fVal3 * 1.6,
                                 vec.y + 0.25 + Math.random() * fVal2 * 0.55,
                                 vec.z + (Math.random() - 0.5) * fVal3 * 1.6,
                                 this.getFloatAlt(),
                                 part.count++,
                                 fVal4
                              )
                           );
                     }
               }
            }
         }
      }
   }

   @Override
   public void apply(FxComponent3 arg) {
      int num = this.refAlt.getInteger() | 0xFF000000;
      FxComponent.Entry mapEntry = FxComponent.compute(num);
      float fVal = this.refNext.getFloat();
      float fVal2 = this.refMain.getFloat();
      if (!this.ref.matches("Ribbons")) {
         if (!this.list.isEmpty()) {
            float fVal3 = fVal * 2.0F;
            this.list.removeIf(argVal -> this.getFloatAlt() - argVal.amount > fVal3);
            Vec3d vec = GlComponent2.computeCamera(this.mc.gameRenderer).getCameraPos();
            this.list
               .sort(
                  (argVal, arg2) -> Double.compare(
                     vec.squaredDistanceTo(arg2.value, arg2.valueAlt, arg2.valueNext), vec.squaredDistanceTo(argVal.value, argVal.valueAlt, argVal.valueNext)
                  )
               );
            boolean flag = this.ref.matches("Cards");
            int num2 = this.ref.matches("Crypto") ? 1 : 0;

            for (WorldComponent4.Entry2 entry2 : this.list) {
               float fVal4 = this.getFloatAlt() - entry2.amount;
               float fVal5 = fVal4 / fVal3;
               float fVal6 = FxComponent.computeFloat(0.0F, 0.015F, fVal5)
                  * (1.0F - FxComponent.computeFloat(0.9F, 1.0F, fVal5))
                  * arg.computeFloat(entry2.value, entry2.valueAlt, entry2.valueNext);
               if (!(fVal6 <= 0.01F)) {
                  float fVal7 = FxComponent.computeFloat(fVal4 * 5.0F) * (1.0F - 0.35F * FxComponent.computeFloat(0.65F, 1.0F, fVal5));
                  double dVal = entry2.valueAlt - FxComponent.computeFloatAlt(fVal5) * 0.18 + Math.sin(fVal4 * 1.7 + entry2.amountAlt * 9.0F) * 0.04;
                  Quaternionf quat = new Quaternionf()
                     .rotateY(entry2.amountAlt * (float) (Math.PI * 2) + fVal4 * (flag ? 1.1F : 2.4F))
                     .rotateX((float)Math.sin(fVal4 * 1.3 + entry2.amountAlt * 7.0F) * (flag ? 0.9F : 0.25F))
                     .rotateZ((entry2.amountAlt - 0.5F) * 0.6F);
                  arg.apply(entry2.value, dVal, entry2.valueNext, 0.32F * fVal2 * fVal7, FxComponent.computeIntNext(num, 0.22F * fVal6));
                  if (flag) {
                     arg.apply(entry2.value, dVal, entry2.valueNext, quat, entry2.count, 0.42F * fVal2 * fVal7, num, fVal6);
                  } else {
                     arg.apply(entry2.value, dVal, entry2.valueNext, quat, num2, entry2.count, 0.17F * fVal2 * fVal7, num, fVal6);
                  }
               }
            }
         }
      } else {
         for (Map.Entry mapEntry2 : this.map.entrySet()) {
            PlayerEntity player2 = this.mc.world.getPlayerByUuid((UUID)mapEntry2.getKey());
            if (player2 != null && !((WorldComponent4.Part)mapEntry2.getValue()).deque.isEmpty()) {
               Vec3d vec2 = this.computeVec3d(player2);
               float fVal8 = player2.getHeight();

               for (int num3 = 0; num3 < 3; num3++) {
                  double dVal2 = vec2.x;
                  double dVal3 = vec2.y + fVal8 * (0.22 + 0.3 * num3);
                  double dVal4 = vec2.z;
                  float fVal9 = 1.0F;
                  Iterator iter = ((WorldComponent4.Part)mapEntry2.getValue()).deque.descendingIterator();

                  while (iter.hasNext()) {
                     WorldComponent4.Entry mapEntry3 = (WorldComponent4.Entry)iter.next();
                     float fVal10 = (this.getFloatAlt() - mapEntry3.amount) / fVal;
                     float fVal11 = (float)Math.pow(Math.max(0.0F, 1.0F - fVal10), 1.6);
                     double dVal5 = mapEntry3.valueAlt + fVal8 * (0.22 + 0.3 * num3) + Math.sin(mapEntry3.amount * 5.0F + num3 * 2.1) * 0.07 * fVal10 * 3.0;
                     arg.apply(
                        dVal2,
                        dVal3,
                        dVal4,
                        mapEntry3.value,
                        dVal5,
                        mapEntry3.valueNext,
                        0.14F * fVal2,
                        FxComponent.computeIntNext(num, 0.22F * fVal9),
                        FxComponent.computeIntNext(num, 0.22F * fVal11)
                     );
                     arg.apply(
                        dVal2,
                        dVal3,
                        dVal4,
                        mapEntry3.value,
                        dVal5,
                        mapEntry3.valueNext,
                        0.03F * fVal2 * (0.4F + 0.6F * fVal11),
                        FxComponent.computeIntNext(mapEntry.getIntAlt(), 0.95F * fVal9),
                        FxComponent.computeIntNext(mapEntry.getIntAlt(), 0.95F * fVal11)
                     );
                     dVal2 = mapEntry3.value;
                     dVal3 = dVal5;
                     dVal4 = mapEntry3.valueNext;
                     fVal9 = fVal11;
                  }
               }
            }
         }
      }
   }

   public record Entry(double value, double valueAlt, double valueNext, float amount) {

      public double valueNextAlt() {
         return this.value;
      }

      public double getDouble() {
         return this.valueAlt;
      }

      public double getDoubleAlt() {
         return this.valueNext;
      }

      public float amountAlt() {
         return this.amount;
      }
   }

   public record Entry2(double value, double valueAlt, double valueNext, float amount, int count, float amountAlt) {

      public double valueNextAlt() {
         return this.value;
      }

      public double getDoubleAlt() {
         return this.valueAlt;
      }

      public double getDouble() {
         return this.valueNext;
      }

      public float amountAltAlt() {
         return this.amount;
      }

      public int countAlt() {
         return this.count;
      }

      public float getFloat() {
         return this.amountAlt;
      }
   }

   public static final class Part {
      public final Deque<WorldComponent4.Entry> deque = new ArrayDeque<>();
      public Vec3d vec3d;
      public int count;
   }
}
