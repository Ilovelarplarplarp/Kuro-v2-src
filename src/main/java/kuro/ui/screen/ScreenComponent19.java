package kuro.ui.screen;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import kuro.cosmetics.knife.KnifeComponent7;
import kuro.module.registry.RegistryComponent;
import kuro.module.render.RenderComponent13;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent17;
import kuro.module.world.WorldComponent;
import kuro.module.world.WorldComponent11;
import kuro.module.world.WorldComponent17;
import kuro.module.world.WorldComponent18;
import kuro.module.world.WorldComponent20;
import kuro.module.world.WorldComponent3;
import kuro.module.world.WorldComponent34;
import kuro.module.world.WorldComponent38;
import kuro.render.gl.GlComponent7;
import kuro.render.gui.GuiComponent30;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.EndMain;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class ScreenComponent19 {
   public static final List<Consumer<ScreenComponent19.Contract>> abK = new CopyOnWriteArrayList<>();

   public static void update() {
      WorldRenderEvents.END_MAIN.register((EndMain)worldRenderContext -> ScreenComponent6.apply("esp world", () -> applyNext(worldRenderContext)));
   }

   public static void applyNext(WorldRenderContext worldRenderContext) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.world != null && minecraftClient.player != null) {
         ScreenComponent20.update();
         Vec3d vec = worldRenderContext.worldState().cameraRenderState.pos;
         ArrayList list2 = new ArrayList();
         ArrayList list3 = new ArrayList();
         float fVal = minecraftClient.getWindow().getMinimumLineWidth();
         float fVal2 = minecraftClient.getRenderTickCounter().getTickProgress(true);
         KnifeComponent7.apply(worldRenderContext, vec, fVal2);
         WorldComponent20 worldComponent20 = RegistryComponent.REF.compute(WorldComponent20.class);
         if (worldComponent20 != null && worldComponent20.check_36() && worldComponent20.checkAlt()) {
            float fVal3 = worldComponent20.refAux.getBoolean() ? worldComponent20.ref_8.getFloat() : 0.0F;

            for (Entity entity2 : minecraftClient.world.getEntities()) {
               int num = worldComponent20.computeIntAlt(entity2);
               if (num != 0) {
                  float fVal4 = entity2 instanceof ItemEntity ? 0.18F : 0.05F;
                  list2.add(
                     new ScreenComponent19.Entry(
                        GuiComponent30.computeBoxAlt(entity2, fVal2).expand(fVal4), num | 0xFF000000, fVal * worldComponent20.ref_15.getFloat(), fVal3
                     )
                  );
               }
            }
         }

         WorldComponent38 worldComponent38 = RegistryComponent.REF.compute(WorldComponent38.class);
         if (worldComponent38 != null && worldComponent38.check_36() && worldComponent38.ref.matches("3D")) {
            float fVal5 = worldComponent38.refNext.getBoolean() ? worldComponent38.refMain.getFloat() : 0.0F;

            for (Entity entity3 : minecraftClient.world.getEntities()) {
               int num2 = worldComponent38.computeInt(entity3);
               if (num2 != 0) {
                  list2.add(
                     new ScreenComponent19.Entry(
                        GuiComponent30.computeBoxAlt(entity3, fVal2).expand(0.18), num2 | 0xFF000000, fVal * worldComponent38.refSub.getFloat(), fVal5
                     )
                  );
               }
            }
         }

         WorldComponent3 worldComponent3 = RegistryComponent.REF.compute(WorldComponent3.class);
         if (worldComponent3 != null && worldComponent3.check_36()) {
            float fVal6 = worldComponent3.getFloat();
            float fVal7 = fVal * worldComponent3.refNext.getFloat();
            boolean flag = worldComponent3.check();

            for (WorldComponent3.Entry2 entry2 : worldComponent3.getList()) {
               float fVal8 = worldComponent3.computeFloat(entry2.boxAlt(), vec);
               list2.add(
                  new ScreenComponent19.Entry(entry2.boxAlt(), ScreenComponent20.computeInt(entry2.countAlt() | 0xFF000000, fVal8), fVal7, fVal6 * fVal8, flag)
               );
            }
         }

         WorldComponent34 worldComponent34 = RegistryComponent.REF.compute(WorldComponent34.class);
         if (worldComponent34 != null && worldComponent34.check_36()) {
            float fVal9 = worldComponent34.ref_22.getBoolean() ? worldComponent34.ref_24.getFloat() : 0.0F;
            boolean flag2 = worldComponent34.ref_23.getBoolean();
            if (fVal9 > 0.0F || flag2) {
               float fVal10 = fVal * worldComponent34.ref_25.getFloat();

               for (WorldComponent34.Entry mapEntry : worldComponent34.getList()) {
                  list2.add(new ScreenComponent19.Entry(mapEntry.boxAlt(), mapEntry.countAlt() | 0xFF000000, fVal10, fVal9, flag2));
               }
            }
         }

         WorldComponent18 worldComponent18 = RegistryComponent.REF.compute(WorldComponent18.class);
         if (worldComponent18 != null && worldComponent18.check_36()) {
            long longVal = System.nanoTime();
            double dVal = worldComponent18.refSub.getDoubleMain() * 1000000.0;
            int num3 = worldComponent18.refAlt.getBoolean() ? ScreenComponent20.count : worldComponent18.refNext.getInteger() | 0xFF000000;
            float fVal11 = fVal * worldComponent18.refExtra.getFloat();
            double dVal2 = worldComponent18.refMain.getDoubleMain();

            for (WorldComponent18.Entry mapEntry2 : worldComponent18.getList()) {
               double dVal3 = Math.max(0.0, Math.min(1.0, (longVal - mapEntry2.longValAlt()) / dVal));
               double dVal4 = 1.0 - Math.pow(1.0 - dVal3, 3.0);
               float fVal12 = (float)((1.0 - dVal3) * (1.0 - dVal3));
               if (!(fVal12 <= 0.02F)) {
                  apply(
                     list3,
                     mapEntry2.valueNextAlt(),
                     mapEntry2.getDoubleAlt(),
                     mapEntry2.getDouble(),
                     0.25 + (dVal2 - 0.25) * dVal4,
                     ScreenComponent20.computeInt(num3, fVal12 * 0.9F),
                     fVal11,
                     36
                  );
                  apply(
                     list3,
                     mapEntry2.valueNextAlt(),
                     mapEntry2.getDoubleAlt(),
                     mapEntry2.getDouble(),
                     0.15 + (dVal2 * 0.65 - 0.15) * dVal4,
                     ScreenComponent20.computeInt(num3, fVal12 * 0.35F),
                     fVal11 * 0.7F,
                     28
                  );
               }
            }
         }

         WorldComponent11 worldComponent11 = RegistryComponent.REF.compute(WorldComponent11.class);
         if (worldComponent11 != null && worldComponent11.check_36()) {
            worldComponent11.apply(fVal2);
            int num4 = worldComponent11.refCore.getBoolean() ? ScreenComponent20.count : worldComponent11.refAux.getInteger() | 0xFF000000;
            float fVal13 = fVal * worldComponent11.ref_8.getFloat();

            for (WorldComponent11.Entry mapEntry3 : worldComponent11.getList()) {
               if (worldComponent11.refExtra.getBoolean()) {
                  List list4 = mapEntry3.listAlt();

                  for (int num5 = mapEntry3.flagAlt() ? 1 : 0; num5 + 1 < list4.size(); num5++) {
                     Vec3d vec2 = (Vec3d)list4.get(num5);
                     Vec3d vec3 = (Vec3d)list4.get(num5 + 1);
                     list3.add(new ScreenComponent19.Entry2(vec2.x, vec2.y, vec2.z, vec3.x, vec3.y, vec3.z, num4, fVal13));
                  }
               }

               if (worldComponent11.ref_9.getBoolean() && mapEntry3.boxAlt() != null) {
                  list2.add(new ScreenComponent19.Entry(mapEntry3.boxAlt(), num4, fVal13, 0.0F));
               }
            }
         }

         WorldComponent worldComponent = RegistryComponent.REF.compute(WorldComponent.class);
         if (worldComponent != null && worldComponent.check_36() && worldComponent.ref_12.matches("Cards")) {
            LivingEntity living = worldComponent.getLivingEntity();
            if (living != null) {
               Vec3d vec4 = GuiComponent30.computeVec3d(living, fVal2).subtract(vec);
               int num6 = worldComponent.getIntAlt();
               int num7 = worldComponent.ref_17.getInteger() | 0xFF000000;
               boolean flag3 = worldComponent.ref_16.getBoolean();

               for (int num8 = 1; num8 <= 2; num8++) {
                  int num9 = num8;
                  RenderLayer renderLayer2 = num8 == 2
                     ? RenderComponent15.computeRenderLayerAlt(flag3)
                     : (flag3 ? RenderComponent15.getRenderLayerNext() : RenderComponent15.getRenderLayer());
                  GlComponent7.apply(
                     worldRenderContext,
                     renderLayer2,
                     (entry, vertexConsumer) -> {
                        RenderComponent17.Es = num9;

                        try {
                           RenderComponent17.apply(
                              vertexConsumer,
                              entry.getPositionMatrix(),
                              vec4,
                              living,
                              worldComponent.ref_13.getDoubleMain().intValue(),
                              worldComponent.ref_15.getFloat(),
                              num6,
                              num7,
                              1.0F,
                              worldComponent.ref_14.getFloat()
                           );
                        } finally {
                           RenderComponent17.Es = 0;
                        }
                     }
                  );
               }
            }
         }

         if (worldComponent != null && worldComponent.check_36() && worldComponent.ref_12.matches("Monogram")) {
            LivingEntity living2 = worldComponent.getLivingEntity();
            if (living2 != null) {
               Vec3d vec5 = GuiComponent30.computeVec3d(living2, fVal2).subtract(vec);
               boolean flag4 = worldComponent.ref_16.getBoolean();
               apply(worldRenderContext, flag4 ? RenderComponent15.getRenderLayerNext() : RenderComponent15.getRenderLayer(), 1, vec5, living2, worldComponent);
               apply(worldRenderContext, RenderComponent15.computeRenderLayerAlt(flag4), 2, vec5, living2, worldComponent);
            }
         }

         if (worldComponent != null && worldComponent.check_36() && worldComponent.refNext.getBoolean() && !worldComponent.refMain.getBoolean()) {
            LivingEntity living3 = worldComponent.getLivingEntity();
            if (living3 != null) {
               Box box2 = GuiComponent30.computeBox(living3, fVal2);
               double dVal5 = System.currentTimeMillis() % 1800L / 1800.0;
               double dVal6 = 0.5 - 0.5 * Math.cos(dVal5 * Math.PI * 2.0);
               double dVal7 = box2.minY + (box2.maxY - box2.minY) * dVal6;
               double dVal8 = Math.max(box2.getLengthX(), box2.getLengthZ()) * 0.65;
               int num10 = worldComponent.getIntAlt();
               apply(list3, (box2.minX + box2.maxX) * 0.5, dVal7, (box2.minZ + box2.maxZ) * 0.5, dVal8, num10, fVal * 1.6F, 36);
               apply(
                  list3,
                  (box2.minX + box2.maxX) * 0.5,
                  box2.minY + 0.02,
                  (box2.minZ + box2.maxZ) * 0.5,
                  dVal8 * 0.9,
                  ScreenComponent20.computeInt(num10, 0.35F),
                  fVal,
                  28
               );
            }
         }

         WorldComponent17 worldComponent17 = RegistryComponent.REF.compute(WorldComponent17.class);
         if (worldComponent17 != null && worldComponent17.check_36() && worldComponent17.ref.getBoolean()) {
            double dVal9 = Math.min(worldComponent17.refSub.getDoubleMain(), 256.0);
            double dVal10 = dVal9 * dVal9;
            Vec3d vec6 = minecraftClient.player.getEntityPos();

            for (WorldComponent17.Entry mapEntry4 : worldComponent17.getList()) {
               double dVal11 = mapEntry4.valueNextAlt() - vec6.x;
               double dVal12 = mapEntry4.getDoubleAlt() - vec6.z;
               double dVal13 = mapEntry4.getDouble() - vec6.y;
               if (!(dVal11 * dVal11 + dVal13 * dVal13 + dVal12 * dVal12 > dVal10)) {
                  int num11 = mapEntry4.countAlt() | 0xFF000000;
                  list3.add(
                     new ScreenComponent19.Entry2(
                        mapEntry4.valueNextAlt(),
                        mapEntry4.getDouble(),
                        mapEntry4.getDoubleAlt(),
                        mapEntry4.valueNextAlt(),
                        mapEntry4.getDouble() + 64.0,
                        mapEntry4.getDoubleAlt(),
                        ScreenComponent20.computeInt(num11, 0.75F),
                        fVal * 1.4F
                     )
                  );
                  list2.add(
                     new ScreenComponent19.Entry(
                        new Box(
                           mapEntry4.valueNextAlt() - 0.35,
                           mapEntry4.getDouble(),
                           mapEntry4.getDoubleAlt() - 0.35,
                           mapEntry4.valueNextAlt() + 0.35,
                           mapEntry4.getDouble() + 0.7,
                           mapEntry4.getDoubleAlt() + 0.35
                        ),
                        num11,
                        fVal,
                        0.2F
                     )
                  );
               }
            }
         }

         if (!abK.isEmpty()) {
            float fVal14 = fVal;
            ScreenComponent19.Contract contract = (d, e, g, h, i, j, k, l) -> list3.add(new ScreenComponent19.Entry2(d, e, g, h, i, j, k, fVal14 * l));

            for (Consumer consumer : abK) {
               consumer.accept(contract);
            }
         }

         if (!list2.isEmpty() || !list3.isEmpty()) {
            MatrixStack matrixStack = worldRenderContext.matrices();
            RenderLayer renderLayer3 = RenderComponent15.getRenderLayerMain();
            RenderLayer renderLayer4 = RenderComponent15.getRenderLayerAlt();
            GlComponent7.applyAlt(worldRenderContext, renderLayer3, (entry, vertexConsumer) -> {
               Matrix4f elem = entry.getPositionMatrix();

               for (ScreenComponent19.Entry elem2 : (Iterable<ScreenComponent19.Entry>)list2) {
                  if (elem2.abO > 0.0F) {
                     float elem3 = elem2.abO * computeFloat(elem2.abL, vec);
                     apply(vertexConsumer, elem, elem2.abL.offset(-vec.x, -vec.y, -vec.z), ScreenComponent20.computeInt(elem2.abM | 0xFF000000, elem3));
                  }
               }
            });
            GlComponent7.applyAlt(
               worldRenderContext,
               renderLayer4,
               (entry, vertexConsumer) -> {
                  for (ScreenComponent19.Entry elem2 : (Iterable<ScreenComponent19.Entry>)list2) {
                     if (elem2.abP) {
                        apply(entry, vertexConsumer, elem2.abL.offset(-vec.x, -vec.y, -vec.z), elem2.abM, computeFloat(elem2.abL, vec, elem2.abN));
                     }
                  }

                  for (ScreenComponent19.Entry2 elem4 : (Iterable<ScreenComponent19.Entry2>)list3) {
                     float elem3 = (float)(elem4.abQ - vec.x);
                     float elem5 = (float)(elem4.abR - vec.y);
                     float fVal15 = (float)(elem4.abS - vec.z);
                     float elem6 = (float)(elem4.abT - vec.x);
                     float elem7 = (float)(elem4.abU - vec.y);
                     float elem8 = (float)(elem4.abV - vec.z);
                     float fVal16 = elem6 - elem3;
                     float elem9 = elem7 - elem5;
                     float elem10 = elem8 - fVal15;
                     float elem11 = (float)Math.sqrt(fVal16 * fVal16 + elem9 * elem9 + elem10 * elem10);
                     if (!(elem11 < 1.0E-4F)) {
                        apply(
                           entry,
                           vertexConsumer,
                           elem4.abW,
                           elem4.abX,
                           elem3,
                           elem5,
                           fVal15,
                           elem6,
                           elem7,
                           elem8,
                           fVal16 / elem11,
                           elem9 / elem11,
                           elem10 / elem11
                        );
                     }
                  }
               }
            );
         }
      }
   }

   public static void apply(WorldRenderContext worldRenderContext, RenderLayer renderLayer, int i, Vec3d vec3d, LivingEntity livingEntity, WorldComponent arg) {
      GlComponent7.apply(
         worldRenderContext,
         renderLayer,
         (entry, vertexConsumer) -> {
            RenderComponent13.Es = i;
            RenderComponent13.EC = 0;
            RenderComponent13.CH = arg.getIntAlt();

            try {
               RenderComponent13.apply(
                  vertexConsumer,
                  entry.getPositionMatrix(),
                  vec3d,
                  livingEntity,
                  arg.ref_13.getDoubleMain().intValue(),
                  arg.ref_15.getFloat(),
                  arg.ref_14.getFloat(),
                  1.0F
               );
            } finally {
               RenderComponent13.Es = 0;
            }
         }
      );
   }

   public static float computeFloat(Box box, Vec3d vec3d, float f) {
      double dVal = Math.sqrt(box.squaredMagnitude(vec3d));
      float fVal = (float)Math.max(0.4, Math.min(1.0, 14.0 / Math.max(dVal, 1.0)));
      return Math.max(1.0F, f * fVal);
   }

   public static float computeFloat(Box box, Vec3d vec3d) {
      double dVal = Math.sqrt(box.squaredMagnitude(vec3d));
      return (float)Math.max(0.2, Math.min(1.0, 1.0 - (dVal - 8.0) / 48.0));
   }

   public static void apply(List<ScreenComponent19.Entry2> list, double d, double e, double f, double g, int i, float h, int j) {
      double dVal = d + g;
      double dVal2 = f;

      for (int num = 1; num <= j; num++) {
         double dVal3 = (Math.PI * 2) * num / j;
         double dVal4 = d + Math.cos(dVal3) * g;
         double dVal5 = f + Math.sin(dVal3) * g;
         list.add(new ScreenComponent19.Entry2(dVal, e, dVal2, dVal4, e, dVal5, i, h));
         dVal = dVal4;
         dVal2 = dVal5;
      }
   }

   public static void apply(net.minecraft.client.util.math.MatrixStack.Entry entry, VertexConsumer vertexConsumer, Box box, int i, float f) {
      float fVal = (float)box.minX;
      float fVal2 = (float)box.minY;
      float fVal3 = (float)box.minZ;
      float fVal4 = (float)box.maxX;
      float fVal5 = (float)box.maxY;
      float fVal6 = (float)box.maxZ;
      if (fVal == fVal4) {
         apply(entry, vertexConsumer, i, f, fVal, fVal2, fVal3, fVal, fVal5, fVal3, fVal, fVal5, fVal6, fVal, fVal2, fVal6, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F);
      } else if (fVal2 == fVal5) {
         apply(entry, vertexConsumer, i, f, fVal, fVal2, fVal3, fVal4, fVal2, fVal3, fVal4, fVal2, fVal6, fVal, fVal2, fVal6, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
      } else if (fVal3 == fVal6) {
         apply(entry, vertexConsumer, i, f, fVal, fVal2, fVal3, fVal4, fVal2, fVal3, fVal4, fVal5, fVal3, fVal, fVal5, fVal3, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F);
      } else {
         apply(entry, vertexConsumer, i, f, fVal, fVal2, fVal3, fVal4, fVal2, fVal3, 1.0F, 0.0F, 0.0F);
         apply(entry, vertexConsumer, i, f, fVal, fVal2, fVal6, fVal4, fVal2, fVal6, 1.0F, 0.0F, 0.0F);
         apply(entry, vertexConsumer, i, f, fVal, fVal5, fVal3, fVal4, fVal5, fVal3, 1.0F, 0.0F, 0.0F);
         apply(entry, vertexConsumer, i, f, fVal, fVal5, fVal6, fVal4, fVal5, fVal6, 1.0F, 0.0F, 0.0F);
         apply(entry, vertexConsumer, i, f, fVal, fVal2, fVal3, fVal, fVal5, fVal3, 0.0F, 1.0F, 0.0F);
         apply(entry, vertexConsumer, i, f, fVal4, fVal2, fVal3, fVal4, fVal5, fVal3, 0.0F, 1.0F, 0.0F);
         apply(entry, vertexConsumer, i, f, fVal, fVal2, fVal6, fVal, fVal5, fVal6, 0.0F, 1.0F, 0.0F);
         apply(entry, vertexConsumer, i, f, fVal4, fVal2, fVal6, fVal4, fVal5, fVal6, 0.0F, 1.0F, 0.0F);
         apply(entry, vertexConsumer, i, f, fVal, fVal2, fVal3, fVal, fVal2, fVal6, 0.0F, 0.0F, 1.0F);
         apply(entry, vertexConsumer, i, f, fVal4, fVal2, fVal3, fVal4, fVal2, fVal6, 0.0F, 0.0F, 1.0F);
         apply(entry, vertexConsumer, i, f, fVal, fVal5, fVal3, fVal, fVal5, fVal6, 0.0F, 0.0F, 1.0F);
         apply(entry, vertexConsumer, i, f, fVal4, fVal5, fVal3, fVal4, fVal5, fVal6, 0.0F, 0.0F, 1.0F);
      }
   }

   public static void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      int i,
      float f,
      float g,
      float h,
      float j,
      float k,
      float l,
      float m,
      float n,
      float o,
      float p,
      float q,
      float r,
      float s,
      float t,
      float u,
      float v,
      float w,
      float x,
      float y
   ) {
      apply(entry, vertexConsumer, i, f, g, h, j, k, l, m, t, u, v);
      apply(entry, vertexConsumer, i, f, k, l, m, n, o, p, w, x, y);
      apply(entry, vertexConsumer, i, f, q, r, s, n, o, p, t, u, v);
      apply(entry, vertexConsumer, i, f, g, h, j, q, r, s, w, x, y);
   }

   public static void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      int i,
      float f,
      float g,
      float h,
      float j,
      float k,
      float l,
      float m,
      float n,
      float o,
      float p
   ) {
      vertexConsumer.vertex(entry, g, h, j).color(i).normal(entry, n, o, p).lineWidth(f);
      vertexConsumer.vertex(entry, k, l, m).color(i).normal(entry, n, o, p).lineWidth(f);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, Box box, int i) {
      float fVal = (float)box.minX;
      float fVal2 = (float)box.minY;
      float fVal3 = (float)box.minZ;
      float fVal4 = (float)box.maxX;
      float fVal5 = (float)box.maxY;
      float fVal6 = (float)box.maxZ;
      apply(vertexConsumer, matrix4f, i, fVal, fVal2, fVal3, fVal4, fVal2, fVal3, fVal4, fVal2, fVal6, fVal, fVal2, fVal6);
      apply(vertexConsumer, matrix4f, i, fVal, fVal5, fVal3, fVal, fVal5, fVal6, fVal4, fVal5, fVal6, fVal4, fVal5, fVal3);
      apply(vertexConsumer, matrix4f, i, fVal, fVal2, fVal3, fVal, fVal5, fVal3, fVal4, fVal5, fVal3, fVal4, fVal2, fVal3);
      apply(vertexConsumer, matrix4f, i, fVal, fVal2, fVal6, fVal4, fVal2, fVal6, fVal4, fVal5, fVal6, fVal, fVal5, fVal6);
      apply(vertexConsumer, matrix4f, i, fVal, fVal2, fVal3, fVal, fVal2, fVal6, fVal, fVal5, fVal6, fVal, fVal5, fVal3);
      apply(vertexConsumer, matrix4f, i, fVal4, fVal2, fVal3, fVal4, fVal5, fVal3, fVal4, fVal5, fVal6, fVal4, fVal2, fVal6);
   }

   public static void apply(VertexConsumer vertexConsumer, Matrix4f matrix4f, int i, float... fs) {
      for (byte byteVal = 0; byteVal < 12; byteVal += 3) {
         vertexConsumer.vertex(matrix4f, fs[byteVal], fs[byteVal + 1], fs[byteVal + 2]).color(i);
      }
   }

   public interface Contract {
      void line(double d, double e, double f, double g, double h, double i, int j, float k);
   }

   public record Entry(Box abL, int abM, float abN, float abO, boolean abP) {

      public Entry(Box box, int i, float f, float g) {
         this(box, i, f, g, true);
      }

      public Box abLAlt() {
         return this.abL;
      }

      public int abMAlt() {
         return this.abM;
      }

      public float abOAlt() {
         return this.abN;
      }

      public float getFloat() {
         return this.abO;
      }

      public boolean abPAlt() {
         return this.abP;
      }
   }

   public record Entry2(double abQ, double abR, double abS, double abT, double abU, double abV, int abW, float abX) {

      public double abVAlt() {
         return this.abQ;
      }

      public double getDoubleNext() {
         return this.abR;
      }

      public double getDoubleAlt() {
         return this.abS;
      }

      public double getDoubleSub() {
         return this.abT;
      }

      public double getDoubleMain() {
         return this.abU;
      }

      public double getDouble() {
         return this.abV;
      }

      public int abWAlt() {
         return this.abW;
      }

      public float abXAlt() {
         return this.abX;
      }
   }
}
