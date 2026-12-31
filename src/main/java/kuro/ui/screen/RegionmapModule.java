package kuro.ui.screen;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kuro.config.QolConfig;
import kuro.core.io.IoComponent8;
import kuro.core.pool.Scaffold;
import kuro.core.vec.VecComponent;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent9;
import kuro.event.KuroEvent5;
import kuro.hud.HudComponent;
import kuro.hud.widget.WidgetComponent4;
import kuro.module.client.ArrayListsModule;
import kuro.module.combat.SwordBotModule;
import kuro.module.misc.AntiVanishModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent11;
import kuro.module.world.WorldComponent29;
import kuro.module.world.WorldComponent33;
import kuro.module.world.WorldComponent5;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.DebugModule;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent22;
import kuro.ui.menu.MenuScreen;
import kuro.ui.model.ModelComponent;
import kuro.ui.model.TargetModule;
import kuro.ui.notify.NotifyComponent;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseClick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseDrag;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseRelease;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.Window;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.joml.Matrix3x2fStack;

public final class RegionmapModule {
   public static final int adG = 12;
   public static final int adH = 4;
   public static final int adI = 175;
   public static final int adJ = 76;
   public static final int adK = 33;
   public static final int adL = 170;
   public static final int adM = 360;
   public static final float adN = 16.0F;
   public static final float adO = 18.0F;
   public static final float adP = 5.0F;
   public static final String adQ = "arraylist";
   public static final String adR = "hud.targethud";
   public static final String adS = "hud.watermark";
   public static final String adT = "hud.bar";
   public static final String adU = "notifications";
   public static final String adV = "Reset Position";
   public static int count = -723721;
   public static int adW = -4604730;
   public static int countAlt = -8354673;
   public static final float adX = 0.5F;
   public static final float adY = 3.0F;
   public static final long adZ = 300L;
   public static final Set<String> aea = new HashSet<>();
   public static final Map<String, RegionmapModule.Entry> aeb = new ConcurrentHashMap<>();
   public static final Map<String, RegionmapModule.Entry2> aec = new HashMap<>();
   public static boolean flag;
   public static final List<RegionmapModule.Entry3> aed = new ArrayList<>();
   public static final Map<RegistryComponent4, ScreenComponent24> aee = new HashMap<>();
   public static final Map<RegistryComponent4, Float> aef = new HashMap<>();
   public static final Map<NotifyComponent.Entry, Float> aeg = new IdentityHashMap<>();
   public static final ScreenComponent24 aeh = new ScreenComponent24(0.0F);
   public static LivingEntity aei;
   public static float aej = -1.0F;
   public static long longVal;
   public static boolean aek;
   public static float ael = 0.5F;
   public static String aem;
   public static Screen aen;
   public static boolean aeo;
   public static double aep;
   public static double aeq;
   public static float aer = Float.NaN;
   public static float aes = Float.NaN;
   public static float[] aet;
   public static String aeu = "";
   public static boolean flagAlt;
   public static boolean aev;
   public static long aew;
   public static final float aex = 0.8006457F;
   public static final float aey = 0.36376953F;
   public static DrawContext aez;
   public static boolean aeA;
   public static final Set<String> aeB = new HashSet<>();
   public static final float aeC = 7.0F;
   public static String aeD;
   public static float aeE;
   public static float aeF;
   public static float aeG;
   public static float aeH;
   public static float aeI;
   public static final String aeJ = "layout";
   public static final int aeK = 3;

   public static boolean matches(MinecraftClient minecraftClient) {
      Screen screen2 = GuiComponent18.computeScreen(minecraftClient);
      return screen2 instanceof ScreenScreen2 || screen2 instanceof ChatScreen;
   }

   public static float[] computeNext(String string, float f, float g, float h, float i, boolean bl, boolean bl2) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      Window window = minecraftClient2.getWindow();
      ScreenComponent20.update();
      int num = ScreenComponent25.computeInt(window);
      int num2 = ScreenComponent25.computeIntAlt(window);
      float fVal = ScreenComponent25.computeFloatNext(window);
      if (fVal <= 0.0F) {
         fVal = 1.0F;
      }

      float fVal2 = f / fVal;
      float fVal3 = g / fVal;
      RegionmapModule.Entry2 entry2 = new RegionmapModule.Entry2(h / fVal, i / fVal, bl, bl2);
      aeb.put(string, new RegionmapModule.Entry(fVal2, fVal3, entry2, false, System.currentTimeMillis()));
      apply(num, fVal);
      RegionmapModule.Entry2 entry22 = aec.getOrDefault(string, entry2);
      float[] fValArr = compute(entry22, fVal2, fVal3, num, num2);
      return new float[]{fValArr[0] * fVal, fValArr[1] * fVal};
   }

   public static float[] computeAlt(String string, float f, float g, float h, float i, boolean bl, boolean bl2) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      Window window = minecraftClient2.getWindow();
      ScreenComponent20.update();
      int num = ScreenComponent25.computeInt(window);
      int num2 = ScreenComponent25.computeIntAlt(window);
      float fVal = ScreenComponent25.computeFloatNext(window);
      if (fVal <= 0.0F) {
         fVal = 1.0F;
      }

      apply(num, fVal);
      float fVal2 = computeFloat(string);
      float fVal3 = f * fVal2;
      float fVal4 = g * fVal2;
      RegionmapModule.Entry2 entry2 = new RegionmapModule.Entry2(h / fVal, i / fVal, bl, bl2);
      aeb.put(string, new RegionmapModule.Entry(fVal3, fVal4, entry2, true, System.currentTimeMillis()));
      float[] fValArr = compute(aec.getOrDefault(string, entry2), fVal3, fVal4, num, num2);
      return new float[]{fValArr[0] * fVal, fValArr[1] * fVal, fVal * fVal2};
   }

   public static float[] compute(String string, float f, float g, float h, float i, boolean bl, boolean bl2) {
      float fVal = ScreenComponent25.computeFloatNext(MinecraftClient.getInstance().getWindow());
      if (fVal <= 0.0F) {
         fVal = 1.0F;
      }

      float[] fValArr = computeAlt(string, f / fVal, g / fVal, h, i, bl, bl2);
      return new float[]{fValArr[0], fValArr[1], fValArr[2] / fVal};
   }

   public static boolean matches(String string) {
      if ("render.regionmap".equals(string)) {
         WorldComponent5 worldComponent5 = RegistryComponent.REF.compute(WorldComponent5.class);
         return worldComponent5 != null && worldComponent5.check_36();
      }

      if (!"misc.antivanish".equals(string)) {
         return switch (string) {
            case "world.scaffold" -> matches(Scaffold.class);
            case "combat.swordbot" -> matches(SwordBotModule.class);
            case "render.crosshair" -> matches(WorldComponent29.class);
            case "blatant.anchorhunter" -> matches(VecComponent.class);
            case "render.playerbypass", "render.playerbypass.pinpoint" -> matches(WorldComponent33.class);
            default -> false;
         };
      } else {
         AntiVanishModule antiVanishModule = RegistryComponent.REF.compute(AntiVanishModule.class);
         return antiVanishModule != null && antiVanishModule.check_36();
      }
   }

   public static void apply(int i, int j) {
      apply("render.regionmap", 160.0F, 160.0F, new RegionmapModule.Entry2(12.0F, 12.0F, true, false), false);
      apply("misc.antivanish", 170.0F, 60.0F, new RegionmapModule.Entry2(12.0F, 200.0F, false, false), true);
      apply("world.scaffold", 80.0F, 22.0F, new RegionmapModule.Entry2(i / 2.0F - 40.0F, j / 2.0F + 18.0F, false, false), false);
      apply("combat.swordbot", 120.0F, 30.0F, new RegionmapModule.Entry2(i / 2.0F - 60.0F, j / 2.0F + 26.0F, false, false), false);
      apply("render.crosshair", 40.0F, 40.0F, new RegionmapModule.Entry2(i / 2.0F - 20.0F, j / 2.0F - 20.0F, false, false), false);
      apply("render.playerbypass", 180.0F, 60.0F, new RegionmapModule.Entry2(12.0F, 120.0F, true, false), false);
   }

   public static void apply(String string, float f, float g, RegionmapModule.Entry2 arg, boolean bl) {
      if (!aeb.containsKey(string) && matches(string)) {
         aeb.put(string, new RegionmapModule.Entry(f, g, arg, bl, 0L));
      }
   }

   public static boolean matches(Class<? extends RegistryComponent4> class_) {
      RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(class_);
      return registryComponent4 != null && registryComponent4.check_36();
   }

   public static void applyAlt(String string) {
      aeu = string == null ? "" : string;
   }

   public static long getLong() {
      return aew;
   }

   public static void update() {
      if (!flagAlt) {
         flagAlt = true;
         DebugModule.apply("HUD", "Registering Fabric HUD renderer");
         ScreenEvents.AFTER_INIT.register((AfterInit)(minecraftClient, screen, i, j) -> {
            if (screen instanceof ChatScreen) {
               ScreenMouseEvents.allowMouseClick(screen).register((AllowMouseClick)(screenx, click) -> !matchesMain(click));
               ScreenMouseEvents.allowMouseDrag(screen).register((AllowMouseDrag)(screenx, click, d, e) -> !matchesNext(click));
               ScreenMouseEvents.allowMouseRelease(screen).register((AllowMouseRelease)(screenx, click) -> !matchesAlt(click));
               ScreenEvents.remove(screen).register(RegionmapModule::apply);
            }
         });
      }
   }

   public static void applyAlt(DrawContext drawContext) {
      if (!(GuiComponent18.getScreen() instanceof ScreenScreen2)) {
         ScreenComponent6.apply("hud", () -> applySub(drawContext));
      }
   }

   public static void applyMain(DrawContext drawContext) {
      ScreenComponent6.apply("hud editor widgets", () -> apply(drawContext, true));
   }

   public static void applySub(DrawContext drawContext) {
      apply(drawContext, false);
   }

   public static void apply(DrawContext drawContext, boolean bl) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      Screen screen2 = GuiComponent18.computeScreen(minecraftClient2);
      boolean flag2 = screen2 instanceof ScreenScreen2;
      if (!(screen2 instanceof ScreenScreen3)) {
         TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
         if (!bl && !flag2 && targetModule != null && !targetModule.ref_19.getBoolean()) {
            apply(aen);
         } else {
            boolean flag3 = minecraftClient2.options.hudHidden;
            if (flag3 && !bl && !flag2) {
               apply(aen);
            } else {
               QolConfig qolConfig = QolConfig.get();
               if (flag2 || !qolConfig.checkSub() && !qolConfig.checkAlt() && (bl || !qolConfig.check())) {
                  KuroEvent5.apply(drawContext);
                  aew++;
                  if (!aev) {
                     aev = true;
                     DebugModule.apply("HUD", "First HUD frame extracted");
                  }

                  ScreenComponent20.update();
                  TargetModule targetModule2 = RegistryComponent.REF.compute(TargetModule.class);
                  boolean flag4 = targetModule2 != null && targetModule2.refAlt.getBoolean() && ScreenComponent20.computeDouble(targetModule2.getIntAlt()) > 0.6;
                  count = flag4 ? -15263453 : -723721;
                  adW = flag4 ? -11710373 : -4604730;
                  countAlt = flag4 ? -8289138 : -8354673;
                  long longVal2 = Util.getMeasuringTimeMs();
                  float fVal = longVal == 0L ? 0.016F : Math.min((float)(longVal2 - longVal) / 1000.0F, 0.1F);
                  longVal = longVal2;
                  TextRenderer textRenderer2 = minecraftClient2.textRenderer;
                  int num = ScreenComponent25.computeInt(minecraftClient2.getWindow());
                  int num2 = ScreenComponent25.computeIntAlt(minecraftClient2.getWindow());
                  float fVal2 = ScreenComponent25.computeFloatNext(minecraftClient2.getWindow());
                  ael = 1.0F / ScreenComponent25.computeFloat(minecraftClient2.getWindow());
                  apply(num, fVal2);
                  boolean flag5 = flag2 || screen2 instanceof ChatScreen;
                  Screen screen3 = flag5 ? screen2 : null;
                  if (aen != screen3) {
                     apply(aen);
                     aen = screen3;
                  }

                  aek = flag5;
                  aed.clear();
                  aet = null;
                  drawContext.createNewRootLayer();
                  ScreenComponent.apply(drawContext, "hud");
                  drawContext.getMatrices().pushMatrix();
                  aeB.clear();

                  try {
                     drawContext.getMatrices().scale(fVal2, fVal2);
                     aez = drawContext;
                     ScreenComponent6.apply("hud widgets", () -> ScreenComponent3.apply(drawContext, num, num2, flag5, bl));
                     updateAlt();
                     ScreenComponent6.apply("hud extras", () -> ScreenComponent9.apply(drawContext, textRenderer2, num, num2, flag5, bl));
                     updateAlt();
                     ScreenComponent6.apply("arraylist", () -> apply(drawContext, textRenderer2, fVal, num, num2, longVal2));
                     updateAlt();
                     apply(drawContext, textRenderer2, num, num2);
                     aea.clear();
                     if (flag5) {
                        apply(num, num2);
                     }

                     for (Map.Entry mapEntry : aeb.entrySet()) {
                        String str = (String)mapEntry.getKey();
                        if (matches(str)) {
                           RegionmapModule.Entry mapEntry2 = (RegionmapModule.Entry)mapEntry.getValue();
                           RegionmapModule.Entry2 entry2 = aec.getOrDefault(str, mapEntry2.aeT);
                           float[] fValArr = compute(entry2, mapEntry2.aeR, mapEntry2.aeS, num, num2);
                           aed.add(new RegionmapModule.Entry3(str, fValArr[0], fValArr[1], mapEntry2.aeR, mapEntry2.aeS));
                           if (mapEntry2.aeU) {
                              aeB.add(str);
                           }

                           if (System.currentTimeMillis() - mapEntry2.aeV > 300L) {
                              aea.add(str);
                           }
                        }
                     }

                     if (flag5) {
                        Window window = minecraftClient2.getWindow();
                        float fVal3 = ScreenComponent25.computeFloat(window);
                        double dVal = ScreenComponent25.computeDoubleAlt(window, minecraftClient2.mouse.getScaledX(window), fVal3);
                        double dVal2 = ScreenComponent25.computeDouble(window, minecraftClient2.mouse.getScaledY(window), fVal3);

                        for (RegionmapModule.Entry3 entry3 : aed) {
                           boolean flag6 = aem != null || aeD != null;
                           boolean flag7 = entry3.aeM.equals(aem)
                              || entry3.aeM.equals(aeD)
                              || !flag6 && (entry3.matches(dVal, dVal2) || matches(entry3, dVal, dVal2));
                           if (flag7) {
                              ScreenComponent.apply(
                                 drawContext,
                                 entry3.aeN,
                                 entry3.aeO,
                                 entry3.aeN + entry3.aeP,
                                 entry3.aeO + entry3.aeQ,
                                 2.0F,
                                 ScreenComponent20.computeInt(ScreenComponent20.count, 0.16F)
                              );
                           }

                           if (aea.contains(entry3.aeM)) {
                              ScreenComponent.apply(
                                 drawContext,
                                 entry3.aeN,
                                 entry3.aeO,
                                 entry3.aeN + entry3.aeP,
                                 entry3.aeO + entry3.aeQ,
                                 4.0F,
                                 ScreenComponent20.computeInt(ScreenComponent20.abp, 0.55F)
                              );
                              String str2 = formatText(entry3.aeM);
                              float fVal4 = ScreenComponent20.computeInt(textRenderer2, str2, 7.0F, false);
                              if (fVal4 < entry3.aeP - 4.0F) {
                                 ScreenComponent20.apply(
                                    drawContext,
                                    textRenderer2,
                                    str2,
                                    entry3.aeN + (entry3.aeP - fVal4) / 2.0F,
                                    computeFloat(entry3.aeO, entry3.aeQ, 7.0F),
                                    7.0F,
                                    ScreenComponent20.computeInt(-1184270, 0.6F),
                                    false,
                                    false
                                 );
                              }
                           }

                           ScreenComponent.applyAlt(
                              drawContext,
                              entry3.aeN - 1.0F,
                              entry3.aeO - 1.0F,
                              entry3.aeN + entry3.aeP + 1.0F,
                              entry3.aeO + entry3.aeQ + 1.0F,
                              5.0F,
                              0.75F,
                              ScreenComponent20.computeInt(ScreenComponent20.count, flag7 ? 0.95F : 0.25F)
                           );
                           if (flag7 && aeB.contains(entry3.aeM)) {
                              float fVal5 = entry3.aeN + entry3.aeP;
                              float fVal6 = entry3.aeO + entry3.aeQ;
                              ScreenComponent.apply(drawContext, fVal5 - 3.5F, fVal6 - 3.5F, fVal5 + 3.5F, fVal6 + 3.5F, 2.0F, ScreenComponent20.count);
                              ScreenComponent.apply(drawContext, 0.8F, -1, fVal5 - 1.8F, fVal6 + 1.2F, fVal5 + 1.2F, fVal6 - 1.8F);
                           }

                           if (flag7) {
                              int num3 = Math.round(computeFloat(entry3.aeM) * 100.0F);
                              String str3 = formatText(entry3.aeM)
                                 + "  "
                                 + Math.round(entry3.aeN)
                                 + ", "
                                 + Math.round(entry3.aeO)
                                 + (num3 != 100 ? "  " + num3 + "%" : "");
                              float fVal7 = ScreenComponent20.computeInt(textRenderer2, str3, 8.0F, false) + 12;
                              float fVal8 = entry3.aeO >= 20.0F ? entry3.aeO - 19.0F : entry3.aeO + entry3.aeQ + 3.0F;
                              ScreenComponent.apply(drawContext, entry3.aeN, fVal8, entry3.aeN + fVal7, fVal8 + 16.0F, 5.0F, ScreenComponent20.abp);
                              ScreenComponent20.apply(drawContext, textRenderer2, str3, entry3.aeN + 6.0F, fVal8 + 3.0F, 8.0F, -1184270, false, false);
                           }
                        }

                        aet = new float[]{num - 142, num2 - 38, 118.0F, 26.0F};
                        if (aet != null) {
                           float[] fValArr2 = aet;
                           boolean flag8 = dVal >= fValArr2[0] && dVal < fValArr2[0] + fValArr2[2] && dVal2 >= fValArr2[1] && dVal2 < fValArr2[1] + fValArr2[3];
                           String str4 = "Reset Position";
                           ScreenComponent.apply(drawContext, fValArr2[0], fValArr2[1], fValArr2[0] + fValArr2[2], fValArr2[1] + fValArr2[3], 3.0F, ScreenComponent20.abp);
                           ScreenComponent.applyAlt(
                              drawContext,
                              fValArr2[0],
                              fValArr2[1],
                              fValArr2[0] + fValArr2[2],
                              fValArr2[1] + fValArr2[3],
                              3.0F,
                              0.75F,
                              ScreenComponent20.computeInt(ScreenComponent20.count, flag8 ? 1.0F : 0.5F)
                           );
                           ScreenComponent20.apply(
                              drawContext,
                              textRenderer2,
                              str4,
                              fValArr2[0] + 7.0F,
                              computeFloat(fValArr2[1], fValArr2[3], 9.5F),
                              9.5F,
                              flag8 ? ScreenComponent20.count : count,
                              false,
                              false
                           );
                        }

                        if (aem != null) {
                           ScreenComponent.applyNext(
                              drawContext, num / 2.0F - ael / 2.0F, 0.0F, num / 2.0F + ael / 2.0F, num2, ScreenComponent20.computeInt(count, 0.14F)
                           );
                           ScreenComponent.applyNext(
                              drawContext, 0.0F, num2 / 2.0F - ael / 2.0F, num, num2 / 2.0F + ael / 2.0F, ScreenComponent20.computeInt(count, 0.14F)
                           );
                           if (!Float.isNaN(aer)) {
                              ScreenComponent.applyNext(
                                 drawContext, aer - ael, 0.0F, aer + ael, num2, ScreenComponent20.computeInt(ScreenComponent20.count, 0.7F)
                              );
                           }

                           if (!Float.isNaN(aes)) {
                              ScreenComponent.applyNext(
                                 drawContext, 0.0F, aes - ael, num, aes + ael, ScreenComponent20.computeInt(ScreenComponent20.count, 0.7F)
                              );
                           }
                        }
                     }
                  } finally {
                     updateAlt();
                     aez = null;
                     drawContext.getMatrices().popMatrix();
                     ScreenComponent.update();
                  }
               } else {
                  apply(aen);
               }
            }
         }
      }
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, int i, int j) {
      if (!aeu.isEmpty() && MinecraftClient.getInstance().player != null) {
         float fVal = 8.5F;
         float fVal2 = ScreenComponent20.computeInt(textRenderer, aeu, fVal, false);
         ScreenComponent20.apply(
            drawContext, textRenderer, aeu, Math.max(2.0F, i - fVal2 - 5.0F), j - 13, fVal, ScreenComponent20.computeInt(-7434596, 0.55F), false, false
         );
      }
   }

   public static float computeFloatAlt(float f) {
      return Math.round(f / ael) * ael;
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = computeFloatAlt(f + g / 2.0F + 0.36376953F * h);
      return fVal - 0.8006457F * h + 0.5F + ael * 0.25F;
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, float j) {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule == null || targetModule.refAlt.getBoolean()) {
         apply(drawContext, f, g, h, i, j, targetModule != null ? targetModule.getIntAlt() : -1072688099);
      }
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, float j, int k) {
      ScreenComponent20.apply(drawContext, f, g, h, i, j);
      ScreenComponent.apply(drawContext, f, g, f + h, g + i, 10.0F, ScreenComponent20.computeInt(k, j));
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      ScreenComponent.applyAlt(drawContext, f, g, f + h, g + i, 10.0F, 0.65F, ScreenComponent20.computeInt(targetModule != null ? targetModule.getIntNext() : 352321535, j));
   }

   public static void applyAlt(DrawContext drawContext, TextRenderer textRenderer, int i, int j) {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule != null && targetModule.check_36()) {
         boolean flag2 = targetModule.ref_9.getBoolean();
         boolean flag3 = targetModule.refAlt.getBoolean();
         int num = targetModule.refNext.getInteger();
         List<TargetModule.Entry> list2 = targetModule.getListSub();
         if (targetModule.ref.matches("Bar")) {
            List<TargetModule.Entry> list3 = list2.stream().filter(arg -> !arg.textNextAlt().equals("hud.time") && !arg.textNextAlt().equals("hud.coordinates")).toList();
            List<TargetModule.Entry> list4 = list2.stream().filter(arg -> arg.textNextAlt().equals("hud.time") || arg.textNextAlt().equals("hud.coordinates")).toList();
            list3 = list3.stream().sorted(Comparator.comparingInt(arg -> {
               return switch (arg.textNextAlt()) {
                  case "hud.fps" -> 0;
                  case "hud.bps" -> 1;
                  case "hud.tps" -> 2;
                  default -> 3;
               };
            })).toList();
            list4 = list4.stream().sorted(Comparator.comparingInt(arg -> arg.textNextAlt().equals("hud.time") ? 0 : 1)).toList();
            apply(drawContext, textRenderer, "hud.bar", list3, flag2, 24.0F, 24.0F, i, j);
            apply(drawContext, textRenderer, "hud.location", list4, false, 24.0F, 62.0F, i, j);
         } else {
            float fVal = 3.0F;
            float[] fValArr = null;
            if (flag2) {
               float fVal2 = 14.0F + computeFloat(textRenderer);
               RegionmapModule.Entry2 entry2 = aec.get("hud.watermark");
               float[] fValArr2 = compute("hud.watermark", entry2 == null ? new RegionmapModule.Entry2(3.0F, fVal, false, false) : entry2, fVal2, 18.0F, i, j);
               if (entry2 == null) {
                  fVal += 20.0F;
               }

               float fVal3 = computeFloatAlt(fValArr2[0]);
               float fVal4 = computeFloatAlt(fValArr2[1]);
               if (flag3) {
                  apply(drawContext, fVal3, fVal4, fVal2, 18.0F, 1.0F);
               }

               apply(drawContext, textRenderer, fVal3 + 7.0F, fVal4, 18.0F);
               fValArr = new float[]{fVal3, fVal4, 18.0F};
            }

            for (TargetModule.Entry mapEntry : (Iterable<TargetModule.Entry>)list2) {
               float fVal5 = 12.0F + computeFloatAlt(textRenderer, mapEntry);
               RegionmapModule.Entry2 entry22 = aec.get(mapEntry.textNextAlt());
               float[] fValArr3 = compute(mapEntry.textNextAlt(), entry22 == null ? new RegionmapModule.Entry2(3.0F, fVal, false, false) : entry22, fVal5, 16.0F, i, j);
               if (entry22 == null) {
                  fVal += 18.0F;
               }

               float fVal6 = computeFloatAlt(fValArr3[0]);
               float fVal7 = computeFloatAlt(fValArr3[1]);
               if (flag3) {
                  apply(drawContext, fVal6, fVal7, fVal5, 16.0F, 1.0F);
               }

               apply(drawContext, textRenderer, mapEntry, fVal6 + 6.0F, fVal7, 16.0F);
               if (fValArr == null) {
                  fValArr = new float[]{fVal6, fVal7, 16.0F};
               }
            }

            updateAlt();
            if (aek && fValArr != null) {
               aet = compute(textRenderer, fValArr[0], fValArr[1], fValArr[2], i, j);
            }
         }
      }
   }

   public static float[] compute(String string, float f, float g, float h, float i, int j, int k) {
      return compute(string, aec.getOrDefault(string, new RegionmapModule.Entry2(h, i, false, false)), f, g, j, k);
   }

   public static float computeFloat(String string) {
      RegionmapModule.Entry2 entry2 = aec.get(string);
      return entry2 == null ? 1.0F : entry2.afa;
   }

   public static float[] compute(String string, RegionmapModule.Entry2 arg, float f, float g, int i, int j) {
      updateAlt();
      float fVal = arg.afa;
      float[] fValArr = compute(arg, f * fVal, g * fVal, i, j);
      aed.add(new RegionmapModule.Entry3(string, fValArr[0], fValArr[1], f * fVal, g * fVal));
      aeB.add(string);
      if (fVal != 1.0F && aez != null) {
         Matrix3x2fStack matrix3x2fStack = aez.getMatrices();
         matrix3x2fStack.pushMatrix();
         matrix3x2fStack.translate(fValArr[0], fValArr[1]);
         matrix3x2fStack.scale(fVal, fVal);
         matrix3x2fStack.translate(-fValArr[0], -fValArr[1]);
         aeA = true;
      }

      return fValArr;
   }

   public static void updateAlt() {
      if (aeA) {
         aez.getMatrices().popMatrix();
         aeA = false;
      }
   }

   public static void apply(
      DrawContext drawContext, TextRenderer textRenderer, String string, List<TargetModule.Entry> list, boolean bl, float f, float g, int i, int j
   ) {
      if (bl || !list.isEmpty()) {
         float fVal = bl ? 84.0F : 16.0F;

         for (TargetModule.Entry mapEntry : list) {
            fVal += computeFloat(textRenderer, mapEntry) + 18.0F;
         }

         float[] fValArr = compute(string, fVal, 34.0F, f, g, i, j);
         f = fValArr[0];
         g = fValArr[1];
         apply(drawContext, f, g, fVal, 34.0F, 1.0F);
         if (aek && string.equals("hud.bar")) {
            aet = compute(textRenderer, f, g, 34.0F, i, j);
         }

         float fVal2 = f + 12.0F;
         if (bl) {
            apply(drawContext, fVal2, g + 11.0F, 11.0F, 12.0F, ScreenComponent20.count);
            ScreenComponent20.apply(drawContext, textRenderer, "Kuro+", fVal2 + 18.0F, computeFloat(g, 34.0F, 11.0F), 11.0F, count, false, false);
            fVal2 += 70.0F;
         }

         for (TargetModule.Entry mapEntry2 : list) {
            if (fVal2 > f + 12.0F) {
               ScreenComponent.applyNext(drawContext, fVal2 - 8.0F, g + 11.0F, fVal2 - 7.5F, g + 23.0F, ScreenComponent20.computeInt(count, 0.1F));
            }

            apply(drawContext, mapEntry2.textNextAlt(), fVal2 + 4.0F, g + 17.0F, ScreenComponent20.count);
            String str = mapEntry2.getText();

            String str2 = switch (mapEntry2.textNextAlt()) {
               case "hud.fps" -> "fps";
               case "hud.bps" -> "bps";
               case "hud.tps" -> "tps";
               default -> "";
            };
            ScreenComponent20.apply(drawContext, textRenderer, str, fVal2 + 15.0F, computeFloat(g, 34.0F, 11.0F), 11.0F, count, true, false);
            if (!str2.isEmpty()) {
               ScreenComponent20.apply(
                  drawContext,
                  textRenderer,
                  str2,
                  fVal2 + 16.0F + ScreenComponent20.computeInt(textRenderer, str, 11.0F, true),
                  computeFloat(g, 34.0F, 9.0F),
                  9.0F,
                  countAlt,
                  false,
                  false
               );
            }

            fVal2 += computeFloat(textRenderer, mapEntry2) + 18.0F;
         }
      }
   }

   public static float computeFloat(TextRenderer textRenderer, TargetModule.Entry arg) {
      String str = switch (arg.textNextAlt()) {
         case "hud.fps" -> "fps";
         case "hud.bps" -> "bps";
         case "hud.tps" -> "tps";
         default -> "";
      };
      return 16 + ScreenComponent20.computeInt(textRenderer, arg.getText(), 11.0F, true) + ScreenComponent20.computeInt(textRenderer, str, 9.0F, false);
   }

   public static void apply(DrawContext drawContext, String string, float f, float g, int i) {
      String str = switch (string) {
         case "hud.fps" -> "fps";
         case "hud.time", "hud.tps" -> "clock";
         case "hud.coordinates" -> "coords";
         case "hud.ping" -> "signal";
         default -> "bolt";
      };
      ScreenComponent10.apply(drawContext, str, f, g, 11.0F, i);
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, String string, float f, float g, float h) {
      apply(drawContext, f, g, h, 34.0F, 1.0F);
      if (string.equals("Potions")) {
         ScreenComponent.applyAlt(drawContext, f + 16.0F, g + 13.0F, f + 22.0F, g + 21.0F, 2.0F, 1.0F, ScreenComponent20.count);
         ScreenComponent.apply(
            drawContext, 1.0F, ScreenComponent20.count, f + 18.0F, g + 13.0F, f + 18.0F, g + 10.0F, f + 20.0F, g + 10.0F, f + 20.0F, g + 13.0F
         );
      } else {
         ScreenComponent.applyAlt(drawContext, f + 15.0F, g + 14.0F, f + 23.0F, g + 32.0F, 1.0F, 1.0F, ScreenComponent20.count);
         ScreenComponent.apply(
            drawContext, 1.0F, ScreenComponent20.count, f + 17.0F, g + 14.0F, f + 17.0F, g + 11.0F, f + 21.0F, g + 11.0F, f + 21.0F, g + 14.0F
         );
      }

      ScreenComponent20.apply(drawContext, textRenderer, string, f + 32.0F, computeFloat(g, 34.0F, 11.0F), 11.0F, count, false, false);
      ScreenComponent.apply(drawContext, 0.8F, countAlt, f + h - 22.0F, g + 14.0F, f + h - 16.0F, g + 20.0F);
      ScreenComponent.apply(drawContext, 0.8F, countAlt, f + h - 22.0F, g + 20.0F, f + h - 16.0F, g + 14.0F);
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, String string, String string2, float f, float g, float h, int i) {
      float fVal = Math.max(35, ScreenComponent20.computeInt(textRenderer, string2, 10.0F, false) + 15);
      apply(drawContext, f, g, h - fVal - 3.0F, 28.0F, 1.0F);
      apply(drawContext, f + h - fVal, g, fVal, 28.0F, 1.0F);
      ScreenComponent20.apply(
         drawContext,
         textRenderer,
         ScreenComponent20.formatText(textRenderer, string, 10.5F, false, h - fVal - 33.0F),
         f + 30.0F,
         computeFloat(g, 28.0F, 10.5F),
         10.5F,
         count,
         false,
         false
      );
      ScreenComponent20.apply(drawContext, textRenderer, string2, f + h - fVal + 7.5F, computeFloat(g, 28.0F, 10.0F), 10.0F, adW, false, false);
   }

   public static String formatText(int i) {
      int num = Math.max(0, (i + 19) / 20);
      return num / 60 + ":" + String.format(Locale.ROOT, "%02d", num % 60);
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, int i, int j, boolean bl) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule != null && targetModule.check_36() && minecraftClient2.player != null) {
         float fVal = 142.0F;
         if (targetModule.refExtra.getBoolean()) {
            List<RegistryComponent4> list2 = RegistryComponent.REF.getList().stream().filter(arg -> arg.check_36() && arg.getInt() != -1).toList();
            int num = Math.min(list2.size(), Math.max(1, (int)(j * 0.45F / 31.0F)));
            if (num > 0 || bl) {
               float[] fValArr = compute("hud.keybinds", fVal, 37 + num * 31, i * 0.0625F, j * 0.3314815F, i, j);
               apply(drawContext, textRenderer, "Keybinds", fValArr[0], fValArr[1], fVal);

               for (int num2 = 0; num2 < num; num2++) {
                  RegistryComponent4 registryComponent4 = (RegistryComponent4)list2.get(num2);
                  apply(
                     drawContext,
                     textRenderer,
                     registryComponent4.getTextNext(),
                     ScreenComponent22.formatText(registryComponent4.getInt()),
                     fValArr[0],
                     fValArr[1] + 37.0F + num2 * 31,
                     fVal,
                     ScreenComponent20.count
                  );
                  ScreenComponent20.apply(drawContext, registryComponent4.getMain().getText(), fValArr[0] + 19.0F, fValArr[1] + 51.0F + num2 * 31, ScreenComponent20.count);
               }
            }
         }

         if (targetModule.refCore.getBoolean()) {
            fVal = 177.0F;
            List list3 = minecraftClient2.player
               .getStatusEffects()
               .stream()
               .sorted(Comparator.comparing(statusEffectInstance -> ((StatusEffect)statusEffectInstance.getEffectType().value()).getName().getString()))
               .toList();
            int num3 = Math.min(list3.size(), Math.max(1, (int)(j * 0.45F / 31.0F)));
            if (num3 > 0 || bl) {
               float[] fValArr2 = compute("hud.potions", fVal, 37 + num3 * 31, i * 0.7114583F, j * 0.2574074F, i, j);
               apply(drawContext, textRenderer, "Potions", fValArr2[0], fValArr2[1], fVal);

               for (int num4 = 0; num4 < num3; num4++) {
                  StatusEffectInstance statusEffectInstance2 = (StatusEffectInstance)list3.get(num4);
                  String str = ((StatusEffect)statusEffectInstance2.getEffectType().value()).getName().getString();
                  if (statusEffectInstance2.getAmplifier() > 0) {
                     str = str + " " + (statusEffectInstance2.getAmplifier() + 1);
                  }

                  float fVal2 = fValArr2[1] + 37.0F + num4 * 31;
                  apply(
                     drawContext,
                     textRenderer,
                     str,
                     statusEffectInstance2.isInfinite() ? "inf" : formatText(statusEffectInstance2.getDuration()),
                     fValArr2[0],
                     fVal2,
                     fVal,
                     ((StatusEffect)statusEffectInstance2.getEffectType().value()).getColor() | 0xFF000000
                  );
                  Identifier id = Registries.STATUS_EFFECT.getId((StatusEffect)statusEffectInstance2.getEffectType().value());
                  if (id != null) {
                     drawContext.drawTexture(
                        RenderPipelines.GUI_TEXTURED,
                        Identifier.of(id.getNamespace(), "textures/mob_effect/" + id.getPath() + ".png"),
                        (int)fValArr2[0] + 11,
                        (int)fVal2 + 8,
                        0.0F,
                        0.0F,
                        12,
                        12,
                        18,
                        18,
                        18,
                        18
                     );
                  }
               }
            }
         }

         if (targetModule.refAux.getBoolean()) {
            float[] fValArr3 = compute("hud.inventory", 231.0F, 100.0F, i - 255, 24.0F, i, j);

            for (int num5 = 0; num5 < 3; num5++) {
               apply(drawContext, fValArr3[0], fValArr3[1] + num5 * 34, 231.0F, 32.0F, 1.0F);

               for (int num6 = 0; num6 < 9; num6++) {
                  ItemStack stack = minecraftClient2.player.getInventory().getStack(9 + num5 * 9 + num6);
                  float fVal3 = fValArr3[0] + num6 * 25.0F + 5.0F;
                  float fVal4 = fValArr3[1] + num5 * 34 + 8.0F;
                  if (stack.isEmpty()) {
                     ScreenComponent20.apply(drawContext, textRenderer, "x", fVal3 + 5.0F, fVal4 + 2.0F, 9.0F, countAlt, false, false);
                  } else {
                     apply(drawContext, textRenderer, stack, fVal3, fVal4, true);
                  }
               }
            }

            float[] fValArr4 = compute("hud.equipment", 222.0F, 34.0F, i / 2.0F - 111.0F, j * 0.8796296F, i, j);
            int num7 = 0;

            for (EquipmentSlot equipmentSlot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
               float fVal5 = fValArr4[0] + num7++ * 56;
               apply(drawContext, fVal5, fValArr4[1], 54.0F, 34.0F, 1.0F);
               ItemStack stack2 = minecraftClient2.player.getEquippedStack(equipmentSlot);
               if (!stack2.isEmpty()) {
                  apply(drawContext, textRenderer, stack2, fVal5 + 10.0F, fValArr4[1] + 9.0F, false);
               }
            }
         }

         if (targetModule.ref_8.getBoolean()) {
            List list4 = ScreenComponent27.computeList(minecraftClient2.player.getItemCooldownManager());
            int num8 = Math.min(list4.size(), Math.max(1, i / 92));
            if (num8 > 0) {
               float fVal6 = num8 * 92 - 4;
               float[] fValArr5 = compute("hud.cooldowns", fVal6, 34.0F, i / 2.0F - fVal6 / 2.0F, 24.0F, i, j);

               for (int num9 = 0; num9 < num8; num9++) {
                  ScreenComponent27.Entry mapEntry = (ScreenComponent27.Entry)list4.get(num9);
                  float fVal7 = fValArr5[0] + num9 * 92;
                  apply(drawContext, fVal7, fValArr5[1], 88.0F, 34.0F, 1.0F);
                  float fVal8 = (float)mapEntry.aaFAlt() / Math.max(1, mapEntry.getInt());
                  ScreenComponent.apply(drawContext, fVal7 + 70.0F, fValArr5[1] + 17.0F, 5.0F, 1.0F, 587202559);
                  int num10 = Math.max(1, (int)(24.0F * fVal8));
                  float[] fValArr6 = new float[(num10 + 1) * 2];

                  for (int num11 = 0; num11 <= num10; num11++) {
                     double dVal = (-Math.PI / 2) + (Math.PI * 2) * fVal8 * num11 / num10;
                     fValArr6[num11 * 2] = fVal7 + 70.0F + (float)Math.cos(dVal) * 5.0F;
                     fValArr6[num11 * 2 + 1] = fValArr5[1] + 17.0F + (float)Math.sin(dVal) * 5.0F;
                  }

                  ScreenComponent.apply(drawContext, 1.0F, ScreenComponent20.count, fValArr6);
                  String str2 = (mapEntry.aaFAlt() + 19) / 20 + "s";
                  ScreenComponent20.apply(drawContext, textRenderer, str2, fVal7 + 31.0F, computeFloat(fValArr5[1], 34.0F, 11.0F), 11.0F, count, false, false);

                  for (int num12 = 0; num12 < 36; num12++) {
                     ItemStack stack3 = minecraftClient2.player.getInventory().getStack(num12);
                     if (!stack3.isEmpty() && minecraftClient2.player.getItemCooldownManager().getGroup(stack3).equals(mapEntry.aaDAlt())) {
                        apply(drawContext, textRenderer, stack3, fVal7 + 10.0F, fValArr5[1] + 9.0F, false);
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   public static void apply(DrawContext drawContext, ItemStack itemStack, int i, int j) {
      drawContext.drawItem(itemStack, i, j);
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, ItemStack itemStack, float f, float g, boolean bl) {
      drawContext.getMatrices().pushMatrix();

      try {
         drawContext.getMatrices().translate(f, g);
         drawContext.getMatrices().scale(1.0F, 1.0F);
         drawContext.drawItem(itemStack, 0, 0);
      } finally {
         drawContext.getMatrices().popMatrix();
      }

      if (bl && itemStack.getCount() > 1) {
         ScreenComponent20.apply(drawContext, textRenderer, String.valueOf(itemStack.getCount()), f + 10.0F, g + 9.0F, 9.0F, count, true, true);
      }
   }

   public static float[] compute(TextRenderer textRenderer, float f, float g, float h, int i, int j) {
      float fVal = ScreenComponent20.computeInt(textRenderer, "Reset Position") + 14;
      float fVal2 = 14.0F;
      float fVal3 = g - fVal2 - 3.0F >= 0.0F ? g - fVal2 - 3.0F : g + h + 3.0F;
      return new float[]{computeFloat(f, i, fVal), computeFloat(fVal3, j, fVal2), fVal, fVal2};
   }

   public static String getTextAlt() {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      return targetModule != null && targetModule.ref_36.getBoolean() ? MinecraftClient.getInstance().getSession().getUsername() : null;
   }

   public static float computeFloat(TextRenderer textRenderer) {
      String str = getTextAlt();
      return str == null ? 17.0F : 24.0F + ScreenComponent20.computeInt(textRenderer, str, 10.5F, true);
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, float f, float g, float h) {
      float fVal = 16.5F;
      float fVal2 = 12.5F;
      float fVal3 = g + (h - fVal2) / 2.0F;
      apply(drawContext, f, fVal3, fVal, fVal2, ScreenComponent20.count);
      String str = getTextAlt();
      if (str != null) {
         ScreenComponent20.apply(drawContext, textRenderer, str, f + 24.0F, computeFloat(g, h, 10.5F), 10.5F, count, true, false);
      }
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, int j) {
      ScreenComponent.apply(
         drawContext, j, f + h * 0.13F, g + i * 0.14F, f + h * 0.29F, g + i * 0.14F, f + h * 0.21F, g + i * 0.86F, f + h * 0.05F, g + i * 0.86F
      );
      ScreenComponent.apply(
         drawContext, j, f + h * 0.4F, g + i * 0.14F, f + h * 0.57F, g + i * 0.14F, f + h * 0.38F, g + i * 0.52F, f + h * 0.23F, g + i * 0.52F
      );
      ScreenComponent.apply(
         drawContext, j, f + h * 0.24F, g + i * 0.45F, f + h * 0.38F, g + i * 0.45F, f + h * 0.5F, g + i * 0.86F, f + h * 0.33F, g + i * 0.86F
      );
      ScreenComponent.apply(
         drawContext, j, f + h * 0.68F, g + i * 0.28F, f + h * 0.82F, g + i * 0.28F, f + h * 0.76F, g + i * 0.78F, f + h * 0.62F, g + i * 0.78F
      );
      ScreenComponent.apply(
         drawContext, j, f + h * 0.55F, g + i * 0.45F, f + h * 0.94F, g + i * 0.45F, f + h * 0.92F, g + i * 0.61F, f + h * 0.53F, g + i * 0.61F
      );
   }

   public static float computeFloatAlt(TextRenderer textRenderer, TargetModule.Entry arg) {
      float fVal = ScreenComponent20.computeInt(textRenderer, arg.getText());
      if (!arg.getTextAlt().isEmpty()) {
         fVal += ScreenComponent20.computeInt(textRenderer, arg.getTextAlt(), 9.5F, true) + 3.5F;
      }

      return fVal;
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, TargetModule.Entry arg, float f, float g, float h) {
      float fVal = computeFloat(g, h, 9.5F);
      if (!arg.getTextAlt().isEmpty()) {
         ScreenComponent20.apply(drawContext, textRenderer, arg.getTextAlt(), f, fVal, 9.5F, ScreenComponent20.count, true, false);
         f += ScreenComponent20.computeInt(textRenderer, arg.getTextAlt(), 9.5F, true) + 3.5F;
      }

      ScreenComponent20.apply(drawContext, textRenderer, arg.getText(), f, fVal, 9.5F, adW, false, false);
   }

   public static int computeInt(int i, int j, int k, long l) {
      float fVal = k <= 1 ? 0.0F : (float)j / (k - 1);
      float fVal2 = 0.5F + 0.5F * (float)Math.sin((fVal * 1.6F - (float)l / 2600.0F) * Math.PI * 2.0);
      float fVal3 = 0.3F * (1.0F - fVal) * (0.6F + 0.4F * fVal2);
      float fVal4 = 0.38F * fVal * (0.7F + 0.3F * (1.0F - fVal2));
      int num = i >> 16 & 0xFF;
      int num2 = i >> 8 & 0xFF;
      int num3 = i & 0xFF;
      num = (int)(num + (255 - num) * fVal3 - num * fVal4);
      num2 = (int)(num2 + (255 - num2) * fVal3 - num2 * fVal4);
      num3 = (int)(num3 + (255 - num3) * fVal3 - num3 * fVal4);
      return 0xFF000000 | computeInt(num) << 16 | computeInt(num2) << 8 | computeInt(num3);
   }

   public static int computeInt(int i) {
      return Math.max(0, Math.min(255, i));
   }

   public static int computeInt(long l) {
      ScreenComponent20.update();
      ArrayListsModule arrayListsModule = RegistryComponent.REF.compute(ArrayListsModule.class);
      int num = arrayListsModule != null && arrayListsModule.refAlt.getInteger() != -7895310 ? arrayListsModule.refAlt.getInteger() | 0xFF000000 : ScreenComponent20.count;
      if (arrayListsModule != null && arrayListsModule.check_36() && arrayListsModule.refSub.getBoolean()) {
         float fVal = 0.5F + 0.5F * (float)Math.sin(-l / 2600.0 * Math.PI * 2.0);
         float fVal2 = 0.28F * fVal;
         float fVal3 = 0.3F * (1.0F - fVal);
         int num2 = num >> 16 & 0xFF;
         int num3 = num >> 8 & 0xFF;
         int num4 = num & 0xFF;
         num2 = (int)(num2 + (255 - num2) * fVal2 - num2 * fVal3);
         num3 = (int)(num3 + (255 - num3) * fVal2 - num3 * fVal3);
         num4 = (int)(num4 + (255 - num4) * fVal2 - num4 * fVal3);
         return 0xFF000000 | computeInt(num2) << 16 | computeInt(num3) << 8 | computeInt(num4);
      } else {
         return num;
      }
   }

   public static int computeInt(ArrayListsModule arg) {
      return arg.refAlt.getInteger() == -7895310 ? ScreenComponent20.count : arg.refAlt.getInteger() | 0xFF000000;
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, float f, int i, int j, long l) {
      ArrayListsModule arrayListsModule = RegistryComponent.REF.compute(ArrayListsModule.class);
      if (arrayListsModule != null && arrayListsModule.check_36()) {
         boolean flag2 = arrayListsModule.refNext.getBoolean();
         TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
         boolean flag3 = arrayListsModule.refMain.getInteger() != -15987697;
         int num = flag3 ? arrayListsModule.refMain.getInteger() : (targetModule != null ? targetModule.getIntAlt() : -1072688099);
         int num2 = targetModule != null ? targetModule.getIntNext() : 587202559;
         float fVal = 13.0F;
         float fVal2 = 0.0F;
         float fVal3 = fVal + fVal2;
         float fVal4 = flag2 ? 2.0F : 0.0F;
         float fVal5 = 0.0F;
         ArrayList list2 = new ArrayList();

         for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
            if (registryComponent4.getMain() != RegistryMode.REFCore) {
               ScreenComponent24 screenComponent24 = aee.computeIfAbsent(registryComponent4, arg2 -> new ScreenComponent24(registryComponent4.check_36() ? 1.0F : 0.0F));
               screenComponent24.apply(registryComponent4.check_36());
               if (aek) {
                  screenComponent24.apply(registryComponent4.check_36() ? 1.0F : 0.0F);
               }

               if (screenComponent24.computeFloat(f, 200.0F) > 0.0F) {
                  list2.add(registryComponent4);
               } else {
                  aef.remove(registryComponent4);
               }
            }
         }

         if (!list2.isEmpty() || aek) {
            if (arrayListsModule.ref.matches("Length")) {
               list2.sort(
                  Comparator.<RegistryComponent4>comparingDouble(arg2 -> computeFloat(textRenderer, arrayListsModule, arg2, fVal4 + fVal5))
                     .reversed()
                     .thenComparing(arg2 -> formatTextAlt(arrayListsModule, (RegistryComponent4)arg2))
               );
            } else {
               list2.sort(Comparator.comparing(arg2 -> formatTextAlt(arrayListsModule, (RegistryComponent4)arg2)));
            }

            float fVal6 = 44.0F;

            for (RegistryComponent4 registryComponent42 : (Iterable<RegistryComponent4>)list2) {
               fVal6 = Math.max(fVal6, computeFloat(textRenderer, arrayListsModule, registryComponent42, fVal4 + fVal5));
            }

            fVal6 = computeFloatAlt(fVal6);
            float fVal7 = Math.max(fVal, list2.size() * fVal3 - fVal2);
            RegionmapModule.Entry2 entry2 = aec.getOrDefault("arraylist", new RegionmapModule.Entry2(6.0F, 6.0F, true, false));
            float[] fValArr = compute("arraylist", entry2, fVal6, fVal7, i, j);
            boolean flag4 = entry2.aeY;
            float fVal8 = computeFloatAlt(fValArr[0]);
            float fVal9 = computeFloatAlt(fValArr[1]);
            float fVal10 = computeFloatAlt(flag4 ? fVal8 + fVal6 : fVal8);
            if (GuiComponent18.getScreen() instanceof ScreenScreen3 screenScreen3) {
               float fVal11 = ScreenComponent25.computeFloatNext(MinecraftClient.getInstance().getWindow());
               if (screenScreen3.matches(fVal8 * fVal11, fVal9 * fVal11, (fVal8 + fVal6) * fVal11, (fVal9 + fVal7) * fVal11)) {
                  return;
               }
            }

            float fVal12 = RenderComponent11.getFloatAlt();
            float fVal13 = 1.0F - RenderComponent11.getFloat();
            float fVal14 = -RenderComponent11.getFloatMain();
            float fVal15 = RenderComponent11.getFloatNext();
            int num3 = list2.size();

            for (int num4 = 0; num4 < num3; num4++) {
               RegistryComponent4 registryComponent43 = (RegistryComponent4)list2.get(num4);
               float fVal16 = num4 * fVal3;
               float fVal17 = aek ? fVal16 : ScreenComponent24.computeFloat(aef.getOrDefault(registryComponent43, fVal16), fVal16, f);
               if (Math.abs(fVal17 - fVal16) < 0.05F) {
                  fVal17 = fVal16;
               }

               aef.put(registryComponent43, fVal17);
               float fVal18 = computeFloatAlt(computeFloat(textRenderer, arrayListsModule, registryComponent43, fVal4 + fVal5));
               float fVal19 = aee.get(registryComponent43).getFloat();
               float fVal20 = computeFloatAlt((1.0F - fVal19) * (fVal18 + 8.0F));
               float fVal21 = flag4 ? computeFloatAlt(fVal10 - fVal18 + fVal20) : computeFloatAlt(fVal10 - fVal20);
               float fVal22 = flag4 ? computeFloatAlt(fVal10 + fVal20) : computeFloatAlt(fVal21 + fVal18);
               float fVal23 = computeFloatAlt(fVal9 + fVal17);
               float fVal24 = computeFloatAlt(fVal9 + fVal17 + fVal);
               int num5 = arrayListsModule.refSub.getBoolean() ? computeInt(computeInt(arrayListsModule), num4, num3, l) : computeInt(arrayListsModule);
               float fVal25 = 0.0F;
               float fVal26 = 0.0F;
               if (fVal12 > 0.01F) {
                  float fVal27 = num3 <= 1 ? 0.5F : (float)num4 / (num3 - 1);
                  float fVal28 = fVal27 - fVal13;
                  float fVal29 = Math.abs(fVal28);
                  float fVal30 = (float)Math.exp(-fVal29 * 9.5F);
                  float fVal31 = 0.0F;
                  float fVal32 = -fVal28 * fVal14;
                  if (fVal32 > 0.0F) {
                     float fVal33 = 0.22F + 0.35F * fVal15;
                     fVal31 = Math.max(0.0F, 1.0F - fVal32 / fVal33) * 0.45F;
                  }

                  fVal25 = Math.min(1.0F, fVal30) * fVal12;
                  fVal26 = Math.min(1.0F, fVal30 * 0.85F + fVal31) * fVal12;
                  num5 = ScreenComponent20.computeInt(num5, -1, fVal25 * 0.62F);
               }

               int num6 = ScreenComponent20.computeInt(num5, fVal19);
               if (flag2) {
                  ScreenComponent.apply(drawContext, fVal21, fVal23, fVal22, fVal24, 0.0F, 4.0F, ScreenComponent20.computeInt(939524096, fVal19));
                  if (fVal26 > 0.04F) {
                     ScreenComponent.apply(drawContext, fVal21, fVal23, fVal22, fVal24, 0.0F, 5.5F, ScreenComponent20.computeInt(num5, 0.28F * fVal26 * fVal19));
                  }

                  ScreenComponent.applyAlt(drawContext, fVal21, fVal23, fVal22, fVal24, ScreenComponent20.computeInt(num, fVal19));
                  int num7 = fVal26 > 0.04F ? ScreenComponent20.computeInt(num2, ScreenComponent20.computeInt(num5, 0.72F), fVal26) : num2;
                  float fVal34 = flag4 ? fVal21 : fVal22 - 0.6F;
                  ScreenComponent.applyAlt(drawContext, fVal34, fVal23, fVal34 + 0.6F, fVal24, ScreenComponent20.computeInt(num7, fVal19));
                  if (num4 == 0) {
                     ScreenComponent.applyAlt(drawContext, fVal21, fVal23, fVal22, fVal23 + 0.6F, ScreenComponent20.computeInt(num7, fVal19));
                  }

                  if (num4 == num3 - 1) {
                     ScreenComponent.applyAlt(drawContext, fVal21, fVal24 - 0.6F, fVal22, fVal24, ScreenComponent20.computeInt(num7, fVal19));
                  }

                  float fVal35 = flag4 ? computeFloatAlt(fVal22 - fVal4) : fVal21;
                  float fVal36 = flag4 ? fVal22 : computeFloatAlt(fVal21 + fVal4);
                  ScreenComponent.applyAlt(drawContext, fVal35, fVal23, fVal36, fVal24, num6);
               }

               float fVal37 = fVal21 + (flag4 ? 5.0F : 4.0F + fVal4 + 1.0F);
               float fVal38 = computeFloat(fVal23, fVal, 9.5F);
               String str = formatTextAlt(arrayListsModule, registryComponent43);
               ScreenComponent20.apply(drawContext, textRenderer, str, fVal37, fVal38, 9.5F, num6, false, !flag2);
               String str2 = arrayListsModule.refExtra.getBoolean() ? formatText(registryComponent43) : null;
               if (str2 != null) {
                  float fVal39 = fVal37 + computeFloat(textRenderer, str) + 4.0F;
                  ScreenComponent20.apply(drawContext, textRenderer, str2, fVal39, fVal38, 9.5F, ScreenComponent20.computeInt(adW, fVal19), false, !flag2);
               }
            }
         }
      }
   }

   public static String formatTextAlt(ArrayListsModule arg, RegistryComponent4 arg2) {
      return arg.refCore.getBoolean() ? arg2.getTextNext().toLowerCase(Locale.ROOT) : arg2.getTextNext();
   }

   public static float computeFloat(TextRenderer textRenderer, String string) {
      if (string != null && !string.isEmpty()) {
         return ScreenComponent20.check() && ScreenComponent.matches(string)
            ? ScreenComponent.computeFloat(string, 9.5F, false)
            : textRenderer.getWidth(string);
      } else {
         return 0.0F;
      }
   }

   public static float computeFloat(TextRenderer textRenderer, ArrayListsModule arg, RegistryComponent4 arg2, float f) {
      String str = arg.refExtra.getBoolean() ? formatText(arg2) : null;
      float fVal = computeFloat(textRenderer, formatTextAlt(arg, arg2)) + 8.0F + f + 3.0F;
      if (str != null) {
         fVal += 4.0F + computeFloat(textRenderer, str);
      }

      return fVal;
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, float f, int i, int j, boolean bl) {
      ModelComponent modelComponent = RegistryComponent.REF.compute(ModelComponent.class);
      if (modelComponent != null && modelComponent.check_36()) {
         LivingEntity living = modelComponent.getLivingEntityAlt();
         if (living != null && living != aei) {
            aei = living;
            aej = -1.0F;
         }

         aeh.apply(living != null || bl);
         if (aek) {
            aeh.apply(1.0F);
         }

         float fVal = aeh.computeFloat(f, 160.0F);
         if (fVal <= 0.01F) {
            aei = null;
         } else {
            MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
            LivingEntity living2 = living != null ? living : (bl ? minecraftClient2.player : aei);
            if (living2 != null && living2.getEntityWorld() != minecraftClient2.world) {
               living2 = null;
            }

            if (living2 != null && living2 == minecraftClient2.player) {
               boolean flag2 = true;
            } else {
               boolean flag3 = false;
            }

            RegionmapModule.Entry2 entry2 = aec.getOrDefault("hud.targethud", new RegionmapModule.Entry2((i - 175) / 2.0F, j * 0.4648148F, false, false));
            float[] fValArr = compute(entry2, 175.0F, 76.0F, i, j);
            float fVal2 = computeFloatAlt(fValArr[0]);
            float fVal3 = computeFloatAlt(fValArr[1]);
            aed.add(new RegionmapModule.Entry3("hud.targethud", fVal2, fVal3, 175.0F, 76.0F));
            float fVal4 = fVal3;
            float fVal5 = living2 == null ? 20.0F : GuiComponent22.computeFloatAlt((LivingEntity)living2);
            boolean flag4 = Float.isNaN(fVal5);
            float fVal6 = flag4 ? 20.0F : fVal5;
            float fVal7 = living2 == null ? 0.0F : GuiComponent22.computeFloat((LivingEntity)living2);
            float fVal8 = living2 == null ? 20.0F : Math.max(1.0F, living2.getMaxHealth());
            float fVal9 = Math.max(0.0F, Math.min(1.0F, fVal6 / fVal8));
            if (aej < 0.0F || aek) {
               aej = fVal9;
            }

            aej = ScreenComponent24.computeFloat(aej, fVal9, f);
            float fVal10 = 43.0F;
            apply(drawContext, fVal2, fVal4, fVal10, fVal10, fVal);
            if (living2 instanceof AbstractClientPlayerEntity abstractClientPlayerEntity2) {
               apply(drawContext, abstractClientPlayerEntity2, (int)fVal2 + 4, (int)fVal4 + 4, 35, ScreenComponent20.computeInt(-1, fVal));
            } else if (living2 != null && fVal >= 1.0F) {
               apply(drawContext, (LivingEntity)living2, fVal2 + 4.0F, fVal4 + 4.0F, 35.0F);
            }

            float fVal11 = fVal2 + fVal10 + 3.0F;
            float fVal12 = fVal2 + 175.0F;
            apply(drawContext, fVal11, fVal4, fVal12 - fVal11, 43.0F, fVal);
            String str = living2 == null ? "Target" : living2.getName().getString();
            if (living2 instanceof PlayerEntity) {
               str = IoComponent8.formatText(str);
            }

            String str2 = flag4 ? "?hp" : String.format(Locale.ROOT, "%.0fhp", fVal6 + fVal7);
            ScreenComponent20.apply(
               drawContext,
               textRenderer,
               ScreenComponent20.formatText(textRenderer, str, 11.0F, false, fVal12 - fVal11 - 43.0F),
               fVal11 + 9.0F,
               fVal4 + 9.0F,
               11.0F,
               ScreenComponent20.computeInt(count, fVal),
               false,
               false
            );
            ScreenComponent20.apply(
               drawContext,
               textRenderer,
               str2,
               fVal12 - 6.0F - ScreenComponent20.computeInt(textRenderer, str2, 10.0F, false),
               fVal4 + 9.0F,
               10.0F,
               ScreenComponent20.computeInt(adW, fVal),
               false,
               false
            );
            ScreenComponent.apply(drawContext, fVal11 + 7.0F, fVal4 + 29.0F, fVal12 - 9.0F, fVal4 + 32.0F, 1.0F, ScreenComponent20.computeInt(587202559, fVal));
            if (aej > 0.0F) {
               ScreenComponent.apply(
                  drawContext,
                  fVal11 + 9.0F,
                  fVal4 + 29.0F,
                  fVal11 + 7.0F + (fVal12 - fVal11 - 14.0F) * aej,
                  fVal4 + 32.0F,
                  1.0F,
                  ScreenComponent20.computeInt(ScreenComponent20.count, fVal)
               );
            }

            if (living2 != null) {
               float fVal13 = fVal2 + 32.5F;
               apply(drawContext, fVal13, fVal4 + 46.0F, 110.0F, 30.0F, fVal);
               int num = 0;

               for (EquipmentSlot equipmentSlot : new EquipmentSlot[]{
                  EquipmentSlot.MAINHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.OFFHAND
               }) {
                  ItemStack stack = living2.getEquippedStack(equipmentSlot);
                  if (!stack.isEmpty()) {
                     apply(drawContext, textRenderer, stack, fVal13 + 4.0F + num * 17, fVal4 + 53.0F, false);
                  }

                  num++;
               }
            }
         }
      } else {
         aeh.apply(0.0F);
         aei = null;
      }
   }

   public static void apply(DrawContext drawContext, AbstractClientPlayerEntity abstractClientPlayerEntity, int i, int j, int k, int l) {
      PlayerSkinDrawer.draw(drawContext, abstractClientPlayerEntity.getSkin(), i, j, k, l);
   }

   public static void apply(DrawContext drawContext, LivingEntity livingEntity, float f, float g, float h) {
      Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
      int num = Math.round(matrix3x2fStack.m00() * f + matrix3x2fStack.m10() * g + matrix3x2fStack.m20());
      int num2 = Math.round(matrix3x2fStack.m01() * f + matrix3x2fStack.m11() * g + matrix3x2fStack.m21());
      int num3 = Math.round(matrix3x2fStack.m00() * (f + h) + matrix3x2fStack.m10() * (g + h) + matrix3x2fStack.m20());
      int num4 = Math.round(matrix3x2fStack.m01() * (f + h) + matrix3x2fStack.m11() * (g + h) + matrix3x2fStack.m21());
      int num5 = Math.max(1, Math.round((num3 - num) / (Math.max(livingEntity.getWidth(), 0.5F) * 1.15F)));
      float fVal = livingEntity.getStandingEyeHeight() - livingEntity.getHeight() / 2.0F + 0.05F;
      float fVal2 = (num + num3) / 2.0F;
      float fVal3 = (num2 + num4) / 2.0F;
      drawContext.getMatrices().pushMatrix();

      try {
         drawContext.getMatrices().identity();
         drawContext.enableScissor(num, num2, num3, num4);
         InventoryScreen.drawEntity(drawContext, num, num2, num3, num4, num5, fVal, fVal2, fVal3, livingEntity);
      } finally {
         drawContext.disableScissor();
         drawContext.getMatrices().popMatrix();
      }
   }

   public static int computeInt(NotifyComponent.Mode arg) {
      return switch (arg) {
         case BW -> -818815;
         case BV -> -1129615;
         default -> ScreenComponent20.count;
      };
   }

   public static float computeFloat(TextRenderer textRenderer, NotifyComponent.Entry arg) {
      float fVal = ScreenComponent20.computeInt(textRenderer, arg.BOAlt() + "  " + arg.getText(), 11.0F, false) + 33 + 24;
      return Math.max(170.0F, Math.min(360.0F, fVal));
   }

   public static float computeFloat(float f) {
      f = Math.max(0.0F, Math.min(1.0F, f));
      float fVal = 1.0F - f;
      return 1.0F - fVal * fVal * fVal;
   }

   public static void applyAlt(DrawContext drawContext, TextRenderer textRenderer, float f, int i, int j, boolean bl) {
      if (NotifyComponent.check() && !(GuiComponent18.getScreen() instanceof MenuScreen)) {
         RegionmapModule.Entry2 entry2 = aec.getOrDefault("notifications", new RegionmapModule.Entry2(i / 2.0F - 85.0F, j * 0.66481483F, false, false));
         List list2 = NotifyComponent.getList();
         int num = Math.max(1, (j + 4) / 37);
         if (list2.size() > num) {
            list2 = list2.subList(list2.size() - num, list2.size());
         }

         float fVal = Math.min(i, 170);

         for (NotifyComponent.Entry mapEntry : (Iterable<NotifyComponent.Entry>)list2) {
            fVal = Math.min(i, Math.max(fVal, computeFloat(textRenderer, mapEntry)));
         }

         float fVal2 = Math.max(33, list2.size() * 37 - 4);
         float[] fValArr = compute(entry2, fVal, fVal2, i, j);
         boolean flag2 = entry2.aeY;
         boolean flag3 = entry2.aeZ;
         float fVal3 = flag2 ? fValArr[0] + fVal : fValArr[0];
         float fVal4 = flag3 ? fValArr[1] + fVal2 - 33.0F : fValArr[1];
         if (bl) {
            aed.add(new RegionmapModule.Entry3("notifications", fValArr[0], fValArr[1], fVal, fVal2));
         }

         List list3 = list2;
         aeg.keySet().removeIf(arg -> list3.stream().noneMatch(arg2 -> arg2 == arg));
         if (list2.isEmpty()) {
            if (bl) {
               apply(
                  drawContext,
                  textRenderer,
                  "Notifications",
                  "Drag to move",
                  NotifyComponent.Mode.BT,
                  false,
                  computeFloatAlt(fValArr[0]),
                  computeFloatAlt(fValArr[1]),
                  fVal,
                  1.0F
               );
            }
         } else {
            long longVal2 = Util.getMeasuringTimeMs();
            int num2 = 0;

            for (int num3 = list2.size() - 1; num3 >= 0; num3--) {
               NotifyComponent.Entry mapEntry2 = (NotifyComponent.Entry)list2.get(num3);
               long longVal3 = mapEntry2.computeLong(longVal2);
               long longVal4 = mapEntry2.getLong() - longVal3;
               float fVal5 = computeFloat((float)longVal3 / 240.0F);
               float fVal6 = computeFloat((float)longVal4 / 240.0F);
               float fVal7 = ScreenComponent20.abr && !bl ? Math.min(fVal5, fVal6) : 1.0F;
               float fVal8 = Math.min(i, computeFloat(textRenderer, mapEntry2));
               float fVal9 = flag3 ? fVal4 - num2 * 36.0F : fVal4 + num2 * 36.0F;
               Float fObj = aeg.get(mapEntry2);
               float fVal10 = fObj != null && !bl ? computeFloat(ScreenComponent24.computeFloat(fObj, fVal9, f), j, 33.0F) : fVal9;
               aeg.put(mapEntry2, fVal10);
               float fVal11 = (1.0F - fVal7) * (fVal8 + 10.0F);
               float fVal12 = flag2 ? fVal3 - fVal8 + fVal11 : fVal3 - fVal11;
               apply(
                  drawContext,
                  textRenderer,
                  mapEntry2.BOAlt(),
                  mapEntry2.getText(),
                  mapEntry2.BPAlt(),
                  mapEntry2.BSAlt(),
                  computeFloatAlt(fVal12),
                  computeFloatAlt(fVal10),
                  fVal8,
                  fVal7
               );
               num2++;
            }
         }
      } else {
         aeg.clear();
      }
   }

   public static void apply(
      DrawContext drawContext,
      TextRenderer textRenderer,
      String string,
      String string2,
      NotifyComponent.Mode arg,
      boolean bl,
      float f,
      float g,
      float h,
      float i
   ) {
      int num = computeInt(arg);
      apply(drawContext, f, g, 33.0F, 33.0F, i);
      ScreenComponent10.apply(drawContext, string, f + 16.5F, g + 16.5F, 15.0F, i);
      int num2 = bl && arg == NotifyComponent.Mode.BU ? -8592476 : (bl ? -7696488 : num);
      ScreenComponent.apply(drawContext, f + 33.0F - 6.0F, g + 33.0F - 6.0F, 3.2F, ScreenComponent20.computeInt(-15724008, i));
      ScreenComponent.apply(drawContext, f + 33.0F - 6.0F, g + 33.0F - 6.0F, 2.2F, ScreenComponent20.computeInt(num2, i));
      apply(drawContext, f + 33.0F + 3.0F, g, h - 33.0F - 3.0F, 33.0F, i);
      String str = string + (string2 != null && !string2.isBlank() ? "  " + string2 : "");
      ScreenComponent20.apply(
         drawContext,
         textRenderer,
         ScreenComponent20.formatText(textRenderer, str, 11.0F, false, h - 33.0F - 17.0F),
         f + 33.0F + 10.0F,
         computeFloat(g, 33.0F, 11.0F),
         11.0F,
         ScreenComponent20.computeInt(count, i),
         false,
         false
      );
   }

   public static float[] compute(RegionmapModule.Entry2 arg, float f, float g, int i, int j) {
      float fVal = arg.aeY ? i - arg.aeW - f : arg.aeW;
      float fVal2 = arg.aeZ ? j - arg.aeX - g : arg.aeX;
      if (fVal < 0.0F || fVal + f > i) {
         fVal = Math.max(0.0F, (i - f) * 0.5F);
      }

      if (fVal2 < 0.0F || fVal2 + g > j) {
         fVal2 = Math.max(0.0F, (j - g) * 0.5F);
      }

      return new float[]{fVal, fVal2};
   }

   public static float computeFloat(float f, int i, float g) {
      return Math.max(0.0F, Math.min(i - g, f));
   }

   public static String formatText(RegistryComponent4 arg) {
      for (WorldComponent9 worldComponent9 : arg.getListNext()) {
         if (worldComponent9.getTextAlt().equalsIgnoreCase("Mode") && worldComponent9.checkNext()) {
            if (worldComponent9 instanceof WorldComponent12 worldComponent12) {
               return worldComponent12.getTextMain();
            }

            if (worldComponent9 instanceof WorldComponent3 worldComponent3) {
               return ScreenComponent11.formatText(worldComponent3.getEnum());
            }
         }
      }

      return null;
   }

   public static String formatText(String string) {
      return switch (string) {
         case "hud.bar" -> "Status bar";
         case "hud.location" -> "Clock & coordinates";
         case "hud.inventory" -> "Inventory";
         case "hud.equipment" -> "Equipment";
         case "hud.keybinds" -> "Keybinds";
         case "hud.potions" -> "Potions";
         case "hud.cooldowns" -> "Cooldowns";
         case "hud.targethud" -> "Target HUD";
         case "notifications" -> "Notifications";
         case "arraylist" -> "Active modules";
         case "render.regionmap" -> "Region map";
         case "misc.antivanish" -> "AntiVanish";
         case "world.scaffold" -> "Block count";
         case "combat.swordbot" -> "Combat cue";
         case "render.crosshair" -> "Crosshair";
         case "blatant.anchorhunter" -> "Anchor Hunter";
         case "render.playerbypass" -> "PlayerBypass status";
         case "render.playerbypass.pinpoint" -> "PlayerBypass guide";
         default -> formatText(string, HudComponent.formatTextAlt(string));
      };
   }

   public static String formatText(String string, String string2) {
      if (!string2.equals(string)) {
         return string2;
      }

      String str = string.substring(string.lastIndexOf(46) + 1).replace('_', ' ');
      return str.isEmpty() ? string : Character.toUpperCase(str.charAt(0)) + str.substring(1);
   }

   public static float[] compute(String string) {
      for (RegionmapModule.Entry3 entry3 : aed) {
         if (entry3.aeM.equals(string)) {
            return new float[]{entry3.aeN, entry3.aeO, entry3.aeP, entry3.aeQ};
         }
      }

      return null;
   }

   public static String formatText(Click click) {
      Window window = MinecraftClient.getInstance().getWindow();
      float fVal = ScreenComponent25.computeFloat(window);
      double dVal = ScreenComponent25.computeDoubleAlt(window, click.x(), fVal);
      double dVal2 = ScreenComponent25.computeDouble(window, click.y(), fVal);

      for (int num = aed.size() - 1; num >= 0; num--) {
         if (aed.get(num).matches(dVal, dVal2)) {
            return aed.get(num).aeM;
         }
      }

      return null;
   }

   public static boolean matchesMain(Click click) {
      if (GlComponent3.computeIntAlt(click.button()) == 0 && aen != null && aen == GuiComponent18.getScreen()) {
         Window window = MinecraftClient.getInstance().getWindow();
         float fVal = ScreenComponent25.computeFloat(window);
         double dVal = ScreenComponent25.computeDoubleAlt(window, click.x(), fVal);
         double dVal2 = ScreenComponent25.computeDouble(window, click.y(), fVal);
         float[] fValArr = aet;
         if (fValArr != null && dVal >= fValArr[0] && dVal < fValArr[0] + fValArr[2] && dVal2 >= fValArr[1] && dVal2 < fValArr[1] + fValArr[3]) {
            aec.clear();
            updateNext();
            return true;
         }

         for (int num = aed.size() - 1; num >= 0; num--) {
            RegionmapModule.Entry3 entry3 = aed.get(num);
            if (aeB.contains(entry3.aeM) && matches(entry3, dVal, dVal2)) {
               float fVal2 = computeFloat(entry3.aeM);
               aeD = entry3.aeM;
               aeE = fVal2;
               aeF = entry3.aeP / fVal2;
               aeG = entry3.aeQ / fVal2;
               aeH = entry3.aeN;
               aeI = entry3.aeO;
               return true;
            }
         }

         for (int num2 = aed.size() - 1; num2 >= 0; num2--) {
            RegionmapModule.Entry3 entry32 = aed.get(num2);
            if (entry32.matches(dVal, dVal2)) {
               if (dVal >= entry32.aeN + entry32.aeP - 28.0F && dVal2 < entry32.aeO + 34.0F) {
                  TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
                  if (targetModule != null) {
                     if (entry32.aeM.equals("hud.keybinds")) {
                        targetModule.refExtra.apply(false);
                        WidgetComponent4.get().updateExtra();
                        return true;
                     }

                     if (entry32.aeM.equals("hud.potions")) {
                        targetModule.refCore.apply(false);
                        WidgetComponent4.get().updateExtra();
                        return true;
                     }
                  }
               }

               aem = entry32.aeM;
               aep = dVal - entry32.aeN;
               aeq = dVal2 - entry32.aeO;
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean matchesNext(Click click) {
      if (GlComponent3.computeIntAlt(click.button()) == 0 && aeD != null && aen == GuiComponent18.getScreen()) {
         return matches(click);
      }

      if (GlComponent3.computeIntAlt(click.button()) == 0 && aem != null && aen == GuiComponent18.getScreen()) {
         Window window = MinecraftClient.getInstance().getWindow();
         int num = ScreenComponent25.computeInt(window);
         int num2 = ScreenComponent25.computeIntAlt(window);
         RegionmapModule.Entry3 entry3 = aed.stream().filter(arg -> arg.aeM.equals(aem)).findFirst().orElse(null);
         if (entry3 == null) {
            return true;
         }

         float fVal = ScreenComponent25.computeFloat(window);
         float fVal2 = computeFloat((float)(ScreenComponent25.computeDoubleAlt(window, click.x(), fVal) - aep), num, entry3.aeP);
         float fVal3 = computeFloat((float)(ScreenComponent25.computeDouble(window, click.y(), fVal) - aeq), num2, entry3.aeQ);
         TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
         aes = Float.NaN;
         aer = Float.NaN;
         float[] fValArr = targetModule != null && !targetModule.ref_20.getBoolean() ? new float[]{fVal2, fVal3} : compute(entry3, fVal2, fVal3, num, num2);
         fVal2 = fValArr[0];
         fVal3 = fValArr[1];
         boolean flag2 = fVal2 + entry3.aeP / 2.0F > num / 2.0F;
         boolean flag3 = fVal3 + entry3.aeQ / 2.0F > num2 / 2.0F;
         aec.put(
            aem,
            new RegionmapModule.Entry2(
               Math.max(0.0F, flag2 ? num - fVal2 - entry3.aeP : fVal2), Math.max(0.0F, flag3 ? num2 - fVal3 - entry3.aeQ : fVal3), flag2, flag3, computeFloat(aem)
            )
         );
         aeo = true;
         return true;
      } else {
         return false;
      }
   }

   public static boolean matches(RegionmapModule.Entry3 arg, double d, double e) {
      return Math.abs(d - (arg.aeN + arg.aeP)) <= 7.0 && Math.abs(e - (arg.aeO + arg.aeQ)) <= 7.0;
   }

   public static boolean matches(Click click) {
      Window window = MinecraftClient.getInstance().getWindow();
      int num = ScreenComponent25.computeInt(window);
      int num2 = ScreenComponent25.computeIntAlt(window);
      float fVal = ScreenComponent25.computeFloat(window);
      double dVal = ScreenComponent25.computeDoubleAlt(window, click.x(), fVal);
      double dVal2 = ScreenComponent25.computeDouble(window, click.y(), fVal);
      float fVal2 = (float)(((dVal - aeH) / aeF + (dVal2 - aeI) / aeG) / 2.0);
      float fVal3 = Math.min((num - aeH) / aeF, (num2 - aeI) / aeG);
      fVal2 = Math.max(0.5F, Math.min(Math.min(3.0F, fVal3), fVal2));
      fVal2 = Math.round(fVal2 * 20.0F) / 20.0F;
      float fVal4 = aeF * fVal2;
      float fVal5 = aeG * fVal2;
      boolean flag2 = aeH + fVal4 / 2.0F > num / 2.0F;
      boolean flag3 = aeI + fVal5 / 2.0F > num2 / 2.0F;
      aec.put(
         aeD,
         new RegionmapModule.Entry2(Math.max(0.0F, flag2 ? num - aeH - fVal4 : aeH), Math.max(0.0F, flag3 ? num2 - aeI - fVal5 : aeI), flag2, flag3, fVal2)
      );
      aeo = true;
      return true;
   }

   public static boolean matchesAlt(Click click) {
      return GlComponent3.computeIntAlt(click.button()) == 0 && check();
   }

   public static void apply(Screen screen) {
      if (aen == screen) {
         check();
         aen = null;
         aed.clear();
         aet = null;
      }
   }

   public static boolean check() {
      if (aem == null && aeD == null) {
         return false;
      }

      aem = null;
      aeD = null;
      aes = Float.NaN;
      aer = Float.NaN;
      if (aeo) {
         updateNext();
      }

      aeo = false;
      return true;
   }

   public static float[] compute(RegionmapModule.Entry3 arg, float f, float g, int i, int j) {
      ArrayList list2 = new ArrayList();
      ArrayList list3 = new ArrayList();
      list2.add(new float[]{0.0F, 0.0F});
      list2.add(new float[]{i - arg.aeP, i});
      list3.add(new float[]{0.0F, 0.0F});
      list3.add(new float[]{j - arg.aeQ, j});
      float fVal = i / 2.0F;
      float fVal2 = j / 2.0F;
      list2.add(new float[]{fVal - arg.aeP / 2.0F, fVal});
      list2.add(new float[]{fVal, fVal});
      list2.add(new float[]{fVal - arg.aeP, fVal});
      list3.add(new float[]{fVal2 - arg.aeQ / 2.0F, fVal2});
      list3.add(new float[]{fVal2, fVal2});
      list3.add(new float[]{fVal2 - arg.aeQ, fVal2});

      for (RegionmapModule.Entry3 entry3 : aed) {
         if (!entry3.aeM.equals(arg.aeM)) {
            boolean flag2 = g < entry3.aeO + entry3.aeQ + 5.0F && g + arg.aeQ > entry3.aeO - 5.0F;
            boolean flag3 = f < entry3.aeN + entry3.aeP + 5.0F && f + arg.aeP > entry3.aeN - 5.0F;
            list2.add(new float[]{entry3.aeN, entry3.aeN});
            list2.add(new float[]{entry3.aeN + entry3.aeP - arg.aeP, entry3.aeN + entry3.aeP});
            if (flag2) {
               list2.add(new float[]{entry3.aeN + entry3.aeP, entry3.aeN + entry3.aeP});
               list2.add(new float[]{entry3.aeN - arg.aeP, entry3.aeN});
            }

            list3.add(new float[]{entry3.aeO, entry3.aeO});
            list3.add(new float[]{entry3.aeO + entry3.aeQ - arg.aeQ, entry3.aeO + entry3.aeQ});
            if (flag3) {
               list3.add(new float[]{entry3.aeO + entry3.aeQ, entry3.aeO + entry3.aeQ});
               list3.add(new float[]{entry3.aeO - arg.aeQ, entry3.aeO});
            }
         }
      }

      float fVal3 = f;
      float fVal4 = g;
      float fVal5 = 5.0F;
      float fVal6 = 5.0F;
      aes = Float.NaN;
      aer = Float.NaN;

      for (float[] fValArr : (Iterable<float[]>)list2) {
         if (!(fValArr[0] < 0.0F) && !(fValArr[0] > i - arg.aeP)) {
            float fVal7 = Math.abs(fValArr[0] - f);
            if (fVal7 < fVal5) {
               fVal5 = fVal7;
               fVal3 = fValArr[0];
               aer = fValArr[1];
            }
         }
      }

      for (float[] fValArr2 : (Iterable<float[]>)list3) {
         if (!(fValArr2[0] < 0.0F) && !(fValArr2[0] > j - arg.aeQ)) {
            float fVal8 = Math.abs(fValArr2[0] - g);
            if (fVal8 < fVal6) {
               fVal6 = fVal8;
               fVal4 = fValArr2[0];
               aes = fValArr2[1];
            }
         }
      }

      return new float[]{fVal3, fVal4};
   }

   public static Path getPath() {
      return WidgetComponent4.get().getAlt().getPathCore();
   }

   public static void apply(int i, float f) {
      if (!flag) {
         flag = true;

         try {
            Path filePath = getPath();
            if (!Files.exists(filePath)) {
               WidgetComponent4 widgetComponent4 = WidgetComponent4.get();

               for (String str : HudComponent.ajI) {
                  if (!"arraylist".equals(str)) {
                     WidgetComponent4.Entry mapEntry = widgetComponent4.compute(str);
                     if (mapEntry != null) {
                        float fVal = mapEntry.amountAltAlt() / f + (mapEntry.checkAlt() ? (i - 170) / 2.0F : 0.0F);
                        RegionmapModule.Entry2 entry2 = new RegionmapModule.Entry2(
                           Math.max(0.0F, fVal), Math.max(0.0F, mapEntry.getFloat() / f), mapEntry.flagNextAlt(), mapEntry.check()
                        );
                        aec.put(str, entry2);
                        if ("hud.watermark".equals(str)) {
                           aec.put("hud.bar", entry2);
                        }
                     }
                  }
               }

               if (!aec.isEmpty()) {
                  updateNext();
               }

               return;
            }

            String str2 = Files.readString(filePath);
            aec.putAll(computeMap(str2));
            if (computeInt(str2) < 3) {
               if (computeInt(str2) < 2) {
                  aec.remove("arraylist");
               }

               Window window = MinecraftClient.getInstance().getWindow();
               float fVal2 = ScreenComponent25.computeFloatAlt(window.getFramebufferWidth(), window.getFramebufferHeight())
                  * (float)(ScreenComponent20.abt * 130.0 / 170.0);
               float fVal3 = fVal2 / ScreenComponent25.computeFloat(window);
               aec.replaceAll((string, arg) -> new RegionmapModule.Entry2(arg.aeW * fVal3, arg.aeX * fVal3, arg.aeY, arg.aeZ, arg.afa));
               aec.entrySet().removeIf(entry -> entry.getValue().aeW == 0.0F && entry.getValue().aeX == 0.0F && !entry.getValue().aeY && !entry.getValue().aeZ);
               updateNext();
            }
         } catch (Exception err) {
            aec.clear();
         }
      }
   }

   public static String getText() {
      return formatText(aec);
   }

   public static void apply(String string) {
      Map map2 = computeMap(string);
      aec.clear();
      aec.putAll(map2);
      updateNext();
   }

   public static void updateNext() {
      try {
         WidgetComponent4.get().apply(getPath(), formatText(aec), System.currentTimeMillis());
      } catch (Exception err) {
         DebugModule.apply("Could not save HUD positions", err);
      }
   }

   public static Map<String, RegionmapModule.Entry2> computeMap(String string) {
      HashMap map2 = new HashMap();
      JsonElement jsonElement = JsonParser.parseString(string);
      if (!jsonElement.isJsonObject()) {
         return map2;
      }

      for (Map.Entry mapEntry : jsonElement.getAsJsonObject().entrySet()) {
         if (((JsonElement)mapEntry.getValue()).isJsonObject()) {
            JsonObject jsonObject = ((JsonElement)mapEntry.getValue()).getAsJsonObject();

            try {
               float fVal = jsonObject.get("x").getAsFloat();
               float fVal2 = jsonObject.get("y").getAsFloat();
               boolean flag2 = jsonObject.has("right") && jsonObject.get("right").getAsBoolean();
               boolean flag3 = jsonObject.has("bottom") && jsonObject.get("bottom").getAsBoolean();
               float fVal3 = jsonObject.has("scale") ? jsonObject.get("scale").getAsFloat() : 1.0F;
               if (!Float.isFinite(fVal3)) {
                  fVal3 = 1.0F;
               }

               fVal3 = Math.max(0.5F, Math.min(3.0F, fVal3));
               if (Float.isFinite(fVal) && Float.isFinite(fVal2)) {
                  map2.put((String)mapEntry.getKey(), new RegionmapModule.Entry2(fVal, fVal2, flag2, flag3, fVal3));
               }
            } catch (RuntimeException err) {
            }
         }
      }

      return map2;
   }

   public static int computeInt(String string) {
      try {
         JsonElement jsonElement = JsonParser.parseString(string);
         JsonElement jsonElement2 = jsonElement.isJsonObject() ? jsonElement.getAsJsonObject().get("layout") : null;
         return jsonElement2 != null && jsonElement2.isJsonPrimitive() ? jsonElement2.getAsInt() : 0;
      } catch (RuntimeException err) {
         return 0;
      }
   }

   public static String formatText(Map<String, RegionmapModule.Entry2> map) {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("layout", 3);
      map.forEach((string, arg) -> {
         JsonObject jsonObject2 = new JsonObject();
         jsonObject2.addProperty("x", arg.aeW);
         jsonObject2.addProperty("y", arg.aeX);
         jsonObject2.addProperty("right", arg.aeY);
         jsonObject2.addProperty("bottom", arg.aeZ);
         if (arg.afa != 1.0F) {
            jsonObject2.addProperty("scale", arg.afa);
         }

         jsonObject.add(string, jsonObject2);
      });
      return jsonObject.toString();
   }

   public record Entry(float aeR, float aeS, RegionmapModule.Entry2 aeT, boolean aeU, long aeV) {

      public float aeSAlt() {
         return this.aeR;
      }

      public float getFloat() {
         return this.aeS;
      }

      public RegionmapModule.Entry2 aeTAlt() {
         return this.aeT;
      }

      public boolean aeUAlt() {
         return this.aeU;
      }

      public long aeVAlt() {
         return this.aeV;
      }
   }

   public record Entry2(float aeW, float aeX, boolean aeY, boolean aeZ, float afa) {

      public Entry2(float f, float g, boolean bl, boolean bl2) {
         this(f, g, bl, bl2, 1.0F);
      }

      public float afaAlt() {
         return this.aeW;
      }

      public float getFloatAlt() {
         return this.aeX;
      }

      public boolean aeZAlt() {
         return this.aeY;
      }

      public boolean check() {
         return this.aeZ;
      }

      public float getFloat() {
         return this.afa;
      }
   }

   public record Entry3(String aeM, float aeN, float aeO, float aeP, float aeQ) {

      public boolean matches(double d, double e) {
         return d >= this.aeN && d < this.aeN + this.aeP && e >= this.aeO && e < this.aeO + this.aeQ;
      }

      public String aeMAlt() {
         return this.aeM;
      }

      public float aeQAlt() {
         return this.aeN;
      }

      public float getFloatNext() {
         return this.aeO;
      }

      public float getFloat() {
         return this.aeP;
      }

      public float getFloatAlt() {
         return this.aeQ;
      }
   }
}
