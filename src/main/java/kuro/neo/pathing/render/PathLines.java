package kuro.neo.pathing.render;

import java.awt.Color;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.config.blocks.PathingRenderConfig;
import kuro.neo.pathing.api.PathingService;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.search.TrajectoryPlan2;
import kuro.neo.pathing.session.PathingSession;
import kuro.ui.screen.ScreenComponent19;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class PathLines {
   @NotNull
   public static final PathLines REF = new PathLines();
   public static final double VALUE = 0.11;
   public static final double VALUEAlt = 0.03;
   public static final int COUNT = 40;

   @JvmStatic
   public static final void apply(@NotNull ScreenComponent19.Contract arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      PathingRenderConfig pathingRenderConfig = PathingService.REF.getNext();
      if (pathingRenderConfig.checkNext()) {
         PublishedPath2 publishedPath2 = PathingService.REF.getAlt().getSub();
         if (publishedPath2 != null) {
            PublishedPath2 publishedPath22 = publishedPath2;
            TrajectoryPlan2 trajectoryPlan2 = publishedPath22.getAlt();
            List list2 = trajectoryPlan2.getListMain();
            if (!list2.isEmpty()) {
               PathingSession.State state = PathingService.REF.getMain();
               int num = RangesKt.coerceIn(
                  (state instanceof PathingSession.State.Executing ? (PathingSession.State.Executing)state : null) != null
                     ? (state instanceof PathingSession.State.Executing ? (PathingSession.State.Executing)state : null).getIntSub()
                     : 0,
                  0,
                  list2.size()
               );
               int num2 = num - 1;
               int num3 = Math.max(0, num - 40) - 1;

               for (int num4 = num3; num4 < num2; num4++) {
                  REF.apply(arg, computeVec3d(trajectoryPlan2, list2, num4), computeVec3d(trajectoryPlan2, list2, num4 + 1), pathingRenderConfig.getColor_10(), 1.0F);
               }

               double dVal = RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(list2) - num2, 1);
               int num5 = Math.max(num2, 0);

               for (int num6 = CollectionsKt.getLastIndex(list2); num5 < num6; num5++) {
                  double dVal2 = RangesKt.coerceIn((num5 - num2) / dVal, 0.0, 1.0);
                  REF.apply(
                     arg, computeVec3d(trajectoryPlan2, list2, num5), computeVec3d(trajectoryPlan2, list2, num5 + 1), REF.computeColor(pathingRenderConfig.getColor_30(), 1.0 - 0.6 * dVal2), 1.8F
                  );
               }
            }

            Vec3d vec = REF.computeVec3d(publishedPath22.getCore());
            REF.apply(arg, vec, 0.5, pathingRenderConfig.getColor_14(), 1.8F);
            REF.apply(arg, vec, 0.34, REF.computeColor(pathingRenderConfig.getColor_14(), 0.45), 1.2F);
            PathLines pathLines = REF;
            Vec3d vec2 = vec.add(0.0, 2.5, 0.0);
            Intrinsics.checkNotNullExpressionValue(vec2, "");
            pathLines.apply(arg, vec, vec2, pathingRenderConfig.getColor_14(), 1.8F);
         }
      }
   }

   public final Vec3d computeVec3d(Stance arg) {
      return new Vec3d(arg.getIntExtra() + 0.5, arg.getIntSub() + 0.03, arg.getInt() + 0.5);
   }

   public final void apply(ScreenComponent19.Contract arg, Vec3d vec3d, double d, Color color, float f) {
      byte byteVal = 32;
      double dVal = vec3d.x + d;
      double dVal2 = vec3d.z;
      int num = 1;

      while (true) {
         double dVal3 = (Math.PI * 2) * num / byteVal;
         double dVal4 = vec3d.x + Math.cos(dVal3) * d;
         double dVal5 = vec3d.z + Math.sin(dVal3) * d;
         arg.line(dVal, vec3d.y, dVal2, dVal4, vec3d.y, dVal5, this.computeInt(color), f);
         dVal = dVal4;
         dVal2 = dVal5;
         if (num == byteVal) {
            return;
         }

         num++;
      }
   }

   public final void apply(ScreenComponent19.Contract arg, Vec3d vec3d, Vec3d vec3d2, Color color, float f) {
      arg.line(vec3d.x, vec3d.y, vec3d.z, vec3d2.x, vec3d2.y, vec3d2.z, this.computeInt(color), f);
   }

   public final int computeInt(Color color) {
      return color.getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
   }

   public final Color computeColor(Color color, double d) {
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), RangesKt.coerceIn((int)(color.getAlpha() * d), 0, 255));
   }

   public static final Vec3d computeVec3d(TrajectoryPlan2 arg, List<SimulatedTrajectoryFrame> list, int i) {
      Vec3d vec = (i < 0 ? arg.getNext().getVec3d() : ((SimulatedTrajectoryFrame)list.get(i)).getAlt().getVec3d()).add(0.0, 0.11, 0.0);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return vec;
   }
}
