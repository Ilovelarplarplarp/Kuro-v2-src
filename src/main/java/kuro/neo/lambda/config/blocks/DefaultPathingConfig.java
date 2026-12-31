package kuro.neo.lambda.config.blocks;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.ArrivalMode;
import org.jetbrains.annotations.NotNull;

public final class DefaultPathingConfig implements PathingConfig {
   @NotNull
   public static final DefaultPathingConfig REF = new DefaultPathingConfig();
   public static boolean flag = true;
   public static boolean flagAlt = true;
   public static boolean flagNext = true;
   public static boolean flagMain = true;
   public static boolean flagSub = true;
   public static double value = 10.0;
   public static boolean flagExtra;
   public static int count = 5;
   public static boolean flagCore = true;
   public static boolean flagAux = true;
   public static int countAlt = 8;
   public static boolean flag_8;
   public static boolean flag_9;
   public static boolean flag_10 = true;
   public static boolean flag_11 = true;
   public static boolean flag_12 = true;
   public static boolean flag_13;
   public static boolean flag_14 = true;
   public static boolean flag_15;
   public static double valueAlt;
   public static double valueNext = 0.2;
   public static boolean flag_16 = true;
   public static double valueMain = 1.6;
   @NotNull
   public static ArrivalMode ref = ArrivalMode.REFAlt;
   public static double valueSub = 10.0;
   public static int countNext = 20;
   public static int countMain = 20;
   public static int countSub = 1000000;
   public static int countExtra = 120000;
   public static int countCore = 200;
   public static int countAux = 4;
   public static int count_8 = 8;
   public static boolean flag_17 = true;
   public static int count_9 = 8;
   public static boolean flag_18;
   public static boolean flag_19;
   public static boolean flag_20 = true;

   @Override
   public boolean checkCore() {
      return flag;
   }

   public void apply_10(boolean bl) {
      flag = bl;
   }

   @Override
   public boolean check_12() {
      return flagAlt;
   }

   public void applyExtra(boolean bl) {
      flagAlt = bl;
   }

   @Override
   public boolean check_20() {
      return flagNext;
   }

   public void apply_12(boolean bl) {
      flagNext = bl;
   }

   @Override
   public boolean checkExtra() {
      return flagMain;
   }

   public void apply_15(boolean bl) {
      flagMain = bl;
   }

   @Override
   public boolean check_14() {
      return flagSub;
   }

   public void apply_13(boolean bl) {
      flagSub = bl;
   }

   @Override
   public double getDoubleSub() {
      return value;
   }

   public void applyMain(double d) {
      value = d;
   }

   @Override
   public boolean check_13() {
      return flagExtra;
   }

   public void apply(boolean bl) {
      flagExtra = bl;
   }

   @Override
   public int getIntNext() {
      return count;
   }

   public void applyCore(int i) {
      count = i;
   }

   @Override
   public boolean checkAlt() {
      return flagCore;
   }

   public void apply_11(boolean bl) {
      flagCore = bl;
   }

   @Override
   public boolean checkNext() {
      return flagAux;
   }

   public void apply_19(boolean bl) {
      flagAux = bl;
   }

   @Override
   public int getIntMain() {
      return countAlt;
   }

   public void applyEx(int i) {
      countAlt = i;
   }

   @Override
   public boolean checkEx() {
      return flag_8;
   }

   public void applyAux(boolean bl) {
      flag_8 = bl;
   }

   @Override
   public boolean check() {
      return flag_9;
   }

   public void apply_18(boolean bl) {
      flag_9 = bl;
   }

   @Override
   public boolean check_16() {
      return flag_10;
   }

   public void applyExt(boolean bl) {
      flag_10 = bl;
   }

   @Override
   public boolean check_15() {
      return flag_11;
   }

   public void apply_17(boolean bl) {
      flag_11 = bl;
   }

   @Override
   public boolean check_18() {
      return flag_12;
   }

   public void applyEx(boolean bl) {
      flag_12 = bl;
   }

   @Override
   public boolean check_10() {
      return flag_13;
   }

   public void applyMain(boolean bl) {
      flag_13 = bl;
   }

   @Override
   public boolean checkSub() {
      return flag_14;
   }

   public void applyNext(boolean bl) {
      flag_14 = bl;
   }

   @Override
   public boolean checkAux() {
      return flag_15;
   }

   public void applyCore(boolean bl) {
      flag_15 = bl;
   }

   @Override
   public double getDoubleNext() {
      return valueAlt;
   }

   public void applyAlt(double d) {
      valueAlt = d;
   }

   @Override
   public double getDouble() {
      return valueNext;
   }

   public void apply(double d) {
      valueNext = d;
   }

   @Override
   public boolean check_11() {
      return flag_16;
   }

   public void apply_14(boolean bl) {
      flag_16 = bl;
   }

   @Override
   public double getDoubleAlt() {
      return valueMain;
   }

   public void applySub(double d) {
      valueMain = d;
   }

   @NotNull
   @Override
   public ArrivalMode getAlt() {
      return ref;
   }

   public void apply(@NotNull ArrivalMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ref = arg;
   }

   @Override
   public double getDoubleMain() {
      return valueSub;
   }

   public void applyNext(double d) {
      valueSub = d;
   }

   @Override
   public int getIntAlt() {
      return countNext;
   }

   public void apply(int i) {
      countNext = i;
   }

   @Override
   public int getIntEx() {
      return countMain;
   }

   public void applyAux(int i) {
      countMain = i;
   }

   @Override
   public int getInt() {
      return countSub;
   }

   public void applyExt(int i) {
      countSub = i;
   }

   @Override
   public int getIntExt() {
      return countExtra;
   }

   public void applyAlt(int i) {
      countExtra = i;
   }

   @Override
   public int getIntCore() {
      return countCore;
   }

   public void applyExtra(int i) {
      countCore = i;
   }

   @Override
   public int getIntSub() {
      return countAux;
   }

   public void applySub(int i) {
      countAux = i;
   }

   @Override
   public int getIntExtra() {
      return count_8;
   }

   public void applyMain(int i) {
      count_8 = i;
   }

   @Override
   public boolean check_19() {
      return flag_17;
   }

   public void applySub(boolean bl) {
      flag_17 = bl;
   }

   @Override
   public int getIntAux() {
      return count_9;
   }

   public void applyNext(int i) {
      count_9 = i;
   }

   @Override
   public boolean checkMain() {
      return flag_18;
   }

   public void apply_16(boolean bl) {
      flag_18 = bl;
   }

   @Override
   public boolean checkExt() {
      return flag_19;
   }

   public void applyAlt(boolean bl) {
      flag_19 = bl;
   }

   @Override
   public boolean check_17() {
      return flag_20;
   }

   public void apply_20(boolean bl) {
      flag_20 = bl;
   }
}
