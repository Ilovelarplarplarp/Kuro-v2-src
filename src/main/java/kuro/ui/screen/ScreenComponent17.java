package kuro.ui.screen;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.ToIntFunction;
import kuro.core.io.IoComponent8;
import kuro.core.ref.RefComponent;
import kuro.module.registry.RegistryComponent;
import kuro.module.world.WorldComponent11;
import kuro.module.world.WorldComponent17;
import kuro.module.world.WorldComponent20;
import kuro.module.world.WorldComponent22;
import kuro.module.world.WorldComponent3;
import kuro.module.world.WorldComponent34;
import kuro.module.world.WorldComponent38;
import kuro.render.gl.GlComponent2;
import kuro.render.gui.GuiComponent22;
import kuro.render.gui.GuiComponent30;
import kuro.ui.widget.WidgetComponent4;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class ScreenComponent17 {
   public static final int abw = -16777216;
   public static final int abx = -671088640;
   public static final int aby = -5855056;

   public static void update() {
      HudElementRegistry.addFirst(
         Identifier.of("kuroplus", "kuro_esp"), (drawContext, renderTickCounter) -> ScreenComponent6.apply("esp overlay", () -> apply(drawContext))
      );
   }

   public static void apply(DrawContext drawContext) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      if (!minecraftClient2.options.hudHidden && minecraftClient2.world != null && minecraftClient2.player != null) {
         WorldComponent20 worldComponent20 = RegistryComponent.REF.compute(WorldComponent20.class);
         WorldComponent3 worldComponent3 = RegistryComponent.REF.compute(WorldComponent3.class);
         WorldComponent34 worldComponent34 = RegistryComponent.REF.compute(WorldComponent34.class);
         WorldComponent22 worldComponent22 = RegistryComponent.REF.compute(WorldComponent22.class);
         WorldComponent11 worldComponent11 = RegistryComponent.REF.compute(WorldComponent11.class);
         WorldComponent17 worldComponent17 = RegistryComponent.REF.compute(WorldComponent17.class);
         WorldComponent38 worldComponent38 = RegistryComponent.REF.compute(WorldComponent38.class);
         boolean flag = worldComponent20 != null && worldComponent20.check_36();
         boolean flag2 = worldComponent38 != null && worldComponent38.check_36();
         boolean flag3 = worldComponent3 != null && worldComponent3.check_36() && worldComponent3.refAux.getBoolean();
         boolean flag4 = worldComponent34 != null && worldComponent34.check_36() && worldComponent34.ref_26.getBoolean();
         boolean flag5 = flag && worldComponent22 != null && worldComponent22.check_36();
         boolean flag6 = worldComponent11 != null && worldComponent11.check_36() && worldComponent11.ref_10.getBoolean();
         boolean flag7 = worldComponent17 != null && worldComponent17.check_36();
         if (flag || flag2 || flag3 || flag4 || flag5 || flag6 || flag7) {
            float fVal = ScreenComponent25.computeFloatNext(minecraftClient2.getWindow());
            float fVal2 = 1.0F / ScreenComponent25.computeFloat(minecraftClient2.getWindow());
            int num = ScreenComponent25.computeInt(minecraftClient2.getWindow());
            int num2 = ScreenComponent25.computeIntAlt(minecraftClient2.getWindow());
            TextRenderer textRenderer2 = minecraftClient2.textRenderer;
            float fVal3 = minecraftClient2.getRenderTickCounter().getTickProgress(true);
            ScreenComponent20.update();
            ScreenComponent.apply(drawContext, "esp");
            drawContext.getMatrices().pushMatrix();

            try {
               drawContext.getMatrices().scale(fVal, fVal);
               if (flag3) {
                  for (WorldComponent3.Entry2 entry2 : worldComponent3.getList()) {
                     Vec3d vec = entry2.boxAlt().getCenter();
                     float[] fValArr = GuiComponent30.compute(vec.x, vec.y, vec.z);
                     if (fValArr != null) {
                        apply(drawContext, num, num2, fValArr[0] / fVal, fValArr[1] / fVal, entry2.countAlt(), fVal2);
                     }
                  }
               }

               if (flag4) {
                  for (WorldComponent34.Entry mapEntry : worldComponent34.getList()) {
                     Vec3d vec2 = mapEntry.boxAlt().getCenter();
                     float[] fValArr2 = GuiComponent30.compute(vec2.x, vec2.y, vec2.z);
                     if (fValArr2 != null) {
                        apply(drawContext, num, num2, fValArr2[0] / fVal, fValArr2[1] / fVal, mapEntry.countAlt(), fVal2);
                     }
                  }
               }

               ArrayList list2 = new ArrayList();
               if (flag) {
                  ScreenComponent17.Entry mapEntry2 = new ScreenComponent17.Entry(
                     worldComponent20.refCore.matches("2D"),
                     worldComponent20.ref_9.matches("Corners"),
                     worldComponent20.refAux.getBoolean() ? worldComponent20.ref_8.getFloat() : 0.0F,
                     worldComponent20.ref_14.getBoolean(),
                     worldComponent20.ref_10.getBoolean(),
                     false,
                     false,
                     false,
                     true,
                     worldComponent20.ref_11.getInteger(),
                     worldComponent20.ref_12.getBoolean() ? worldComponent20.ref_13.getInteger() : worldComponent20.ref_11.getInteger()
                  );
                  apply(drawContext, textRenderer2, minecraftClient2, fVal3, fVal, fVal2, num, num2, list2, worldComponent20::computeIntAlt, mapEntry2, flag5 ? worldComponent22 : null);
               }

               if (flag2) {
                  ScreenComponent17.Entry mapEntry3 = new ScreenComponent17.Entry(
                     worldComponent38.ref.matches("2D"),
                     worldComponent38.refAlt.matches("Corners"),
                     worldComponent38.refNext.getBoolean() ? worldComponent38.refMain.getFloat() : 0.0F,
                     worldComponent38.ref_8.getBoolean(),
                     false,
                     worldComponent38.refExtra.getBoolean(),
                     worldComponent38.refCore.getBoolean(),
                     worldComponent38.refAux.getBoolean(),
                     false,
                     0,
                     0
                  );
                  apply(drawContext, textRenderer2, minecraftClient2, fVal3, fVal, fVal2, num, num2, list2, worldComponent38::computeInt, mapEntry3, null);
               }

               if (flag7) {
                  apply(drawContext, minecraftClient2, worldComponent17, num, num2, fVal, fVal2);
               }

               for (Runnable task : (Iterable<Runnable>)list2) {
                  task.run();
               }

               if (flag7) {
                  apply(drawContext, textRenderer2, minecraftClient2, worldComponent17, fVal, fVal2);
               }

               if (flag6) {
                  apply(drawContext, textRenderer2, minecraftClient2, worldComponent11, fVal, fVal2);
               }

               if (flag5) {
                  apply(drawContext, textRenderer2, minecraftClient2, worldComponent22, fVal3, fVal, fVal2);
               }
            } finally {
               drawContext.getMatrices().popMatrix();
               ScreenComponent.update();
            }
         }
      }
   }

   public static void apply(
      DrawContext drawContext,
      TextRenderer textRenderer,
      MinecraftClient minecraftClient,
      float f,
      float g,
      float h,
      int i,
      int j,
      List<Runnable> list,
      ToIntFunction<Entity> toIntFunction,
      ScreenComponent17.Entry arg,
      WorldComponent22 arg2
   ) {
      ArrayList list2 = new ArrayList();

      for (Entity entity2 : minecraftClient.world.getEntities()) {
         if (toIntFunction.applyAsInt(entity2) != 0) {
            list2.add(entity2);
         }
      }

      apply(minecraftClient, list2);
      list2.sort(Comparator.comparingDouble(entity -> -((Entity)entity).squaredDistanceTo(minecraftClient.player)));

      for (Entity entity3 : (Iterable<Entity>)list2) {
         int num = toIntFunction.applyAsInt(entity3);
         Box box2 = GuiComponent30.computeBoxAlt(entity3, f);
         float[] fValArr = GuiComponent30.compute(arg.abHAlt() ? box2 : box2.expand(0.05));
         if (fValArr != null) {
            float fVal = computeFloat(fValArr[0] / g, h);
            float fVal2 = computeFloat(fValArr[1] / g, h);
            float fVal3 = computeFloat(fValArr[2] / g, h);
            float fVal4 = computeFloat(fValArr[3] / g, h);
            if (entity3 instanceof ItemEntity) {
               float fVal5 = 10.0F;
               if (fVal3 - fVal < fVal5) {
                  float fVal6 = (fVal + fVal3) * 0.5F;
                  fVal = fVal6 - fVal5 * 0.5F;
                  fVal3 = fVal6 + fVal5 * 0.5F;
               }

               if (fVal4 - fVal2 < fVal5) {
                  float fVal7 = (fVal2 + fVal4) * 0.5F;
                  fVal2 = fVal7 - fVal5 * 0.5F;
                  fVal4 = fVal7 + fVal5 * 0.5F;
               }
            }

            if (!(fVal3 - fVal < 2.0F * h) && !(fVal4 - fVal2 < 2.0F * h)) {
               num |= -16777216;
               if (arg.checkCore()) {
                  apply(drawContext, i, j, (fVal + fVal3) / 2.0F, (fVal2 + fVal4) / 2.0F, num, h);
               }

               if (arg.abHAlt()) {
                  if (arg.abBAlt() > 0.0F) {
                     ScreenComponent.apply(
                        drawContext, fVal, fVal2, fVal3, fVal4, computeFloat(fVal, fVal2, fVal3, fVal4), ScreenComponent20.computeInt(num, arg.abBAlt())
                     );
                  }

                  if (arg.checkSub()) {
                     apply(drawContext, fVal, fVal2, fVal3, fVal4, num, h);
                  } else {
                     applyNext(drawContext, fVal, fVal2, fVal3, fVal4, num, h);
                  }
               }

               if (arg.check() && entity3 instanceof LivingEntity living) {
                  float[] fValArr2 = arg.abHAlt() ? null : compute(box2, g);
                  if (fValArr2 != null) {
                     apply(
                        drawContext,
                        living,
                        computeFloat(fValArr2[0], h),
                        computeFloat(fValArr2[0], h),
                        computeFloat(fValArr2[1], h),
                        computeFloat(fValArr2[2], h),
                        h,
                        arg.abJAlt(),
                        arg.getInt()
                     );
                  } else {
                     apply(drawContext, living, fVal, fVal3, fVal2, fVal4, h, arg.abJAlt(), arg.getInt());
                  }
               }

               if (!(arg2 != null && entity3 instanceof PlayerEntity player2) || !arg2.matches(player2, player2 == minecraftClient.player)) {
                  float fVal8 = (fVal + fVal3) / 2.0F;
                  float fVal9 = fVal2;
                  float fVal10 = fVal4;
                  int num2 = num;
                  list.add(() -> apply(drawContext, textRenderer, arg, entity3, fVal8, fVal9, fVal10, h, num2));
               }
            }
         }
      }
   }

   public static void apply(
      DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, WorldComponent22 arg, float f, float g, float h
   ) {
      double dVal = arg.refAux.getDoubleMain() * arg.refAux.getDoubleMain();
      ArrayList list2 = new ArrayList();

      for (PlayerEntity player2 : minecraftClient.world.getPlayers()) {
         if ((player2 != minecraftClient.player || arg.refExtra.getBoolean() && !minecraftClient.options.getPerspective().isFirstPerson())
            && !(player2.squaredDistanceTo(minecraftClient.player) > dVal)) {
            list2.add(player2);
         }
      }

      if (arg.refSub.getBoolean()) {
         for (Entity entity2 : minecraftClient.world.getEntities()) {
            if (entity2 instanceof LivingEntity living
               && !(entity2 instanceof PlayerEntity)
               && living.isAlive()
               && !(entity2 instanceof ArmorStandEntity)
               && !(entity2.squaredDistanceTo(minecraftClient.player) > dVal)) {
               list2.add(living);
            }
         }
      }

      list2.sort(Comparator.comparingDouble(livingEntity -> -((LivingEntity)livingEntity).squaredDistanceTo(minecraftClient.player)));
      float fVal = arg.refCore.getFloat();
      float fVal2 = 10.5F * fVal;
      float fVal3 = 9.0F * fVal;
      float fVal4 = 5.5F * fVal;
      float fVal5 = 7.0F * fVal;
      float fVal6 = 17.0F * fVal;

      for (LivingEntity living2 : (Iterable<LivingEntity>)list2) {
         Box box2 = GuiComponent30.computeBox(living2, f);
         float[] fValArr = GuiComponent30.compute((box2.minX + box2.maxX) * 0.5, box2.maxY + 0.4, (box2.minZ + box2.maxZ) * 0.5);
         if (fValArr != null) {
            float fVal7 = computeFloat(fValArr[0] / g, h);
            float fVal8 = computeFloat(fValArr[1] / g, h);
            String str = living2.getName().getString();
            String str2 = IoComponent8.formatText(str);
            boolean flag = RefComponent.REF.matches(str);
            String str3 = null;
            int num = ScreenComponent20.count;
            String str4 = null;
            if (arg.ref.getBoolean()) {
               float fVal9 = GuiComponent22.computeFloatAlt(living2);
               float fVal10 = GuiComponent22.computeFloat(living2);
               str3 = Float.isNaN(fVal9) ? "?" : String.format(Locale.ROOT, "%.1f", fVal9);
               if (fVal10 >= 0.5F) {
                  str4 = String.format(Locale.ROOT, "+%.0f", fVal10);
               }
            }

            String str5 = null;
            int num2 = -5855056;
            if (arg.refNext.getBoolean() && minecraftClient.getNetworkHandler() != null) {
               PlayerListEntry playerListEntry = minecraftClient.getNetworkHandler().getPlayerListEntry(living2.getUuid());
               if (playerListEntry != null) {
                  int num3 = playerListEntry.getLatency();
                  str5 = num3 + "ms";
               }
            }

            String str6 = arg.refAlt.getBoolean() ? String.format(Locale.ROOT, "%.0fm", minecraftClient.player.distanceTo(living2)) : null;
            float fVal11 = ScreenComponent20.computeInt(textRenderer, str2, fVal2, true);
            float fVal12 = fVal11;
            if (str3 != null) {
               fVal12 += fVal4 + ScreenComponent20.computeInt(textRenderer, str3, fVal2, true);
               if (str4 != null) {
                  fVal12 += 1.5F + ScreenComponent20.computeInt(textRenderer, str4, fVal2, true);
               }
            }

            if (str5 != null) {
               fVal12 += fVal4 + ScreenComponent20.computeInt(textRenderer, str5, fVal2, false);
            }

            if (str6 != null) {
               fVal12 += fVal4 + ScreenComponent20.computeInt(textRenderer, str6, fVal2, false);
            }

            float fVal13 = computeFloat(fVal7 - fVal12 / 2.0F - fVal5, h);
            float fVal14 = computeFloat(fVal8 - fVal6, h);
            float fVal15 = fVal13 + fVal12 + fVal5 * 2.0F;
            float fVal16 = fVal14 + fVal6;
            ScreenComponent20.apply(drawContext, fVal13, fVal14, fVal15, fVal16);
            float fVal17 = fVal13 + fVal5;
            float fVal18 = fVal14 + (fVal6 - fVal2) * 0.5F + 0.5F;
            ScreenComponent20.apply(
               drawContext, textRenderer, str2, fVal17, fVal18, fVal2, flag ? ScreenComponent20.count : WidgetComponent4.getInt(), true, false
            );
            fVal17 += fVal11;
            if (str3 != null) {
               fVal17 += fVal4;
               ScreenComponent20.apply(drawContext, textRenderer, str3, fVal17, fVal18, fVal2, num, true, false);
               fVal17 += ScreenComponent20.computeInt(textRenderer, str3, fVal2, true);
               if (str4 != null) {
                  fVal17 += 1.5F;
                  ScreenComponent20.apply(drawContext, textRenderer, str4, fVal17, fVal18, fVal2, WidgetComponent4.getInt(), true, false);
                  fVal17 += ScreenComponent20.computeInt(textRenderer, str4, fVal2, true);
               }
            }

            if (str5 != null) {
               fVal17 += fVal4;
               ScreenComponent20.apply(drawContext, textRenderer, str5, fVal17, fVal18, fVal2, num2, false, false);
               fVal17 += ScreenComponent20.computeInt(textRenderer, str5, fVal2, false);
            }

            if (str6 != null) {
               fVal17 += fVal4;
               ScreenComponent20.apply(drawContext, textRenderer, str6, fVal17, fVal18, fVal2, -5855056, false, false);
            }

            if (arg.refMain.getBoolean()) {
               ItemStack stack = living2.getMainHandStack();
               if (!stack.isEmpty()) {
                  String str7 = stack.getName().getString();
                  float fVal19 = ScreenComponent20.computeInt(textRenderer, str7, fVal3, false);
                  float fVal20 = 5.0F * fVal;
                  float fVal21 = 14.0F * fVal;
                  float fVal22 = computeFloat(fVal7 - fVal19 / 2.0F - fVal20, h);
                  float fVal23 = fVal14 - fVal21 - 2.0F;
                  ScreenComponent20.apply(drawContext, fVal22, fVal23, fVal22 + fVal19 + fVal20 * 2.0F, fVal23 + fVal21);
                  ScreenComponent20.apply(
                     drawContext, textRenderer, str7, fVal22 + fVal20, fVal23 + (fVal21 - fVal3) * 0.5F + 0.5F, fVal3, WidgetComponent4.getInt(), false, false
                  );
               }
            }
         }
      }
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, WorldComponent11 arg, float f, float g) {
      Vec3d vec = minecraftClient.player.getCameraPosVec(minecraftClient.getRenderTickCounter().getTickProgress(true));

      for (WorldComponent11.Entry mapEntry : arg.getList()) {
         Vec3d vec2 = mapEntry.vec3dAlt();
         if (vec2 != null) {
            float[] fValArr = GuiComponent30.compute(vec2.x, vec2.y + 0.6, vec2.z);
            if (fValArr != null) {
               float fVal = computeFloat(fValArr[0] / f, g);
               float fVal2 = computeFloat(fValArr[1] / f, g);
               String str = String.format(Locale.ROOT, "%.0fm", vec.distanceTo(vec2));
               String str2 = IoComponent8.formatText(mapEntry.textAlt());
               float fVal3 = str2 == null ? 0.0F : ScreenComponent20.computeInt(textRenderer, str2, 9.5F, true) + 4;
               float fVal4 = fVal3 + ScreenComponent20.computeInt(textRenderer, str);
               float fVal5 = computeFloat(fVal - fVal4 / 2.0F - 5.5F, g);
               float fVal6 = computeFloat(fVal2 - 15.0F, g);
               ScreenComponent20.apply(drawContext, fVal5, fVal6, fVal5 + fVal4 + 11.0F, fVal6 + 15.0F);
               if (str2 != null) {
                  ScreenComponent20.apply(drawContext, textRenderer, str2, fVal5 + 5.5F, fVal6 + 3.0F, 9.5F, ScreenComponent20.count, true, false);
               }

               ScreenComponent20.apply(drawContext, textRenderer, str, fVal5 + 5.5F + fVal3, fVal6 + 3.0F, 9.5F, WidgetComponent4.getInt(), false, false);
            }
         }
      }
   }

   public static List<WorldComponent17.Entry> computeList(MinecraftClient minecraftClient, WorldComponent17 arg) {
      double dVal = arg.refSub.getDoubleMain() * arg.refSub.getDoubleMain();
      Vec3d vec = minecraftClient.player.getEntityPos();
      ArrayList list2 = new ArrayList();

      for (WorldComponent17.Entry mapEntry : arg.getList()) {
         double dVal2 = mapEntry.valueNextAlt() - vec.x;
         double dVal3 = mapEntry.getDouble() - vec.y;
         double dVal4 = mapEntry.getDoubleAlt() - vec.z;
         if (dVal2 * dVal2 + dVal3 * dVal3 + dVal4 * dVal4 <= dVal) {
            list2.add(mapEntry);
         }
      }

      return list2;
   }

   public static void apply(DrawContext drawContext, MinecraftClient minecraftClient, WorldComponent17 arg, int i, int j, float f, float g) {
      if (arg.refAlt.getBoolean()) {
         Vec3d vec = minecraftClient.player.getEntityPos();
         float[] fValArr = null;
         int num = 0;
         double dVal = Double.MAX_VALUE;

         for (WorldComponent17.Entry mapEntry : computeList(minecraftClient, arg)) {
            double dVal2 = vec.squaredDistanceTo(mapEntry.valueNextAlt(), mapEntry.getDouble(), mapEntry.getDoubleAlt());
            if (dVal2 < dVal) {
               float[] fValArr2 = GuiComponent30.compute(mapEntry.valueNextAlt(), mapEntry.getDouble() + 1.0, mapEntry.getDoubleAlt());
               if (fValArr2 != null) {
                  dVal = dVal2;
                  fValArr = fValArr2;
                  num = mapEntry.countAlt();
               }
            }
         }

         if (fValArr != null) {
            apply(drawContext, i, j, fValArr[0] / f, fValArr[1] / f, num, g);
         }
      }
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, WorldComponent17 arg, float f, float g) {
      Vec3d vec = minecraftClient.player.getEntityPos();
      List list2 = computeList(minecraftClient, arg);
      list2.sort(Comparator.comparingDouble(argVal -> vec.squaredDistanceTo(((WorldComponent17.Entry)argVal).valueNextAlt(), ((WorldComponent17.Entry)argVal).getDouble(), ((WorldComponent17.Entry)argVal).getDoubleAlt())));
      int num = ScreenComponent25.computeInt(minecraftClient.getWindow());
      int num2 = ScreenComponent25.computeIntAlt(minecraftClient.getWindow());
      int num3 = 0;

      for (WorldComponent17.Entry mapEntry : (Iterable<WorldComponent17.Entry>)list2) {
         if (num3 >= 40) {
            break;
         }

         float[] fValArr = GuiComponent30.compute(mapEntry.valueNextAlt(), mapEntry.getDouble() + 1.2, mapEntry.getDoubleAlt());
         if (fValArr != null) {
            float fVal = computeFloat(fValArr[0] / f, g);
            float fVal2 = computeFloat(fValArr[1] / f, g);
            if (!(fVal < 0.0F) && !(fVal > num) && !(fVal2 < 0.0F) && !(fVal2 > num2)) {
               num3++;
               double dVal = Math.sqrt(vec.squaredDistanceTo(mapEntry.valueNextAlt(), mapEntry.getDouble(), mapEntry.getDoubleAlt()));
               String str = arg.refNext.getBoolean() ? String.format(Locale.ROOT, "%.0fm", dVal) : null;
               float fVal3 = ScreenComponent20.computeInt(textRenderer, mapEntry.textAlt(), 9.5F, true);
               float fVal4 = 8.0F + fVal3 + (str != null ? 4 + ScreenComponent20.computeInt(textRenderer, str) : 0);
               float fVal5 = computeFloat(fVal - fVal4 / 2.0F - 5.5F, g);
               float fVal6 = computeFloat(fVal2 - 15.0F, g);
               ScreenComponent20.apply(drawContext, fVal5, fVal6, fVal5 + fVal4 + 11.0F, fVal6 + 15.0F);
               ScreenComponent.apply(drawContext, fVal5 + 7.0F, fVal6 + 7.5F, 2.25F, mapEntry.countAlt() | 0xFF000000);
               float fVal7 = fVal5 + 12.5F;
               float fVal8 = fVal6 + 3.0F;
               ScreenComponent20.apply(drawContext, textRenderer, mapEntry.textAlt(), fVal7, fVal8, 9.5F, WidgetComponent4.getInt(), true, false);
               if (str != null) {
                  ScreenComponent20.apply(drawContext, textRenderer, str, fVal7 + fVal3 + 4.0F, fVal8, 9.5F, -5855056, false, false);
               }
            }
         }
      }
   }

   public static float[] compute(Box box, float f) {
      Camera camera = GlComponent2.computeCamera(MinecraftClient.getInstance().gameRenderer);
      double dVal = Math.toRadians(camera.getYaw());
      double dVal2 = (box.maxX - box.minX) / 2.0;
      double dVal3 = (box.minX + box.maxX) / 2.0 + Math.cos(dVal) * dVal2;
      double dVal4 = (box.minZ + box.maxZ) / 2.0 + Math.sin(dVal) * dVal2;
      float[] fValArr = GuiComponent30.compute(dVal3, box.maxY, dVal4);
      float[] fValArr2 = GuiComponent30.compute(dVal3, box.minY, dVal4);
      return fValArr != null && fValArr2 != null ? new float[]{(fValArr[0] + fValArr2[0]) / 2.0F / f, fValArr[1] / f, fValArr2[1] / f} : null;
   }

   public static void apply(MinecraftClient minecraftClient, List<Entity> list) {
      if (list.size() >= 2) {
         ToIntFunction toIntFunction2 = entity -> {
            int elem = 0;
            if (entity instanceof PlayerEntity elem2
               && minecraftClient.getNetworkHandler() != null
               && minecraftClient.getNetworkHandler().getPlayerListEntry(elem2.getUuid()) != null) {
               elem += 2;
            }

            if (!((Entity)entity).isInvisible()) {
               elem++;
            }

            return elem;
         };
         ArrayList list2 = new ArrayList();

         label32:
         for (Entity entity2 : list) {
            for (int num = 0; num < list2.size(); num++) {
               Entity entity3 = (Entity)list2.get(num);
               if (entity3.getClass() == entity2.getClass() && entity3.squaredDistanceTo(entity2) < 0.36) {
                  if (toIntFunction2.applyAsInt(entity2) > toIntFunction2.applyAsInt(entity3)) {
                     list2.set(num, entity2);
                  }
                  continue label32;
               }
            }

            list2.add(entity2);
         }

         list.clear();
         list.addAll(list2);
      }
   }

   public static float computeFloat(float f, float g) {
      return Math.round(f / g) * g;
   }

   public static float computeFloat(float f, float g, float h, float i) {
      return Math.min(6.0F, Math.min(h - f, i - g) * 0.3F);
   }

   public static void applyNext(DrawContext drawContext, float f, float g, float h, float i, int j, float k) {
      float fVal = computeFloat(f, g, h, i);
      float fVal2 = Math.max(k, Math.min(2.2F, (h - f) * 0.012F));
      ScreenComponent.applyAlt(drawContext, f, g, h, i, fVal, fVal2, j);
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, int j, float k) {
      float fVal = computeFloat((h - f) / 4.0F, k);
      float fVal2 = computeFloat((i - g) / 4.0F, k);
      applyAlt(drawContext, f, g, fVal, fVal2, j, k);
      applyAlt(drawContext, h, g, -fVal, fVal2, j, k);
      applyAlt(drawContext, f, i, fVal, -fVal2, j, k);
      applyAlt(drawContext, h, i, -fVal, -fVal2, j, k);
   }

   public static void applyAlt(DrawContext drawContext, float f, float g, float h, float i, int j, float k) {
      float fVal = Math.signum(h);
      float fVal2 = Math.signum(i);
      float fVal3 = f - (fVal > 0.0F ? k : 0.0F);
      float fVal4 = g - (fVal2 > 0.0F ? k : 0.0F);
      apply(drawContext, fVal3, fVal4, h, fVal2 * k, j);
      apply(drawContext, fVal3, fVal4, fVal * k, i, j);
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, int j) {
      float fVal = Math.min(f, f + h);
      float fVal2 = Math.min(g, g + i);
      float fVal3 = Math.max(f, f + h);
      float fVal4 = Math.max(g, g + i);
      ScreenComponent.apply(drawContext, fVal, fVal2, fVal3, fVal4, Math.min(fVal3 - fVal, fVal4 - fVal2) * 0.5F, j);
   }

   public static void apply(DrawContext drawContext, LivingEntity livingEntity, float f, float g, float h, float i, float j, int k, int l) {
      float fVal = GuiComponent22.computeFloatAlt(livingEntity);
      if (!Float.isNaN(fVal)) {
         float fVal2 = Math.max(0.0F, Math.min(1.0F, fVal / Math.max(1.0F, livingEntity.getMaxHealth())));
         if (!(fVal2 <= 0.0F)) {
            boolean flag = f - 3.5F > 1.0F;
            float fVal3 = flag ? f - 3.5F : g + 1.5F;
            float fVal4 = 2.0F;
            float fVal5 = i - h;
            ScreenComponent.apply(drawContext, fVal3, h, fVal3 + fVal4, i, 0.0F, -1778384896);
            int num = k | 0xFF000000;
            int num2 = -1553332;
            int num3 = fVal2 > 0.5F ? num : computeInt(num2, num, fVal2 * 2.0F);
            float fVal6 = h + fVal5 * (1.0F - fVal2);
            ScreenComponent.apply(drawContext, fVal3, fVal6, fVal3 + fVal4, h + fVal5, 0.0F, ScreenComponent20.computeInt(num3, 0.96F));
            float fVal7 = flag ? fVal3 + fVal4 : fVal3 - 0.6F;
            ScreenComponent.apply(drawContext, fVal7, fVal6, fVal7 + 0.6F, h + fVal5, 0.0F, ScreenComponent20.computeInt(k, 0.67F));
         }
      }
   }

   public static int computeInt(int i, int j, float f) {
      f = Math.max(0.0F, Math.min(1.0F, f));
      int num = (int)((i >> 24 & 0xFF) + ((j >> 24 & 0xFF) - (i >> 24 & 0xFF)) * f);
      int num2 = (int)((i >> 16 & 0xFF) + ((j >> 16 & 0xFF) - (i >> 16 & 0xFF)) * f);
      int num3 = (int)((i >> 8 & 0xFF) + ((j >> 8 & 0xFF) - (i >> 8 & 0xFF)) * f);
      int num4 = (int)((i & 0xFF) + ((j & 0xFF) - (i & 0xFF)) * f);
      return num << 24 | num2 << 16 | num3 << 8 | num4;
   }

   public static void apply(DrawContext drawContext, int i, int j, float f, float g, int k, float h) {
      Window window = MinecraftClient.getInstance().getWindow();
      float fVal = ScreenComponent25.computeFloat(window);
      float fVal2 = window.getFramebufferWidth() / (2.0F * fVal);
      float fVal3 = window.getFramebufferHeight() / (2.0F * fVal);
      int num = k | 0xFF000000;

      for (int num2 = 0; num2 < 6; num2++) {
         float fVal4 = num2 / 6.0F;
         float fVal5 = (num2 + 1) / 6.0F;
         ScreenComponent.apply(
            drawContext,
            h * (1.2F + 0.9F * fVal5),
            ScreenComponent20.computeInt(num, 0.1F + 0.8F * fVal5),
            fVal2 + (f - fVal2) * fVal4,
            fVal3 + (g - fVal3) * fVal4,
            fVal2 + (f - fVal2) * fVal5,
            fVal3 + (g - fVal3) * fVal5
         );
      }
   }

   public static void apply(
      DrawContext drawContext, TextRenderer textRenderer, ScreenComponent17.Entry arg, Entity entity, float f, float g, float h, float i, int j
   ) {
      if (arg.checkMain() || arg.checkNext()) {
         String str = arg.checkMain() ? entity.getName().getString() : "";
         if (entity instanceof ItemEntity itemEntity && arg.checkAlt()) {
            ItemStack stack = itemEntity.getStack();
            if (stack.getCount() > 1) {
               str = stack.getName().getString() + " x" + stack.getCount();
            }
         }

         String str2 = IoComponent8.formatText(str);
         String str3 = "";
         ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
         if (arg.checkNext() && player2 != null) {
            str3 = Math.round(player2.distanceTo(entity)) + "m";
         }

         float fVal = 5.5F;
         float fVal2 = 15.5F;
         float fVal3 = 3.0F;
         float fVal4 = str2.isEmpty() ? 0.0F : ScreenComponent20.computeInt(textRenderer, str2, 9.5F, true);
         float fVal5 = str2.isEmpty() ? 0.0F : fVal4 + fVal * 2.0F;
         float fVal6 = 8.5F;
         float fVal7 = 4.5F;
         float fVal8 = str3.isEmpty() ? 0.0F : ScreenComponent20.computeInt(textRenderer, str3, fVal6, true) + fVal7 * 2.0F;
         boolean flag = arg.checkExtra() && entity instanceof LivingEntity;
         float fVal9 = flag ? fVal2 * 2.0F + fVal3 : 0.0F;
         float fVal10 = fVal5
            + (fVal8 > 0.0F ? (fVal5 > 0.0F ? fVal3 : 0.0F) + fVal8 : 0.0F)
            + (flag ? (!(fVal5 > 0.0F) && !(fVal8 > 0.0F) ? 0.0F : fVal3) + fVal9 : 0.0F);
         float fVal11 = computeFloat(f - fVal10 * 0.5F, i);
         float fVal12 = computeFloat(g - fVal2 - 3.5F, i);
         float fVal13 = fVal11;
         if (fVal5 > 0.0F) {
            ScreenComponent20.apply(drawContext, fVal13, fVal12, fVal13 + fVal5, fVal12 + fVal2);
            ScreenComponent20.apply(
               drawContext, textRenderer, str2, fVal13 + (fVal5 - fVal4) * 0.5F, fVal12 + (fVal2 - 9.5F) * 0.5F + 0.5F, 9.5F, j, true, false
            );
            fVal13 += fVal5;
         }

         if (fVal8 > 0.0F) {
            if (fVal13 > fVal11) {
               fVal13 += fVal3;
            }

            float fVal14 = 13.5F;
            float fVal15 = fVal12 + (fVal2 - fVal14) * 0.5F;
            float fVal16 = fVal15 + fVal14;
            ScreenComponent20.apply(drawContext, fVal13, fVal15, fVal13 + fVal8, fVal16);
            float fVal17 = ScreenComponent20.computeInt(textRenderer, str3, fVal6, true);
            ScreenComponent20.apply(
               drawContext,
               textRenderer,
               str3,
               fVal13 + (fVal8 - fVal17) * 0.5F,
               fVal15 + (fVal14 - fVal6) * 0.5F + 0.5F,
               fVal6,
               ScreenComponent20.count,
               true,
               false
            );
            fVal13 += fVal8;
         }

         if (flag) {
            LivingEntity living = (LivingEntity)entity;
            if (fVal13 > fVal11) {
               fVal13 += fVal3;
            }

            apply(drawContext, textRenderer, fVal13, fVal12, fVal2, living.getMainHandStack(), i);
            apply(drawContext, textRenderer, fVal13 + fVal2 + fVal3, fVal12, fVal2, living.getOffHandStack(), i);
         }
      }
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, float f, float g, float h, ItemStack itemStack, float i) {
      if (itemStack.isEmpty()) {
         ScreenComponent.applyAlt(drawContext, f, g, f + h, g + h, 2.0F * i, i, 687865855);
      } else {
         ScreenComponent.apply(drawContext, f, g, f + h, g + h, 2.0F * i, 1426063360);
         ScreenComponent.applyAlt(drawContext, f, g, f + h, g + h, 2.0F * i, i, 687865855);
         float fVal = h * 0.86F / 16.0F;
         float fVal2 = (h - 16.0F * fVal) * 0.5F;
         drawContext.getMatrices().pushMatrix();

         try {
            drawContext.getMatrices().translate(f + fVal2, g + fVal2);
            drawContext.getMatrices().scale(fVal, fVal);
            drawContext.drawItem(itemStack, 0, 0);
         } finally {
            drawContext.getMatrices().popMatrix();
         }

         if (itemStack.getCount() > 1) {
            String str = String.valueOf(itemStack.getCount());
            float fVal3 = 7.5F;
            ScreenComponent20.apply(
               drawContext, textRenderer, str, f + h - ScreenComponent20.computeInt(textRenderer, str, fVal3, true), g + h - fVal3, fVal3, -1, true, true
            );
         }
      }
   }

   public record Entry(boolean abz, boolean abA, float abB, boolean abC, boolean abD, boolean abE, boolean abF, boolean abG, boolean abH, int abI, int abJ) {

      public boolean abHAlt() {
         return this.abz;
      }

      public boolean checkSub() {
         return this.abA;
      }

      public float abBAlt() {
         return this.abB;
      }

      public boolean checkCore() {
         return this.abC;
      }

      public boolean check() {
         return this.abD;
      }

      public boolean checkMain() {
         return this.abE;
      }

      public boolean checkAlt() {
         return this.abF;
      }

      public boolean checkNext() {
         return this.abG;
      }

      public boolean checkExtra() {
         return this.abH;
      }

      public int abJAlt() {
         return this.abI;
      }

      public int getInt() {
         return this.abJ;
      }
   }
}
