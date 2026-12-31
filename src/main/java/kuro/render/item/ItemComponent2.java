package kuro.render.item;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.draw.DrawComponent7;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gl.GlComponent3;
import kuro.script.ScriptComponent3;
import net.minecraft.client.MinecraftClient;

public final class ItemComponent2 {
   public static final double auT = 30.0;
   public static final double auU = 10.0;
   public static final double auV = 20.0;
   public static final double auW = 16.0;
   public static final double auXX = 24.0;
   public static final double auY = 14.0;
   public static final double auZ = 26.0;
   public static final double ava = 62.0;
   public static final double avb = 236.0;
   public static final DrawData2 avc = DrawData2.compute(12.0, 600);
   public static final DrawData2 avd = DrawData2.compute(11.5, 500);
   public static final DrawData2 ave = DrawData2.compute(10.5, 500);
   public static final DrawComponent7 avf = DrawComponent7.compute("M6 9L12 15L18 9");
   public static final List<String> avg = List.of(
      "forward", "back", "left", "right", "jump", "sneak", "sprint", "attack", "use", "drop", "inventory", "swap", "pick"
   );
   public ScriptComponent3.Part avh = ScriptComponent3.Part.get();
   public boolean flag;
   public String Ns = "Events";
   public double avi;
   public double avj;
   public double avk;
   public double value;
   public double valueAlt;
   public double RG;
   public double valueNext;
   public double Sz;
   public double SA;
   public List<ScriptComponent3.Part3> avl;
   public double aep;
   public double aeq;
   public boolean avm;
   public double avn;
   public double avo;
   public double avp;
   public double avq;
   public ItemComponent2.Entry7 avr;
   public ScriptComponent3.Part3 avs;
   public String avt;
   public final StringBuilder avu = new StringBuilder();
   public ScriptComponent3.Part3 avv;
   public ItemComponent2.Entry2 avw;
   public ItemComponent2.Entry6 avx;
   public final List<String> avy = new ArrayList<>();
   public String Nx;
   public final List<ItemComponent2.Entry5> avz = new ArrayList<>();
   public final List<ItemComponent2.Entry4> avA = new ArrayList<>();
   public final List<ItemComponent2.Entry7> avB = new ArrayList<>();
   public final List<Object[]> avC = new ArrayList<>();
   public final List<Object[]> avD = new ArrayList<>();
   public static final List<String> avE = List.of("Duplicate", "Delete");

   public static DrawData compute(String string) {
      return switch (string) {
         case "Events" -> new DrawData(0.85, 0.62, 0.22, 1.0);
         case "Actions" -> new DrawData(0.33, 0.52, 0.82, 1.0);
         case "Movement" -> new DrawData(0.22, 0.64, 0.56, 1.0);
         case "Control" -> new DrawData(0.55, 0.42, 0.82, 1.0);
         default -> new DrawData(0.8, 0.38, 0.55, 1.0);
      };
   }

   public void apply(ScriptComponent3.Part arg) {
      this.avh = arg;
      this.avy.clear();
      this.avi = this.avj = 0.0;
      this.flag = false;
      this.updateExtra();
   }

   public void update() {
      this.flag = true;
   }

   public void updateCore() {
      this.avy.add(this.avh.getText());
      if (this.avy.size() > 100) {
         this.avy.remove(0);
      }
   }

   public void updateExtra() {
      this.updateNext();
      this.avw = null;
      this.avx = null;
      this.avv = null;
   }

   public boolean check() {
      return this.avs != null || this.avv != null || this.avw != null;
   }

   public static List<ItemComponent2.Entry3> computeList(String string, ScriptComponent3.Entry2 arg) {
      ArrayList list3 = new ArrayList();
      Matcher matcher2 = Pattern.compile("\\{(\\w+)\\}").matcher(string);

      int num;
      for (num = 0; matcher2.find(); num = matcher2.end()) {
         if (matcher2.start() > num) {
            list3.add(new ItemComponent2.Entry3(string.substring(num, matcher2.start()).trim(), null));
         }

         list3.add(new ItemComponent2.Entry3(null, arg.compute(matcher2.group(1))));
      }

      if (num < string.length()) {
         list3.add(new ItemComponent2.Entry3(string.substring(num).trim(), null));
      }

      list3.removeIf(argVal -> ((ItemComponent2.Entry3)argVal).awc == null && (((ItemComponent2.Entry3)argVal).awb == null || ((ItemComponent2.Entry3)argVal).awb.isEmpty()));
      return list3;
   }

   public String formatText(ScriptComponent3.Part3 arg, ScriptComponent3.Entry3 arg2) {
      if (arg == this.avs && arg2.NBAlt().equals(this.avt)) {
         return this.avu.toString();
      } else {
         String str = arg.Nm.getOrDefault(arg2.NBAlt(), arg2.getText());
         if (arg2.NAAlt() == ScriptComponent3.Mode.NH) {
            return arg == this.avv ? "Press a key…" : formatText(str);
         } else {
            return str;
         }
      }
   }

   public static String formatText(String string) {
      String str = string.replace("key.keyboard.", "").replace("key.mouse.", "mouse ");
      str = str.replace('.', ' ');
      return str.length() <= 1 ? str.toUpperCase(Locale.ROOT) : Character.toUpperCase(str.charAt(0)) + str.substring(1);
   }

   public static boolean matches(ScriptComponent3.Mode arg) {
      return arg == ScriptComponent3.Mode.NF || arg == ScriptComponent3.Mode.NG || arg == ScriptComponent3.Mode.NI || arg == ScriptComponent3.Mode.NJ;
   }

   public double computeDouble(String string, boolean bl) {
      return Math.max(24.0, avd.computeDouble(string) + 14.0 + (bl ? 12 : 0));
   }

   public double computeDouble(String string, ScriptComponent3.Part3 arg) {
      ScriptComponent3.Entry2 entry2 = arg.get();
      double dVal = 10.0;

      for (ItemComponent2.Entry3 entry3 : computeList(string, entry2)) {
         if (entry3.awc == null) {
            dVal += avc.computeDouble(entry3.awb) + 6.0;
         } else if (entry3.awc.NAAlt() == ScriptComponent3.Mode.NJ) {
            ScriptComponent3.Entry mapEntry = ScriptComponent3.compute(arg.Nm.getOrDefault(entry3.awc.NBAlt(), entry3.awc.getText()));
            dVal += this.computeDouble(mapEntry.NqAlt(), true) + 6.0;
            if (mapEntry.getTextAlt() != null) {
               dVal += this.computeDouble(this.formatText(arg), false) + 6.0;
            }
         } else {
            dVal += this.computeDouble(this.formatText(arg, entry3.awc), matches(entry3.awc.NAAlt())) + 6.0;
         }
      }

      return Math.max(entry2.NtAlt() == ScriptComponent3.Mode2.NN ? 150.0 : 110.0, dVal - 6.0 + 10.0);
   }

   public String formatText(ScriptComponent3.Part3 arg) {
      return arg == this.avs && "value".equals(this.avt) ? this.avu.toString() : arg.Nm.getOrDefault("value", "");
   }

   public static double computeDouble(ScriptComponent3.Part3 arg) {
      ScriptComponent3.Entry2 entry2 = arg.get();
      if (entry2.NtAlt() == ScriptComponent3.Mode2.NN) {
         return 36.0;
      }

      if (entry2.NtAlt() == ScriptComponent3.Mode2.NO) {
         return 30.0;
      }

      double dVal = 30.0 + computeDouble(arg.Nn.get(0)) + 14.0;
      if (arg.Nn.size() > 1) {
         dVal += 26.0 + computeDouble(arg.Nn.get(1));
      }

      return dVal;
   }

   public static double computeDouble(List<ScriptComponent3.Part3> list) {
      double dVal = 0.0;

      for (ScriptComponent3.Part3 part3 : list) {
         dVal += computeDouble(part3);
      }

      return Math.max(24.0, dVal);
   }

   public static double computeDoubleAlt(List<ScriptComponent3.Part3> list) {
      double dVal = 0.0;

      for (ScriptComponent3.Part3 part3 : list) {
         dVal += computeDouble(part3);
      }

      return dVal;
   }

   public double computeDoubleAlt(ScriptComponent3.Part3 arg) {
      double dVal = this.computeDouble(arg.get().getTextAlt(), arg);
      if (arg.get().getTextSub() != null) {
         dVal = Math.max(dVal, this.computeDouble(arg.get().getTextSub(), arg));
      }

      return dVal;
   }

   public void apply(double d, double e, double f, double g, double h, double i, DrawData arg) {
      this.value = d;
      this.valueAlt = e;
      this.RG = f;
      this.valueNext = g;
      this.Sz = h;
      this.SA = i;
      this.avz.clear();
      this.avA.clear();
      this.avB.clear();
      this.avC.clear();
      this.avD.clear();
      this.Nx = null;
      DrawComponent9.apply(d, e, f, g, 10.0, new DrawData(0.03, 0.035, 0.045, 0.92));
      double dVal = d + 62.0 + 236.0;
      double dVal2 = f - 62.0 - 236.0;
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(dVal, e, dVal2, g);
      DrawData drawData = new DrawData(1.0, 1.0, 1.0, 0.05);
      double dVal3 = (this.avi % 24.0 + 24.0) % 24.0;
      double dVal4 = (this.avj % 24.0 + 24.0) % 24.0;

      for (double dVal5 = dVal + dVal3; dVal5 < dVal + dVal2; dVal5 += 24.0) {
         for (double dVal6 = e + dVal4; dVal6 < e + g; dVal6 += 24.0) {
            DrawComponent9.apply(dVal5, dVal6, 1.6, 1.6, 0.8, drawData);
         }
      }

      if (this.avm) {
         this.avi = this.avn + (h - this.avp);
         this.avj = this.avo + (i - this.avq);
      }

      for (ScriptComponent3.Part2 part2 : this.avh.NL) {
         double dVal7 = dVal + part2.value + this.avi;
         double dVal8 = e + part2.valueAlt + this.avj;
         boolean flag2 = part2.NR.get(0).get().NtAlt() == ScriptComponent3.Mode2.NN;
         DrawComponent9.updateAlt();
         if (!flag2) {
            DrawComponent9.apply(0.55);
         }

         if (part2.NR.get(0).get().NtAlt() != ScriptComponent3.Mode2.NN) {
            this.avB.add(new ItemComponent2.Entry7(part2.NR, 0, dVal7, dVal8, part2));
         }

         this.computeDouble(part2.NR, dVal7, dVal8, part2, true);
         DrawComponent9.updateMain();
      }

      if (this.avh.NL.isEmpty() && this.avl == null) {
         DrawData2 drawData2 = DrawData2.compute(15.0, 600);
         String str = "Drag a block from Events here to start";
         String str2 = "Then snap actions under it. Scroll or drag the background to move around.";
         DrawComponent9.computeDouble(
            drawData2, str, dVal + dVal2 / 2.0 - drawData2.computeDouble(str) / 2.0, e + g / 2.0 - 6.0, new DrawData(1.0, 1.0, 1.0, 0.55)
         );
         DrawComponent9.computeDouble(ave, str2, dVal + dVal2 / 2.0 - ave.computeDouble(str2) / 2.0, e + g / 2.0 + 16.0, new DrawData(1.0, 1.0, 1.0, 0.32));
      }

      DrawComponent9.updateMain();
      this.apply(d, e, g, arg);
      if (this.avl != null) {
         double dVal9 = h - this.aep;
         double dVal10 = i - this.aeq;
         boolean flag3 = h < dVal;
         this.avr = flag3 ? null : compute(this.avl, this.avB, dVal9, dVal10);
         if (this.avr != null) {
            DrawComponent9.apply(this.avr.awj, this.avr.awk - 2.0, Math.max(80.0, this.computeDoubleAlt(this.avl.get(0))), 4.0, 2.0, arg);
            DrawComponent9.apply(this.avr.awj - 3.0, this.avr.awk - 5.0, 10.0, 10.0, 5.0, arg);
         }

         DrawComponent9.updateAlt();
         DrawComponent9.apply(flag3 ? 0.4 : 0.88);
         DrawComponent9.apply(3.0, 4.0);
         DrawComponent9.apply(dVal9, dVal10, this.computeDoubleAlt(this.avl.get(0)), computeDoubleAlt(this.avl), 7.0, new DrawData(0.0, 0.0, 0.0, 0.3));
         DrawComponent9.apply(-3.0, -4.0);
         this.computeDouble(this.avl, dVal9, dVal10, null, false);
         DrawComponent9.updateMain();
         if (flag3) {
            DrawData2 drawData22 = DrawData2.compute(12.5, 600);
            String str3 = "Drop here to delete";
            DrawComponent9.apply(d + 8.0, e + g - 44.0, 282.0, 36.0, 9.0, new DrawData(1.0, 0.36, 0.42, 0.18));
            DrawComponent9.computeDouble(drawData22, str3, d + 149.0 - drawData22.computeDouble(str3) / 2.0, e + g - 21.0, new DrawData(1.0, 0.6, 0.64, 1.0));
         }
      }

      if (this.avw != null) {
         this.apply(arg);
      }

      if (this.avx != null) {
         this.updateAlt();
      }
   }

   public double computeDouble(List<ScriptComponent3.Part3> list, double d, double e, ScriptComponent3.Part2 arg, boolean bl) {
      double dVal = e;

      for (int num = 0; num < list.size(); num++) {
         ScriptComponent3.Part3 part3 = (ScriptComponent3.Part3)list.get(num);
         double dVal2 = computeDouble(part3);
         this.apply(part3, d, dVal, bl);
         if (bl) {
            this.avz.add(new ItemComponent2.Entry5(part3, list, num, new ItemComponent2.Entry(d, dVal, this.computeDoubleAlt(part3), dVal2), arg));
            if (num > 0 || arg == null) {
               this.avB.add(new ItemComponent2.Entry7(list, num, d, dVal, arg));
            }
         }

         if (bl && part3.get().NtAlt() == ScriptComponent3.Mode2.NP) {
            double dVal3 = dVal + 30.0;
            this.avB.add(new ItemComponent2.Entry7(part3.Nn.get(0), 0, d + 16.0, dVal3, null));
            double dVal4 = this.computeDouble(part3.Nn.get(0), d + 16.0, dVal3, null, true);
            if (part3.Nn.size() > 1) {
               double dVal5 = dVal3 + Math.max(24.0, dVal4) + 26.0;
               this.avB.add(new ItemComponent2.Entry7(part3.Nn.get(1), 0, d + 16.0, dVal5, null));
               this.computeDouble(part3.Nn.get(1), d + 16.0, dVal5, null, true);
            }
         } else if (!bl && part3.get().NtAlt() == ScriptComponent3.Mode2.NP) {
            double dVal6 = dVal + 30.0;
            double dVal7 = this.computeDouble(part3.Nn.get(0), d + 16.0, dVal6, null, false);
            if (part3.Nn.size() > 1) {
               this.computeDouble(part3.Nn.get(1), d + 16.0, dVal6 + Math.max(24.0, dVal7) + 26.0, null, false);
            }
         }

         dVal += dVal2;
      }

      if (bl) {
         this.avB.add(new ItemComponent2.Entry7(list, list.size(), d, dVal, arg));
      }

      return dVal - e;
   }

   public void apply(ScriptComponent3.Part3 arg, double d, double e, boolean bl) {
      ScriptComponent3.Entry2 entry2 = arg.get();
      DrawData drawData = compute(entry2.getTextMain());
      DrawData drawData2 = drawData.compute(new DrawData(0.0, 0.0, 0.0, 1.0), 0.65);
      double dVal = this.computeDoubleAlt(arg);
      double dVal2 = computeDouble(arg);
      boolean flag2 = bl
         && this.avl == null
         && this.avw == null
         && this.avx == null
         && this.Sz >= d
         && this.Sz < d + dVal
         && this.SA >= e
         && this.SA < e + (entry2.NtAlt() == ScriptComponent3.Mode2.NP ? 30.0 : dVal2);
      DrawData drawData3 = flag2 ? drawData.compute(DrawData.asL, 0.92) : drawData;
      if (entry2.NtAlt() == ScriptComponent3.Mode2.NP) {
         double dVal3 = computeDouble(arg.Nn.get(0));
         DrawComponent9.apply(d, e, dVal, 30.0, 7.0, drawData3);
         DrawComponent9.apply(d, e + 30.0 - 4.0, 16.0, dVal2 - 30.0 + 4.0 - 14.0 + 4.0, 0.0, drawData3);
         double dVal4 = e + 30.0 + dVal3;
         if (arg.Nn.size() > 1) {
            DrawComponent9.apply(d, dVal4, dVal, 26.0, 5.0, drawData3);
            DrawComponent9.computeDouble(avc, entry2.getTextSub(), d + 10.0, dVal4 + avc.computeDoubleAlt(26.0), DrawData.asL);
            dVal4 += 26.0 + computeDouble(arg.Nn.get(1));
         }

         DrawComponent9.apply(d, dVal4, Math.min(dVal, 90.0), 14.0, 6.0, drawData3);
         DrawComponent9.apply(d, dVal4 - 1.0, 16.0, 4.0, 0.0, drawData3);
         DrawComponent9.apply(d, e, dVal, 30.0, 7.0, 1.0, drawData2.computeAlt(0.6));
      } else {
         double dVal5 = entry2.NtAlt() == ScriptComponent3.Mode2.NN ? 6.0 : 0.0;
         DrawComponent9.apply(d, e, dVal, dVal2, entry2.NtAlt() == ScriptComponent3.Mode2.NN ? 10.0 : 7.0, drawData3);
         if (dVal5 > 0.0) {
            DrawComponent9.apply(d + 10.0, e + 3.0, 26.0, 3.0, 1.5, new DrawData(1.0, 1.0, 1.0, 0.35));
         }

         DrawComponent9.apply(d, e, dVal, dVal2, entry2.NtAlt() == ScriptComponent3.Mode2.NN ? 10.0 : 7.0, 1.0, drawData2.computeAlt(0.6));
      }

      this.apply(entry2.getTextAlt(), arg, d, e + (entry2.NtAlt() == ScriptComponent3.Mode2.NN ? 6 : 0), bl, drawData);
   }

   public void apply(String string, ScriptComponent3.Part3 arg, double d, double e, boolean bl, DrawData arg2) {
      double dVal = d + 10.0;
      double dVal2 = e + 5.0;
      DrawData drawData = arg2.compute(new DrawData(0.0, 0.0, 0.0, 1.0), 0.55).computeAlt(0.75);

      for (ItemComponent2.Entry3 entry3 : computeList(string, arg.get())) {
         if (entry3.awc == null) {
            DrawComponent9.computeDouble(avc, entry3.awb, dVal, e + avc.computeDoubleAlt(30.0), DrawData.asL);
            dVal += avc.computeDouble(entry3.awb) + 6.0;
         } else {
            ScriptComponent3.Entry3 entry32 = entry3.awc;
            if (entry32.NAAlt() == ScriptComponent3.Mode.NJ) {
               ScriptComponent3.Entry mapEntry = ScriptComponent3.compute(arg.Nm.getOrDefault(entry32.NBAlt(), entry32.getText()));
               dVal += this.computeDouble(arg, entry32.NBAlt(), mapEntry.NqAlt(), true, dVal, dVal2, bl, drawData) + 6.0;
               if (mapEntry.getTextAlt() != null) {
                  dVal += this.computeDouble(arg, "value", this.formatText(arg), false, dVal, dVal2, bl, drawData) + 6.0;
               }
            } else {
               dVal += this.computeDouble(arg, entry32.NBAlt(), this.formatText(arg, entry32), matches(entry32.NAAlt()), dVal, dVal2, bl, drawData) + 6.0;
            }
         }
      }
   }

   public double computeDouble(ScriptComponent3.Part3 arg, String string, String string2, boolean bl, double d, double e, boolean bl2, DrawData arg2) {
      double dVal = this.computeDouble(string2, bl);
      boolean flag2 = arg == this.avs && string.equals(this.avt) || arg == this.avv && string.equals("key");
      boolean flag3 = bl2 && this.Sz >= d && this.Sz < d + dVal && this.SA >= e && this.SA < e + 20.0 && this.avl == null && this.avw == null;
      DrawComponent9.apply(d, e, dVal, 20.0, 10.0, flag2 ? new DrawData(1.0, 1.0, 1.0, 0.95) : (flag3 ? arg2.compute(DrawData.asL, 0.85) : arg2));
      DrawData drawData = flag2 ? new DrawData(0.08, 0.08, 0.1, 1.0) : DrawData.asL;
      DrawComponent9.computeDouble(avd, string2, d + 7.0, e + avd.computeDoubleAlt(20.0), drawData);
      if (flag2 && arg == this.avs && System.nanoTime() / 530000000L % 2L == 0L) {
         DrawComponent9.apply(d + 7.0 + avd.computeDouble(string2) + 1.0, e + 4.0, 1.4, 12.0, 0.7, drawData);
      }

      if (bl) {
         DrawComponent9.apply(avf, d + dVal - 16.0, e + 10.0 - 5.0, 10.0, 24.0, 2.6, drawData.computeAlt(0.8));
      }

      if (bl2) {
         this.avA.add(new ItemComponent2.Entry4(arg, string, new ItemComponent2.Entry(d, e, dVal, 20.0)));
      }

      return dVal;
   }

   public void apply(double d, double e, double f, DrawData arg) {
      DrawComponent9.apply(d, e, 62.0, f, 10.0, new DrawData(1.0, 1.0, 1.0, 0.025));
      DrawData2 drawData2 = DrawData2.compute(10.0, 600);
      double dVal = e + 12.0;

      for (String str : ScriptComponent3.Nh) {
         boolean flag2 = str.equals(this.Ns);
         boolean flag3 = this.Sz >= d && this.Sz < d + 62.0 && this.SA >= dVal && this.SA < dVal + 50.0;
         DrawData drawData = compute(str);
         if (flag2) {
            DrawComponent9.apply(d + 6.0, dVal, 50.0, 50.0, 9.0, new DrawData(1.0, 1.0, 1.0, 0.07));
         }

         DrawComponent9.apply(d + 31.0, dVal + 17.0, !flag2 && !flag3 ? 9.0 : 10.0, drawData);
         if (flag2) {
            DrawComponent9.apply(d + 31.0, dVal + 17.0, 13.0, 1.5, drawData.computeAlt(0.6));
         }

         String str2 = str.equals("Variables") ? "Vars" : (str.equals("Movement") ? "Move" : str);
         DrawComponent9.computeDouble(
            drawData2, str2, d + 31.0 - drawData2.computeDouble(str2) / 2.0, dVal + 42.0, flag2 ? DrawData.asL : new DrawData(1.0, 1.0, 1.0, 0.55)
         );
         this.avD.add(new Object[]{new ItemComponent2.Entry(d, dVal, 62.0, 50.0), str});
         dVal += 56.0;
      }

      double dVal2 = d + 62.0 + 12.0;
      double dVal3 = e + 12.0;
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(d + 62.0, e, 236.0, f);
      DrawData2 drawData22 = DrawData2.compute(13.0, 700);
      DrawComponent9.computeDouble(drawData22, this.Ns, dVal2, dVal3 + 12.0 - this.avk, compute(this.Ns).compute(DrawData.asL, 0.65));
      double dVal4 = dVal3 + 26.0 - this.avk;

      for (ScriptComponent3.Entry2 entry2 : ScriptComponent3.Nj) {
         if (entry2.getTextMain().equals(this.Ns)) {
            ScriptComponent3.Part3 part3 = new ScriptComponent3.Part3(entry2);
            double dVal5 = computeDouble(part3);
            double dVal6 = this.computeDoubleAlt(part3);
            boolean flag4 = this.avl == null
               && this.Sz >= dVal2
               && this.Sz < dVal2 + dVal6
               && this.SA >= dVal4
               && this.SA < dVal4 + dVal5
               && this.SA > e
               && this.SA < e + f;
            if (flag4 && !entry2.getText().isEmpty()) {
               this.Nx = entry2.getText();
            }

            DrawComponent9.updateAlt();
            if (flag4) {
               DrawComponent9.apply(2.0, 0.0);
            }

            this.apply(part3, dVal2, dVal4, false);
            DrawComponent9.updateMain();
            this.avC.add(new Object[]{new ItemComponent2.Entry(dVal2, dVal4, Math.min(dVal6, 222.0), dVal5), entry2});
            dVal4 += dVal5 + 10.0;
         }
      }

      double dVal7 = dVal4 + this.avk - dVal3;
      this.avk = Math.max(0.0, Math.min(this.avk, dVal7 - f + 70.0));
      DrawComponent9.updateMain();
      if (this.Nx != null && this.avl == null) {
         double dVal8 = 48.0;
         DrawComponent9.apply(d + 62.0 + 6.0, e + f - dVal8 - 6.0, 224.0, dVal8, 9.0, new DrawData(0.08, 0.09, 0.11, 0.97));
         DrawComponent9.apply(d + 62.0 + 6.0, e + f - dVal8 - 6.0, 224.0, dVal8, 9.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.08));
         apply(this.Nx, d + 62.0 + 16.0, e + f - dVal8 + 10.0, 204.0, new DrawData(1.0, 1.0, 1.0, 0.75));
      }
   }

   public static void apply(String string, double d, double e, double f, DrawData arg) {
      StringBuilder sb = new StringBuilder();

      for (String str : string.split(" ")) {
         if (sb.length() > 0 && ave.computeDouble(sb + " " + str) > f) {
            DrawComponent9.computeDouble(ave, sb.toString(), d, e, arg);
            e += 14.0;
            sb.setLength(0);
         }

         if (sb.length() > 0) {
            sb.append(' ');
         }

         sb.append(str);
      }

      if (sb.length() > 0) {
         DrawComponent9.computeDouble(ave, sb.toString(), d, e, arg);
      }
   }

   public void apply(DrawData arg) {
      ItemComponent2.Entry2 entry2 = this.avw;
      String str = entry2.avR.toString().toLowerCase(Locale.ROOT);
      ArrayList list3 = new ArrayList();

      for (String str2 : entry2.avN) {
         if (str2.toLowerCase(Locale.ROOT).contains(str)) {
            list3.add(str2);
         }
      }

      double dVal = 24.0;
      double dVal2 = Math.min(260.0, list3.size() * dVal + (entry2.avN.size() > 8 ? 30 : 0) + 8.0);
      double dVal3 = entry2.avO;
      double dVal4 = entry2.avP + 20.0 + 4.0;
      if (dVal4 + dVal2 > this.valueAlt + this.valueNext) {
         dVal4 = entry2.avP - dVal2 - 4.0;
      }

      DrawComponent9.updateAlt();
      DrawComponent9.apply(2.0, 4.0);
      DrawComponent9.apply(dVal3, dVal4, entry2.avQ, dVal2, 10.0, new DrawData(0.0, 0.0, 0.0, 0.35));
      DrawComponent9.updateMain();
      DrawComponent9.apply(dVal3, dVal4, entry2.avQ, dVal2, 10.0, new DrawData(0.08, 0.09, 0.11, 0.98));
      DrawComponent9.apply(dVal3, dVal4, entry2.avQ, dVal2, 10.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.1));
      double dVal5 = dVal4 + 4.0;
      if (entry2.avN.size() > 8) {
         String str3 = entry2.avR.length() == 0 ? "Type to filter" : entry2.avR.toString();
         DrawComponent9.computeDouble(
            avd, str3, dVal3 + 12.0, dVal5 + avd.computeDoubleAlt(24.0), new DrawData(1.0, 1.0, 1.0, entry2.avR.length() == 0 ? 0.35 : 0.9)
         );
         DrawComponent9.apply(dVal3 + 8.0, dVal5 + 25.0, entry2.avQ - 16.0, 1.0, 0.0, new DrawData(1.0, 1.0, 1.0, 0.08));
         dVal5 += 30.0;
      }

      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(dVal3, dVal5, entry2.avQ, dVal4 + dVal2 - dVal5 - 4.0);
      double dVal6 = Math.max(0.0, list3.size() * dVal - (dVal4 + dVal2 - dVal5 - 4.0));
      entry2.avS[0] = Math.max(0.0, Math.min(entry2.avS[0], dVal6));
      String str4 = entry2.avL.Nm.getOrDefault(entry2.avM, "");

      for (int num = 0; num < list3.size(); num++) {
         String str5 = (String)list3.get(num);
         double dVal7 = dVal5 + num * dVal - entry2.avS[0];
         boolean flag2 = this.Sz >= dVal3 && this.Sz < dVal3 + entry2.avQ && this.SA >= dVal7 && this.SA < dVal7 + dVal && this.SA >= dVal5;
         if (flag2) {
            DrawComponent9.apply(dVal3 + 4.0, dVal7, entry2.avQ - 8.0, dVal, 6.0, new DrawData(1.0, 1.0, 1.0, 0.08));
         }

         if (str5.equals(str4)) {
            DrawComponent9.apply(dVal3 + 8.0, dVal7 + 8.0, 4.0, 8.0, 2.0, arg);
         }

         DrawComponent9.computeDouble(
            avd, str5, dVal3 + 18.0, dVal7 + avd.computeDoubleAlt(dVal), str5.equals(str4) ? arg.compute(DrawData.asL, 0.7) : DrawData.asL
         );
      }

      DrawComponent9.updateMain();
   }

   public void updateAlt() {
      double dVal = 120.0;
      double dVal2 = avE.size() * 26 + 8;
      DrawComponent9.apply(this.avx.avZ, this.avx.awa, dVal, dVal2, 9.0, new DrawData(0.08, 0.09, 0.11, 0.98));
      DrawComponent9.apply(this.avx.avZ, this.avx.awa, dVal, dVal2, 9.0, 1.0, new DrawData(1.0, 1.0, 1.0, 0.1));

      for (int num = 0; num < avE.size(); num++) {
         double dVal3 = this.avx.awa + 4.0 + num * 26;
         boolean flag2 = this.Sz >= this.avx.avZ && this.Sz < this.avx.avZ + dVal && this.SA >= dVal3 && this.SA < dVal3 + 26.0;
         if (flag2) {
            DrawComponent9.apply(this.avx.avZ + 4.0, dVal3, dVal - 8.0, 26.0, 6.0, new DrawData(1.0, 1.0, 1.0, 0.08));
         }

         DrawComponent9.computeDouble(
            avd, avE.get(num), this.avx.avZ + 14.0, dVal3 + avd.computeDoubleAlt(26.0), num == 1 ? new DrawData(1.0, 0.55, 0.6, 1.0) : DrawData.asL
         );
      }
   }

   public static ItemComponent2.Entry7 compute(List<ScriptComponent3.Part3> list, List<ItemComponent2.Entry7> list2, double d, double e) {
      boolean flag2 = ((ScriptComponent3.Part3)list.get(0)).get().NtAlt() == ScriptComponent3.Mode2.NN;
      ItemComponent2.Entry7 entry7 = null;
      double dVal = 1.0E9;

      for (ItemComponent2.Entry7 entry72 : list2) {
         boolean flag3 = entry72.awl != null && entry72.awi == 0;
         if ((!flag2 || flag3)
            && (flag2 || entry72.awi != 0 || entry72.awh.isEmpty() || entry72.awh.get(0).get().NtAlt() != ScriptComponent3.Mode2.NN)
            && (!flag2 || entry72.awh.get(0).get().NtAlt() != ScriptComponent3.Mode2.NN)) {
            double dVal2 = flag3 ? entry72.awk - computeDoubleAlt(list) : entry72.awk;
            double dVal3 = Math.abs(d - entry72.awj);
            double dVal4 = Math.abs(e - dVal2);
            if (!(dVal3 > 50.0) && !(dVal4 > 24.0)) {
               double dVal5 = dVal3 + dVal4 * 1.5;
               if (dVal5 < dVal) {
                  dVal = dVal5;
                  entry7 = flag3 ? new ItemComponent2.Entry7(entry72.awh, 0, entry72.awj, entry72.awk, entry72.awl) : entry72;
               }
            }
         }
      }

      return entry7;
   }

   public void apply(List<ScriptComponent3.Part3> list, double d, double e) {
      this.avl = list;
      this.aep = this.Sz - d;
      this.aeq = this.SA - e;
   }

   public void updateAux() {
      List list3 = this.avl;
      this.avl = null;
      double dVal = this.value + 62.0 + 236.0;
      if (this.Sz < dVal) {
         this.update();
      } else {
         double dVal2 = this.Sz - this.aep;
         double dVal3 = this.SA - this.aeq;
         apply(this.avh, list3, compute(list3, this.avB, dVal2, dVal3), dVal2 - dVal - this.avi, dVal3 - this.valueAlt - this.avj);
         this.update();
      }
   }

   public static void apply(ScriptComponent3.Part arg, List<ScriptComponent3.Part3> list, ItemComponent2.Entry7 arg2, double d, double e) {
      if (arg2 != null) {
         arg2.awh.addAll(arg2.awi, list);
         if (arg2.awl != null && arg2.awi == 0) {
            arg2.awl.value = d;
            arg2.awl.valueAlt = e;
         }
      } else {
         ScriptComponent3.Part2 part2 = new ScriptComponent3.Part2();
         part2.value = d;
         part2.valueAlt = e;
         part2.NR.addAll(list);
         arg.NL.add(part2);
      }

      arg.NL.removeIf(argVal -> argVal.NR.isEmpty());
   }

   public boolean matches(double d, double e, int i) {
      this.Sz = d;
      this.SA = e;
      if (!(d < this.value) && !(d >= this.value + this.RG) && !(e < this.valueAlt) && !(e >= this.valueAlt + this.valueNext)) {
         if (this.avx == null) {
            if (this.avw != null) {
               this.updateSub();
               return true;
            }

            this.updateNext();
            this.avv = null;

            for (Object[] objArr : this.avD) {
               if (((ItemComponent2.Entry)objArr[0]).matches(d, e)) {
                  this.Ns = (String)objArr[1];
                  this.avk = 0.0;
                  return true;
               }
            }

            for (Object[] objArr2 : this.avC) {
               if (((ItemComponent2.Entry)objArr2[0]).matches(d, e) && e > this.valueAlt && e < this.valueAlt + this.valueNext) {
                  ItemComponent2.Entry mapEntry = (ItemComponent2.Entry)objArr2[0];
                  ArrayList list3 = new ArrayList();
                  list3.add(new ScriptComponent3.Part3((ScriptComponent3.Entry2)objArr2[1]));
                  this.updateCore();
                  this.apply(list3, mapEntry.awd, mapEntry.awe);
                  return true;
               }
            }

            if (d < this.value + 62.0 + 236.0) {
               return true;
            }

            for (int num = this.avA.size() - 1; num >= 0; num--) {
               ItemComponent2.Entry4 entry4 = this.avA.get(num);
               if (entry4.avV.matches(d, e) && i == 0) {
                  this.apply(entry4);
                  return true;
               }
            }

            for (int num2 = this.avz.size() - 1; num2 >= 0; num2--) {
               ItemComponent2.Entry5 entry5 = this.avz.get(num2);
               ItemComponent2.Entry mapEntry2 = entry5.avJ;
               if (mapEntry2.matches(d, e) && !this.matches(entry5.avG, mapEntry2)) {
                  if (i == 1) {
                     this.avx = new ItemComponent2.Entry6(entry5.avG, entry5.avH, entry5.avI, d, e);
                     return true;
                  }

                  this.updateCore();
                  ArrayList list4 = new ArrayList<>(entry5.avH.subList(entry5.avI, entry5.avH.size()));
                  entry5.avH.subList(entry5.avI, entry5.avH.size()).clear();
                  this.apply(list4, mapEntry2.awd, mapEntry2.awe);
                  this.avh.NL.removeIf(arg -> arg.NR.isEmpty());
                  return true;
               }
            }

            if (i == 0) {
               this.avm = true;
               this.avn = this.avi;
               this.avo = this.avj;
               this.avp = d;
               this.avq = e;
            }

            return true;
         } else {
            ItemComponent2.Entry6 entry6 = this.avx;
            this.avx = null;
            double dVal = 120.0;
            int num3 = (int)Math.floor((e - entry6.awa - 4.0) / 26.0);
            if (d >= entry6.avZ && d < entry6.avZ + dVal && num3 >= 0 && num3 < avE.size()) {
               this.updateCore();
               if (num3 != 0) {
                  entry6.avX.remove(entry6.avY);
                  this.avh.NL.removeIf(arg -> arg.NR.isEmpty());
               } else if (entry6.avY == 0 && entry6.avX.size() > 0 && this.compute(entry6.avX) != null) {
                  ScriptComponent3.Part2 part2 = this.compute(entry6.avX);
                  ScriptComponent3.Part2 part22 = new ScriptComponent3.Part2();
                  part22.value = part2.value + 24.0;
                  part22.valueAlt = part2.valueAlt + 24.0;

                  for (ScriptComponent3.Part3 part3 : part2.NR) {
                     part22.NR.add(part3.getAlt());
                  }

                  this.avh.NL.add(part22);
               } else {
                  entry6.avX.add(entry6.avY + 1, entry6.avW.getAlt());
               }

               this.update();
            }

            return true;
         }
      } else {
         this.updateExtra();
         return false;
      }
   }

   public boolean matches(ScriptComponent3.Part3 arg, ItemComponent2.Entry arg2) {
      return arg.get().NtAlt() != ScriptComponent3.Mode2.NP
         ? false
         : this.Sz > arg2.awd + 16.0 && this.SA > arg2.awe + 30.0 && this.SA < arg2.awe + arg2.awg - 14.0;
   }

   public ScriptComponent3.Part2 compute(List<ScriptComponent3.Part3> list) {
      for (ScriptComponent3.Part2 part2 : this.avh.NL) {
         if (part2.NR == list) {
            return part2;
         }
      }

      return null;
   }

   public void updateMain() {
      this.avm = false;
      if (this.avl != null) {
         this.updateAux();
      }
   }

   public void apply(double d, boolean bl) {
      if (this.avw != null) {
         this.avw.avS[0] = this.avw.avS[0] - d * 30.0;
      } else {
         if (this.Sz < this.value + 62.0 + 236.0) {
            this.avk -= d * 30.0;
         } else if (bl) {
            this.avi += d * 40.0;
         } else {
            this.avj += d * 40.0;
         }
      }
   }

   public void apply(ItemComponent2.Entry4 arg) {
      ScriptComponent3.Part3 part3 = arg.avT;
      ScriptComponent3.Entry2 entry2 = part3.get();
      ScriptComponent3.Entry3 entry3 = entry2.compute(arg.avU);
      ScriptComponent3.Mode mode = entry3 == null ? ScriptComponent3.Mode.ND : entry3.NAAlt();
      switch (mode) {
         case NH:
            this.avv = part3;
            break;
         case NF:
         case NG:
         case NI:
         case NJ:
            ArrayList list3 = new ArrayList();
            if (mode != ScriptComponent3.Mode.NF) {
               if (mode == ScriptComponent3.Mode.NG) {
                  list3.addAll(avg);
               } else if (mode == ScriptComponent3.Mode.NJ) {
                  for (ScriptComponent3.Entry mapEntry : ScriptComponent3.Ni) {
                     list3.add(mapEntry.NqAlt());
                  }
               } else {
                  list3.addAll(entry3.NCAlt());
               }
            } else {
               for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
                  list3.add(registryComponent4.getTextNext());
               }

               list3.sort(String.CASE_INSENSITIVE_ORDER);
            }

            double dVal = 150.0;

            for (String str : (Iterable<String>)list3) {
               dVal = Math.max(dVal, avd.computeDouble(str) + 40.0);
            }

            this.avw = new ItemComponent2.Entry2(part3, arg.avU, list3, arg.avV.awd, arg.avV.awe, Math.min(260.0, dVal), new StringBuilder(), new double[1]);
            break;
         default:
            this.avs = part3;
            this.avt = arg.avU;
            this.avu.setLength(0);
            this.avu.append(part3.Nm.getOrDefault(arg.avU, ""));
      }
   }

   public void updateSub() {
      ItemComponent2.Entry2 entry2 = this.avw;
      this.avw = null;
      String str = entry2.avR.toString().toLowerCase(Locale.ROOT);
      ArrayList list3 = new ArrayList();

      for (String str2 : entry2.avN) {
         if (str2.toLowerCase(Locale.ROOT).contains(str)) {
            list3.add(str2);
         }
      }

      double dVal = 24.0;
      double dVal2 = Math.min(260.0, list3.size() * dVal + (entry2.avN.size() > 8 ? 30 : 0) + 8.0);
      double dVal3 = entry2.avP + 20.0 + 4.0;
      if (dVal3 + dVal2 > this.valueAlt + this.valueNext) {
         dVal3 = entry2.avP - dVal2 - 4.0;
      }

      double dVal4 = dVal3 + 4.0 + (entry2.avN.size() > 8 ? 30 : 0);
      if (!(this.Sz < entry2.avO) && !(this.Sz >= entry2.avO + entry2.avQ) && !(this.SA < dVal4) && !(this.SA >= dVal3 + dVal2)) {
         int num = (int)Math.floor((this.SA - dVal4 + entry2.avS[0]) / dVal);
         if (num >= 0 && num < list3.size()) {
            this.apply(entry2.avL, entry2.avM, (String)list3.get(num));
         }
      }
   }

   public void apply(ScriptComponent3.Part3 arg, String string, String string2) {
      this.updateCore();
      ScriptComponent3.Entry3 entry3 = arg.get().compute(string);
      if (entry3 != null && entry3.NAAlt() == ScriptComponent3.Mode.NJ) {
         ScriptComponent3.Entry mapEntry = ScriptComponent3.compute(arg.Nm.getOrDefault(string, entry3.getText()));
         ScriptComponent3.Entry mapEntry2 = ScriptComponent3.compute(string2);
         String str = arg.Nm.getOrDefault("value", "");
         if (mapEntry2 != mapEntry && (str.isEmpty() || str.equals(mapEntry.getTextAlt()))) {
            arg.Nm.put("value", mapEntry2.getTextAlt() == null ? "" : mapEntry2.getTextAlt());
         }
      }

      arg.Nm.put(string, string2);
      this.update();
   }

   public void updateNext() {
      if (this.avs != null) {
         ScriptComponent3.Part3 part3 = this.avs;
         String str = this.avt;
         this.avs = null;
         if (!this.avu.toString().equals(part3.Nm.getOrDefault(str, ""))) {
            this.apply(part3, str, this.avu.toString());
         }
      }
   }

   public boolean matches(int i, boolean bl) {
      if (this.avv != null) {
         if (i != 256) {
            this.apply(this.avv, "key", GlComponent3.getType().createFromCode(GlComponent3.computeIntSub(i)).getTranslationKey());
         }

         this.avv = null;
         return true;
      } else if (this.avw != null) {
         if (i == 256) {
            this.avw = null;
         } else if (i == 259 && this.avw.avR.length() > 0) {
            this.avw.avR.setLength(this.avw.avR.length() - 1);
         } else if (i == 257 || i == 335) {
            String str = this.avw.avR.toString().toLowerCase(Locale.ROOT);

            for (String str2 : this.avw.avN) {
               if (str2.toLowerCase(Locale.ROOT).contains(str)) {
                  this.apply(this.avw.avL, this.avw.avM, str2);
                  break;
               }
            }

            this.avw = null;
         }

         return true;
      } else if (this.avs == null) {
         if (this.avx != null && i == 256) {
            this.avx = null;
            return true;
         } else if (bl && i == 90 && !this.avy.isEmpty()) {
            this.avh = ScriptComponent3.Part.compute(this.avy.remove(this.avy.size() - 1));
            this.update();
            return true;
         } else {
            return false;
         }
      } else {
         if (i == 259 && this.avu.length() > 0) {
            this.avu.setLength(this.avu.length() - 1);
         } else if (i == 257 || i == 335 || i == 258) {
            this.updateNext();
         } else if (i == 256) {
            this.avs = null;
         } else if (bl && i == 86) {
            this.avu.append(MinecraftClient.getInstance().keyboard.getClipboard().replace("\n", " "));
         }

         return true;
      }
   }

   public boolean matches(String string) {
      if (this.avw != null) {
         if (this.avw.avN.size() > 8) {
            this.avw.avR.append(string);
         }

         return true;
      } else if (this.avs != null) {
         if (this.avu.length() < 200) {
            this.avu.append(string);
         }

         return true;
      } else {
         return this.avv != null;
      }
   }

   public record Entry(double awd, double awe, double awf, double awg) {

      public boolean matches(double d, double e) {
         return d >= this.awd && d < this.awd + this.awf && e >= this.awe && e < this.awe + this.awg;
      }

      public double awgAlt() {
         return this.awd;
      }

      public double getDouble() {
         return this.awe;
      }

      public double getDoubleNext() {
         return this.awf;
      }

      public double getDoubleAlt() {
         return this.awg;
      }
   }

   public record Entry2(ScriptComponent3.Part3 avL, String avM, List<String> avN, double avO, double avP, double avQ, StringBuilder avR, double[] avS) {

      public ScriptComponent3.Part3 avLAlt() {
         return this.avL;
      }

      public String avMAlt() {
         return this.avM;
      }

      public List<String> avNAlt() {
         return this.avN;
      }

      public double avQAlt() {
         return this.avO;
      }

      public double getDoubleAlt() {
         return this.avP;
      }

      public double getDouble() {
         return this.avQ;
      }

      public StringBuilder avRAlt() {
         return this.avR;
      }

      public double[] avSAlt() {
         return this.avS;
      }
   }

   public record Entry3(String awb, ScriptComponent3.Entry3 awc) {

      public String awbAlt() {
         return this.awb;
      }

      public ScriptComponent3.Entry3 awcAlt() {
         return this.awc;
      }
   }

   public record Entry4(ScriptComponent3.Part3 avT, String avU, ItemComponent2.Entry avV) {

      public ScriptComponent3.Part3 avTAlt() {
         return this.avT;
      }

      public String avUAlt() {
         return this.avU;
      }

      public ItemComponent2.Entry avVAlt() {
         return this.avV;
      }
   }

   public record Entry5(ScriptComponent3.Part3 avG, List<ScriptComponent3.Part3> avH, int avI, ItemComponent2.Entry avJ, ScriptComponent3.Part2 avK) {

      public ScriptComponent3.Part3 avGAlt() {
         return this.avG;
      }

      public List<ScriptComponent3.Part3> avHAlt() {
         return this.avH;
      }

      public int avIAlt() {
         return this.avI;
      }

      public ItemComponent2.Entry avJAlt() {
         return this.avJ;
      }

      public ScriptComponent3.Part2 avKAlt() {
         return this.avK;
      }
   }

   public record Entry6(ScriptComponent3.Part3 avW, List<ScriptComponent3.Part3> avX, int avY, double avZ, double awa) {

      public ScriptComponent3.Part3 avWAlt() {
         return this.avW;
      }

      public List<ScriptComponent3.Part3> avXAlt() {
         return this.avX;
      }

      public int avYAlt() {
         return this.avY;
      }

      public double awaAlt() {
         return this.avZ;
      }

      public double getDouble() {
         return this.awa;
      }
   }

   public record Entry7(List<ScriptComponent3.Part3> awh, int awi, double awj, double awk, ScriptComponent3.Part2 awl) {

      public List<ScriptComponent3.Part3> awhAlt() {
         return this.awh;
      }

      public int awiAlt() {
         return this.awi;
      }

      public double awkAlt() {
         return this.awj;
      }

      public double getDouble() {
         return this.awk;
      }

      public ScriptComponent3.Part2 awlAlt() {
         return this.awl;
      }
   }
}
