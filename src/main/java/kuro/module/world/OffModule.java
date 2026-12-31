package kuro.module.world;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent13;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.module.visual.VisualComponent;
import kuro.render.draw.DrawComponent9;
import kuro.render.gl.GlComponent2;
import kuro.render.gui.GuiComponent22;
import kuro.render.gui.GuiComponent30;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public final class OffModule extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent6 ref = new kuro.core.world.WorldComponent6(
      "Color", "Colour of the hit particles and damage numbers, and the hot end of the embers", -41862
   );
   public static final long LONGVAL = 420L;
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Damage Numbers", "Float the damage dealt above the target", true);
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10(
      "Number Size", "Text size of the damage number", 15.0, 8.0, 30.0, 1.0
   );
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Only Players", "Skip mobs", false);
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8(
      "Hit Marker", "Crosshair X that pops on every hit, red with a ring on a kill", true
   );
   public final kuro.core.world.WorldComponent10 refExtra = new kuro.core.world.WorldComponent10(
      "Marker Size", "Length of the hit marker arms", 5.0, 2.0, 12.0, 0.5
   );
   public final kuro.core.world.WorldComponent12 refCore = new kuro.core.world.WorldComponent12(
      "Hit Particles", "Glowing dot burst where your hit lands", "Explosion", getList()
   );
   public final kuro.core.world.WorldComponent10 refAux = new kuro.core.world.WorldComponent10("Particle Count", "Dots per hit", 120.0, 4.0, 120.0, 1.0);
   public final kuro.core.world.WorldComponent10 ref_8 = new kuro.core.world.WorldComponent10(
      "Hit Particle Time", "How long the hit burst lasts, in ms", 700.0, 200.0, 3000.0, 50.0
   );
   public final kuro.core.world.WorldComponent10 ref_9 = new kuro.core.world.WorldComponent10("Particle Size", "Size of the hit particles", 1.0, 0.4, 3.0, 0.05);
   public final kuro.core.world.WorldComponent10 ref_10 = new kuro.core.world.WorldComponent10(
      "Spread Power", "How far the hit particles fly", 1.0, 0.2, 3.0, 0.05
   );
   public final kuro.core.world.WorldComponent12 ref_11 = new kuro.core.world.WorldComponent12(
      "Particle Color",
      "Match Color: the particles use the Color above. Natural: each style keeps its own colours",
      "Match Color",
      List.of("Match Color", "Natural")
   );
   public final kuro.core.world.WorldComponent8 ref_12 = new kuro.core.world.WorldComponent8("Particle Glow", "Soft glow around every hit particle", true);
   public final WorldComponent13 ref_13 = new WorldComponent13();
   public final kuro.core.world.WorldComponent8 ref_14 = new kuro.core.world.WorldComponent8(
      "Burst Limit", "After 5 hits in quick succession, no more hit effects until the first 2 have faded", true
   );
   public final ArrayDeque<Long> arrayDeque = new ArrayDeque<>();
   public boolean flag = false;
   public static final int COUNT = 5;
   public final kuro.core.world.WorldComponent10 ref_15 = new kuro.core.world.WorldComponent10(
      "Max Particles", "Most hit particles alive at once; the oldest bursts vanish first. Lower it if spam-hitting lags", 2000.0, 100.0, 6000.0, 50.0
   );
   public final kuro.core.world.WorldComponent12 ref_16 = new kuro.core.world.WorldComponent12(
      "Particle Quality", "High: smooth, detailed models. Low: simple models and fewer pieces for low-end PCs", "High", List.of("High", "Low")
   );
   public final kuro.core.world.WorldComponent8 ref_17 = new kuro.core.world.WorldComponent8(
      "Embers", "Glowing embers that spray from the hit, fall, bounce off blocks and burn out", true
   );
   public final kuro.core.world.WorldComponent10 ref_18 = new kuro.core.world.WorldComponent10("Ember Count", "Embers per hit", 12.0, 2.0, 40.0, 1.0);
   public final kuro.core.world.WorldComponent10 ref_19 = new kuro.core.world.WorldComponent10("Ember Life", "Seconds an ember burns", 1.6, 0.4, 5.0, 0.1);
   public final kuro.core.world.WorldComponent10 ref_20 = new kuro.core.world.WorldComponent10("Ember Size", "Glow size multiplier", 1.0, 0.4, 3.0, 0.1);
   public final kuro.core.world.WorldComponent6 ref_21 = new kuro.core.world.WorldComponent6(
      "Ember Fade", "Colour embers cool towards (Color is the hot end)", -19641
   );
   public final kuro.core.world.WorldComponent8 ref_22 = new kuro.core.world.WorldComponent8("Ember Physics", "Gravity and bouncing off blocks", true);
   public final kuro.core.world.WorldComponent8 ref_23 = new kuro.core.world.WorldComponent8(
      "Totem Pop Embers", "A big upward ember fountain when a nearby player pops a totem", true
   );
   public final List<OffModule.Part2> list = new ArrayList<>();
   public static final long LONGVALAlt = 900L;
   public static final int COUNTAlt = 200;
   public final List<OffModule.Part> listAlt = new ArrayList<>();
   public static int count;
   public final Random random = new Random();
   public long longVal;
   public boolean flagAlt;
   public final WorldComponent13 ref_24 = new WorldComponent13();

   public static List<String> getList() {
      ArrayList list2 = new ArrayList<>(List.of("Off"));
      list2.addAll(WorldComponent13.LIST);
      return list2;
   }

   public static float computeFloat(LivingEntity livingEntity) {
      return GuiComponent22.computeFloatAlt(livingEntity) + GuiComponent22.computeFloat(livingEntity);
   }

   public OffModule() {
      super("Hit Effects", "Damage numbers, a hit marker, particles and embers where your hits land", RegistryMode.REFMain);
      this.apply(
         this.ref,
         this.ref_11,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.ref_16,
         this.refAux,
         this.ref_15,
         this.ref_14,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_12,
         this.ref_17,
         this.ref_18,
         this.ref_19,
         this.ref_20,
         this.ref_21,
         this.ref_22,
         this.ref_23
      );

      for (kuro.core.world.WorldComponent9 worldComponent9 : List.of(this.ref_18, this.ref_19, this.ref_20, this.ref_21, this.ref_22, this.ref_23)) {
         worldComponent9.compute(this.ref_17::getBoolean);
      }

      this.refExtra.compute(this.refSub::getBoolean);
      this.ref_11.compute(() -> !this.refCore.matches("Off"));
      this.refAux.compute(() -> !this.refCore.matches("Off"));
      this.ref_16.compute(() -> !this.refCore.matches("Off"));
      this.ref_15.compute(() -> !this.refCore.matches("Off"));
      this.ref_8.compute(() -> !this.refCore.matches("Off"));

      for (kuro.core.world.WorldComponent9 worldComponent92 : List.of(this.ref_9, this.ref_10, this.ref_12)) {
         worldComponent92.compute(() -> !this.refCore.matches("Off"));
      }
   }

   @Override
   public void updateAlt() {
      this.list.clear();
      this.listAlt.clear();
      this.ref_13.update();
      RenderComponent9.apply(this);
      RenderComponent9.apply(this.ref_13);
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.list.clear();
      this.listAlt.clear();
      this.ref_13.update();
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         LivingEntity living = arg.getLivingEntity();
         if (living != null && living != this.mc.player && living.isAlive()) {
            if (!this.refMain.getBoolean() || living instanceof PlayerEntity) {
               if (this.check()) {
                  if (this.list.size() > 16) {
                     this.list.remove(0);
                  }

                  OffModule.Part2 part2 = new OffModule.Part2(living.getBoundingBox().getCenter(), 420L, this.list.size() * 31 + living.getId());
                  part2.livingEntityAlt = living;
                  part2.livingEntity = living;
                  part2.vec3dAlt = part2.vec3d.subtract(living.getEntityPos());
                  part2.amount = computeFloat(living);
                  this.list.add(part2);
                  this.longVal = part2.longVal;
                  this.flagAlt = false;
                  if (!this.refCore.matches("Off")) {
                     this.ref_13.flag = this.ref_16.matches("Low");
                     this.ref_13.count = this.ref_15.getDoubleMain().intValue();
                     this.ref_13
                        .apply(
                           living,
                           part2.vec3d,
                           this.refAux.getDoubleMain().intValue(),
                           this.refCore.getTextMain(),
                           this.ref_8.getDoubleMain().floatValue(),
                           this.ref_10.getDoubleMain().floatValue(),
                           this.ref_9.getDoubleMain().floatValue(),
                           living.getId()
                        );
                  }

                  if (this.ref_17.getBoolean()) {
                     this.apply(
                        this.listAlt,
                        this.ref_19.getDoubleMain(),
                        part2.vec3d,
                        this.ref_18.getDoubleMain().intValue(),
                        this.mc.player.getRotationVector(),
                        false
                     );
                  }
               }
            }
         }
      }
   }

   public boolean check() {
      long longVal2 = System.currentTimeMillis();

      while (!this.arrayDeque.isEmpty() && this.arrayDeque.peekFirst() <= longVal2) {
         this.arrayDeque.pollFirst();
      }

      if (!this.ref_14.getBoolean()) {
         this.flag = false;
         return true;
      }

      if (this.flag && this.arrayDeque.size() <= 3) {
         this.flag = false;
      }

      if (this.flag) {
         return false;
      }

      long longVal3 = 420L;
      if (!this.refCore.matches("Off")) {
         longVal3 = Math.max(longVal3, this.ref_8.getDoubleMain().longValue());
      }

      if (this.ref_17.getBoolean()) {
         longVal3 = Math.max(longVal3, (long)(this.ref_19.getDoubleMain() * 1000.0));
      }

      this.arrayDeque.addLast(longVal2 + longVal3);
      if (this.arrayDeque.size() >= 5) {
         this.flag = true;
      }

      return true;
   }

   public void apply(List<OffModule.Part> list, double d, Vec3d vec3d, int i, Vec3d vec3d2, boolean bl) {
      long longVal2 = (long)(d * 1000.0);

      for (int num = 0; num < i && list.size() < 200; num++) {
         double dVal = this.random.nextGaussian() * 0.09;
         double dVal2 = 0.08 + this.random.nextDouble() * 0.14;
         double dVal3 = this.random.nextGaussian() * 0.09;
         if (bl) {
            dVal *= 1.6;
            dVal3 *= 1.6;
            dVal2 += 0.16;
         } else {
            dVal += vec3d2.x * 0.12;
            dVal3 += vec3d2.z * 0.12;
         }

         list.add(
            new OffModule.Part(
               vec3d,
               dVal,
               dVal2,
               dVal3,
               (long)(longVal2 * (0.7 + this.random.nextDouble() * 0.6)),
               this.random.nextFloat(),
               0.7F + this.random.nextFloat() * 0.6F
            )
         );
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && this.ref_17.getBoolean() && this.ref_23.getBoolean() && arg.checkAlt()) {
         if (arg.getPacket() instanceof EntityStatusS2CPacket entityStatusS2CPacket && entityStatusS2CPacket.getStatus() == 35) {
            this.mc
               .execute(
                  () -> {
                     if (this.mc.world != null && this.mc.player != null) {
                        if (entityStatusS2CPacket.getEntity(this.mc.world) instanceof LivingEntity living && living.distanceTo(this.mc.player) < 48.0F) {
                           this.apply(
                              this.listAlt,
                              this.ref_19.getDoubleMain(),
                              living.getBoundingBox().getCenter(),
                              this.ref_18.getDoubleMain().intValue() * 3,
                              Vec3d.ZERO,
                              true
                           );
                        }
                     }
                  }
               );
         }
      }
   }

   public void apply(Vec3d vec3d, float f) {
      if (this.ref_13.check()) {
         RenderComponent9.apply(this.ref_13);
      } else {
         RenderComponent5 renderComponent5 = new RenderComponent5();
         RenderComponent5 renderComponent52 = new RenderComponent5();
         this.ref_13.flag = this.ref_16.matches("Low");
         this.ref_13.apply(this.ref_11.matches("Natural") ? null : this::computeInt, this.ref_12.getBoolean(), true, vec3d, renderComponent5, renderComponent52);
         RenderComponent9.apply(this.ref_13);
         RenderComponent9.apply(this.ref_13, RenderLayers.debugQuads(), renderComponent5);
         RenderComponent9.apply(this.ref_13, RenderComponent15.getRenderLayerMain(), renderComponent52);
      }
   }

   public int computeInt(float f, float g, float h, int i) {
      return this.ref.getInteger() | 0xFF000000;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         this.apply(this.listAlt);

         for (OffModule.Part2 part2 : this.list) {
            if (!part2.flag && part2.livingEntityAlt != null) {
               LivingEntity living = part2.livingEntityAlt;
               float fVal = living.isAlive() ? computeFloat(living) : 0.0F;
               float fVal2 = part2.amount - fVal;
               if (!(fVal2 < 0.5F) || !living.isAlive() || ++part2.countAlt >= 20) {
                  part2.flag = true;
                  part2.amountAlt = Math.max(0.0F, fVal2);
                  part2.flagAlt = !living.isAlive();
                  part2.longValNext = System.currentTimeMillis();
                  part2.livingEntityAlt = null;
                  if (part2.flagAlt) {
                     this.longVal = System.currentTimeMillis();
                     this.flagAlt = true;
                  }
               }
            }
         }
      }
   }

   public void apply(List<OffModule.Part> list) {
      long longVal2 = System.currentTimeMillis();
      list.removeIf(arg -> longVal2 - arg.longVal > arg.longValAlt);
      boolean flag2 = this.ref_22.getBoolean();

      for (OffModule.Part part : list) {
         part.value = part.valueMain;
         part.valueAlt = part.valueSub;
         part.valueNext = part.valueExtra;
         if (!part.flag) {
            part.valueCore *= 0.93;
            part.value_8 *= 0.93;
            part.valueAux = flag2 ? (part.valueAux - 0.028) * 0.96 : part.valueAux * 0.9 + 0.002;
            double dVal = part.valueMain + part.valueCore;
            double dVal2 = part.valueSub + part.valueAux;
            double dVal3 = part.valueExtra + part.value_8;
            if (flag2 && this.mc.world != null) {
               if (this.matches(part.valueMain, dVal2, part.valueExtra)) {
                  dVal2 = part.valueSub;
                  part.valueAux = Math.abs(part.valueAux) < 0.04 ? 0.0 : -part.valueAux * 0.45;
                  part.valueCore *= 0.7;
                  part.value_8 *= 0.7;
                  if (part.valueAux == 0.0 && Math.abs(part.valueCore) + Math.abs(part.value_8) < 0.004) {
                     part.flag = true;
                  }
               }

               if (this.matches(dVal, dVal2, part.valueExtra)) {
                  dVal = part.valueMain;
                  part.valueCore = -part.valueCore * 0.4;
               }

               if (this.matches(dVal, dVal2, dVal3)) {
                  dVal3 = part.valueExtra;
                  part.value_8 = -part.value_8 * 0.4;
               }
            }

            part.valueMain = dVal;
            part.valueSub = dVal2;
            part.valueExtra = dVal3;
         }
      }
   }

   public boolean matches(double d, double e, double f) {
      BlockPos blockPos = BlockPos.ofFloored(d, e, f);
      VoxelShape voxelShape = this.mc.world.getBlockState(blockPos).getCollisionShape(this.mc.world, blockPos);
      if (voxelShape.isEmpty()) {
         return false;
      }

      double dVal = d - blockPos.getX();
      double dVal2 = e - blockPos.getY();
      double dVal3 = f - blockPos.getZ();

      for (Box box : voxelShape.getBoundingBoxes()) {
         if (box.contains(dVal, dVal2, dVal3)) {
            return true;
         }
      }

      return false;
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         Camera camera = this.mc.gameRenderer == null ? null : GlComponent2.computeCamera(this.mc.gameRenderer);
         if (camera != null) {
            Vec3d vec = camera.getCameraPos();

            for (OffModule.Part2 part2 : this.list) {
               part2.apply(arg.getFloat());
            }

            this.apply(vec, arg.getFloat());
            long longVal2 = System.currentTimeMillis();
            this.list
               .removeIf(
                  argVal -> longVal2 - argVal.longVal > argVal.longValAlt
                     && argVal.livingEntityAlt == null
                     && (argVal.amountAlt < 0.5F || argVal.flagAlt || longVal2 - argVal.longValNext > 900L)
               );
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (this.ref_17.getBoolean() && !this.listAlt.isEmpty()) {
            this.applyAlt(System.currentTimeMillis());
         }

         if (this.refSub.getBoolean()) {
            this.apply(System.currentTimeMillis());
         }

         if (this.refAlt.getBoolean()) {
            long longVal2 = System.currentTimeMillis();
            float fVal = GuiComponent30.getFloat();

            for (OffModule.Part2 part2 : this.list) {
               part2.apply(fVal);
               if (part2.flag && !(part2.amountAlt < 0.5F) && !part2.flagAlt) {
                  float fVal2 = Math.clamp((float)(longVal2 - part2.longValNext) / 900.0F, 0.0F, 1.0F);
                  if (!(fVal2 >= 1.0F)) {
                     float[] fValArr = GuiComponent30.compute(part2.vec3d.x, part2.vec3d.y + 0.55F + fVal2 * 0.55F, part2.vec3d.z);
                     if (fValArr != null) {
                        int num = (int)(255.0F * (1.0F - fVal2 * 0.85F));
                        int num2 = this.ref.getInteger() & 16777215 | Math.clamp(num, 0, 255) << 24;
                        String str = "-" + Math.round(part2.amountAlt);
                        float fVal3 = this.refNext.getFloat();
                        WidgetComponent6.apply(str, fValArr[0], fValArr[1], fVal3, num2, -1342177280, 18);
                     }
                  }
               }
            }
         }
      }
   }

   public void applyAlt(long l) {
      float fVal = GuiComponent30.getFloat();
      float fVal2 = this.mc.getWindow().getScaledHeight();
      int num = this.ref.getInteger() | 0xFF000000;
      int num2 = this.ref_21.getInteger() | 0xFF000000;

      for (OffModule.Part part : this.listAlt) {
         float fVal3 = (float)(l - part.longVal) / (float)part.longValAlt;
         if (!(fVal3 >= 1.0F)) {
            double dVal = part.value + (part.valueMain - part.value) * fVal;
            double dVal2 = part.valueAlt + (part.valueSub - part.valueAlt) * fVal;
            double dVal3 = part.valueNext + (part.valueExtra - part.valueNext) * fVal;
            float[] fValArr = GuiComponent30.compute(dVal, dVal2, dVal3);
            if (fValArr != null && !(fValArr[2] <= 0.1F)) {
               float fVal4 = Math.min(1.0F, fVal3 * 8.0F);
               float fVal5 = 1.0F - fVal3 * fVal3;
               float fVal6 = 0.055F * fVal2 / fValArr[2] * this.ref_20.getFloat() * part.amountAlt * fVal4 * (1.0F - 0.45F * fVal3);
               if (!(fVal6 < 0.35F)) {
                  int num3 = WidgetComponent6.computeInt(num, num2, Math.min(1.0F, fVal3 * 1.3F + part.amount * 0.35F));
                  float fVal7 = 0.85F + 0.15F * (float)Math.sin(l / 45.0 + part.amount * 20.0F);
                  if (!part.flag) {
                     float[] fValArr2 = GuiComponent30.compute(dVal - part.valueCore * 1.6, dVal2 - part.valueAux * 1.6, dVal3 - part.value_8 * 1.6);
                     if (fValArr2 != null) {
                        WidgetComponent6.applyExtra(fValArr2[0], fValArr2[1], fValArr[0], fValArr[1], fVal6 * 0.9F, WidgetComponent6.computeInt(num3, 0.35F * fVal5));
                     }
                  }

                  WidgetComponent6.apply(fValArr[0], fValArr[1], fVal6 * 2.8F, WidgetComponent6.computeInt(num3, 0.1F * fVal5 * fVal7));
                  WidgetComponent6.apply(fValArr[0], fValArr[1], fVal6 * 1.7F, WidgetComponent6.computeInt(num3, 0.22F * fVal5 * fVal7));
                  WidgetComponent6.apply(fValArr[0], fValArr[1], fVal6, WidgetComponent6.computeInt(num3, 0.85F * fVal5));
                  WidgetComponent6.apply(fValArr[0], fValArr[1], fVal6 * 0.45F, WidgetComponent6.computeInt(WidgetComponent6.computeInt(num3, -1, 0.7F), fVal5));
               }
            }
         }
      }
   }

   public static int getIntAlt() {
      if (count == 0 && DrawComponent9.getLong() != 0L) {
         count = -1;

         try (InputStream inStream = VisualComponent.computeInputStream("assets/kuroplus/textures/hit_sprites.png")) {
            if (inStream != null) {
               count = DrawComponent9.computeInt(inStream.readAllBytes());
            }
         } catch (IOException ioErr) {
         }
      }

      return count;
   }

   public String getTextAlt() {
      return this.refCore.getTextMain();
   }

   public double getDouble() {
      return this.ref_8.getDoubleMain() / 1000.0;
   }

   public RenderComponent5 compute(boolean bl) {
      this.ref_24.flag = true;
      if (bl) {
         this.ref_24.update();
         if (!this.refCore.matches("Off")) {
            this.ref_24
               .apply(
                  null,
                  Vec3d.ZERO,
                  this.refAux.getDoubleMain().intValue(),
                  this.refCore.getTextMain(),
                  this.ref_8.getDoubleMain().floatValue(),
                  this.ref_10.getDoubleMain().floatValue(),
                  this.ref_9.getDoubleMain().floatValue(),
                  0
               );
         }
      }

      RenderComponent5 renderComponent5 = new RenderComponent5();
      this.ref_24.apply(this.ref_11.matches("Natural") ? null : this::computeInt, this.ref_12.getBoolean(), true, new Vec3d(0.0, 0.0, 4.0), renderComponent5, renderComponent5);
      return renderComponent5;
   }

   public float getFloat() {
      return this.ref_9.getFloat();
   }

   public void apply(long l) {
      long longVal2 = this.flagAlt ? 650L : 320L;
      float fVal = (float)(l - this.longVal) / (float)longVal2;
      if (this.longVal != 0L && !(fVal >= 1.0F)) {
         float fVal2 = this.mc.getWindow().getScaledWidth() * 0.5F;
         float fVal3 = this.mc.getWindow().getScaledHeight() * 0.5F;
         float fVal4 = 1.0F + 0.45F * (1.0F - computeFloat(Math.min(1.0F, fVal * 3.0F)));
         float fVal5 = fVal < 0.4F ? 1.0F : 1.0F - (fVal - 0.4F) / 0.6F;
         int num = this.flagAlt ? -50373 : -1;
         int num2 = WidgetComponent6.computeInt(num, fVal5);
         int num3 = WidgetComponent6.computeInt(-16777216, fVal5 * 0.55F);
         float fVal6 = 3.0F * fVal4;
         float fVal7 = this.refExtra.getFloat() * (this.flagAlt ? 1.4F : 1.0F) * fVal4;
         float fVal8 = 0.7071F;

         for (int num4 = 0; num4 < 4; num4++) {
            float fVal9 = (num4 % 2 == 0 ? 1 : -1) * fVal8;
            float fVal10 = (num4 < 2 ? 1 : -1) * fVal8;
            float fVal11 = fVal2 + fVal9 * fVal6;
            float fVal12 = fVal3 + fVal10 * fVal6;
            float fVal13 = fVal2 + fVal9 * (fVal6 + fVal7);
            float fVal14 = fVal3 + fVal10 * (fVal6 + fVal7);
            WidgetComponent6.applyExtra(fVal11, fVal12, fVal13, fVal14, 2.6F, num3);
            WidgetComponent6.applyExtra(fVal11, fVal12, fVal13, fVal14, 1.4F, num2);
         }

         if (this.flagAlt) {
            WidgetComponent6.apply(fVal2, fVal3, 4.0F + 14.0F * computeFloat(fVal), 1.2F, WidgetComponent6.computeInt(num, fVal5 * 0.8F));
         }
      }
   }

   public static float computeFloat(float f) {
      float fVal = 1.0F - f;
      return 1.0F - fVal * fVal * fVal;
   }

   public static final class Part {
      public double value;
      public double valueAlt;
      public double valueNext;
      public double valueMain;
      public double valueSub;
      public double valueExtra;
      public double valueCore;
      public double valueAux;
      public double value_8;
      public final long longVal;
      public final long longValAlt;
      public final float amount;
      public final float amountAlt;
      public boolean flag;

      public Part(Vec3d vec3d, double d, double e, double f, long l, float g, float h) {
         this.value = this.valueMain = vec3d.x;
         this.valueAlt = this.valueSub = vec3d.y;
         this.valueNext = this.valueExtra = vec3d.z;
         this.valueCore = d;
         this.valueAux = e;
         this.value_8 = f;
         this.longVal = System.currentTimeMillis();
         this.longValAlt = l;
         this.amount = g;
         this.amountAlt = h;
      }
   }

   public static final class Part2 {
      public Vec3d vec3d;
      public LivingEntity livingEntity;
      public Vec3d vec3dAlt = Vec3d.ZERO;
      public final long longVal;
      public final long longValAlt;
      public final int count;
      public LivingEntity livingEntityAlt;
      public float amount;
      public float amountAlt;
      public boolean flag;
      public boolean flagAlt;
      public int countAlt;
      public long longValNext;

      public Part2(Vec3d vec3d, long l, int i) {
         this.vec3d = vec3d;
         this.longVal = System.currentTimeMillis();
         this.longValAlt = l;
         this.count = i;
      }

      public void apply(float f) {
         if (this.livingEntity != null && !this.livingEntity.isRemoved()) {
            this.vec3d = GuiComponent30.computeVec3d(this.livingEntity, f).add(this.vec3dAlt);
         }
      }
   }
}
