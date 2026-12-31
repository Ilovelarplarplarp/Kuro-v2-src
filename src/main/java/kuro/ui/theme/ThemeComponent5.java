package kuro.ui.theme;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent11;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.module.registry.RegistryApi;
import kuro.module.registry.RegistryComponent4;
import kuro.render.draw.DrawComponent;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent3;
import kuro.ui.layout.LayoutComponent5;
import kuro.ui.layout.LayoutComponent6;

public class ThemeComponent5 extends ThemeComponent12 {
   public static final double anh = 617.0;
   public static final double ani = 264.0;
   public static final double anj = 45.0;
   public static final int[] ank = new int[]{16723582, 11032055, 3900150, 2278750, 16096779, 16053493};
   public final ThemeComponent2 anl = new ThemeComponent2();
   public final List<ThemeComponent5.Base> anm = new ArrayList<>();
   public ThemeComponent5.Part17 ann;
   public ThemeComponent5.Part5 ano;
   public RegistryComponent4 anp;
   public List<WorldComponent9<?>> anq = List.of();

   public ThemeComponent5() {
      this.compute(599.0, 47.0, 300.0, 462.0);
      this.anl.compute(605.0, 120.69, 288.0, 335.31);
      this.anl.apG = () -> ThemeComponent15.aki.update_10();
   }

   public static List<WorldComponent9<?>> computeList(RegistryComponent4 arg) {
      List<WorldComponent9<?>> result = new ArrayList<>();
      for (WorldComponent9<?> setting : arg.getListNext()) {
         try {
            if (setting.checkNext()) {
               result.add(setting);
            }
         } catch (Throwable ignored) {
            result.add(setting);
         }
      }
      return result;
   }

   public void apply(RegistryComponent4 arg, double d) {
      this.anp = arg;
      this.updateExtra();
      this.anl.updateAlt();
      int[] numArr = new int[]{1};
      this.ann = this.compute(new ThemeComponent5.Part17((int)(numArr[0]++), d));
      this.compute(this.anl);
      this.apply(numArr, d, true);
      this.ano = this.compute(new ThemeComponent5.Part5((int)(numArr[0]++), d));
      this.updateAlt();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void apply(int[] is, double d, boolean bl) {
      this.anl.updateExtra();
      this.anm.clear();
      this.anq = computeList(this.anp);
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();
      ArrayList list3 = new ArrayList();
      ArrayList list4 = new ArrayList();
      ArrayList list5 = new ArrayList();
      ArrayList list6 = new ArrayList();
      Iterator iter = this.anq.iterator();

      label179:
      while (true) {
         if (!iter.hasNext()) {
            int num = -145143599 - 1941353531;

            label137:
            while (true) {
               switch (num) {
                  case -2086497130:
                  default:
                     if (!(this.anp instanceof RegistryApi registryApi)) {
                        num = 849825871 ^ 2129850497;
                        break;
                     } else {
                        for (int num2 = 0; num2 < Math.max(1, registryApi.getIntAlt()); num2++) {
                           this.anm.add(new ThemeComponent5.Part14(this, registryApi, num2, (int)(is[0]++), d, bl));
                        }

                        this.anm.add(new ThemeComponent5.Part16(this, registryApi, (int)(is[0]++), d, bl));
                     }
                  case 1280680142:
                     break label137;
               }
            }

            for (WorldComponent9 worldComponent9 : (Iterable<WorldComponent9>)list) {
               this.anm.add(new ThemeComponent5.Part22(this, (WorldComponent3)worldComponent9, (int)(is[0]++), d, bl));
            }

            for (WorldComponent9 worldComponent92 : (Iterable<WorldComponent9>)list2) {
               this.anm.add(new ThemeComponent5.Part10(this, (WorldComponent6)worldComponent92, (int)(is[0]++), d, bl));
            }

            for (WorldComponent9 worldComponent93 : (Iterable<WorldComponent9>)list3) {
               this.anm
                  .add(
                     worldComponent93 instanceof WorldComponent worldComponent
                        ? new ThemeComponent5.Part7(this, worldComponent, (int)(is[0]++), d, bl)
                        : new ThemeComponent5.Part21(this, (WorldComponent5)worldComponent93, (int)(is[0]++), d, bl)
                  );
            }

            for (WorldComponent9 worldComponent94 : (Iterable<WorldComponent9>)list4) {
               this.anm.add(new ThemeComponent5.Part11(this, (WorldComponent7)worldComponent94, (int)(is[0]++), d, bl));
            }

            for (WorldComponent9 worldComponent95 : (Iterable<WorldComponent9>)list5) {
               this.anm.add(new ThemeComponent5.Part20(this, (WorldComponent11)worldComponent95, (int)(is[0]++), d, bl));
            }

            num = 730380288 - -1534938302;

            label93:
            while (true) {
               switch (num) {
                  case -2030907850:
                  default:
                     break label93;
                  case -2029648706:
                     if (!list6.isEmpty() && list6.size() < this.anq.size()) {
                        this.anm.add(new ThemeComponent5.Part4(this, (int)(is[0]++), d, bl));
                        break label93;
                     }

                     num = -1266327336 + -764580514;
               }
            }

            for (WorldComponent9 worldComponent96 : (Iterable<WorldComponent9>)list6) {
               this.anm.add(new ThemeComponent5.Part3(this, (WorldComponent8)worldComponent96, (int)(is[0]++), d, bl));
            }

            for (ThemeComponent5.Base base : this.anm) {
               this.anl.compute(base);
            }

            return;
         }

         label185: {
            label175: {
               WorldComponent9 worldComponent97;
               label174: {
                  worldComponent97 = (WorldComponent9)iter.next();
                  int num3;
                  if (!(worldComponent97 instanceof WorldComponent12)) {
                     if (worldComponent97 instanceof WorldComponent3) {
                        break label174;
                     }

                     num3 = 2093820276 + -980834507;
                  } else {
                     num3 = 609382995 + 426144586;
                  }

                  label173:
                  while (true) {
                     switch (num3) {
                        case -1950773273:
                        default:
                           if (worldComponent97 instanceof WorldComponent8) {
                              list6.add(worldComponent97);
                              break label185;
                           }
                           break label175;
                        case -1806342045:
                           if (worldComponent97 instanceof WorldComponent5) {
                              num3 = -1434170486 - 1775157158;
                              break;
                           } else if (!(worldComponent97 instanceof WorldComponent)) {
                              num3 = 458183264 + 1591360069;
                              break;
                           }
                        case 1085639652:
                           list3.add(worldComponent97);
                           break label175;
                        case -63997855:
                           if (worldComponent97 instanceof WorldComponent11) {
                              list5.add(worldComponent97);
                              break label175;
                           }

                           num3 = 713394693 - -1630799330;
                           break;
                        case 1035527581:
                           break label173;
                        case 1112985769:
                           if (worldComponent97 instanceof WorldComponent6) {
                              list2.add(worldComponent97);
                              break label175;
                           }

                           num3 = 459581938 - -2029043313;
                           break;
                        case 2049543333:
                           if (worldComponent97 instanceof WorldComponent10) {
                              num3 = -178736485 - -1217685062;
                              break;
                           } else if (!(worldComponent97 instanceof WorldComponent7)) {
                              num3 = -452864425 + 388866570;
                              break;
                           }
                        case 1038948577:
                           list4.add(worldComponent97);
                           break label175;
                     }
                  }
               }

               list.add(worldComponent97);
            }

            label146:
            switch (-123757714 - -6257857) {
               case -1755800727:
               default:
                  continue;
               case -117499857:
            }
         }

         while (true) {
            switch (-1999295336 - -243494609) {
               case -1755800727:
               default:
                  continue label179;
               case -117499857:
            }
         }
      }
   }

   public void updateAlt() {
      double dVal = 0.0;

      for (ThemeComponent5.Base base : this.anm) {
         dVal += base.computeDouble(264.0);
      }

      int num = -1922172292 + 1346373356;

      while (true) {
         switch (num) {
            case -575798936:
            default:
               this.anl.apw = dVal;
               double dVal2 = this.anl.checkSub() ? 260.0 : 264.0;
               double dVal3 = this.anl.valueAlt;
               dVal = 0.0;

               for (ThemeComponent5.Base base2 : this.anm) {
                  base2.compute(617.0, dVal3 + base2.getDoubleAlt(), dVal2, base2.computeDouble(dVal2) - base2.getDoubleAlt() - base2.getDouble());
                  base2.update();
                  dVal3 += base2.computeDouble(dVal2);
                  dVal += base2.computeDouble(dVal2);
               }

               num = 2041684080 ^ 1852490410;
               break;
            case 400253658:
               this.anl.apw = dVal;
               return;
         }
      }
   }

   @Override
   public void apply(double d) {
      DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 0.0, ThemeComponent23.Sb);
      if (this.anp != null) {
         int num = -1780191670 - 959396128;

         label19:
         while (true) {
            switch (num) {
               case -1567726276:
               default:
                  break label19;
               case 1555379498:
                  if (!computeList(this.anp).equals(this.anq)) {
                     double dVal = this.anl.getDoubleExtra();
                     this.apply(new int[]{2}, 0.0, false);
                     this.updateAlt();
                     this.anl.apply(dVal, false, d, true);
                     break label19;
                  }

                  num = 331625533 - 1899351809;
            }
         }

         this.updateAlt();
         this.anl.applyNext(d);
         this.applySub(d);
      }
   }

   public List<ThemeComponent5.Base> getList() {
      return this.anm;
   }

   public static String formatText(double d, double e) {
      int num = Math.max(0, BigDecimal.valueOf(d).stripTrailingZeros().scale());
      return new BigDecimal(e).setScale(num, RoundingMode.HALF_UP).toPlainString();
   }

   public static double computeDouble(double d, double e, double f, double g) {
      double dVal = f > 0.0 ? d + Math.floor((g - d) / f + 0.5) * f : g;
      double dVal2 = Math.min(e, Math.max(d, dVal));
      return Double.parseDouble(formatText(f, dVal2));
   }

   public static List<String> computeList(WorldComponent9<?> arg) {
      if (arg instanceof WorldComponent12 worldComponent12) {
         return worldComponent12.getList();
      } else {
         ArrayList list = new ArrayList();

         for (Enum localVal : (Iterable<Enum>)((WorldComponent3)arg).getList()) {
            list.add(formatText(localVal));
         }

         return list;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static String formatText(Enum<?> enum_) {
      String str = enum_.toString();
      if (!str.equals(enum_.name())) {
         return str;
      }

      String[] strArr = str.toLowerCase().split("_");
      StringBuilder sb = new StringBuilder();
      String[] strArr2 = strArr;
      int num = strArr2.length;
      int num2 = 0;

      label48:
      while (true) {
         if (num2 >= num) {
            return sb.toString();
         }

         String str2 = strArr2[num2];
         if (str2.isEmpty()) {
            switch (-248853047 ^ -471884099) {
               case 318067572:
               default:
                  break;
               case 2090075632:
                  continue;
            }
         } else {
            int num3 = -2124883569 - -499562236;

            label34:
            while (true) {
               switch (num3) {
                  case -1625321333:
                  default:
                     if (sb.length() <= 0) {
                        num3 = 1612673407 - 1603279804;
                        break;
                     } else {
                        sb.append(' ');
                     }
                  case 9393603:
                     break label34;
               }
            }

            sb.append(Character.toUpperCase(str2.charAt(0))).append(str2.substring(1));
         }

         while (true) {
            num2++;
            label38:
            switch (1890554618 ^ 205231882) {
               case 318067572:
               default:
                  break;
               case 2090075632:
                  continue label48;
            }
         }
      }
   }

   public static int computeInt(WorldComponent9<?> arg) {
      if (arg instanceof WorldComponent12 worldComponent12) {
         return Math.max(0, worldComponent12.getList().indexOf(worldComponent12.getTextMain()));
      } else {
         WorldComponent3 worldComponent3 = (WorldComponent3)arg;
         return worldComponent3.getList().indexOf(worldComponent3.getEnum());
      }
   }

   public static void apply(WorldComponent9<?> arg, int i) {
      if (arg instanceof WorldComponent12 worldComponent12) {
         worldComponent12.apply(worldComponent12.getList().get(i));
      } else {
         WorldComponent3 worldComponent3 = (WorldComponent3)arg;
         worldComponent3.apply((Enum)worldComponent3.getList().get(i));
      }
   }

   public abstract static class Base extends ThemeComponent12 {
      public final LayoutComponent5 aox;

      public Base(int i, double d, boolean bl) {
         this.aox = bl ? new LayoutComponent5(200.0, Math.min(i, 8) * 8 + d, LayoutApi.PU, LayoutComponent5.Mode.PB, false) : null;
         if (this.aox != null) {
            this.aox.updateAlt();
         }
      }

      public abstract double computeDouble(double d);

      public double getDoubleAlt() {
         return 0.0;
      }

      public double getDouble() {
         return 0.0;
      }

      public void update() {
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Override
      public final void apply(double d) {
         label26: {
            double dVal;
            if (this.aox == null) {
               dVal = Double.NaN;
            } else {
               switch (1473710831 - 886708673) {
                  case -1179135501:
                  default:
                     break label26;
                  case 587002158:
                     dVal = this.aox.computeDoubleNext(d);
               }
            }

            label23:
            while (true) {
               double dVal2 = dVal;
               DrawComponent9.updateAlt();
               if (!Double.isNaN(dVal2)) {
                  DrawComponent9.apply(dVal2);
                  DrawComponent9.apply(0.0, 7.0 * (1.0 - dVal2));
                  DrawComponent9.updateSub();
                  break;
               }

               switch (1012933748 - -2102898047) {
                  case -1179135501:
                  default:
                     break label23;
                  case 587002158:
                     dVal = this.aox.computeDoubleNext(d);
               }
            }
         }

         this.applyAlt(d);
         DrawComponent9.updateMain();
      }

      public abstract void applyAlt(double d);
   }

   public class Part extends ThemeComponent12 {
      public final ThemeComponent5.Part22 anP;
      public final DrawData.Part anQ = new DrawData.Part(200.0, LayoutApi.PX);
      public final DrawData.Part anR = new DrawData.Part(200.0, LayoutApi.PX);
      public final LayoutComponent6 anS = LayoutComponent6.compute(320.0, LayoutApi.PU);

      public Part(ThemeComponent5 arg, ThemeComponent5.Part22 arg2) {
         this.anP = arg2;
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         ThemeComponent15.aki.apply(this, ThemeComponent5.computeList(this.anP.anT), ThemeComponent5.computeInt(this.anP.anT), i -> {
            ThemeComponent5.apply(this.anP.anT, i);
            ThemeComponent15.aki.update_24();
         });
         return true;
      }

      @Override
      public void apply(double d) {
         boolean flag2 = ThemeComponent15.aki.getAlt() == this;
         DrawData drawData;
         if (flag2) {
            drawData = ThemeComponent23.getNext();
         } else {
            int num = 104137318 - -1517386668;

            label42:
            while (true) {
               switch (num) {
                  case -2072392377:
                  default:
                     drawData = ThemeComponent23.aqR;
                     break label42;
                  case 1621523986:
               }

               if (this.amY) {
                  drawData = ThemeComponent23.compute("#3e3e47");
                  break;
               }

               num = 336382665 ^ -1871378546;
            }
         }

         DrawData drawData2 = this.anQ.compute(drawData, d);
         DrawData drawData3 = this.anR.compute(flag2 ? ThemeComponent23.compute("#141418") : ThemeComponent23.aqV, d);
         double dVal = this.anS.computeDouble(flag2 ? Math.PI : 0.0, d);
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 7.0, drawData3, drawData2);
         List list = ThemeComponent5.computeList(this.anP.anT);
         int num2 = ThemeComponent5.computeInt(this.anP.anT);
         String str = num2 >= 0 && num2 < list.size() ? (String)list.get(num2) : "";
         ThemeComponent11.computeDoubleAlt(
            ThemeComponent23.arA, ThemeComponent23.arA.formatText(str, this.RG - 12.0 - 30.0), this.value + 12.0, this.valueAlt + 15.0, ThemeComponent23.RN
         );
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(dVal, this.value + 112.0, this.valueAlt + 15.0);
         DrawComponent9.apply(DrawComponent.atP, this.value + 106.0, this.valueAlt + 9.0, 12.0, 24.0, 1.7, ThemeComponent23.aqS);
         DrawComponent9.updateMain();
         ThemeComponent.apply(this, 7.0);
      }
   }

   public class Part10 extends ThemeComponent5.Base {
      public final WorldComponent6 anD;
      public final ThemeComponent5.Part12 anE = new ThemeComponent5.Part12();
      public final List<ThemeComponent5.Part8> anF = new ArrayList<>();
      public final ThemeComponent5.Part8 anG;

      public Part10(ThemeComponent5 arg, WorldComponent6 arg2, int i, double d, boolean bl) {
         super(i, d, bl);
         this.anD = arg2;

         for (int num : ThemeComponent5.ank) {
            this.anF.add(this.compute(arg.new Part8(arg, this, num, false)));
         }

         this.anG = this.compute(arg.new Part8(arg, this, 0, true));
      }

      public boolean checkMain() {
         int num2 = this.anD.getInteger() & 16777215;
         int[] numArr = ThemeComponent5.ank;
         int num3 = numArr.length;
         int num4 = 0;

         label23:
         while (num4 < num3) {
            int num5 = numArr[num4];
            if (num5 == num2) {
               return false;
            }

            int num6 = -1386885385 + 894205997;

            while (true) {
               switch (num6) {
                  case -864047746:
                  default:
                     continue label23;
                  case -492679388:
                     num4++;
                     num6 = -534570159 ^ 744273455;
               }
            }
         }

         return true;
      }

      @Override
      public double computeDouble(double d) {
         return 38.0;
      }

      @Override
      public void update() {
         int num2 = ThemeComponent5.ank.length + (this.checkMain() ? 1 : 0);
         double numArr = this.value + this.RG - (16 * num2 + 6 * (num2 - 1));
         int num6;
         if (this.checkMain()) {
            this.anG.compute(numArr, this.valueAlt + 11.0, 16.0, 16.0);
            numArr += 22.0;
            num6 = -492214433 + -1340966669;
         } else {
            num6 = 295921621 ^ -1683469852;
         }

         switch (num6) {
            case -1978978767:
            default:
               this.anG.compute(-1000.0, -1000.0, 0.0, 0.0);
            case -1833181102:
               for (ThemeComponent5.Part8 num5 : this.anF) {
                  num5.compute(numArr, this.valueAlt + 11.0, 16.0, 16.0);
                  numArr += 22.0;
               }
         }
      }

      @Override
      public void applyAlt(double d) {
         this.update();
         int num3 = ThemeComponent5.ank.length + (this.checkMain() ? 1 : 0);
         this.anE.apply(this.anD.getTextAlt(), this.value, this.valueAlt + 10.25, this.RG - (16 * num3 + 6 * (num3 - 1)) - 8.0, false, d);
         if (this.checkMain()) {
            this.anG.apply(d);
         }

         for (ThemeComponent5.Part8 num5 : this.anF) {
            num5.apply(d);
         }
      }
   }

   public class Part11 extends ThemeComponent5.Base {
      public final WorldComponent9<?> aoG;
      public final ThemeComponent5.Part12 aoH = new ThemeComponent5.Part12();
      public final ThemeComponent5.Part9 aoI;
      public final DrawData.Part aoJ = new DrawData.Part(200.0, LayoutApi.PX);
      public final DrawData.Part aoK = new DrawData.Part(200.0, LayoutApi.PX);
      public final LayoutComponent6 aoL = LayoutComponent6.compute(450.0, LayoutApi.PU);
      public final LayoutComponent6 aoM = LayoutComponent6.compute(450.0, LayoutApi.PU);
      public final LayoutComponent3 aoN = new LayoutComponent3(45.0);
      public final LayoutComponent3 aoO = new LayoutComponent3(45.0);
      public final ThemeComponent5.Part19[] aoP;
      public boolean aoQ;
      public double aoR = -1.0;
      public String aoS;
      public Integer aoT;

      public Part11(ThemeComponent5 arg, WorldComponent9 arg2, int i, double d, boolean bl) {
         super(i, d, bl);
         this.aoG = arg2;
         this.aoI = this.compute(arg.new Part9(arg, this));
         this.aoP = this.checkMain()
            ? new ThemeComponent5.Part19[]{this.compute(arg.new Part19(arg, this, 0)), this.compute(arg.new Part19(arg, this, 1))}
            : new ThemeComponent5.Part19[]{this.compute(arg.new Part19(arg, this, 0))};
      }

      public boolean checkMain() {
         return this.aoG instanceof WorldComponent7;
      }

      public double getDoubleMain() {
         return this.aoG instanceof WorldComponent7 worldComponent7 ? worldComponent7.getDoubleNext() : ((WorldComponent10)this.aoG).getDoubleNext();
      }

      public double getDoubleNext() {
         return this.aoG instanceof WorldComponent7 worldComponent7 ? worldComponent7.getDoubleAlt() : ((WorldComponent10)this.aoG).getDoubleAlt();
      }

      public double getDoubleSub() {
         return this.aoG instanceof WorldComponent7 worldComponent7 ? worldComponent7.getDoubleExtra() : ((WorldComponent10)this.aoG).getDouble();
      }

      public String getText() {
         return this.aoG instanceof WorldComponent10 worldComponent7 ? worldComponent7.getText() : "";
      }

      public double computeDoubleAlt(double d) {
         return ThemeComponent5.computeDouble(this.getDoubleMain(), this.getDoubleNext(), this.getDoubleSub(), d);
      }

      public double computeDoubleNext(double d) {
         return this.getDoubleNext() == this.getDoubleMain() ? 0.0 : (d - this.getDoubleMain()) / (this.getDoubleNext() - this.getDoubleMain());
      }

      public double[] get() {
         return this.aoG instanceof WorldComponent7 worldComponent7
            ? new double[]{worldComponent7.getDouble(), worldComponent7.getDoubleMain()}
            : new double[]{((WorldComponent10)this.aoG).getDoubleMain()};
      }

      public void apply(double[] ds) {
         if (this.aoG instanceof WorldComponent7 worldComponent72) {
            worldComponent72.apply(new WorldComponent7.Entry(ds[0], ds[1]));
         } else {
            ((WorldComponent10)this.aoG).apply(ds[0]);
         }
      }

      public String formatText(double[] ds) {
         return ds.length == 2
            ? ThemeComponent5.formatText(this.getDoubleSub(), ds[0]) + " – " + ThemeComponent5.formatText(this.getDoubleSub(), ds[1]) + this.getText()
            : ThemeComponent5.formatText(this.getDoubleSub(), ds[0]) + this.getText();
      }

      @Override
      public double computeDouble(double d) {
         return 6.0 + ThemeComponent23.arz.getDoubleCore() + 10.0 + 3.0 + 12.0;
      }

      @Override
      public void update() {
         this.aoI.compute(this.value, this.valueAlt + 6.0 + ThemeComponent23.arz.getDoubleCore() + 10.0, this.RG, 3.0);
      }

      public boolean matches(double d) {
         return d < this.aoR;
      }

      @Override
      public void applyAlt(double d) {
         double[] dValArr;
         int num;
         label86: {
            label93: {
               dValArr = this.get();
               if (!this.aoQ && !this.aoI.amY && !this.aoI.checkMain()) {
                  if (ThemeComponent15.aki.matches(this)) {
                     break label93;
                  }

                  num = -1476017363 - 1340993853;
               } else {
                  num = -2140002807 - 378295000;
               }

               switch (num) {
                  case 1477956080:
                  default:
                     num = 0;
                     break label86;
                  case 1776669489:
               }
            }

            num = 1;
         }

         boolean flag2 = (num != 0);
         DrawData drawData = this.aoJ.compute(this.aoQ ? ThemeComponent23.getAlt() : ThemeComponent23.RN, d);
         DrawData drawData2 = this.aoK.compute(flag2 ? ThemeComponent23.getAlt() : ThemeComponent23.get(), d);
         String str = this.aoS != null ? this.aoS : this.formatText(dValArr);
         double dVal = ThemeComponent23.arB.computeDouble(str);
         this.aoH.apply(this.aoG.getTextAlt(), this.value, this.valueAlt + 6.0, this.RG - dVal - 12.0, false, d);
         double dVal2 = this.valueAlt + 6.0 + ThemeComponent23.arz.getDoubleMain();
         DrawComponent9.computeDouble(ThemeComponent23.arB, str, this.value + this.RG - dVal, dVal2, drawData);
         double dVal3 = dValArr.length == 2 ? this.computeDoubleNext(dValArr[0]) : 0.0;
         double dVal4 = dValArr.length == 2 ? this.computeDoubleNext(dValArr[1]) - dVal3 : this.computeDoubleNext(dValArr[0]);
         boolean flag3 = this.matches(d);
         double dVal5;
         double dVal6;
         if (flag3) {
            dVal5 = this.aoL.computeDouble(dVal3, d);
            dVal6 = this.aoM.computeDouble(dVal4, d);
            this.aoN.apply(dVal5);
            this.aoO.apply(dVal6);
         } else {
            dVal5 = this.aoN.computeDouble(dVal3, d);
            dVal6 = this.aoO.computeDouble(dVal4, d);
            this.aoL.applyAlt(dVal5);
            this.aoM.applyAlt(dVal6);
         }

         label71: {
            label95: {
               DrawComponent9.apply(this.aoI.value, this.aoI.valueAlt, this.aoI.RG, 3.0, 1.5, ThemeComponent23.compute("#26262c"));
               DrawComponent9.updateAlt();
               if (!flag3 && !(Math.abs(dVal5 - dVal3) > 1.0E-4)) {
                  if (Math.abs(dVal6 - dVal4) > 1.0E-4) {
                     break label95;
                  }

                  num = 1692815587 ^ 1110962780;
               } else {
                  num = -1911006387 ^ -2097807995;
               }

               switch (num) {
                  case 216901320:
                  default:
                     break;
                  case 651272895:
                     break label71;
               }
            }

            DrawComponent9.updateSub();
         }

         DrawComponent9.apply(this.aoI.value + dVal5 * this.aoI.RG, this.aoI.valueAlt, dVal6 * this.aoI.RG, 3.0, 1.5, drawData2);
         DrawComponent9.updateMain();

         for (int num2 = 0; num2 < this.aoP.length; num2++) {
            this.aoP[num2].apply(this.computeDoubleNext(dValArr[num2]), flag3, d);
            this.aoP[num2].apply(d);
         }
      }
   }

   public static final class Part12 {
      public final DrawData.Part aop = new DrawData.Part(200.0, LayoutApi.PX);

      public void apply(String string, double d, double e, double f, boolean bl, double g) {
         DrawComponent9.computeDoubleAlt(
            ThemeComponent23.arz, ThemeComponent23.arz.formatText(string, f), d, e, this.aop.compute(bl ? ThemeComponent23.aqU : ThemeComponent23.RZ, g)
         );
      }
   }

   public class Part13 extends ThemeComponent12 {
      public final boolean aoC;
      public final String aoD;
      public final DrawData.Part aoE = new DrawData.Part(200.0, LayoutApi.PX);

      public Part13(boolean bl, String string) {
         this.aoC = bl;
         this.aoD = string;
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         ThemeComponent5.this.anp.applyMain(this.aoC);
         ThemeComponent15.aki.update_24();
         return true;
      }

      @Override
      public void apply(double d) {
         DrawData drawData = this.aoE.compute(ThemeComponent5.this.anp.checkCore() == this.aoC ? ThemeComponent23.RN : ThemeComponent23.aqS, d);
         double dVal = ThemeComponent23.arF.computeDouble(this.aoD);
         DrawComponent9.computeDoubleAlt(
            ThemeComponent23.arF,
            this.aoD,
            this.value + (this.RG - dVal) / 2.0,
            this.valueAlt + (this.valueNext - ThemeComponent23.arF.getDoubleCore()) / 2.0,
            drawData
         );
         ThemeComponent.apply(this, 4.0);
      }
   }

   public class Part14 extends ThemeComponent5.Base {
      public final RegistryApi aoc;
      public final int aod;
      public final ThemeComponent5.Part12 aoe = new ThemeComponent5.Part12();
      public final ThemeComponent5.Part6 aof;
      public final ThemeComponent5.Part6 aog;

      public Part14(ThemeComponent5 arg, RegistryApi arg2, int i, int j, double d, boolean bl) {
         super(j, d, bl);
         this.aoc = arg2;
         this.aod = i;
         this.aof = this.compute(arg.new Part6(arg, "Import", () -> arg2.apply(i)));
         this.aog = this.compute(arg.new Part6(arg, "Clear", () -> arg2.applyNext(i)));
      }

      @Override
      public double computeDouble(double d) {
         return 38.0;
      }

      @Override
      public void update() {
         double dVal = this.aog.getDouble();
         double dVal2 = this.aof.getDouble();
         this.aog.compute(this.value + this.RG - dVal, this.valueAlt + 7.0, dVal, 24.0);
         this.aof.compute(this.value + this.RG - dVal - 5.0 - dVal2, this.valueAlt + 7.0, dVal2, 24.0);
      }

      @Override
      public void applyAlt(double d) {
         String dVal2 = this.aoc.formatText(this.aod);
         this.aoe
            .apply(dVal2 != null && !dVal2.isBlank() ? "File " + dVal2 : "File", this.value, this.valueAlt + 10.25, this.aof.value - this.value - 8.0, false, d);
         this.aof.apply(d);
         this.aog.apply(d);
      }
   }

   public class Part15 extends ThemeComponent12 {
      public final LayoutComponent6 anr = LayoutComponent6.compute(300.0, LayoutApi.PU);
      public final DrawData.Part ans = new DrawData.Part(200.0, LayoutApi.PX);
      public final DrawData.Part ant = new DrawData.Part(200.0, LayoutApi.PX);
      public final LayoutComponent5 anu = new LayoutComponent5(1000.0, 0.0, LayoutApi.PT, LayoutComponent5.Mode.Pz, true);
      public boolean anv;

      public Part15() {
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         int num;
         if (ThemeComponent15.aki.checkEx()) {
            ThemeComponent15.aki.updateAux();
            num = -1117813600 - -2088907697;
         } else {
            num = 1021476700 + -1113615355;
         }

         switch (num) {
            case -92138655:
            default:
               ThemeComponent15.aki.updateMain();
            case 971094097:
               return true;
         }
      }

      public String getText() {
         return ThemeComponent15.aki.checkEx() ? "press key" : ThemeComponent6.formatText(ThemeComponent5.this.anp);
      }

      public void apply(double d, double e) {
         double dVal = this.anr.computeDouble(ThemeComponent15.aki.checkEx() ? 72.0 : 24.0, e);
         double dVal2 = ThemeComponent23.arE.computeDouble(this.getText()) + 14.0 + 2.0;
         this.compute(d, 473.0, Math.max(dVal, dVal2), 24.0);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Override
      public void apply(double d) {
         boolean flag2;
         label83: {
            flag2 = ThemeComponent15.aki.checkEx();
            if (flag2 && !this.anv) {
               this.anu.updateAlt();
            } else {
               label65:
               switch (1632788493 - 1833553583) {
                  case -1319720670:
                  default:
                     break label83;
                  case -200765090:
               }
            }

            label70:
            while (true) {
               if (!flag2) {
                  this.anu.update();
                  break;
               }

               switch (-1875813684 + 556093014) {
                  case -1319720670:
                  default:
                     break label70;
                  case -200765090:
               }
            }
         }

         this.anv = flag2;
         DrawData.Part num = this.ans;
         DrawData drawData;
         if (flag2) {
            drawData = ThemeComponent23.getAlt();
         } else {
            int num2 = -1588498474 + -362880366;

            label54:
            while (true) {
               switch (num2) {
                  case -1951378840:
                  default:
                     if (this.amY) {
                        drawData = ThemeComponent23.compute("#5c5c66");
                        break label54;
                     }

                     num2 = 553503118 + -464396873;
                     break;
                  case 89106245:
                     drawData = ThemeComponent23.compute("#393940");
                     break label54;
               }
            }
         }

         DrawData drawData2 = num.compute(drawData, d);
         if (flag2) {
            drawData = ThemeComponent23.getAlt();
         } else {
            int num3 = -1330151174 - -54586894;

            label44:
            while (true) {
               switch (num3) {
                  case -1668944062:
                  default:
                     drawData = ThemeComponent23.RZ;
                     break label44;
                  case -1275564280:
               }

               if (this.amY) {
                  drawData = ThemeComponent23.aqU;
                  break;
               }

               num3 = -876993558 - 791950504;
            }
         }

         DrawData dVal = this.ant.compute(drawData, d);
         double dVal3 = this.anu.computeDouble(d);
         if (!Double.isNaN(dVal3)) {
            double dVal4 = dVal3 < 0.5 ? LayoutApi.PY.apply(dVal3 / 0.5) : 1.0 - LayoutApi.PY.apply((dVal3 - 0.5) / 0.5);
            DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 6.0, 0.0, 0.0, 0.0, 3.0 * dVal4, ThemeComponent23.getMain().compute(dVal4));
         }

         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 6.0, ThemeComponent23.aqV, drawData2);
         String str = this.getText();
         double dVal5 = ThemeComponent23.arE.computeDouble(str);
         DrawComponent9.computeDouble(
            ThemeComponent23.arE, str, this.value + (this.RG - dVal5) / 2.0, this.valueAlt + 1.0 + ThemeComponent23.arE.computeDoubleAlt(22.0), dVal
         );
         ThemeComponent.apply(this, 6.0);
      }
   }

   public class Part16 extends ThemeComponent5.Base {
      public final RegistryApi aoh;

      public Part16(ThemeComponent5 arg, RegistryApi arg2, int i, double d, boolean bl) {
         super(i, d, bl);
         this.aoh = arg2;
      }

      @Override
      public double computeDouble(double d) {
         return 22.0;
      }

      @Override
      public void applyAlt(double d) {
         String str = this.aoh.getTextAlt();
         if (str != null && !str.isBlank()) {
            DrawComponent9.computeDoubleAlt(
               ThemeComponent23.arD, ThemeComponent23.arD.formatText(str, this.RG), this.value, this.valueAlt + 1.0, ThemeComponent23.aqS
            );
         }
      }
   }

   public class Part17 extends ThemeComponent5.Base {
      public final ThemeComponent5.Part23 aoa = ThemeComponent5.this.new Part23();

      public Part17(int i, double d) {
         super(i, d, true);
         this.compute(617.0, 65.0, 264.0, ThemeComponent23.arw.getDoubleCore() + 4.0 + ThemeComponent23.arx.getDoubleCore());
         this.compute(this.aoa);
      }

      @Override
      public double computeDouble(double d) {
         return this.valueNext;
      }

      @Override
      public void applyAlt(double d) {
         this.aoa.update();
         double dVal = this.aoa.value - 12.0 - 617.0;
         DrawComponent9.computeDoubleAlt(
            ThemeComponent23.arw, ThemeComponent23.arw.formatText(ThemeComponent5.this.anp.getTextNext(), dVal), 617.0, 65.0, ThemeComponent23.RN
         );
         String str = ThemeComponent5.this.anp.getText();
         String str2 = ThemeComponent6.compute(ThemeComponent5.this.anp).getText() + (str != null && !str.isBlank() ? " · " + str : "");
         DrawComponent9.computeDoubleAlt(
            ThemeComponent23.arx, ThemeComponent23.arx.formatText(str2, dVal), 617.0, 65.0 + ThemeComponent23.arw.getDoubleCore() + 4.0, ThemeComponent23.aqS
         );
         this.aoa.apply(d);
      }
   }

   public class Part18 extends ThemeComponent12 {
      public final LayoutComponent6 aoy = LayoutComponent6.compute(350.0, LayoutApi.PU);
      public final ThemeComponent5.Part13 aoz = this.compute(ThemeComponent5.this.new Part13(false, "Toggle"));
      public final ThemeComponent5.Part13 aoA = this.compute(ThemeComponent5.this.new Part13(true, "Hold"));

      @Override
      public void apply(double d) {
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 6.0, 1.0, ThemeComponent23.aqR);
         double dVal = this.aoy.computeDouble(ThemeComponent5.this.anp.checkCore() ? 46.0 : 0.0, d);
         DrawComponent9.updateAlt();
         if (this.aoy.check()) {
            DrawComponent9.updateSub();
         }

         DrawComponent9.apply(this.value + 3.0 + dVal, this.valueAlt + 3.0, 46.0, 18.0, 4.0, ThemeComponent23.compute("#24242a"));
         DrawComponent9.updateMain();
         this.aoz.compute(this.value + 3.0, this.valueAlt + 3.0, 46.0, 18.0);
         this.aoA.compute(this.value + 49.0, this.valueAlt + 3.0, 46.0, 18.0);
         this.aoz.apply(d);
         this.aoA.apply(d);
      }
   }

   public class Part19 extends ThemeComponent12 {
      public final ThemeComponent5.Part11 apl;
      public final int apm;
      public final LayoutComponent6 apn = LayoutComponent6.compute(450.0, LayoutApi.PU);
      public final LayoutComponent6 apo = LayoutComponent6.compute(250.0, LayoutApi.PV);
      public final LayoutComponent6 app = LayoutComponent6.compute(250.0, LayoutApi.PX);
      public final LayoutComponent3 apq = new LayoutComponent3(45.0);
      public boolean apr;

      public Part19(ThemeComponent5 arg, ThemeComponent5.Part11 arg2, int i) {
         this.apl = arg2;
         this.apm = i;
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean matches(double d, double e, int i) {
         return this.apl.aoI.matches(d, e, i);
      }

      public void apply(double d, boolean bl, double e) {
         double dVal;
         if (bl) {
            dVal = this.apn.computeDouble(d, e);
            this.apq.apply(dVal);
         } else {
            dVal = this.apq.computeDouble(d, e);
            this.apn.applyAlt(dVal);
         }

         this.compute(this.apl.aoI.value + dVal * this.apl.aoI.RG - 6.0, this.apl.aoI.valueAlt - 4.5, 12.0, 12.0);
      }

      @Override
      public void apply(double d) {
         int num;
         label66: {
            label65: {
               if (!this.apl.aoI.amY) {
                  if (this.apl.aoI.checkMain()) {
                     break label65;
                  }

                  num = -834145142 ^ -1111928540;
               } else {
                  num = 124002470 ^ 1882451777;
               }

               switch (num) {
                  case 1946068398:
                  default:
                     num = 0;
                     break label66;
                  case 2002243559:
               }
            }

            num = 1;
         }

         boolean flag2 = (num != 0);
         boolean flag3 = ThemeComponent15.aki.getSub() == this;
         double dVal2;
         if (this.apl.aoQ && this.apr) {
            dVal2 = 1.3;
         } else if (flag2) {
            dVal2 = 1.12;
         } else {
            int num2 = -1212600083 + 1553104369;

            label49:
            while (true) {
               switch (num2) {
                  case -1119622505:
                  default:
                     dVal2 = 1.0;
                     break label49;
                  case 340504286:
               }

               if (flag3) {
                  dVal2 = 1.2;
                  break;
               }

               num2 = -931925861 ^ 1966086668;
            }
         }

         double dVal3 = this.apo.computeDouble(dVal2, d);
         double dVal4 = this.app.computeDouble(this.apl.aoQ && this.apr ? 6.0 : (flag3 ? 5.0 : 0.0), d);
         DrawComponent9.updateAlt();
         DrawComponent9.updateSub();
         DrawComponent9.apply(dVal3, dVal3, this.value + 6.0, this.valueAlt + 6.0);
         DrawComponent9.apply(this.value, this.valueAlt, 12.0, 12.0, 6.0, 0.0, 1.0, 3.0, 0.0, DrawData.compute(0, 0, 0, 0.5));
         if (dVal4 > 0.01) {
            DrawComponent9.apply(this.value + 6.0, this.valueAlt + 6.0, 6.0 + dVal4, ThemeComponent23.getMain());
         }

         DrawComponent9.apply(this.value + 6.0, this.valueAlt + 6.0, 6.0, ThemeComponent23.aqU);
         DrawComponent9.updateMain();
      }
   }

   public class Part2 extends ThemeComponent12 {
      public final DrawData.Part aov = new DrawData.Part(200.0, LayoutApi.PX);
      public final LayoutComponent5 aow = new LayoutComponent5(600.0, LayoutApi.PU, LayoutComponent5.Mode.Pz);

      public Part2(ThemeComponent5 arg) {
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         this.aow.updateAlt();
         ThemeComponent15.aki.update_14();
         return true;
      }

      @Override
      public void apply(double d) {
         DrawData drawData = this.aov.compute(this.amY ? ThemeComponent23.aqU : ThemeComponent23.aqS, d);
         double dVal = this.aow.computeDoubleNext(d);
         double dVal2 = this.valueAlt + this.valueNext / 2.0;
         DrawComponent9.updateAlt();
         if (!Double.isNaN(dVal)) {
            DrawComponent9.applyAlt((-Math.PI * 2) * dVal, this.value + 6.0, dVal2);
         }

         DrawComponent9.apply(DrawComponent.atS, this.value, dVal2 - 6.0, 12.0, 24.0, 1.7, drawData);
         DrawComponent9.updateMain();
         DrawComponent9.computeDoubleAlt(ThemeComponent23.arD, "Reset", this.value + 18.0, this.valueAlt, drawData);
         ThemeComponent.apply(this, 0.0);
      }
   }

   public class Part20 extends ThemeComponent5.Base {
      public static final double anH = 96.0;
      public static final double anI = 10.0;
      public final WorldComponent11 anJ;
      public final ThemeComponent5.Part12 anK = new ThemeComponent5.Part12();
      public final ThemeComponent5.Part20.Part[] anL = new ThemeComponent5.Part20.Part[]{
         new ThemeComponent5.Part20.Part(0), new ThemeComponent5.Part20.Part(1)
      };

      public Part20(ThemeComponent5 arg, WorldComponent11 arg2, int i, double d, boolean bl) {
         super(i, d, bl);
         this.anJ = arg2;
         this.compute(this.anL[0]);
         this.compute(this.anL[1]);
      }

      @Override
      public double computeDouble(double d) {
         return 6.0 + ThemeComponent23.arz.getDoubleCore() + 8.0 + 96.0 + 12.0;
      }

      public double getDoubleMain() {
         return this.value;
      }

      public double getDoubleNext() {
         return this.valueAlt + 6.0 + ThemeComponent23.arz.getDoubleCore() + 8.0;
      }

      public double computeDoubleAlt(double d) {
         return this.getDoubleMain() + 10.0 + d * (this.RG - 20.0);
      }

      public double computeDoubleNext(double d) {
         return this.getDoubleNext() + 96.0 - 10.0 - d * 76.0;
      }

      public void apply(int i, double d, double e) {
         double dVal = Math.max(0.0, Math.min(1.0, (d - this.getDoubleMain() - 10.0) / (this.RG - 20.0)));
         double dVal2 = Math.max(-0.5, Math.min(1.5, (this.getDoubleNext() + 96.0 - 10.0 - e) / 76.0));
         double[] dValArr = (double[])this.anJ.get().clone();
         dValArr[i * 2] = Math.round(dVal * 100.0) / 100.0;
         dValArr[i * 2 + 1] = Math.round(dVal2 * 100.0) / 100.0;
         this.anJ.apply(dValArr[0], dValArr[1], dValArr[2], dValArr[3]);
         ThemeComponent15.aki.update_24();
      }

      @Override
      public void update() {
         double[] dValArr2 = this.anJ.get();
         this.anL[0].compute(this.computeDoubleAlt(dValArr2[0]) - 6.0, this.computeDoubleNext(dValArr2[1]) - 6.0, 12.0, 12.0);
         this.anL[1].compute(this.computeDoubleAlt(dValArr2[2]) - 6.0, this.computeDoubleNext(dValArr2[3]) - 6.0, 12.0, 12.0);
      }

      @Override
      public void applyAlt(double d) {
         double[] dValArr3 = this.anJ.get();
         String str = ThemeComponent5.formatText(0.01, dValArr3[0])
            + ", "
            + ThemeComponent5.formatText(0.01, dValArr3[1])
            + ", "
            + ThemeComponent5.formatText(0.01, dValArr3[2])
            + ", "
            + ThemeComponent5.formatText(0.01, dValArr3[3]);
         double dVal3 = ThemeComponent23.arB.computeDouble(str);
         this.anK.apply(this.anJ.getTextAlt(), this.value, this.valueAlt + 6.0, this.RG - dVal3 - 12.0, false, d);
         DrawComponent9.computeDouble(
            ThemeComponent23.arB, str, this.value + this.RG - dVal3, this.valueAlt + 6.0 + ThemeComponent23.arz.getDoubleMain(), ThemeComponent23.RN
         );
         DrawComponent9.apply(this.getDoubleMain(), this.getDoubleNext(), this.RG, 96.0, 7.0, ThemeComponent23.aqV, ThemeComponent23.aqR);
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(this.getDoubleMain() + 1.0, this.getDoubleNext() + 1.0, this.RG - 2.0, 94.0);

         for (int num = 1; num < 4; num++) {
            DrawComponent9.apply(this.computeDoubleAlt(num / 4.0), this.getDoubleNext() + 1.0, 1.0, 94.0, 0.0, ThemeComponent23.Sc);
            DrawComponent9.apply(this.getDoubleMain() + 1.0, this.computeDoubleNext(num / 4.0), this.RG - 2.0, 1.0, 0.0, ThemeComponent23.Sc);
         }

         double dVal4 = this.computeDoubleAlt(0.0);
         double dVal5 = this.computeDoubleNext(0.0);
         double dVal6 = this.computeDoubleAlt(1.0);
         double dVal7 = this.computeDoubleNext(1.0);
         DrawComponent9.applyAlt(dVal4, dVal5, this.computeDoubleAlt(dValArr3[0]), this.computeDoubleNext(dValArr3[1]), 1.0, ThemeComponent23.aqT);
         DrawComponent9.applyAlt(dVal6, dVal7, this.computeDoubleAlt(dValArr3[2]), this.computeDoubleNext(dValArr3[3]), 1.0, ThemeComponent23.aqT);
         DrawComponent9.applyAlt(
            dVal4,
            dVal5,
            this.computeDoubleAlt(dValArr3[0]),
            this.computeDoubleNext(dValArr3[1]),
            this.computeDoubleAlt(dValArr3[2]),
            this.computeDoubleNext(dValArr3[3]),
            dVal6,
            dVal7,
            2.0,
            ThemeComponent23.getAlt()
         );
         DrawComponent9.updateMain();

         for (ThemeComponent5.Part20.Part part : this.anL) {
            part.apply(d);
         }
      }

      public class Part extends ThemeComponent12 {
         public final int anM;
         public final LayoutComponent6 anN = LayoutComponent6.compute(250.0, LayoutApi.PV);

         public Part(int i) {
            this.anM = i;
            this.ana = ThemeComponent12.Mode.anc;
         }

         public ThemeComponent5.Part20 get() {
            return Part20.this;
         }

         @Override
         public boolean matches(double d, double e, int i) {
            if (i != 0) {
               return false;
            }

            ThemeComponent15.aki.apply(this);
            return true;
         }

         @Override
         public void apply(double d) {
            boolean dValArr3 = ThemeComponent15.aki.getMain() == this;
            double dVal8;
            if (dValArr3) {
               dVal8 = 1.3;
            } else {
               int dVal = 774062789 ^ 280398997;

               label27:
               while (true) {
                  switch (dVal) {
                     case -1254482113:
                     default:
                        dVal8 = 1.0;
                        break label27;
                     case 1050005072:
                  }

                  if (this.amY) {
                     dVal8 = 1.12;
                     break;
                  }

                  dVal = 1337509 ^ -1255245926;
               }
            }

            double str = this.anN.computeDouble(dVal8, d);
            DrawComponent9.updateAlt();
            DrawComponent9.updateSub();
            DrawComponent9.apply(str, str, this.value + 6.0, this.valueAlt + 6.0);
            DrawComponent9.apply(this.value, this.valueAlt, 12.0, 12.0, 6.0, 0.0, 1.0, 3.0, 0.0, DrawData.compute(0, 0, 0, 0.5));
            if (dValArr3) {
               DrawComponent9.apply(this.value + 6.0, this.valueAlt + 6.0, 12.0, ThemeComponent23.getMain());
            }

            DrawComponent9.apply(this.value + 6.0, this.valueAlt + 6.0, 6.0, ThemeComponent23.aqU);
            DrawComponent9.updateMain();
         }
      }
   }

   public class Part21 extends ThemeComponent5.Base {
      public final WorldComponent5 ape;
      public final ThemeComponent5.Part12 apf = new ThemeComponent5.Part12();
      public final ThemeComponent5.Part21.Part apg;

      public Part21(ThemeComponent5 arg, WorldComponent5 arg2, int i, double d, boolean bl) {
         super(i, d, bl);
         this.ape = arg2;
         this.apg = this.compute(new ThemeComponent5.Part21.Part());
      }

      @Override
      public double computeDouble(double d) {
         return 38.0;
      }

      @Override
      public void update() {
         this.apg.compute(this.value + this.RG - 128.0, this.valueAlt + 4.0, 128.0, 30.0);
      }

      @Override
      public void applyAlt(double d) {
         this.apf.apply(this.ape.getTextAlt(), this.value, this.valueAlt + 10.25, this.RG - 128.0 - 8.0, false, d);
         this.apg.apply(d);
      }

      public class Part extends ThemeComponent12 {
         public final DrawData.Part aph = new DrawData.Part(200.0, LayoutApi.PX);
         public final DrawData.Part api = new DrawData.Part(200.0, LayoutApi.PX);
         public final ThemeComponent13 apj = new ThemeComponent13(2048);

         public Part() {
            this.ana = ThemeComponent12.Mode.and;
         }

         @Override
         public boolean matches(double d, double e, int i) {
            if (i != 0) {
               return true;
            }

            ThemeComponent15.aki.apply(this.apj, Part21.this.ape);
            return true;
         }

         @Override
         public void apply(double d) {
            boolean flag2 = this.apj.flag;
            double dVal = this.value;
            double dVal2 = this.valueAlt;
            double dVal3 = this.RG;
            double dVal4 = this.valueNext;
            DrawData drawData = this.api.compute(flag2 ? ThemeComponent23.compute("#141418") : ThemeComponent23.aqV, d);
            DrawData drawData2;
            if (flag2) {
               drawData2 = ThemeComponent23.getNext();
            } else {
               int num = -2085121249 - 2136611568;

               label32:
               while (true) {
                  switch (num) {
                     case 73234479:
                     default:
                        if (this.amY) {
                           drawData2 = ThemeComponent23.compute("#3e3e47");
                           break label32;
                        }

                        num = -1123822136 ^ -214396517;
                        break;
                     case 1312506963:
                        drawData2 = ThemeComponent23.aqR;
                        break label32;
                  }
               }
            }

            DrawComponent9.apply(dVal, dVal2, dVal3, dVal4, 7.0, drawData, this.aph.compute(drawData2, d));
            double dVal5 = this.valueAlt + (this.valueNext - ThemeComponent23.arA.getDoubleCore()) / 2.0 + ThemeComponent23.arA.getDoubleMain();
            if (!flag2) {
               this.apj.text = Part21.this.ape.getText() == null ? "" : Part21.this.ape.getText();
            }

            this.apj.apply(ThemeComponent23.arA, this.value + 12.0, dVal5, this.RG - 24.0, "", ThemeComponent23.RN, ThemeComponent23.aqT, d);
         }
      }
   }

   public class Part22 extends ThemeComponent5.Base {
      public final WorldComponent9<?> anT;
      public final ThemeComponent5.Part12 anU = new ThemeComponent5.Part12();
      public final ThemeComponent5.Part anV;

      public Part22(ThemeComponent5 arg, WorldComponent9 arg2, int i, double d, boolean bl) {
         super(i, d, bl);
         this.anT = arg2;
         this.anV = this.compute(arg.new Part(arg, this));
      }

      public ThemeComponent5.Part get() {
         return this.anV;
      }

      @Override
      public double computeDouble(double d) {
         return 38.0;
      }

      @Override
      public void update() {
         this.anV.compute(this.value + this.RG - 128.0, this.valueAlt + 4.0, 128.0, 30.0);
      }

      @Override
      public void applyAlt(double d) {
         this.anU.apply(this.anT.getTextAlt(), this.value, this.valueAlt + 10.25, this.RG - 128.0 - 8.0, false, d);
         this.anV.apply(d);
      }
   }

   public class Part23 extends ThemeComponent12 {
      public final DrawData.Part aoU = new DrawData.Part(250.0, LayoutApi.PU);
      public final DrawData.Part aoV = new DrawData.Part(250.0, LayoutApi.PU);
      public final DrawData.Part aoW = new DrawData.Part(250.0, LayoutApi.PU);
      public final DrawData.Part aoX = new DrawData.Part(250.0, LayoutApi.PX);
      public final LayoutComponent6 aoY = LayoutComponent6.compute(250.0, LayoutApi.PU);

      public Part23() {
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         ThemeComponent15.aki.applyAlt(ThemeComponent5.this.anp);
         return true;
      }

      public void update() {
         String str = ThemeComponent5.this.anp.check_36() ? "ON" : "OFF";
         double dVal = 23.0 + ThemeComponent23.ary.computeDouble(str) + 9.0 + 1.0;
         this.compute(881.0 - dVal, 65.0, dVal, 24.0);
      }

      @Override
      public void apply(double d) {
         boolean flag2 = ThemeComponent5.this.anp.check_36();
         String str2 = flag2 ? "ON" : "OFF";
         this.update();
         DrawData drawData;
         if (flag2) {
            drawData = ThemeComponent23.getAlt();
         } else {
            int num = 850923849 - 724824005;

            label68:
            while (true) {
               switch (num) {
                  case -2040519115:
                  default:
                     drawData = ThemeComponent23.aqS;
                     break label68;
                  case 126099844:
               }

               if (this.amY) {
                  drawData = ThemeComponent23.RN;
                  break;
               }

               num = 1398683002 + 855765179;
            }
         }

         DrawData drawData2 = this.aoU.compute(drawData, d);
         if (flag2) {
            drawData = ThemeComponent23.getNext();
         } else {
            int num2 = 1277509216 ^ 185569508;

            label58:
            while (true) {
               switch (num2) {
                  case 1172569952:
                  default:
                     drawData = ThemeComponent23.aqR;
                     break label58;
                  case 1193979524:
               }

               if (this.amY) {
                  drawData = ThemeComponent23.compute("#3b3b44");
                  break;
               }

               num2 = 1721959705 + -549389753;
            }
         }

         DrawData drawData3 = this.aoV.compute(drawData, d);
         DrawData drawData4 = this.aoW.compute(flag2 ? ThemeComponent23.getMain() : ThemeComponent23.aqV, d);
         DrawData drawData5 = this.aoX.compute(flag2 ? ThemeComponent23.getAlt() : ThemeComponent23.aqV, d);
         double dVal2 = this.aoY.computeDouble(this.flag ? 0.94 : 1.0, d);
         DrawComponent9.updateAlt();
         if (dVal2 != 1.0) {
            DrawComponent9.updateSub();
            DrawComponent9.apply(dVal2, dVal2, this.value + this.RG / 2.0, this.valueAlt + this.valueNext / 2.0);
         }

         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 12.0, drawData4, drawData3);
         double dVal3 = this.value + 10.0 + 3.0;
         double dVal4 = this.valueAlt + 12.0;
         if (flag2) {
            DrawComponent9.apply(dVal3, dVal4, 6.0, ThemeComponent23.compute(0.22));
         }

         DrawComponent9.apply(dVal3, dVal4, 3.0, drawData5);
         if (!flag2) {
            DrawComponent9.apply(dVal3, dVal4, 3.0, 1.0, drawData2);
         }

         ThemeComponent11.computeDoubleAlt(ThemeComponent23.ary, str2, this.value + 23.0, this.valueAlt + 12.0, drawData2);
         ThemeComponent.apply(this, 12.0);
         DrawComponent9.updateMain();
      }
   }

   public class Part3 extends ThemeComponent5.Base {
      public final WorldComponent8 anx;
      public final ThemeComponent5.Part12 any = new ThemeComponent5.Part12();
      public final DrawData.Part anz = new DrawData.Part(220.0, LayoutApi.PX);
      public final DrawData.Part anA = new DrawData.Part(220.0, LayoutApi.PX);
      public final LayoutComponent6 anB = LayoutComponent6.compute(180.0, LayoutApi.PV);
      public final LayoutComponent6 anC = new LayoutComponent6(1, 300.0, 50.0, LayoutApi.PU);

      public Part3(ThemeComponent5 arg, WorldComponent8 arg2, int i, double d, boolean bl) {
         super(i, d, bl);
         this.anx = arg2;
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public double computeDouble(double d) {
         return 30.0;
      }

      public boolean checkMain() {
         this.anx.apply(!this.anx.getBoolean());
         ThemeComponent15.aki.update_24();
         ThemeComponent15.aki.update_22();
         return true;
      }

      @Override
      public void applyAlt(double d) {
         boolean flag2 = this.anx.getBoolean();
         this.any.apply(this.anx.getTextAlt(), this.value, this.valueAlt + 6.25, this.RG - 15.0 - 8.0, this.amY, d);
         DrawData drawData = this.anz.compute(flag2 ? ThemeComponent23.getAlt() : ThemeComponent23.aqV, d);
         DrawData.Part part = this.anA;
         DrawData drawData2;
         if (flag2) {
            drawData2 = ThemeComponent23.getAlt();
         } else {
            int num = -1838791462 - -1425833888;

            label37:
            while (true) {
               switch (num) {
                  case -412957574:
                  default:
                     if (this.amY) {
                        drawData2 = ThemeComponent23.compute("#77777f");
                        break label37;
                     }

                     num = -1567051570 - 1988590527;
                     break;
                  case 739325199:
                     drawData2 = ThemeComponent23.compute("#4a4a53");
                     break label37;
               }
            }
         }

         DrawData drawData3 = part.compute(drawData2, d);
         double dVal = this.anB.computeDouble(this.flag ? 0.82 : 1.0, d);
         double dVal2 = this.anC.computeDouble(flag2 ? 0.0 : 12.0, d);
         double dVal3 = this.value + this.RG - 15.0;
         double dVal4 = this.valueAlt + 7.5;
         DrawComponent9.updateAlt();
         if (dVal != 1.0) {
            DrawComponent9.updateSub();
            DrawComponent9.apply(dVal, dVal, dVal3 + 7.5, dVal4 + 7.5);
         }

         DrawComponent9.apply(dVal3, dVal4, 15.0, 15.0, 4.0, drawData, drawData3);
         DrawComponent9.apply(DrawComponent.atY.getList(), 12.0 - dVal2, dVal3 + 2.0, dVal4 + 2.0, 0.9166666666666666, 2.2, ThemeComponent23.aqU);
         DrawComponent9.updateMain();
      }
   }

   public class Part4 extends ThemeComponent5.Base {
      public Part4(ThemeComponent5 arg, int i, double d, boolean bl) {
         super(i, d, bl);
      }

      @Override
      public double computeDouble(double d) {
         return 13.0;
      }

      @Override
      public double getDoubleAlt() {
         return 4.0;
      }

      @Override
      public double getDouble() {
         return 8.0;
      }

      @Override
      public void applyAlt(double d) {
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, 1.0, 0.0, ThemeComponent23.Sc);
      }
   }

   public class Part5 extends ThemeComponent5.Base {
      public final ThemeComponent5.Part15 anW = ThemeComponent5.this.new Part15();
      public final ThemeComponent5.Part18 anX = ThemeComponent5.this.new Part18();
      public final ThemeComponent5.Part2 anY = ThemeComponent5.this.new Part2(ThemeComponent5.this);

      public Part5(int i, double d) {
         super(i, d, true);
         this.compute(617.0, 460.0, 264.0, 37.0);
         this.compute(this.anW);
         this.compute(this.anX);
         this.compute(this.anY);
      }

      @Override
      public double computeDouble(double d) {
         return 37.0;
      }

      @Override
      public void applyAlt(double d) {
         DrawComponent9.apply(617.0, 460.0, 264.0, 1.0, 0.0, ThemeComponent23.Sc);
         double dVal = 485.0;
         double dVal2 = ThemeComponent11.computeDoubleAlt(ThemeComponent23.arD, "Bind", 617.0, dVal, ThemeComponent23.aqS);
         this.anW.apply(617.0 + dVal2 + 8.0, d);
         this.anX.compute(this.anW.value + this.anW.RG + 8.0, 473.0, 98.0, 24.0);
         double dVal3 = 18.0 + ThemeComponent23.arD.computeDouble("Reset");
         this.anY.compute(881.0 - dVal3, dVal - ThemeComponent23.arD.getDoubleCore() / 2.0, dVal3, ThemeComponent23.arD.getDoubleCore());
         this.anW.apply(d);
         this.anX.apply(d);
         this.anY.apply(d);
      }
   }

   public class Part6 extends ThemeComponent12 {
      public final String aoq;
      public final Runnable aor;
      public final DrawData.Part aos = new DrawData.Part(220.0, LayoutApi.PU);
      public final DrawData.Part aot = new DrawData.Part(220.0, LayoutApi.PU);
      public final LayoutComponent6 aou = LayoutComponent6.compute(220.0, LayoutApi.PU);

      public Part6(ThemeComponent5 arg, String string, Runnable runnable) {
         this.aoq = string;
         this.aor = runnable;
         this.ana = ThemeComponent12.Mode.anc;
      }

      public double getDouble() {
         return 12.0 + ThemeComponent23.arC.computeDouble(this.aoq) + 11.0 + 1.0;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         this.aor.run();
         return true;
      }

      @Override
      public void apply(double d) {
         DrawData drawData = this.aos.compute(this.amY ? ThemeComponent23.RN : ThemeComponent23.aqS, d);
         DrawData drawData2 = this.aot.compute(this.amY ? ThemeComponent23.compute("#3c3c45") : ThemeComponent23.aqR, d);
         double dVal = this.aou.computeDouble(this.flag ? 0.93 : 1.0, d);
         DrawComponent9.updateAlt();
         if (dVal != 1.0) {
            DrawComponent9.updateSub();
            DrawComponent9.apply(dVal, dVal, this.value + this.RG / 2.0, this.valueAlt + this.valueNext / 2.0);
         }

         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 12.0, ThemeComponent23.aqV, drawData2);
         ThemeComponent11.computeDoubleAlt(ThemeComponent23.arC, this.aoq, this.value + 12.0, this.valueAlt + 12.0, drawData);
         ThemeComponent.apply(this, 12.0);
         DrawComponent9.updateMain();
      }
   }

   public class Part7 extends ThemeComponent5.Base {
      public final WorldComponent aoi;
      public final ThemeComponent5.Part12 aoj = new ThemeComponent5.Part12();
      public final ThemeComponent5.Part7.Part aok;

      public Part7(ThemeComponent5 arg, WorldComponent arg2, int i, double d, boolean bl) {
         super(i, d, bl);
         this.aoi = arg2;
         this.aok = this.compute(new ThemeComponent5.Part7.Part());
      }

      @Override
      public double computeDouble(double d) {
         return 38.0;
      }

      @Override
      public void applyAlt(double d) {
         boolean flag2 = ThemeComponent15.aki.getNext() == this.aoi;
         String str = flag2 ? "press key" : ThemeComponent6.formatText(this.aoi.getInteger());
         double dVal = Math.max(this.aok.aol.computeDouble(flag2 ? 72.0 : 24.0, d), ThemeComponent23.arE.computeDouble(str) + 16.0);
         this.aok.compute(this.value + this.RG - dVal, this.valueAlt + 7.0, dVal, 24.0);
         this.aoj.apply(this.aoi.getTextAlt(), this.value, this.valueAlt + 10.25, this.RG - dVal - 8.0, false, d);
         this.aok.apply(d, flag2, str);
      }

      public class Part extends ThemeComponent12 {
         public final LayoutComponent6 aol = LayoutComponent6.compute(300.0, LayoutApi.PU);
         public final DrawData.Part aom = new DrawData.Part(200.0, LayoutApi.PX);
         public final DrawData.Part aon = new DrawData.Part(200.0, LayoutApi.PX);

         public Part() {
            this.ana = ThemeComponent12.Mode.anc;
         }

         @Override
         public boolean check() {
            return true;
         }

         @Override
         public boolean checkAlt() {
            if (ThemeComponent15.aki.getNext() == Part7.this.aoi) {
               ThemeComponent15.aki.updateAux();
            } else {
               ThemeComponent15.aki.apply(Part7.this.aoi);
            }

            return true;
         }

         public void apply(double d, boolean bl, String string) {
            DrawData.Part part = this.aom;
            DrawData drawData;
            if (bl) {
               drawData = ThemeComponent23.getAlt();
            } else {
               int num = 2107388560 ^ 437055998;

               label38:
               while (true) {
                  switch (num) {
                     case 369266056:
                     default:
                        drawData = ThemeComponent23.compute("#393940");
                        break label38;
                     case 1737540462:
                  }

                  if (this.amY) {
                     drawData = ThemeComponent23.compute("#5c5c66");
                     break;
                  }

                  num = -2043325381 + -1882375859;
               }
            }

            DrawData dVal = part.compute(drawData, d);
            if (bl) {
               drawData = ThemeComponent23.getAlt();
            } else {
               int num2 = -544612835 - 205293935;

               label27:
               while (true) {
                  switch (num2) {
                     case -749906770:
                     default:
                        if (this.amY) {
                           drawData = ThemeComponent23.aqU;
                           break label27;
                        }

                        num2 = 610703634 ^ 1866045546;
                        break;
                     case 1264517496:
                        drawData = ThemeComponent23.RZ;
                        break label27;
                  }
               }
            }

            DrawData drawData2 = this.aon.compute(drawData, d);
            DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 6.0, ThemeComponent23.aqV, dVal);
            double dVal2 = ThemeComponent23.arE.computeDouble(string);
            DrawComponent9.computeDouble(
               ThemeComponent23.arE, string, this.value + (this.RG - dVal2) / 2.0, this.valueAlt + 1.0 + ThemeComponent23.arE.computeDoubleAlt(22.0), drawData2
            );
            ThemeComponent.apply(this, 6.0);
         }
      }
   }

   public class Part8 extends ThemeComponent12 {
      public final ThemeComponent5.Part10 apa;
      public final int apb;
      public final boolean apc;
      public final LayoutComponent6 apd = LayoutComponent6.compute(250.0, LayoutApi.PV);

      public Part8(ThemeComponent5 arg, ThemeComponent5.Part10 arg2, int i, boolean bl) {
         this.apa = arg2;
         this.apb = i;
         this.apc = bl;
         this.ana = ThemeComponent12.Mode.anc;
      }

      public int getInt() {
         return this.apc ? this.apa.anD.getInteger() & 16777215 : this.apb;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         if (this.apc) {
            return true;
         }

         int num = this.apa.anD.getInteger() >>> 24;
         this.apa.anD.apply(num << 24 | this.apb);
         ThemeComponent15.aki.update_24();
         ThemeComponent15.aki.update_22();
         return true;
      }

      @Override
      public void apply(double d) {
         boolean flag2 = (this.apa.anD.getInteger() & 16777215) == this.getInt();
         double dVal = this.apd.computeDouble(this.amY ? 1.15 : 1.0, d);
         DrawComponent9.updateAlt();
         DrawComponent9.updateSub();
         DrawComponent9.apply(dVal, dVal, this.value + 8.0, this.valueAlt + 8.0);
         if (flag2) {
            DrawComponent9.apply(this.value - 3.5, this.valueAlt - 3.5, 23.0, 23.0, 8.5, ThemeComponent23.aqU);
            DrawComponent9.apply(this.value - 2.0, this.valueAlt - 2.0, 20.0, 20.0, 7.0, ThemeComponent23.Sb);
         }

         int num2 = this.getInt();
         DrawComponent9.apply(
            this.value, this.valueAlt, 16.0, 16.0, 5.0, new DrawData((num2 >> 16 & 0xFF) / 255.0, (num2 >> 8 & 0xFF) / 255.0, (num2 & 0xFF) / 255.0, 1.0)
         );
         if (!flag2) {
            DrawComponent9.apply(this.value, this.valueAlt, 16.0, 16.0, 5.0, 1.0, DrawData.compute(255, 255, 255, 0.1));
         }

         ThemeComponent.apply(this, 5.0);
         DrawComponent9.updateMain();
      }
   }

   public class Part9 extends ThemeComponent12 {
      public final ThemeComponent5.Part11 aps;

      public Part9(ThemeComponent5 arg, ThemeComponent5.Part11 arg2) {
         this.aps = arg2;
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean matches(double d, double e) {
         return d >= this.value && d < this.value + this.RG && e >= this.valueAlt - 9.0 && e < this.valueAlt + this.valueNext + 9.0;
      }

      public boolean checkMain() {
         ThemeComponent5.Part19[] part19Arr = this.aps.aoP;
         int num = part19Arr.length;
         int num2 = 0;

         label23:
         while (num2 < num) {
            ThemeComponent5.Part19 part19 = part19Arr[num2];
            if (part19.amY) {
               return true;
            }

            int num3 = 2143003685 ^ -1840850779;

            while (true) {
               switch (num3) {
                  case -302154624:
                  default:
                     num2++;
                     num3 = 270379332 - -1546733781;
                     break;
                  case 1817113113:
                     continue label23;
               }
            }
         }

         return false;
      }

      @Override
      public boolean matches(double d, double e, int i) {
         if (i != 0) {
            return false;
         }

         ThemeComponent15.aki.apply(this.aps, d);
         return true;
      }

      @Override
      public void apply(double d) {
      }
   }
}
