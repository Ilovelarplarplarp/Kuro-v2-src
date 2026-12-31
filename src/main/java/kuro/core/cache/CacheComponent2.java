package kuro.core.cache;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kuro.neo.lambda.config.automation.AutomationConfig;
import kuro.neo.lambda.config.blocks.DefaultPathingConfig;
import kuro.neo.lambda.config.blocks.DefaultPathingRenderConfig;
import kuro.neo.lambda.config.blocks.PathingConfig;
import kuro.neo.lambda.config.blocks.RotationConfig;
import kuro.neo.lambda.config.blocks.SmoothRotationConfig;
import kuro.neo.lambda.context.Automated;
import kuro.neo.lambda.interaction.managers.rotating.RotationMode2;
import kuro.neo.pathing.api.PathingService;
import kuro.neo.pathing.core.ArrivalMode;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.session.PathingRequest;
import kuro.neo.pathing.session.PathingSession;
import kuro.neo.pathing.session.Telemetry;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.util.rotation.RotationComponent8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;

public final class CacheComponent2 {
   public static final List<BlockPos> LIST = new CopyOnWriteArrayList<>();
   public static final int COUNT = 64;
   public static final int COUNTAlt = 64;
   public static final CacheComponent2.Part4 REF = new CacheComponent2.Part4();
   public static final CacheComponent2.Part2 REFAlt = new CacheComponent2.Part2();
   public static volatile Runnable runnable;
   public static volatile Runnable runnableAlt;
   public static volatile boolean flag;

   public static void applyNext(BlockPos blockPos) {
      if (blockPos != null) {
         applyNext(() -> {
            updateSub();
            LIST.clear();
            LIST.add(blockPos.toImmutable());
            updateExtra();
         });
      }
   }

   public static void apply(int i, int j, int k) {
      applyNext(new BlockPos(i, j, k));
   }

   public static void apply(BlockPos blockPos) {
      if (blockPos != null) {
         LIST.add(blockPos.toImmutable());
      }
   }

   public static void applyAlt(int i, int j, int k) {
      apply(new BlockPos(i, j, k));
   }

   public static void updateNext() {
      applyNext(CacheComponent2::updateExtra);
   }

   public static void updateAlt() {
      applyMain("Stopped");
   }

   public static void applyMain(String string) {
      applyNext(() -> {
         updateSub();
         if (string != null && !string.isEmpty()) {
            RotationComponent8.apply_10("[Path] " + string);
         }
      });
   }

   public static void updateMain() {
      LIST.clear();
   }

   public static boolean checkNext() {
      return PathingService.REF.check();
   }

   public static boolean check() {
      return PathingService.REF.getMain() instanceof PathingSession.State.Executing;
   }

   public static boolean checkSub() {
      return !LIST.isEmpty();
   }

   public static List<BlockPos> getList() {
      return new ArrayList<>(LIST);
   }

   public static PathingSession.State getNext() {
      return PathingService.REF.getMain();
   }

   public static BlockPos getBlockPos() {
      PublishedPath2 publishedPath2 = PathingService.REF.getAlt().getSub();
      if (publishedPath2 != null) {
         return computeBlockPos(publishedPath2.getCore());
      }

      List list = getList();
      return list.isEmpty() ? null : (BlockPos)list.get(list.size() - 1);
   }

   public static BlockPos getBlockPosAlt() {
      ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
      return player2 == null ? null : BlockPos.ofFloored(player2.getEntityPos());
   }

   public static Telemetry getSub() {
      return PathingService.REF.getAlt();
   }

   public static String getText() {
      return PathingService.REF.getText();
   }

   public static void apply_14(boolean bl) {
      REF.flag = bl;
   }

   public static boolean check_21() {
      return REF.flag;
   }

   public static void applyCore(boolean bl) {
      REF.flagAlt = bl;
   }

   public static boolean check_20() {
      return REF.flagAlt;
   }

   public static boolean check_22() {
      return check_20();
   }

   public static void apply_19(boolean bl) {
      REF.flagNext = bl;
   }

   public static boolean checkExtra() {
      return REF.flagNext;
   }

   public static void applyEx(boolean bl) {
      REF.flagMain = bl;
   }

   public static boolean check_18() {
      return REF.flagMain;
   }

   public static void apply_16(boolean bl) {
      REF.flagSub = bl;
   }

   public static boolean check_12() {
      return REF.flagSub;
   }

   public static void applyExtra(double d) {
      REF.value = d;
   }

   public static double getDoubleMain() {
      return REF.value;
   }

   public static void applyExt(boolean bl) {
      REF.flagExtra = bl;
   }

   public static boolean check_24() {
      return REF.flagExtra;
   }

   public static void apply_11(int i) {
      REF.count = i;
   }

   public static int getIntCore() {
      return REF.count;
   }

   public static void apply_18(boolean bl) {
      REF.flagCore = bl;
   }

   public static boolean check_11() {
      return REF.flagCore;
   }

   public static void apply_10(boolean bl) {
      REF.flagAux = bl;
   }

   public static boolean check_10() {
      return REF.flagAux;
   }

   public static void applyExtra(int i) {
      REF.countAlt = i;
   }

   public static int getInt_10() {
      return REF.countAlt;
   }

   public static void apply_15(boolean bl) {
      REF.flag_8 = bl;
   }

   public static boolean check_23() {
      return REF.flag_8;
   }

   public static void applyNext(boolean bl) {
      REF.flag_9 = bl;
   }

   public static boolean checkMain() {
      return REF.flag_9;
   }

   public static void applyAlt(boolean bl) {
      REF.flag_10 = bl;
   }

   public static boolean check_13() {
      return REF.flag_10;
   }

   public static void apply_12(boolean bl) {
      REF.flag_11 = bl;
   }

   public static boolean checkExt() {
      return REF.flag_11;
   }

   public static void apply_17(boolean bl) {
      REF.flag_12 = bl;
   }

   public static boolean check_14() {
      return REF.flag_12;
   }

   public static void applyExtra(boolean bl) {
      REF.flag_13 = bl;
   }

   public static boolean check_15() {
      return REF.flag_13;
   }

   public static void apply_11(boolean bl) {
      REF.flag_14 = bl;
   }

   public static boolean check_17() {
      return REF.flag_14;
   }

   public static void apply_21(boolean bl) {
      REF.flag_15 = bl;
   }

   public static boolean check_25() {
      return REF.flag_15;
   }

   public static void apply(double d) {
      REF.valueAlt = d;
   }

   public static double getDouble() {
      return REF.valueAlt;
   }

   public static void applyNext(double d) {
      REF.valueNext = d;
   }

   public static double getDoubleAlt() {
      return REF.valueNext;
   }

   public static void applyMain(boolean bl) {
      REF.flag_16 = bl;
   }

   public static boolean checkCore() {
      return REF.flag_16;
   }

   public static void applyMain(double d) {
      REF.valueMain = d;
   }

   public static double getDoubleCore() {
      return REF.valueMain;
   }

   public static void apply(ArrivalMode arg) {
      if (arg != null) {
         REF.ref = arg;
      }
   }

   public static void applyNext(String string) {
      if (string != null && !string.trim().isEmpty()) {
         apply(ArrivalMode.valueOf(string.trim().replace(' ', '_').toUpperCase(Locale.ROOT)));
      }
   }

   public static ArrivalMode getAlt() {
      return REF.ref;
   }

   public static void applyCore(double d) {
      REF.valueSub = d;
   }

   public static double getDoubleAux() {
      return REF.valueSub;
   }

   public static void applyAux(int i) {
      REF.countNext = i;
   }

   public static int getIntAlt() {
      return REF.countNext;
   }

   public static void applyCore(int i) {
      REF.countMain = i;
   }

   public static int getIntEx() {
      return REF.countMain;
   }

   public static void applyEx(int i) {
      REF.countSub = i;
   }

   public static int getIntAux() {
      return REF.countSub;
   }

   public static void applySub(int i) {
      REF.countExtra = i;
   }

   public static int getInt_11() {
      return REF.countExtra;
   }

   public static void apply_12(int i) {
      REF.countCore = i;
   }

   public static int getInt() {
      return REF.countCore;
   }

   public static void applyExt(int i) {
      if (i >= 1 && i <= 64) {
         REF.countAux = i;
      } else {
         throw new IllegalArgumentException("planner threads must be 1..64, got: " + i);
      }
   }

   public static int getInt_12() {
      return REF.countAux;
   }

   public static void applyNext(int i) {
      if (i >= 1 && i <= 64) {
         REF.count_8 = i;
      } else {
         throw new IllegalArgumentException("improver threads must be 1..64, got: " + i);
      }
   }

   public static int getIntSub() {
      return REF.count_8;
   }

   public static void apply(boolean bl) {
      REF.flag_17 = bl;
   }

   public static boolean check_16() {
      return REF.flag_17;
   }

   public static void applySub(boolean bl) {
      apply(bl);
   }

   public static boolean checkAux() {
      return check_16();
   }

   public static void apply(int i) {
      if (i >= 1 && i <= 64) {
         REF.count_9 = i;
      } else {
         throw new IllegalArgumentException("search distance must be 1..64, got: " + i);
      }
   }

   public static int getIntExt() {
      return REF.count_9;
   }

   public static void apply_20(boolean bl) {
      REF.flag_18 = bl;
   }

   public static boolean checkAlt() {
      return REF.flag_18;
   }

   public static void apply_13(boolean bl) {
      REF.flag_19 = bl;
   }

   public static boolean checkEx() {
      return REF.flag_19;
   }

   public static void applyAux(boolean bl) {
      REF.flag_20 = bl;
   }

   public static boolean check_19() {
      return REF.flag_20;
   }

   public static void applyAlt(int i) {
      REF.count_10 = i;
   }

   public static int getIntExtra() {
      return REF.count_10;
   }

   public static void apply(RotationMode2 arg) {
      if (arg == RotationMode2.REF) {
         throw new IllegalArgumentException("rotation mode must be Sync or Lock, got: Silent");
      }

      if (arg != null) {
         REFAlt.ref = arg;
      }
   }

   public static void applyAlt(String string) {
      if (string != null && !string.trim().isEmpty()) {
         RotationMode2 rotationMode2 = RotationMode2.valueOf(string.trim().replace(' ', '_').toUpperCase(Locale.ROOT));
         if (rotationMode2 == RotationMode2.REF) {
            throw new IllegalArgumentException("rotation mode must be Sync or Lock, got: " + string);
         }

         apply(rotationMode2);
      }
   }

   public static String getTextAlt() {
      return REFAlt.ref.getText();
   }

   public static RotationMode2 getMain() {
      return REFAlt.ref;
   }

   public static String getTextNext() {
      return REFAlt.ref.getText();
   }

   public static void applyAux(double d) {
      REFAlt.value = d;
   }

   public static double getDoubleExtra() {
      return REFAlt.value;
   }

   public static void applySub(double d) {
      REFAlt.valueAlt = d;
   }

   public static double getDoubleNext() {
      return REFAlt.valueAlt;
   }

   public static void applyAlt(double d) {
      REFAlt.valueNext = d;
   }

   public static double getDoubleSub() {
      return REFAlt.valueNext;
   }

   public static void apply_10(int i) {
      REFAlt.count = i;
   }

   public static int getIntMain() {
      return REFAlt.count;
   }

   public static void applyMain(int i) {
      REFAlt.countAlt = i;
   }

   public static int getIntNext() {
      return REFAlt.countAlt;
   }

   public static void apply(double d, double e, double f, String string) {
      apply(new SmoothRotationConfig(d, e, f, compute(string), 0, 0));
   }

   public static void apply(RotationConfig arg) {
      if (arg == null) {
         throw new IllegalArgumentException("rotation profile must not be null");
      }

      if (arg.get() == RotationMode2.REF) {
         throw new IllegalArgumentException("rotation mode must be Sync or Lock, got: Silent");
      }

      CacheComponent2.Part2 part2 = new CacheComponent2.Part2(arg);
      REFAlt.ref = part2.ref;
      REFAlt.value = part2.value;
      REFAlt.valueAlt = part2.valueAlt;
      REFAlt.valueNext = part2.valueNext;
      REFAlt.count = part2.count;
      REFAlt.countAlt = part2.countAlt;
   }

   public static RotationConfig get() {
      return new CacheComponent2.Part();
   }

   public static RotationMode2 compute(String string) {
      if (string != null && !string.isEmpty()) {
         for (RotationMode2 rotationMode2 : RotationMode2.values()) {
            if (rotationMode2.name().equalsIgnoreCase(string) || rotationMode2.getText().equalsIgnoreCase(string)) {
               if (rotationMode2 != RotationMode2.REF) {
                  return rotationMode2;
               }
               break;
            }
         }

         throw new IllegalArgumentException("rotation mode must be Sync or Lock, got: " + string);
      } else {
         return RotationMode2.REFAlt;
      }
   }

   public static void apply(Runnable runnable) {
      CacheComponent2.runnable = runnable;
   }

   public static void applyAlt(Runnable runnable) {
      runnableAlt = runnable;
   }

   public static void updateSub() {
      flag = false;
      PathingService.REF.updateAlt();
   }

   public static void updateExtra() {
      if (!LIST.isEmpty()) {
         ArrayList list = new ArrayList(LIST.size());

         for (BlockPos blockPos2 : LIST) {
            list.add(new Stance(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ()));
         }

         PathingRequest pathingRequest = PathingService.REF.compute(getExtra(), list);
         flag = pathingRequest != null;
      }
   }

   public static Automated getExtra() {
      return new AutomationConfig("PathAPI", new CacheComponent2.Part3(), DefaultPathingRenderConfig.REF, new CacheComponent2.Part());
   }

   public static BlockPos computeBlockPos(Stance arg) {
      return new BlockPos(arg.getIntExtra(), arg.getIntSub(), arg.getInt());
   }

   public static void update() {
      if (flag && !PathingService.REF.check()) {
         flag = false;
         PathingSession.State state = PathingService.REF.getMain();
         if (state instanceof PathingSession.State.Complete) {
            applyMain(runnable);
         } else if (state instanceof PathingSession.State.Failed failed) {
            RotationComponent8.apply_12("[Path] Failed: " + failed.getTextAlt());
            applyMain(runnableAlt);
         }
      }
   }

   public static void applyMain(Runnable runnable) {
      if (runnable != null) {
         try {
            runnable.run();
         } catch (Throwable err) {
            RotationComponent8.applyAlt("[Path] Callback threw: " + err);
         }
      }
   }

   public static void applyNext(Runnable runnable) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.isOnThread()) {
         runnable.run();
      } else {
         minecraftClient.execute(runnable);
      }
   }

   static {
      CacheComponent.update();
   }

   public static final class Part implements RotationConfig {
      public final CacheComponent2.Part2 ref = new CacheComponent2.Part2(CacheComponent2.REFAlt);

      @Override
      public RotationMode2 get() {
         return this.ref.ref;
      }

      @Override
      public double getDoubleAlt() {
         return this.ref.value;
      }

      @Override
      public double getDoubleNext() {
         return this.ref.valueAlt;
      }

      @Override
      public double getDouble() {
         return this.ref.valueNext;
      }

      @Override
      public int getIntAlt() {
         return this.ref.count;
      }

      @Override
      public int getInt() {
         return this.ref.countAlt;
      }
   }

   public static final class Part2 {
      public volatile RotationMode2 ref;
      public volatile double value;
      public volatile double valueAlt;
      public volatile double valueNext;
      public volatile int count;
      public volatile int countAlt;

      public Part2() {
         this(RotationConfig.Human.REF);
      }

      public Part2(RotationConfig arg) {
         this.ref = arg.get();
         this.value = arg.getDoubleAlt();
         this.valueAlt = arg.getDoubleNext();
         this.valueNext = arg.getDouble();
         this.count = arg.getIntAlt();
         this.countAlt = arg.getInt();
      }

      public Part2(CacheComponent2.Part2 arg) {
         this.ref = arg.ref;
         this.value = arg.value;
         this.valueAlt = arg.valueAlt;
         this.valueNext = arg.valueNext;
         this.count = arg.count;
         this.countAlt = arg.countAlt;
      }
   }

   public static final class Part3 implements PathingConfig {
      public final CacheComponent2.Part4 ref = new CacheComponent2.Part4(CacheComponent2.REF);

      @Override
      public boolean checkCore() {
         return this.ref.flag;
      }

      @Override
      public boolean check_12() {
         return this.ref.flagAlt;
      }

      @Override
      public boolean check_20() {
         return this.ref.flagNext;
      }

      @Override
      public boolean checkExtra() {
         return this.ref.flagMain;
      }

      @Override
      public boolean check_14() {
         return this.ref.flagSub;
      }

      @Override
      public double getDoubleSub() {
         return this.ref.value;
      }

      @Override
      public boolean check_13() {
         return this.ref.flagExtra;
      }

      @Override
      public int getIntNext() {
         return this.ref.count;
      }

      @Override
      public boolean checkAlt() {
         return this.ref.flagCore;
      }

      @Override
      public boolean checkNext() {
         return this.ref.flagAux;
      }

      @Override
      public int getIntMain() {
         return this.ref.countAlt;
      }

      @Override
      public boolean checkEx() {
         return this.ref.flag_8;
      }

      @Override
      public boolean check() {
         return this.ref.flag_9;
      }

      @Override
      public boolean check_16() {
         return this.ref.flag_10;
      }

      @Override
      public boolean check_15() {
         return this.ref.flag_11;
      }

      @Override
      public boolean check_18() {
         return this.ref.flag_12;
      }

      @Override
      public boolean check_10() {
         return this.ref.flag_13;
      }

      @Override
      public boolean checkSub() {
         return this.ref.flag_14;
      }

      @Override
      public boolean checkAux() {
         return this.ref.flag_15;
      }

      @Override
      public double getDoubleNext() {
         return this.ref.valueAlt;
      }

      @Override
      public double getDouble() {
         return this.ref.valueNext;
      }

      @Override
      public boolean check_11() {
         return this.ref.flag_16;
      }

      @Override
      public double getDoubleAlt() {
         return this.ref.valueMain;
      }

      @Override
      public ArrivalMode getAlt() {
         return this.ref.ref;
      }

      @Override
      public double getDoubleMain() {
         return this.ref.valueSub;
      }

      @Override
      public int getIntAlt() {
         return this.ref.countNext;
      }

      @Override
      public int getIntEx() {
         return this.ref.countMain;
      }

      @Override
      public int getInt() {
         return this.ref.countSub;
      }

      @Override
      public int getIntExt() {
         return this.ref.countExtra;
      }

      @Override
      public int getIntCore() {
         return this.ref.countCore;
      }

      @Override
      public int getIntSub() {
         return this.ref.countAux;
      }

      @Override
      public int getIntExtra() {
         return this.ref.count_8;
      }

      @Override
      public boolean check_19() {
         return this.ref.flag_17;
      }

      @Override
      public int getIntAux() {
         return this.ref.count_9;
      }

      @Override
      public boolean checkMain() {
         return this.ref.flag_18;
      }

      @Override
      public boolean checkExt() {
         return this.ref.flag_19;
      }

      @Override
      public boolean check_17() {
         return this.ref.flag_20;
      }

      @Override
      public int getInt_10() {
         return this.ref.count_10;
      }

      @Override
      public HazardRules get() {
         return new HazardRules(this.check_16(), this.check_15(), this.check_18(), this.checkEx());
      }
   }

   public static final class Part4 {
      public volatile boolean flag;
      public volatile boolean flagAlt;
      public volatile boolean flagNext;
      public volatile boolean flagMain;
      public volatile boolean flagSub;
      public volatile double value;
      public volatile boolean flagExtra;
      public volatile int count;
      public volatile boolean flagCore;
      public volatile boolean flagAux;
      public volatile int countAlt;
      public volatile boolean flag_8;
      public volatile boolean flag_9;
      public volatile boolean flag_10;
      public volatile boolean flag_11;
      public volatile boolean flag_12;
      public volatile boolean flag_13;
      public volatile boolean flag_14;
      public volatile boolean flag_15;
      public volatile double valueAlt;
      public volatile double valueNext;
      public volatile boolean flag_16;
      public volatile double valueMain;
      public volatile ArrivalMode ref;
      public volatile double valueSub;
      public volatile int countNext;
      public volatile int countMain;
      public volatile int countSub;
      public volatile int countExtra;
      public volatile int countCore;
      public volatile int countAux;
      public volatile int count_8;
      public volatile boolean flag_17;
      public volatile int count_9;
      public volatile boolean flag_18;
      public volatile boolean flag_19;
      public volatile boolean flag_20;
      public volatile int count_10;

      public Part4() {
         this(DefaultPathingConfig.REF);
      }

      public Part4(PathingConfig arg) {
         this.flag = arg.checkCore();
         this.flagAlt = arg.check_12();
         this.flagNext = arg.check_20();
         this.flagMain = arg.checkExtra();
         this.flagSub = arg.check_14();
         this.value = arg.getDoubleSub();
         this.flagExtra = arg.check_13();
         this.count = arg.getIntNext();
         this.flagCore = arg.checkAlt();
         this.flagAux = arg.checkNext();
         this.countAlt = arg.getIntMain();
         this.flag_8 = arg.checkEx();
         this.flag_9 = arg.check();
         this.flag_10 = arg.check_16();
         this.flag_11 = arg.check_15();
         this.flag_12 = arg.check_18();
         this.flag_13 = arg.check_10();
         this.flag_14 = arg.checkSub();
         this.flag_15 = arg.checkAux();
         this.valueAlt = arg.getDoubleNext();
         this.valueNext = arg.getDouble();
         this.flag_16 = arg.check_11();
         this.valueMain = arg.getDoubleAlt();
         this.ref = arg.getAlt();
         this.valueSub = arg.getDoubleMain();
         this.countNext = arg.getIntAlt();
         this.countMain = arg.getIntEx();
         this.countSub = arg.getInt();
         this.countExtra = arg.getIntExt();
         this.countCore = arg.getIntCore();
         this.countAux = arg.getIntSub();
         this.count_8 = arg.getIntExtra();
         this.flag_17 = arg.check_19();
         this.count_9 = arg.getIntAux();
         this.flag_18 = arg.checkMain();
         this.flag_19 = arg.checkExt();
         this.flag_20 = arg.check_17();
         this.count_10 = arg.getInt_10();
      }

      public Part4(CacheComponent2.Part4 arg) {
         this.flag = arg.flag;
         this.flagAlt = arg.flagAlt;
         this.flagNext = arg.flagNext;
         this.flagMain = arg.flagMain;
         this.flagSub = arg.flagSub;
         this.value = arg.value;
         this.flagExtra = arg.flagExtra;
         this.count = arg.count;
         this.flagCore = arg.flagCore;
         this.flagAux = arg.flagAux;
         this.countAlt = arg.countAlt;
         this.flag_8 = arg.flag_8;
         this.flag_9 = arg.flag_9;
         this.flag_10 = arg.flag_10;
         this.flag_11 = arg.flag_11;
         this.flag_12 = arg.flag_12;
         this.flag_13 = arg.flag_13;
         this.flag_14 = arg.flag_14;
         this.flag_15 = arg.flag_15;
         this.valueAlt = arg.valueAlt;
         this.valueNext = arg.valueNext;
         this.flag_16 = arg.flag_16;
         this.valueMain = arg.valueMain;
         this.ref = arg.ref;
         this.valueSub = arg.valueSub;
         this.countNext = arg.countNext;
         this.countMain = arg.countMain;
         this.countSub = arg.countSub;
         this.countExtra = arg.countExtra;
         this.countCore = arg.countCore;
         this.countAux = arg.countAux;
         this.count_8 = arg.count_8;
         this.flag_17 = arg.flag_17;
         this.count_9 = arg.count_9;
         this.flag_18 = arg.flag_18;
         this.flag_19 = arg.flag_19;
         this.flag_20 = arg.flag_20;
         this.count_10 = arg.count_10;
      }
   }
}
