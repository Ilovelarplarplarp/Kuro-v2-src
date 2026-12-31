package kuro.neo.pathing.session;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.search.SearchStats;
import kuro.neo.pathing.world.streaming.PathingWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SessionHeartbeat {
   @NotNull
   public static final SessionHeartbeat.Companion qy = new SessionHeartbeat.Companion();
   public long qz;
   @Nullable
   public PlanningJob qA;
   @Nullable
   public PathingWorld qB;
   public int hM;
   public int oD;
   public int el;
   @NotNull
   public Map<String, Integer> qC = MapsKt.emptyMap();
   public int l;
   public int count;
   public long qD;
   public int qE;
   public long qF;
   public long qG;
   public long qH;
   public long qI;
   public long qJ;
   public int lv;
   public int qK;
   @Deprecated
   public static final long qL = 5000L;

   public final void update() {
      this.qz = 0L;
   }

   public final void apply(@NotNull SafeContext arg, @NotNull PathingSession arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      long longVal = System.currentTimeMillis();
      if (longVal >= this.qz) {
         this.qz = longVal + 5000L;
         Lambda.REF.getLogger().info("Pathing heartbeat: {}", this.formatText(arg, arg2, longVal));
      }
   }

   public final String formatText(SafeContext arg, PathingSession arg2, long l) {
      StringBuilder sb = new StringBuilder();
      StringBuilder sb2 = sb;
      boolean flag = false;
      sb2.append(arg2.get_12()).append(" at ").append(arg.getClientPlayerEntity().getBlockPos().toShortString());
      String str = " speed %.3f";
      Object[] objArr = new Object[]{arg.getClientPlayerEntity().getVelocity().horizontalLength()};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      sb2.append(str2);
      if (arg.getClientPlayerEntity().getAir() < arg.getClientPlayerEntity().getMaxAir()) {
         sb2.append(" air ").append(arg.getClientPlayerEntity().getAir());
      }

      Replay replay = arg2.get_14();
      if (replay != null) {
         Replay replay2 = replay;
         boolean flag2 = false;
         sb2.append(" | tape f").append(replay2.get().getInt()).append('/').append(replay2.getMain().getAlt().get().getInt());
         if (replay2.check()) {
            sb2.append(", holding ").append(this.formatText(l - replay2.getLong()));
         }
      }

      PlanningJob planningJob;
      label26: {
         Telemetry telemetry = arg2.get_11().getAlt();
         sb2.append(" | adopted +").append(telemetry.getIntExt() - this.lv);
         sb2.append(", rejected +").append(telemetry.getIntMain() - this.qK);
         sb2.append(", recoveries ").append(telemetry.getInt_10()).append(", pushes ").append(telemetry.getInt_11()).append(", holds ").append(telemetry.getInt_13());
         sb2.append(", verified world changes ").append(arg2.get_11().getInt());
         this.lv = telemetry.getIntExt();
         this.qK = telemetry.getIntMain();
         PlanningSession planningSession = arg2.getExt().get();
         if (planningSession != null) {
            planningJob = planningSession.get();
            if (planningJob != null) {
               break label26;
            }
         }

         planningJob = arg2.getExt().getAlt();
      }

      this.apply(sb2, planningJob, l);
      PlanningJourney planningJourney = arg2.get_17();
      if (planningJourney != null) {
         PlanningJourney planningJourney2 = planningJourney;
         boolean flag3 = false;
         this.apply(sb2, planningJourney2.getSub());
         sb2.append(" | coarse ").append(planningJourney2.get().getText());
      }

      return sb.toString();
   }

   public final void apply(StringBuilder stringBuilder, PlanningJob arg, long l) {
      if (arg == null) {
         stringBuilder.append(" | no planning job");
      } else {
         if (arg != this.qA) {
            this.qA = arg;
            this.hM = 0;
            this.oD = 0;
            this.el = 0;
            this.qC = MapsKt.emptyMap();
            this.l = 0;
            this.count = 0;
            this.qD = 0L;
         }

         stringBuilder.append(" | job ").append(arg.getText()).append(" for ").append(this.formatText(l - arg.getLongAlt()));
         stringBuilder.append(", published +").append(arg.getInt() - this.oD);
         this.oD = arg.getInt();
         SearchStats searchStats = arg.getAlt();
         if (searchStats != null) {
            SearchStats searchStats2 = searchStats;
            stringBuilder.append(" | search (")
               .append(this.formatText(l - arg.getLong()))
               .append(" old) +")
               .append(searchStats2.getInt_37() - this.hM)
               .append(" expansions");
            stringBuilder.append(", root f").append(searchStats2.getInt_44());
            Stance stance = searchStats2.get();
            if (stance != null) {
               Stance stance2 = stance;
               boolean flag = false;
               stringBuilder.append(' ').append(stance2);
            }

            stringBuilder.append(", tip f").append(searchStats2.getIntExtra()).append(", cursor f").append(searchStats2.getInt_20());
            stringBuilder.append(", open ").append(searchStats2.getInt_33()).append(", parked ").append(searchStats2.getInt_12()).append(", blocked ").append(searchStats2.getInt_38());
            stringBuilder.append(", restarts ").append(searchStats2.getInt_13()).append(", route ").append(searchStats2.getInt_34()).append('/').append(searchStats2.getIntEx());
            stringBuilder.append(", refusals +").append(searchStats2.getInt_40() - this.el);
            Map map = searchStats2.getMap();
            boolean flag2 = false;
            Map map2 = map;
            ArrayList list = new ArrayList();
            boolean flag3 = false;
            Map map3 = map2;
            boolean flag4 = false;

            for (Entry mapEntry : (Iterable<Entry>)map3.entrySet()) {
               Entry mapEntry2 = mapEntry;
               boolean flag5 = false;
               Entry mapEntry3 = mapEntry2;
               boolean flag6 = false;
               String str = (String)mapEntry3.getKey();
               int num = ((Number)mapEntry3.getValue()).intValue();
               Integer numObj = this.qC.get(str);
               Integer numObj2 = num - (numObj != null ? numObj : 0);
               int num2 = numObj2.intValue();
               boolean flag7 = false;
               Integer numObj3 = num2 > 0 ? numObj2 : null;
               String str2;
               if ((num2 > 0 ? numObj2 : null) != null) {
                  num2 = numObj3.intValue();
                  flag7 = false;
                  str2 = str + " " + num2;
               } else {
                  str2 = null;
               }

               if (str2 != null) {
                  String str3 = str2;
                  boolean flag8 = false;
                  list.add(str3);
               }
            }

            List list2 = list;
            if (!list2.isEmpty()) {
               stringBuilder.append(CollectionsKt.joinToString(list2, ", ", " (", ")", -1, "...", null));
            }

            stringBuilder.append(", certified +").append(searchStats2.getInt_29() - this.l);
            stringBuilder.append(" replaying +").append(searchStats2.getLong() - this.qD).append(" frames");
            if (searchStats2.getInt_22() > this.count) {
               stringBuilder.append(", certify failures +").append(searchStats2.getInt_22() - this.count).append(" (last: ").append(searchStats2.getTextNext()).append(')');
            }

            this.hM = searchStats2.getInt_37();
            this.el = searchStats2.getInt_40();
            this.qC = searchStats2.getMap();
            this.l = searchStats2.getInt_29();
            this.count = searchStats2.getInt_22();
            this.qD = searchStats2.getLong();
         }
      }
   }

   public final void apply(StringBuilder stringBuilder, PathingWorld arg) {
      if (arg != this.qB) {
         this.qB = arg;
         this.qE = 0;
         this.qF = 0L;
         this.qG = 0L;
         this.qH = 0L;
         this.qI = 0L;
         this.qJ = 0L;
      }

      stringBuilder.append(" | world +").append(arg.getInt() - this.qE).append(" sections derived");
      stringBuilder.append(", block changes +").append(arg.getLongNext() - this.qF);
      stringBuilder.append(", reloads +").append(arg.getLongSub() - this.qG).append(" (changed +").append(arg.getLongAlt() - this.qH).append(')');
      stringBuilder.append(", forgotten chunks +").append(arg.getLongMain() - this.qI);
      stringBuilder.append(", exact misses +").append(arg.getLong() - this.qJ);
      this.qE = arg.getInt();
      this.qF = arg.getLongNext();
      this.qG = arg.getLongSub();
      this.qH = arg.getLongAlt();
      this.qI = arg.getLongMain();
      this.qJ = arg.getLong();
   }

   public final String formatText(long l) {
      String str = "%.1f s";
      Object[] objArr = new Object[]{l / 1000.0};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      return str2;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
