package kuro.ui.theme;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.IntConsumer;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.hud.HudComponent2;
import kuro.module.registry.RegistryComponent4;
import kuro.render.draw.DrawComponent5;
import kuro.render.draw.DrawComponent6;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.gl.GlComponent3;
import kuro.render.gl.GlComponent8;
import kuro.render.gui.GuiComponent18;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent;
import kuro.ui.layout.LayoutComponent2;
import kuro.ui.layout.LayoutComponent3;
import kuro.ui.layout.LayoutComponent5;
import kuro.ui.layout.LayoutComponent6;
import kuro.ui.notify.NotifyComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;

public final class ThemeComponent15 {
   public static final ThemeComponent15 aki = new ThemeComponent15();
   public static final DrawComponent6 akj = new DrawComponent6();
   public String akk = "combat";
   public String akl = "";
   public RegistryComponent4 akm;
   public boolean akn;
   public boolean flag;
   public boolean ako;
   public boolean akp;
   public WorldComponent akq;
   public final Map<String, RegistryComponent4> akr = new HashMap<>();
   public int aks = -1;
   public double akt = Double.NEGATIVE_INFINITY;
   public final LayoutComponent5 aku = new LayoutComponent5(200.0, LayoutApi.PU, LayoutComponent5.Mode.PC);
   public final LayoutComponent5 akv = new LayoutComponent5(140.0, LayoutApi.PW, LayoutComponent5.Mode.PC);
   public final LayoutComponent6 akw = LayoutComponent6.compute(420.0, LayoutApi.PU);
   public final LayoutComponent3 akx = new LayoutComponent3(60.0);
   public boolean aky;
   public final ThemeComponent15.Part akz = new ThemeComponent15.Part();
   public final ThemeComponent21 akA = new ThemeComponent21();
   public final ThemeComponent18 akB = new ThemeComponent18();
   public final ThemeComponent16 akC = new ThemeComponent16();
   public final ThemeComponent5 akD = new ThemeComponent5();
   public final ThemeComponent22 akE = new ThemeComponent22();
   public final ThemeComponent14 akF = new ThemeComponent14();
   public final ThemeComponent10 akG = new ThemeComponent10();
   public int akH = 1;
   public int akI = 1;
   public double akJ = 1.0;
   public double Qy = 1.0;
   public double akK;
   public double akL;
   public double akM;
   public double aiR;
   public double akN;
   public double akO = 1.0;
   public double akP = 1.0;
   public double akQ;
   public double Sz = -1.0;
   public double SA = -1.0;
   public final List<ThemeComponent12> akR = new ArrayList<>();
   public final List<ThemeComponent12> akS = new ArrayList<>();
   public ThemeComponent12 akT;
   public ThemeComponent12 akU;
   public ThemeComponent12 akV;
   public int akW = -1;
   public boolean akX;
   public boolean akY;
   public boolean akZ;
   public double ala = -1.0E9;
   public double alb;
   public double alc;
   public ThemeComponent12 ald;
   public double ale;
   public double alf;
   public ThemeComponent5.Part11 alg;
   public ThemeComponent5.Part20.Part alh;
   public ThemeComponent13 ali;
   public WorldComponent5 alj;
   public int alk = 1;
   public boolean all;
   public final DrawComponent5 alm = new DrawComponent5(true, true);
   public final ThemeComponent9 aln = new ThemeComponent9("clickgui");
   public final List<ThemeComponent15.Entry> alo = new ArrayList<>();

   public String getText() {
      return this.akk;
   }

   public RegistryComponent4 get() {
      return this.akm;
   }

   public boolean checkExtra() {
      return !this.akl.isEmpty();
   }

   public boolean checkExt() {
      return this.aky;
   }

   public boolean checkNext() {
      return this.ako;
   }

   public boolean checkSub() {
      return this.akG.checkSub();
   }

   public boolean checkEx() {
      return this.flag;
   }

   public WorldComponent getNext() {
      return this.akq;
   }

   public boolean check() {
      return this.akn;
   }

   public ThemeComponent12 getAlt() {
      return this.akF.Yw ? this.akF.amA : null;
   }

   public ThemeComponent12 getSub() {
      return this.akX ? this.akU : null;
   }

   public boolean matches(ThemeComponent12 arg) {
      return this.akX && this.akU != null && arg.matches(this.akU);
   }

   public boolean checkAux() {
      return this.akY;
   }

   public ThemeComponent5.Part20.Part getMain() {
      return this.alh;
   }

   public double getDoubleNext() {
      return this.computeAlt(this.Sz, this.SA)[0];
   }

   public boolean checkAlt() {
      int num;
      if (!this.akn) {
         if (this.akv.check() && !this.akv.matches(LayoutComponent2.getDouble())) {
            return true;
         }

         num = 441661695 ^ 1696385299;
      } else {
         num = 652320789 ^ -2096987898;
      }

      switch (num) {
         case -1511841517:
         default:
            return true;
         case 2135945708:
            return false;
      }
   }

   public void apply(int i) {
      this.alk = i;
   }

   public RegistryComponent4 getExtra() {
      return ThemeComponent6.computeAlt("ClickGUI");
   }

   public int getInt() {
      RegistryComponent4 registryComponent4 = this.getExtra();
      return registryComponent4 != null && ThemeComponent6.matches(registryComponent4.getInt()) ? registryComponent4.getInt() : 344;
   }

   public String getTextAlt() {
      return ThemeComponent6.formatText(this.getInt());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void updateExt() {
      double dVal;
      label37: {
         this.updateCore();
         this.akn = true;
         this.all = this.getInt() < 1000 && GlComponent3.computeIntAlt(MinecraftClient.getInstance().getWindow().getHandle(), this.getInt()) == 1;
         this.akv.update();
         dVal = 40.0;
         this.akt = LayoutComponent2.getDouble() + 400.0;
         if (ThemeComponent6.compute(this.akk) != null) {
            this.akk = ThemeComponent6.compute(this.akk).amTAlt();
         } else {
            label29:
            switch (173312823 + 785675220) {
               case -1601828392:
               default:
                  break label37;
               case 958988043:
            }
         }

         label34:
         while (true) {
            if (this.akm == null) {
               List list2 = ThemeComponent6.computeList(this.akk);
               this.akm = list2.isEmpty() ? null : (RegistryComponent4)list2.get(0);
               if (this.akm != null) {
                  this.akr.put(this.akk, this.akm);
                  break;
               }
            }

            switch (-1702176909 + 100348517) {
               case -1601828392:
               default:
                  break label34;
               case 958988043:
            }
         }
      }

      this.akB.applyAlt(dVal);
      this.akB.aqa.updateNext();
      this.applyAlt(true);
      this.update_16();
      this.applyNext(false);
      this.aku.updateAlt();
   }

   public void update_18() {
      if (this.akn) {
         this.akn = false;
         this.akG.close();
         this.updateAux();
         this.update_10();
         this.updateExtra();
         this.aku.update();
         this.akv.updateAlt();
         ThemeComponent6.update();
      }
   }

   public void updateNext() {
      if (this.akn) {
         this.update_18();
      } else {
         this.updateExt();
      }
   }

   public void updateCore() {
      if (!this.akp) {
         this.akp = true;
         this.akz.compute(this.akA);
         this.akz.compute(this.akB);
         this.akz.compute(this.akC);
         this.akz.compute(this.akD);
         this.akz.compute(this.akE);
         this.akz.compute(this.akG);
         this.akM = ThemeComponent20.computeDouble("dx", 0.0);
         this.aiR = ThemeComponent20.computeDouble("dy", 0.0);
         this.aky = ThemeComponent20.matches("minimized", false);
         this.update_22();
         HudComponent2.aiz.apply(false);
         this.akw.applyAlt(this.aky ? 0.0 : 1.0);
      }
   }

   public double getDoubleAlt() {
      return LayoutComponent2.getDouble() < this.akt ? 40.0 : 0.0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void applyMain(String string) {
      int num;
      if (!this.akl.isEmpty()) {
         this.akl = "";
         this.akC.amL.apply("");
         num = 211662850 ^ -540985114;
      } else {
         num = 633332367 ^ -1703255971;
      }

      label39:
      while (true) {
         switch (num) {
            case -1077574958:
            default:
               if (string.equals(this.akk)) {
                  return;
               }

               num = 211662850 ^ -540985114;
               break;
            case -748912412:
               this.akC.amL.updateAlt();
               if (this.akU != this.akC.amL) {
                  num = -671904484 ^ -437444049;
                  break;
               } else {
                  this.akU = null;
               }
            case 840871731:
               break label39;
         }
      }

      this.akk = string;
      this.akB.apply(false);
      this.applyAlt(true);
      List list2 = ThemeComponent6.computeList(string);
      RegistryComponent4 registryComponent4 = this.akr.get(string);
      if (registryComponent4 == null && !list2.isEmpty()) {
         registryComponent4 = (RegistryComponent4)list2.get(0);
      }

      if (registryComponent4 != null) {
         this.apply(registryComponent4);
      }
   }

   public void update_19() {
      this.ako = !this.ako;
      if (!this.ako) {
         this.akB.aqa.update();
      }
   }

   public void update_23() {
      this.ako = true;
   }

   public void applyExtra(String string) {
      if (string.equals(ThemeComponent20.getText())) {
         this.ako = !this.ako;
      } else {
         ThemeComponent20.apply(string);
         this.ako = false;
         this.updateAlt();
      }
   }

   public void applySub(String string) {
      ThemeComponent20.formatText(string);
      this.updateAlt();
      this.ako = true;
   }

   public void applyNext(String string) {
      ThemeComponent20.applyAlt(string);
      this.updateAlt();
      this.ako = true;
   }

   public void update_11() {
      this.updateCore();
      this.ako = true;
      this.akB.aqa.update();
      this.updateAux();
      this.updateExtra();
      this.update_10();
      this.akG.updateMain();
   }

   public void update_13() {
      this.akG.close();
   }

   public String formatText(String string, String string2) {
      String str = ThemeComponent20.formatText(string, string2);
      if (str == null) {
         return null;
      }

      this.akG.close();
      this.ako = true;
      this.updateAlt();
      NotifyComponent.apply("Config", "Imported: " + str, NotifyComponent.Mode.BU);
      return str;
   }

   public void updateAlt() {
      this.akB.aqa.updateNext();
      this.applyAlt(true);
      this.update_16();
      this.applyNext(true);
      this.update_22();
   }

   public void updateEx() {
      this.updateExtra();
      this.ali = this.akB.aqa.aqo;
      this.alj = null;
   }

   public void apply(ThemeComponent13 arg, WorldComponent5 arg2) {
      this.updateExtra();
      this.ali = arg;
      this.alj = arg2;
      arg.apply(arg2.getText() == null ? "" : arg2.getText());
   }

   public void update() {
      if (this.ali != null) {
         int num = -1227423971 + 1898127971;

         label24:
         while (true) {
            switch (num) {
               case 26752339:
               default:
                  if (this.alj != null) {
                     this.alj.apply(this.ali.text);
                     this.update_24();
                     this.ali.update();
                     break label24;
                  }
                  break;
               case 670704000:
                  if (this.ali != this.akB.aqa.aqo) {
                     num = -918290803 ^ -925119522;
                     continue;
                  }

                  this.akB.aqa.updateAlt();
                  break;
               case 1527124990:
                  break label24;
            }

            num = -952771713 + -1815070593;
         }

         this.ali = null;
         this.alj = null;
      }
   }

   public void update_12() {
      if (this.ali != null) {
         this.ali.update();
         this.ali = null;
         this.alj = null;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public List<RegistryComponent4> getList() {
      if (this.akl.isEmpty()) {
         return ThemeComponent6.computeList(this.akk);
      }

      String str = this.akl.toLowerCase(Locale.ROOT);
      boolean flag2 = str.length() >= 3;
      ArrayList list2 = new ArrayList();

      label46:
      for (RegistryComponent4 registryComponent4 : ThemeComponent6.getList()) {
         String str2 = ThemeComponent6.compute(registryComponent4).getText().toLowerCase(Locale.ROOT);
         if (!registryComponent4.getTextNext().toLowerCase(Locale.ROOT).contains(str) && (!flag2 || !str2.startsWith(str))) {
            label29:
            switch (-738349243 + 1692098232) {
               case -1906386499:
               default:
                  continue;
               case 953748989:
            }
         } else {
            list2.add(registryComponent4);
         }

         label34:
         while (true) {
            switch (-1554577743 ^ 755621644) {
               case -1906386499:
               default:
                  continue label46;
               case 953748989:
            }
         }
      }

      return list2;
   }

   public void applyAlt(boolean bl) {
      this.akC.apply(this.getList(), bl, this.getDoubleAlt(), this.akl);
   }

   public void apply(String string) {
      this.applyAlt(string.trim());
   }

   public void applyAlt(String string) {
      String str = this.akl;
      this.akl = string;
      if (!str.isEmpty() && this.akl.isEmpty() && this.akm != null && !ThemeComponent6.compute(this.akm).amTAlt().equals(this.akk)) {
         this.akk = ThemeComponent6.compute(this.akm).amTAlt();
         this.akB.apply(false);
      }

      this.applyAlt(false);
   }

   public void applyAlt(RegistryComponent4 arg) {
      arg.updateAux();
      ThemeComponent8 themeComponent8 = this.akC.compute(arg);
      if (themeComponent8 != null && arg.check_36()) {
         themeComponent8.arQ.updateAlt();
      }

      this.applyNext(false);
      this.update_24();
   }

   public void apply(RegistryComponent4 arg) {
      if (arg != this.akm || this.akD.anp == null) {
         this.akm = arg;
         this.akr.put(ThemeComponent6.compute(arg).amTAlt(), arg);
         ThemeComponent8 themeComponent8 = this.akC.compute(arg);
         if (themeComponent8 != null) {
            this.akC.amM.apply(themeComponent8.valueAlt, themeComponent8.valueNext, LayoutComponent2.getDouble());
         }

         this.update_16();
      }
   }

   public void update_16() {
      this.updateAux();
      this.update_10();
      if (this.akm != null) {
         this.akD.apply(this.akm, this.getDoubleAlt());
      }
   }

   public void update_24() {
      ThemeComponent6.update();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void update_14() {
      if (this.akm != null) {
         int num = 1737355867 ^ 1477814484;

         while (true) {
            switch (num) {
               case 1066949263:
               default:
                  ArrayList list2 = new ArrayList();

                  label46:
                  for (ThemeComponent5.Base base : this.akD.anm) {
                     if (base instanceof ThemeComponent5.Part11 part11) {
                        list2.add((double[])part11.get().clone());
                     } else {
                        switch (2060436112 + -824255055) {
                           case -1619356989:
                           default:
                              continue;
                           case 1236181057:
                        }
                     }

                     label41:
                     while (true) {
                        label36:
                        switch (1848085311 ^ -245556740) {
                           case -1619356989:
                           default:
                              continue label46;
                           case 1236181057:
                        }
                     }
                  }

                  this.akm.update_12();
                  ThemeComponent6.apply(this.akm, this.akm.getInt());
                  double dVal = LayoutComponent2.getDouble();
                  int num2 = 0;

                  label66:
                  for (ThemeComponent5.Base base2 : this.akD.anm) {
                     if (base2 instanceof ThemeComponent5.Part11 part112) {
                        part112.aoR = dVal + 480.0;
                        double[] dValArr = (double[])list2.get(num2++);
                        double[] dValArr2 = part112.get();
                        if (!Arrays.equals(dValArr, dValArr2)) {
                           this.alo.add(new ThemeComponent15.Entry(part112, dValArr, (double[])dValArr2.clone(), LayoutComponent2.getDoubleAlt()));
                        } else {
                           switch (-300235339 + -31351623) {
                              case -1569061297:
                              default:
                                 continue;
                              case -331586962:
                           }
                        }
                     }

                     label60:
                     while (true) {
                        label55:
                        switch (2053333544 ^ -669424537) {
                           case -1569061297:
                           default:
                              continue label66;
                           case -331586962:
                        }
                     }
                  }

                  num = -356914807 - 2057011815;
                  break;
               case 1881040674:
                  this.update_22();
                  this.update_24();
                  return;
            }
         }
      }
   }

   public void updateSub() {
      double dVal = LayoutComponent2.getDoubleAlt();
      this.alo.removeIf(arg -> {
         double dVal2 = Math.min(1.0, (dVal - arg.alt) / 450.0);
         double dVal3 = 1.0 - Math.pow(1.0 - dVal2, 3.0);
         double[] dValArr = new double[arg.alr.length];

         for (int num = 0; num < dValArr.length; num++) {
            dValArr[num] = arg.alr[num] + (arg.als[num] - arg.alr[num]) * dVal3;
         }

         arg.alq.aoS = arg.alq.formatText(dValArr);
         if (dVal2 >= 1.0) {
            arg.alq.aoS = null;
            return true;
         } else {
            return false;
         }
      });
   }

   public void apply(ThemeComponent12 arg, List<String> list, int i, IntConsumer intConsumer) {
      if (this.akF.Yw && this.akF.amA == arg) {
         this.update_10();
      } else {
         this.update_10();
         this.akF.apply(arg, this.compute(arg), this.Qy, this.akI, list, i, intConsumer);
      }
   }

   public void update_10() {
      this.akF.close();
   }

   public double[] compute(ThemeComponent12 arg) {
      double dVal = 0.0;

      for (ThemeComponent12 themeComponent12 = arg.amW; themeComponent12 != null; themeComponent12 = themeComponent12.amW) {
         dVal += themeComponent12.getDoubleExtra();
      }

      double[] dValArr = this.compute(arg.value, arg.valueAlt - dVal);
      double[] dValArr2 = this.compute(arg.value + arg.RG, arg.valueAlt + arg.valueNext - dVal);
      return new double[]{dValArr[0], dValArr[1], dValArr2[0] - dValArr[0], dValArr2[1] - dValArr[1]};
   }

   public double[] compute(double d, double e) {
      double dVal = this.akK + d * this.Qy;
      double dVal2 = this.akL + e * this.Qy;
      double dVal3 = this.akK + 450.0 * this.Qy;
      double dVal4 = this.akL + 0.45 * this.getDoubleMain() * this.Qy;
      return new double[]{dVal3 + (dVal - dVal3) * this.akO, dVal4 + (dVal2 - dVal4) * this.akO + this.akN * this.Qy};
   }

   public double[] computeAlt(double d, double e) {
      double dVal = this.akK + 450.0 * this.Qy;
      double dVal2 = this.akL + 0.45 * this.getDoubleMain() * this.Qy;
      double dVal3 = dVal + (d - dVal) / this.akO;
      double dVal4 = dVal2 + (e - this.akN * this.Qy - dVal2) / this.akO;
      return new double[]{(dVal3 - this.akK) / this.Qy, (dVal4 - this.akL) / this.Qy};
   }

   public void apply(ThemeComponent5.Part11 arg, double d) {
      Integer numObj = 0;
      if (arg.checkMain()) {
         int num;
         int num2 = 0;
         label41: {
            label46: {
               double dVal = this.computeDouble(arg, d);
               double[] dValArr = arg.get();
               if (dValArr[0] == dValArr[1]) {
                  if (dVal < dValArr[0]) {
                     num2 = 0;
                     break label46;
                  }

                  num = -1302721380 ^ 2064810618;
               } else {
                  num = -1054116619 - -968941418;
               }

               switch (num) {
                  case -917991706:
                  default:
                     if (dVal > dValArr[1]) {
                        num2 = 1;
                        break label46;
                     }

                     num = 553636124 + -1206124800;
                     break;
                  case -85175201:
                     if (Math.abs(dVal - dValArr[0]) <= Math.abs(dVal - dValArr[1])) {
                        num = 0;
                        break label41;
                     }

                     num = 921243097 + -2044375667;
               }

               switch (num) {
                  case -1123132570:
                  default:
                     num = 1;
                     break label41;
                  case -652488676:
                     num2 = 0;
               }
            }

            num = num2;
         }

         numObj = num;
      }

      this.alg = arg;
      arg.aoT = numObj;
      arg.aoQ = true;
      this.akV = arg.aoI;
      if (numObj != null) {
         this.apply(arg, numObj);
      }

      this.applyAlt(d);
   }

   public void apply(ThemeComponent5.Part11 arg, int i) {
      arg.aoT = i;

      for (ThemeComponent5.Part19 part19 : arg.aoP) {
         part19.apr = part19.apm == i;
      }
   }

   public double computeDouble(ThemeComponent5.Part11 arg, double d) {
      double dVal = Math.min(1.0, Math.max(0.0, (d - arg.aoI.value) / arg.aoI.RG));
      return arg.computeDoubleAlt(arg.getDoubleMain() + dVal * (arg.getDoubleNext() - arg.getDoubleMain()));
   }

   public void applyAlt(double d) {
      ThemeComponent5.Part11 part11 = this.alg;
      double dVal = this.computeDouble(part11, d);
      if (part11.checkMain()) {
         double[] dValArr = (double[])part11.get().clone();
         int num;
         if (part11.aoT == null) {
            if (dVal == dValArr[0]) {
               return;
            }

            num = 310881624 + 594849795;
         } else {
            num = 468152679 - -1068529649;
         }

         label33:
         while (true) {
            switch (num) {
               case 330582421:
               default:
                  dValArr[0] = Math.min(dVal, dValArr[1]);
                  break label33;
               case 905731419:
                  this.apply(part11, dVal < dValArr[0] ? 0 : 1);
               case 1536682328:
            }

            if (part11.aoT == 1) {
               dValArr[1] = Math.max(dVal, dValArr[0]);
               break;
            }

            num = 1643881267 - 1313298846;
         }

         part11.apply(dValArr);
      } else {
         part11.apply(new double[]{dVal});
      }

      this.update_22();
      this.update_24();
   }

   public void apply(ThemeComponent5.Part19 arg, int i, boolean bl) {
      byte byteVal = switch (switch (i) {
         case 262, 265 -> 1372966739 + -1088487397;
         case 263, 264 -> -1410799303 + 588252797;
         default -> -1940336441 - -313524199;
      }) {
         default -> 0;
         case -822546506 -> -1;
         case 284479342 -> 1;
      };
      if (byteVal != 0) {
         ThemeComponent5.Part11 part11;
         double[] dValArr;
         label35: {
            part11 = arg.apl;
            double dVal = byteVal * part11.getDoubleSub() * (bl ? 10 : 1);
            dValArr = (double[])part11.get().clone();
            int num;
            if (part11.checkMain()) {
               if (arg.apm == 1) {
                  dValArr[1] = Math.max(part11.computeDoubleAlt(dValArr[1] + dVal), dValArr[0]);
                  break label35;
               }

               num = 278452968 - 1486540355;
            } else {
               num = -573345145 + 2092173022;
            }

            switch (num) {
               case -1208087387:
               default:
                  dValArr[0] = Math.min(part11.computeDoubleAlt(dValArr[0] + dVal), dValArr[1]);
                  break;
               case 1518827877:
                  dValArr[0] = part11.computeDoubleAlt(dValArr[0] + dVal);
            }
         }

         part11.apply(dValArr);
         this.update_22();
         this.update_24();
      }
   }

   public void apply(ThemeComponent5.Part20.Part arg) {
      this.alh = arg;
      this.akV = arg;
   }

   public void updateMain() {
      this.akq = null;
      this.flag = true;
   }

   public void apply(WorldComponent arg) {
      this.flag = false;
      this.akq = arg;
   }

   public void updateAux() {
      this.flag = false;
      this.akq = null;
   }

   public void applyNext(boolean bl) {
      int num = ThemeComponent6.getInt();
      this.akE.apply(num, num != this.aks && this.aks != -1);
      this.aks = num;
      String str = ThemeComponent20.getText();
      if (!this.akE.amp.equals(str) || bl) {
         int num2;
         ThemeComponent22 themeComponent22;
         label27: {
            label26: {
               themeComponent22 = this.akE;
               if (this.akE.amp.isEmpty()) {
                  if (bl) {
                     break label26;
                  }

                  num2 = 1127401145 - -651183037;
               } else {
                  num2 = -1967040363 + -663454043;
               }

               switch (num2) {
                  case 1664472890:
                  default:
                     break;
                  case 1778584182:
                     num2 = 0;
                     break label27;
               }
            }

            num2 = 1;
         }

         themeComponent22.apply(str, (num2 != 0));
      }

      HudComponent2.aiz.apply(bl);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void update_22() {
      RegistryComponent4 registryComponent4 = this.getExtra();
      if (registryComponent4 != null) {
         label43:
         for (WorldComponent9 worldComponent9 : registryComponent4.getListNext()) {
            label51: {
               if (worldComponent9 instanceof WorldComponent6 worldComponent6 && worldComponent9.getTextAlt().equals("Accent")) {
                  int num = worldComponent6.getInteger();
                  ThemeComponent23.apply(new DrawData((num >> 16 & 0xFF) / 255.0, (num >> 8 & 0xFF) / 255.0, (num & 0xFF) / 255.0, 1.0));
               } else if (worldComponent9 instanceof WorldComponent8 worldComponent8 && worldComponent9.getTextAlt().equals("Animations")) {
                  LayoutComponent.apply(worldComponent8.getBoolean());
                  break label51;
               }

               switch (-2076526876 + 59395360) {
                  case -2017131516:
                  default:
                     break;
                  case 125530270:
                     continue;
               }
            }

            label31:
            while (true) {
               label26:
               switch (-1073753870 + 1199284140) {
                  case -2017131516:
                  default:
                     break;
                  case 125530270:
                     continue label43;
               }
            }
         }
      }
   }

   public double getDouble() {
      RegistryComponent4 registryComponent4 = this.getExtra();
      return registryComponent4 != null && registryComponent4.computeMain("GUI Scale") instanceof WorldComponent10 worldComponent10 ? worldComponent10.getDoubleMain() / 100.0 : 1.0;
   }

   public void update_20() {
      this.aky = !this.aky;
      ThemeComponent20.apply("minimized", this.aky);
      this.update_10();
   }

   public void apply(double d, double e) {
      this.akV = this.akA;
      this.akA.asf = true;
      this.ale = this.Sz - this.akM;
      this.alf = this.SA - this.aiR;
      this.update_10();
   }

   public void update_21() {
      double dVal = this.akH / 2.0;
      double dVal2 = this.akI / 2.0;
      double dVal3 = 451.0 * this.Qy;
      double dVal4 = 268.0 * this.Qy;
      this.akM = Math.min(Math.max(this.akM, 120.0 - dVal - dVal3), dVal + dVal3 - 120.0);
      this.aiR = Math.min(Math.max(this.aiR, dVal4 - dVal2), this.akI - 46.0 * this.Qy - dVal2 + dVal4);
   }

   public void apply(int i, int j) {
      if (i != this.akH || j != this.akI) {
         this.akH = i;
         this.akI = j;
         this.akJ = Math.max(0.45, Math.min(1.0, Math.min((i - 48) / 902.0, (j - 80) / 540.0)));
         this.update_10();
      }
   }

   public double getDoubleMain() {
      return 48.0 + 492.0 * this.akw.getDouble();
   }

   public ThemeComponent12 computeNext(double d, double e) {
      if (!this.akn) {
         return null;
      } else {
         double[] dValArr = this.computeAlt(d, e);
         ThemeComponent12 themeComponent12 = this.akz.compute(dValArr[0], dValArr[1]);
         if (themeComponent12 == null) {
            return null;
         } else {
            double dVal = 47.0 + 492.0 * this.akw.getDouble();
            if (dValArr[1] >= dVal && dValArr[1] < 539.0 && themeComponent12 != this.akz && !(themeComponent12 instanceof ThemeComponent21) && !this.akA.matches(themeComponent12)) {
               return this.akz.matches(dValArr[0], dValArr[1]) ? this.akz : null;
            } else {
               return themeComponent12;
            }
         }
      }
   }

   public double[] compute(ThemeComponent12 arg, double d, double e) {
      double[] dValArr = this.computeAlt(d, e);
      double dVal = 0.0;

      for (ThemeComponent12 themeComponent12 = arg.amW; themeComponent12 != null; themeComponent12 = themeComponent12.amW) {
         dVal += themeComponent12.getDoubleExtra();
      }

      return new double[]{dValArr[0], dValArr[1] + dVal};
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void apply(List<ThemeComponent12> list, ThemeComponent12 arg, boolean bl) {
      label52:
      for (ThemeComponent12 themeComponent12 : list) {
         if (bl) {
            themeComponent12.flag = false;
            label42:
            switch (2088520042 - -1297695001) {
               case -908752253:
               default:
                  break;
               case 1418667035:
                  continue;
            }
         } else {
            themeComponent12.amY = false;
         }

         label47:
         while (true) {
            switch (-1664117713 - 1212182548) {
               case -908752253:
               default:
                  break;
               case 1418667035:
                  continue label52;
            }
         }
      }

      list.clear();
      ThemeComponent12 themeComponent122 = arg;

      label35:
      while (themeComponent122 != null) {
         list.add(themeComponent122);
         int num;
         if (bl) {
            themeComponent122.flag = true;
            num = 609240618 - 1559158182;
         } else {
            num = 1319723728 + 1263408588;
         }

         while (true) {
            switch (num) {
               case -1711834980:
               default:
                  themeComponent122.amY = true;
               case -949917564:
                  break;
               case 1202228101:
                  continue label35;
            }

            themeComponent122 = themeComponent122.amW;
            num = -2021575123 - 1071164072;
         }
      }
   }

   public void applyAlt(double d, double e) {
      this.Sz = d;
      this.SA = e;
      if (this.akV == this.akA) {
         this.akM = d - this.ale;
         this.aiR = e - this.alf;
         this.update_21();
      } else {
         int num = 1886447232 + -465618703;

         while (true) {
            switch (num) {
               case -1608827020:
               default:
                  if (this.akT == this.akC.amL && this.akW == 0) {
                     this.akC.amL.applyAlt(this.computeAlt(d, e)[0]);
                  }

                  return;
               case -1299874677:
                  if (this.alh != null) {
                     double[] dValArr = this.compute(this.alh, d, e);
                     this.alh.get().apply(this.alh.anM, dValArr[0], dValArr[1]);
                     return;
                  }

                  num = -527164982 + 1319649904;
                  break;
               case -635017467:
                  if (this.akD.anl.checkMain()) {
                     this.akD.anl.applyAlt(this.compute(this.akD.anl, d, e)[1]);
                     return;
                  }

                  num = -670315599 - 938511421;
                  break;
               case 792484922:
                  if (this.akC.amM.checkMain()) {
                     this.akC.amM.applyAlt(this.compute(this.akC.amM, d, e)[1]);
                     return;
                  }

                  num = 1750433578 + 1909516251;
                  break;
               case 1420828529:
                  if (this.alg != null) {
                     this.applyAlt(this.compute(this.alg.aoI, d, e)[0]);
                     return;
                  }

                  num = -336573875 + -963300802;
            }
         }
      }
   }

   public void apply(int button, double mouseX, double mouseY) {
      this.Sz = mouseX;
      this.SA = mouseY;
      if (!this.akn) {
         return;
      }

      double time = LayoutComponent2.getDouble();
      boolean onMenu = this.akF.matches(mouseX, mouseY);
      ThemeComponent12 target = onMenu ? null : this.computeNext(mouseX, mouseY);
      if (!onMenu && !(target instanceof ThemeComponent5.Part)) {
         this.update_10();
         if ((this.flag || this.akq != null)
            && !(target instanceof ThemeComponent5.Part15)
            && (target == null || target.computeObject(ThemeComponent5.Part7.Part.class) == null)) {
            this.updateAux();
         }

         if (this.ali != null
            && !(target instanceof ThemeComponent18.Part.PartImpl2)
            && !(target instanceof ThemeComponent18.Part.PartImpl4)
            && !(target instanceof ThemeComponent5.Part21.Part)) {
            if (this.ali == this.akB.aqa.aqo) {
               this.update_12();
            } else {
               this.update();
            }
         }
      }

      this.akT = target;
      this.akW = button;
      if (onMenu) {
         return;
      }

      if (button == 0) {
         this.apply(this.akS, target, true);
      }

      if (target == null) {
         this.updateExtra();
         return;
      }

      double[] local = this.compute(target, mouseX, mouseY);
      ThemeComponent2[] scrollers = new ThemeComponent2[]{this.akC.amM, this.akD.anl};

      for (ThemeComponent2 scroller : scrollers) {
         if (target == scroller && button == 0 && scroller.matches(local[0], this.compute(scroller, mouseX, mouseY)[1], time)) {
            return;
         }
      }

      boolean handled = this.akG.checkSub() && this.akG.matches(target);
      ThemeComponent12 cur = target;

      while (cur != null) {
         if (cur.matches(local[0], local[1], button)) {
            handled = handled
               || cur instanceof ThemeComponent5.Part9
               || cur instanceof ThemeComponent5.Part19
               || cur instanceof ThemeComponent5.Part20.Part
               || cur instanceof ThemeComponent5.Part21.Part;
            break;
         }

         cur = cur.amW;
      }

      if (!handled && button == 0) {
         ThemeComponent12 focus = target;

         while (focus != null && !focus.check()) {
            focus = focus.amW;
         }

         if (focus instanceof ThemeComponent7) {
            this.akU = focus;
            this.akX = false;
         } else {
            if (this.akU == this.akC.amL) {
               this.akC.amL.updateAlt();
            }

            this.akU = focus;
            this.akX = false;
         }
      }
   }

   public void updateExtra() {
      if (this.akU == this.akC.amL) {
         this.akC.amL.updateAlt();
      }

      this.akU = null;
      this.akX = false;
      this.update_12();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void applyAlt(int i, double d, double e) {
      double dVal;
      int num;
      label256: {
         this.Sz = d;
         this.SA = e;
         dVal = LayoutComponent2.getDouble();
         if (i == 0) {
            this.apply(this.akS, null, true);
            if (this.akV == this.akA) {
               this.akA.asf = false;
               ThemeComponent20.apply("dx", this.akM);
               ThemeComponent20.apply("dy", this.aiR);
               if (this.alg == null) {
                  if (this.alh != null) {
                     num = 1;
                     break label256;
                  }

                  num = 1221971240 - -343126599;
               } else {
                  num = 1557088870 - 1962831704;
               }
            } else {
               num = 909454093 - 1081142893;
            }
         } else {
            num = -2076615177 + 898476850;
         }

         label250:
         while (true) {
            switch (num) {
               case -1178138327:
               default:
                  if (this.akV == this.akA) {
                     this.akA.asf = false;
                     ThemeComponent20.apply("dx", this.akM);
                     ThemeComponent20.apply("dy", this.aiR);
                     if (this.alg == null) {
                        if (this.alh != null) {
                           num = 1;
                           break label250;
                        }

                        num = 1221971240 - -343126599;
                     } else {
                        num = 1557088870 - 1962831704;
                     }
                  } else {
                     num = 909454093 - 1081142893;
                  }
                  break;
               case -405742834:
                  num = 1;
                  break label250;
               case -171688800:
                  if (this.alg == null) {
                     if (this.alh != null) {
                        num = 1;
                        break label250;
                     }

                     num = 1221971240 - -343126599;
                  } else {
                     num = 1557088870 - 1962831704;
                  }
                  break;
               case 1565097839:
                  num = 0;
                  break label250;
            }
         }
      }

      boolean flag2 = (num != 0);
      if (this.alg != null) {
         this.alg.aoQ = false;

         for (ThemeComponent5.Part19 part19 : this.alg.aoP) {
            part19.apr = false;
         }

         num = -1884658616 + 856180173;
      } else {
         num = 1261182810 + -1870516559;
      }

      switch (num) {
         case -1028478443:
         default:
            this.alg = null;
         case -609333749:
      }

      this.alh = null;
      this.akC.amM.update();
      this.akD.anl.update();
      this.akC.amL.updateNext();
      this.akV = null;
      ThemeComponent12 themeComponent12 = this.akT;
      this.akT = null;
      if (!this.akn) {
         num = 1831910370 ^ 87258569;
      } else {
         if (i != this.akW) {
            return;
         }

         num = -1035596813 + -1630796186;

         label193:
         while (true) {
            switch (num) {
               case -1219287627:
               default:
                  ThemeComponent12 themeComponent122 = this.computeNext(d, e);
                  if (i == 1) {
                     ThemeComponent12 themeComponent123 = themeComponent122;

                     label126:
                     while (themeComponent123 != null && !themeComponent123.checkNext()) {
                        num = -951504484 - -719955905;

                        while (true) {
                           switch (num) {
                              case -231548579:
                              default:
                                 themeComponent123 = themeComponent123.amW;
                                 num = -76240331 - 103483959;
                                 break;
                              case -179724290:
                                 continue label126;
                           }
                        }
                     }

                     num = -491937986 - 28349566;
                  } else if (i == 0 && themeComponent12 != null && themeComponent122 != null) {
                     if (flag2) {
                        return;
                     }

                     ThemeComponent12 themeComponent124 = themeComponent12;

                     while (themeComponent124 != null && !themeComponent124.matches(themeComponent122)) {
                        themeComponent124 = themeComponent124.amW;
                     }

                     num = 1016547232 - -174297621;

                     label175:
                     while (true) {
                        int num2;
                        switch (num) {
                           case -1149513629:
                           default:
                              if (!(dVal - this.ala <= 500.0) || !(Math.abs(d - this.alb) <= 4.0) || !(Math.abs(e - this.alc) <= 4.0) || this.ald != themeComponent124) {
                                 num = -1267635255 - -375620267;
                                 continue;
                              }

                              num2 = 1;
                              break;
                           case -892014988:
                              num2 = 0;
                              break;
                           case -827976859:
                              this.ala = dVal;
                              this.alb = d;
                              this.alc = e;
                              this.ald = themeComponent124;
                              return;
                           case 359659976:
                              ThemeComponent12 themeComponent125 = themeComponent124;

                              label160:
                              while (true) {
                                 if (themeComponent125 != null && !themeComponent125.checkAlt()) {
                                    num2 = 681439215 ^ 398917979;

                                    while (true) {
                                       switch (num2) {
                                          case -1510931191:
                                          default:
                                             continue label160;
                                          case 1062923956:
                                             themeComponent125 = themeComponent125.amW;
                                             num2 = -367930843 - 1143000348;
                                       }
                                    }
                                 }

                                 num = -2095592 ^ 1151063675;
                                 continue label175;
                              }
                           case 1190844853:
                              if (themeComponent124 == null) {
                                 return;
                              }

                              num = 695518069 + -335858093;
                              continue;
                        }

                        boolean flag3 = (num2 != 0);
                        if (flag3) {
                           ThemeComponent12 themeComponent126 = themeComponent124;

                           label140:
                           while (themeComponent126 != null && !themeComponent126.checkExtra()) {
                              num2 = 861558194 ^ 1414334146;

                              while (true) {
                                 switch (num2) {
                                    case 433972301:
                                    default:
                                       continue label140;
                                    case 1729581936:
                                       themeComponent126 = themeComponent126.amW;
                                       num2 = -1652721010 + 2086693311;
                                 }
                              }
                           }

                           this.ala = -1.0E9;
                           num = 150515656 - 1008726233;
                           break label193;
                        }

                        num = 2131643643 - -1335346794;
                     }
                  } else {
                     num = -236797576 + -1913573446;
                  }
                  break label193;
               case 1628574297:
                  if (this.akF.Yw) {
                     int num3 = this.akF.computeInt(d, e);
                     if (num3 >= 0 && themeComponent12 == null) {
                        IntConsumer intConsumer2 = this.akF.amz;
                        this.update_10();
                        intConsumer2.accept(num3);
                        return;
                     }
                  }

                  num = 742865102 + -1962152729;
            }
         }
      }

      switch (num) {
         case -858210577:
         default:
            return;
         case -520287552:
            return;
         case 1745079851:
            return;
         case 2144596274:
      }
   }

   public void apply(double d, double e, double f) {
      if (this.akn) {
         int num = -35698681 + 25558502;

         while (true) {
            switch (num) {
               case -10140179:
               default:
                  if (this.akG.checkSub()) {
                     return;
                  }

                  num = -1887328882 + -870460198;
                  break;
               case 1537178216:
                  ThemeComponent12 themeComponent12 = this.computeNext(d, e);

                  label44:
                  while (themeComponent12 != null) {
                     if (themeComponent12 instanceof ThemeComponent2 themeComponent2 && themeComponent2.checkSub()) {
                        themeComponent2.applyAlt(f, LayoutComponent2.getDouble());
                        return;
                     }

                     num = -2138492883 - 675601430;

                     while (true) {
                        switch (num) {
                           case -249756949:
                           default:
                              themeComponent12 = themeComponent12.amW;
                              num = -773740117 + 821087284;
                              continue;
                           case 47347167:
                              continue label44;
                           case 1480872983:
                        }

                        if (themeComponent12 instanceof ThemeComponent18.Part part) {
                           part.applyAlt(f);
                           return;
                        }

                        num = 1451621383 + -1701378332;
                     }
                  }

                  return;
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Irreducible bytecode has more than 5 nodes in sequence and was not entirely decomposed
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean matchesAlt(int i, int j, int k) {
      boolean flag2 = (k & 2) != 0;
      boolean flag3 = (k & 4) != 0;
      boolean flag4 = (k & 8) != 0;
      this.akY = (k & 1) != 0;
      boolean flag5 = this.alk == 2;
      if (this.akG.checkSub()) {
         return this.akG.matches(i, flag2, this.akY);
      }

      int num = -1931205872 + 237452830;

      label476: {
         label386:
         while (true) {
            label375: {
               label374:
               while (true) {
                  label449: {
                     label450: {
                        label451: {
                           boolean flag6;
                           label361: {
                              label355:
                              switch (num) {
                                 case -1693753042:
                                 default:
                                    if (this.akU instanceof ThemeComponent5.Part19 part19
                                       && this.akn
                                       && !this.flag
                                       && (i == 263 || i == 262 || i == 265 || i == 264)) {
                                       this.apply(part19, i, this.akY);
                                       return true;
                                    }

                                    num = 1945843990 + -548733173;
                                    continue;
                                 case -1159563127:
                                    if (i == this.getInt()) {
                                       if (!this.all) {
                                          this.updateNext();
                                          return true;
                                       }

                                       num = -1774285048 ^ 757761009;
                                       break label375;
                                    }

                                    num = 1179107807 + -760062074;
                                    continue;
                                 case -1009631854:
                                    if (i == 256) {
                                       if (this.akF.Yw) {
                                          this.update_10();
                                          label236:
                                          switch (1824719582 - -1710811923) {
                                             case -1841425267:
                                             default:
                                                return true;
                                             case -1485275455:
                                                return true;
                                             case -1156313863:
                                                return true;
                                             case -759435791:
                                                return true;
                                          }
                                       }

                                       num = 1140139069 - 450974938;
                                       break label450;
                                    }

                                    num = 1603989202 ^ -1938831257;
                                    continue;
                                 case -738908491:
                                    flag6 = false;
                                    if (flag5) {
                                       num = -1977431793 - 1109928773;
                                       break label361;
                                    }

                                    if (flag2) {
                                       num = -1977431793 - 1109928773;
                                       break label361;
                                    }

                                    if (flag3) {
                                       num = -1977431793 - 1109928773;
                                       break label361;
                                    }

                                    if (flag4) {
                                       num = -1977431793 - 1109928773;
                                       break label361;
                                    }

                                    RegistryComponent4 registryComponent4 = ThemeComponent6.compute(i);
                                    if (registryComponent4 == null || registryComponent4 == this.getExtra()) {
                                       String str = GlComponent3.formatText(i, j);
                                       if ("/".equals(str) && !this.akY && this.akn && !this.aky) {
                                          this.akU = this.akC.amL;
                                          this.akX = false;
                                          this.akC.amL.update();
                                          this.akZ = true;
                                          return true;
                                       }

                                       num = -722589608 + 1199866144;
                                       break label361;
                                    }

                                    num = -1013683752 ^ -66427772;

                                    while (true) {
                                       switch (num) {
                                          case -705224188:
                                          default:
                                             this.applyAlt(registryComponent4);
                                             if (i == 32) {
                                                num = 1551230509 - -902311520;
                                                break label375;
                                             }

                                             if (i == 257) {
                                                return true;
                                             }

                                             num = 426322046 - -1875628907;
                                             break label355;
                                          case 1067322716:
                                       }

                                       if (registryComponent4.checkCore()) {
                                          if (!registryComponent4.check_36()) {
                                             this.applyAlt(registryComponent4);
                                          }

                                          num = -985664717 + -1406127526;
                                          break label355;
                                       }

                                       num = 1787320626 ^ -1082164426;
                                    }
                                 case -478101691:
                                    if (!this.flag) {
                                       num = -1560108323 - 1438257372;
                                       continue;
                                    }

                                    if (i == this.getInt()) {
                                       return true;
                                    }

                                    num = -1884958281 ^ -1998044478;
                                    break;
                                 case 419045733:
                                    if (this.akU != this.akC.amL || !this.akC.amL.flag) {
                                       num = 1789349072 - -1495986370;
                                       continue;
                                    }

                                    if (i == 256) {
                                       this.akC.amL.apply("");
                                       this.applyAlt("");
                                       this.updateExtra();
                                       return true;
                                    }

                                    num = -143519127 + -2023144972;
                                    break label451;
                                 case 1296601601:
                                    if (this.ali == null || !this.ali.flag) {
                                       num = 1108186042 - -2027218127;
                                       continue;
                                    }

                                    if (i == 257) {
                                       num = -2058409534 - 175814221;
                                       break label450;
                                    }

                                    if (i == 335) {
                                       break label449;
                                    }

                                    num = -1773953183 - 1660265085;
                                    break label451;
                                 case 1397110817:
                                    if (this.akq == null) {
                                       num = 115427873 + -593529564;
                                       continue;
                                    }

                                    if (i == 256) {
                                       num = 1818037037 ^ -1872283771;
                                       break label450;
                                    }

                                    num = -1722487339 ^ -960495787;
                              }

                              label335:
                              while (true) {
                                 switch (num) {
                                    case -1993016343:
                                    default:
                                       flag6 = true;
                                       if (i == 258 && this.akn) {
                                          this.apply(this.akY);
                                          return true;
                                       }

                                       num = 296625530 ^ 1553839116;
                                       break label335;
                                    case 122524533:
                                       if (i != 256 && this.akm != null) {
                                          ThemeComponent6.apply(this.akm, i != 259 && i != 261 ? i : -1);
                                          break label386;
                                       }

                                       num = -1446404367 + 1550269686;
                                       break label450;
                                    case 357750922:
                                       this.akq.apply(i);
                                       break label476;
                                    case 1609241216:
                                       if (i == 259) {
                                          num = 1186574141 + 1647403931;
                                          break label450;
                                       }

                                       if (i == 261) {
                                          this.akq.apply(-1);
                                          num = 1818037037 ^ -1872283771;
                                          break label450;
                                       }

                                       num = -2134418921 + -1802797453;
                                       break;
                                    case 1903175053:
                                       if (i == 32) {
                                          num = 1551230509 - -902311520;
                                          break label375;
                                       }

                                       if (i == 257) {
                                          return true;
                                       }

                                       num = 426322046 - -1875628907;
                                 }
                              }
                           }

                           while (true) {
                              switch (num) {
                                 case 477276536:
                                 default:
                                    num = -1977431793 - 1109928773;
                                    break;
                                 case 1207606730:
                                    if (i == 258 && this.akn) {
                                       this.apply(this.akY);
                                       return true;
                                    }

                                    num = 296625530 ^ 1553839116;
                                    break;
                                 case 1295225206:
                                    if ((i == 257 || i == 335) && this.akU != null && this.akn && !(this.akU instanceof ThemeComponent5.Part19)) {
                                       this.akU.checkAlt();
                                       return true;
                                    }

                                    return flag6;
                              }
                           }
                        }

                        label294:
                        while (true) {
                           switch (num) {
                              case -490171345:
                              default:
                                 this.akC.amL.matches(i, flag2, this.akY);
                                 return true;
                              case 860749028:
                                 if (i == 256) {
                                    if (this.ali == this.akB.aqa.aqo) {
                                       this.update_12();
                                       break label374;
                                    }

                                    num = -1886856023 ^ -2049601958;
                                    break label294;
                                 }

                                 num = -698020546 + 1853485671;
                                 continue;
                              case 1155465125:
                                 this.ali.matches(i, flag2);
                                 return true;
                              case 2128303197:
                           }

                           if (i == 258) {
                              this.apply(this.akY);
                              return true;
                           }

                           num = -1384963592 + 894792247;
                        }
                     }

                     label273:
                     while (true) {
                        switch (num) {
                           case -1460989224:
                           default:
                              this.akq.apply(-1);
                              num = 1818037037 ^ -1872283771;
                              break;
                           case -63292248:
                              break label476;
                           case 103865319:
                              break label386;
                           case 173888243:
                              this.ali.update();
                              this.ali = null;
                              break label374;
                           case 689164131:
                              this.update_18();
                              return true;
                           case 2060743541:
                              break label273;
                        }
                     }
                  }

                  this.update();
                  num = 250401214 ^ -1449873537;
                  break label375;
               }

               num = 250401214 ^ -1449873537;
            }

            switch (num) {
               case -1841425267:
               default:
                  return true;
               case -1485275455:
                  return true;
               case -1156313863:
                  return true;
               case -759435791:
                  return true;
            }
         }

         this.updateAux();
         this.update_24();
         return true;
      }

      this.updateAux();
      this.update_24();
      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean matches(int i, int j, int k) {
      int num;
      if (i == this.getInt()) {
         this.all = false;
         if (this.akG.checkSub()) {
            return false;
         }

         num = -340260159 - -2038938502;
      } else {
         num = 383650017 + 351288484;
      }

      label94:
      while (true) {
         switch (num) {
            case 421770343:
            default:
               if (this.ali != null) {
                  return false;
               }

               num = 458079721 ^ 1197829884;
               break;
            case 734938501:
               if (this.akG.checkSub()) {
                  return false;
               }

               num = -340260159 - -2038938502;
               break;
            case 1546179349:
               RegistryComponent4 registryComponent4 = ThemeComponent6.compute(i);
               if (registryComponent4 != null && registryComponent4.checkCore() && registryComponent4.check_36() && this.akn) {
                  this.applyAlt(registryComponent4);
                  return true;
               }

               switch (-1338356809 - 1004556588) {
                  case 953260274:
                  default:
                     return false;
                  case 1952053899:
                     return false;
               }
            case 1698678343:
               if (i != 32
                  || this.akU == null
                  || !this.akn
                  || this.flag
                  || this.akU instanceof ThemeComponent5.Part19
                  || this.akU == this.akC.amL
                  || ThemeComponent6.compute(32) != null) {
                  num = -1924110730 ^ -602699609;
                  break;
               } else {
                  this.akU.checkAlt();
               }
            case 1363406545:
               if (this.flag || this.akq != null) {
                  break label94;
               }

               if (this.akU == this.akC.amL) {
                  if (this.akC.amL.flag) {
                     break label94;
                  }

                  if (this.ali != null) {
                     return false;
                  }

                  num = 458079721 ^ 1197829884;
               } else {
                  num = -1106102666 + 1527873009;
               }
         }
      }

      label49:
      switch (559269050 - -393991224) {
         case 953260274:
         default:
            return false;
         case 1952053899:
            return false;
      }
   }

   public boolean matches(int i) {
      if (this.akZ && i == 47) {
         this.akZ = false;
         return true;
      }

      int num = -174103443 - -1571103703;

      while (true) {
         switch (num) {
            case -1092717264:
            default:
               return this.akC.amL.flag && this.akC.amL.matches(i);
            case -756478844:
               if (this.ali != null && this.ali.flag) {
                  return this.ali.matches(i);
               }

               num = 1954224085 ^ -895130907;
               break;
            case 1397000260:
               this.akZ = false;
               if (this.akG.checkSub()) {
                  return this.akG.matches(i);
               }

               num = 417374390 + -1173853234;
         }
      }
   }

   public void apply(boolean bl) {
      ArrayList list2 = new ArrayList();
      this.apply(this.akz, list2);
      if (!list2.isEmpty()) {
         int num;
         label29: {
            int num2 = list2.indexOf(this.akU);
            if (bl) {
               if (num2 <= 0) {
                  num = list2.size() - 1;
                  break label29;
               }

               num = -1602333434 + 1723859134;
            } else {
               num = 1433601994 - 1652512449;
            }

            switch (num) {
               case -218910455:
               default:
                  num = (num2 + 1) % list2.size();
                  break;
               case 121525700:
                  num = num2 - 1;
            }
         }

         int num3 = num;
         if (this.akU == this.akC.amL) {
            this.akC.amL.updateAlt();
         }

         this.akU = (ThemeComponent12)list2.get(num3);
         this.akX = true;
         if (this.akU == this.akC.amL) {
            this.akC.amL.update();
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void apply(ThemeComponent12 arg, List<ThemeComponent12> list) {
      int num;
      label84: {
         Iterator iter;
         label83: {
            if (arg.check()) {
               list.add(arg);
            } else {
               label64:
               switch (-1541391640 ^ -1934414404) {
                  case 52160330:
                  default:
                     iter = arg.amX.iterator();
                     if (!iter.hasNext()) {
                        num = 1081315598 + -1323653527;
                        break label84;
                     }

                     ThemeComponent12 themeComponent12 = (ThemeComponent12)iter.next();
                     if (themeComponent12 != this.akC.amL) {
                        this.apply(themeComponent12, list);
                        num = 833737419 + -1304676655;
                     } else {
                        num = 1354189869 - 2089363561;
                     }
                     break label83;
                  case 680728404:
               }
            }

            label80:
            while (true) {
               if (arg == this.akC) {
                  list.add(this.akC.amL);
                  iter = this.akC.amN.iterator();
                  if (!iter.hasNext()) {
                     num = -760659645 + -566144889;
                     break label84;
                  }

                  ThemeComponent8 themeComponent8 = (ThemeComponent8)iter.next();
                  this.apply(themeComponent8, list);
                  num = -1436899362 ^ 581773428;
                  break;
               }

               switch (337036337 - 284876007) {
                  case 52160330:
                  default:
                     iter = arg.amX.iterator();
                     if (!iter.hasNext()) {
                        num = 1081315598 + -1323653527;
                        break label84;
                     }

                     ThemeComponent12 themeComponent122 = (ThemeComponent12)iter.next();
                     if (themeComponent122 != this.akC.amL) {
                        this.apply(themeComponent122, list);
                        num = 833737419 + -1304676655;
                     } else {
                        num = 1354189869 - 2089363561;
                     }
                     break label80;
                  case 680728404:
               }
            }
         }

         label58:
         while (true) {
            switch (num) {
               case -1997041750:
               default:
                  if (!iter.hasNext()) {
                     num = -760659645 + -566144889;
                     break label58;
                  }

                  ThemeComponent8 themeComponent82 = (ThemeComponent8)iter.next();
                  this.apply(themeComponent82, list);
                  num = -1436899362 ^ 581773428;
                  continue;
               case -735173692:
                  num = 833737419 + -1304676655;
                  continue;
               case -470939236:
            }

            if (!iter.hasNext()) {
               num = 1081315598 + -1323653527;
               break;
            }

            ThemeComponent12 themeComponent123 = (ThemeComponent12)iter.next();
            if (themeComponent123 != this.akC.amL) {
               this.apply(themeComponent123, list);
               num = 833737419 + -1304676655;
            } else {
               num = 1354189869 - 2089363561;
            }
         }
      }

      switch (num) {
         case -1326804534:
         default:
            return;
         case -242337929:
      }
   }

   public ThemeComponent9 getCore() {
      MinecraftClient mc = MinecraftClient.getInstance();
      net.minecraft.client.util.Window window = mc.getWindow();
      double time = LayoutComponent2.getDouble();
      this.apply(window.getFramebufferWidth(), window.getFramebufferHeight());
      this.Qy = this.akJ * this.akx.computeDouble(this.getDouble(), time);
      this.update_21();
      double scaleX = (double)window.getFramebufferWidth() / Math.max(1, window.getWidth());
      double scaleY = (double)window.getFramebufferHeight() / Math.max(1, window.getHeight());
      this.applyAlt(mc.mouse.getX() * scaleX, mc.mouse.getY() * scaleY);
      this.updateSub();
      if (ThemeComponent6.getInt() != this.aks) {
         this.applyNext(false);
      }

      this.akw.computeDouble(this.aky ? 0.0 : 1.0, time);
      this.akK = this.akH / 2.0 + this.akM - 450.0 * this.Qy;
      this.akL = this.akI / 2.0 + this.aiR - 268.0 * this.Qy;
      this.apply(time);
      ThemeComponent12 hovered;
      if (this.akV != null) {
         hovered = this.akV;
      } else if (this.akn) {
         hovered = this.computeNext(this.Sz, this.SA);
      } else {
         hovered = null;
      }

      this.apply(this.akR, hovered, false);
      int menuIndex = this.akF.computeInt(this.Sz, this.SA);
      this.akF.amJ = menuIndex;
      double[] searchLocal = this.compute(this.akC.amM, this.Sz, this.SA);
      double[] panelLocal = this.compute(this.akD.anl, this.Sz, this.SA);
      this.akC.amM.apply(searchLocal[0], searchLocal[1] - this.akC.amM.getDoubleExtra());
      this.akD.anl.apply(panelLocal[0], panelLocal[1] - this.akD.anl.getDoubleExtra());
      ThemeComponent12.Mode cursorMode;
      if (this.akF.matches(this.Sz, this.SA)) {
         cursorMode = menuIndex >= 0 ? ThemeComponent12.Mode.anc : ThemeComponent12.Mode.anb;
      } else if (hovered == null) {
         cursorMode = ThemeComponent12.Mode.anb;
      } else {
         cursorMode = hovered.getAlt();
      }

      ThemeComponent3.apply(cursorMode);
      DrawComponent8 glState = new DrawComponent8().get();

      try {
         DrawComponent9.updateNext();
         this.alm.matches(this.akH, this.akI);
         this.alm.updateNext();
         DrawComponent9.apply(this.akH, this.akI);
         DrawComponent9.apply(this.akK, this.akL);
         DrawComponent9.applyAlt(this.Qy, this.Qy);
         this.akz.apply(time);
         DrawComponent9.update();
         int texId = this.alm.Wn;
         int texW = this.akH;
         int texH = this.akI;
         double blurRadius = this.akQ * this.Qy * this.akO;
         if (blurRadius > 0.05 && this.akP > 0.001) {
            DrawComponent5 blurred = akj.compute(this.alm.Wn, this.akH, this.akI, blurRadius);
            texId = blurred.Wn;
            texW = blurred.count;
            texH = blurred.xB;
         }

         this.aln.apply(this.akH, this.akI);
         DrawComponent5 outTarget = this.aln.get();
         outTarget.updateNext();
         DrawComponent9.apply(this.akH, this.akI);
         HudComponent2.aiz.apply(time, this.akH, this.akI);
         int handle = DrawComponent9.computeInt(texId, texW, texH, true);
         DrawComponent9.updateAlt();
         double pivotX = this.akK + 450.0 * this.Qy;
         double pivotY = this.akL + 0.45 * this.getDoubleMain() * this.Qy;
         DrawComponent9.apply(0.0, this.akN * this.Qy);
         DrawComponent9.apply(this.akO, this.akO, pivotX, pivotY);
         DrawComponent9.apply(handle, 0.0, 0.0, this.akH, this.akI, this.akP);
         DrawComponent9.updateMain();
         this.akF.apply(time);
         DrawComponent9.update();
         DrawComponent9.apply(handle);
      } finally {
         glState.updateAlt();
      }

      if (!this.akn && this.akv.matches(time)) {
         this.update_15();
      }

      return this.aln;
   }

   public void apply(double d) {
      double dVal = this.aku.computeDoubleNext(d);
      double dVal2 = this.akv.computeDoubleNext(d);
      if (!Double.isNaN(dVal2)) {
         this.akP = 1.0 - dVal2;
         this.akN = 4.0 * dVal2;
         this.akO = 1.0 - 0.015 * dVal2;
         this.akQ = 0.0;
      } else if (!Double.isNaN(dVal)) {
         this.akP = dVal;
         this.akN = 6.0 * (1.0 - dVal);
         this.akO = 0.98 + 0.02 * dVal;
         this.akQ = 0.0;
      } else {
         this.akP = 1.0;
         this.akN = 0.0;
         this.akO = 1.0;
         this.akQ = 0.0;
      }
   }

   public boolean checkMain() {
      return this.compute(LayoutComponent2.getDouble())[0] > 0.05;
   }

   public static boolean checkCore() {
      if (!(GuiComponent18.computeScreen(MinecraftClient.getInstance()) instanceof ThemeScreen)) {
         return false;
      }

      int num = 2119347757 ^ 323328945;

      while (true) {
         switch (num) {
            case 513744199:
            default:
               return false;
            case 1830237596:
               double dVal = LayoutComponent2.getDouble();
               double[] dValArr = aki.compute(dVal);
               if (!(dValArr[0] <= 0.05)) {
                  if (!(dValArr[1] <= 0.001)) {
                     return aki.matches(dValArr[0], dValArr[1]);
                  }

                  return false;
               }

               num = 433297990 + 80446209;
         }
      }
   }

   public boolean matches(double d, double e) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      Framebuffer framebuffer = GlComponent8.computeFramebuffer(minecraftClient);
      if (framebuffer == null) {
         return false;
      }

      DrawComponent8 drawComponent8 = new DrawComponent8().get();

      try {
         akj.apply(((GlTexture)framebuffer.getColorAttachment()).getGlId(), framebuffer.textureWidth, framebuffer.textureHeight, d, e);
         return true;
      } catch (Throwable err) {
         return false;
      } finally {
         drawComponent8.updateAlt();
      }
   }

   public double[] compute(double d) {
      double dVal = this.aku.computeDoubleNext(d);
      double dVal2 = this.akv.computeDoubleNext(d);
      double dVal3;
      if (!Double.isNaN(dVal2)) {
         dVal3 = 1.0 - dVal2;
      } else if (!Double.isNaN(dVal)) {
         dVal3 = dVal;
      } else {
         int num = 242156394 ^ -165259547;

         label30:
         while (true) {
            switch (num) {
               case -129411697:
               default:
                  if (this.akn) {
                     dVal3 = 1.0;
                     break label30;
                  }

                  num = 1344199260 + 19564453;
                  break;
               case 1363763713:
                  dVal3 = 0.0;
                  break label30;
            }
         }
      }

      double dVal4 = dVal3;
      RegistryComponent4 registryComponent4 = this.getExtra();
      double dVal5 = registryComponent4 != null && registryComponent4.computeMain("Background Blur") instanceof WorldComponent10 worldComponent10 ? worldComponent10.getDoubleMain() : 12.0;
      return new double[]{dVal5 * dVal4, dVal4};
   }

   public void update_15() {
      this.akv.update();
      ThemeComponent6.update();
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (GuiComponent18.computeScreen(minecraftClient) instanceof ThemeScreen) {
         GuiComponent18.apply(minecraftClient, null);
      }

      ThemeComponent3.apply(ThemeComponent12.Mode.anb);
   }

   public void update_17() {
      if (this.akn) {
         this.akn = false;
         this.akG.close();
         this.updateAux();
         this.update_10();
         this.akC.amL.updateAlt();
         this.update_12();
      }

      this.aku.update();
      this.akv.update();
      ThemeComponent3.apply(ThemeComponent12.Mode.anb);
   }

   public record Entry(ThemeComponent5.Part11 alq, double[] alr, double[] als, double alt) {

      public ThemeComponent5.Part11 alqAlt() {
         return this.alq;
      }

      public double[] alsAlt() {
         return this.alr;
      }

      public double[] get() {
         return this.als;
      }

      public double altAlt() {
         return this.alt;
      }
   }

   public final class Part extends ThemeComponent12 {
      public Part() {
         this.compute(0.0, 0.0, 900.0, 540.0);
      }

      @Override
      public ThemeComponent12 compute(double d, double e) {
         this.compute(0.0, 0.0, 900.0, ThemeComponent15.this.getDoubleMain());
         return super.compute(d, e);
      }

      @Override
      public void apply(double d) {
         double dVal = ThemeComponent15.this.getDoubleMain();
         this.compute(0.0, 0.0, 900.0, dVal);
         DrawComponent9.apply(0.0, 0.0, 900.0, dVal, 12.0, ThemeComponent23.aqN);
         ThemeComponent15.this.akA.apply(d);
         double dVal2 = 492.0 * ThemeComponent15.this.akw.getDouble();
         if (dVal2 > 0.01) {
            DrawComponent9.updateAlt();
            DrawComponent9.applyAlt(1.0, 47.0, 898.0, dVal2);
            ThemeComponent15.this.akB.apply(d);
            ThemeComponent15.this.akC.apply(d);
            ThemeComponent15.this.akD.apply(d);
            ThemeComponent15.this.akE.apply(d);
            DrawComponent9.updateMain();
         }

         ThemeComponent15.this.akG.apply(d);
         DrawComponent9.apply(1.0, 1.0, 898.0, dVal - 2.0, 11.0, -40.0, -40.0, 980.0, dVal + 80.0);
         DrawComponent9.apply(0.0, 0.0, 900.0, dVal, 12.0, 1.0, ThemeComponent23.aqR);
      }
   }
}
