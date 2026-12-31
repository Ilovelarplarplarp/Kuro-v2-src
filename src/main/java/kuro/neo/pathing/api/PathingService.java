package kuro.neo.pathing.api;

import java.util.List;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.config.automation.AutomationConfig;
import kuro.neo.lambda.config.blocks.PathingRenderConfig;
import kuro.neo.lambda.context.Automated;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.find.AccessStances;
import kuro.neo.pathing.find.BlockFinder;
import kuro.neo.pathing.find.EntityFollower;
import kuro.neo.pathing.session.PathingManager;
import kuro.neo.pathing.session.PathingRequest;
import kuro.neo.pathing.session.PathingSession;
import kuro.neo.pathing.session.Telemetry;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.streaming.PathingWorld;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PathingService {
   @NotNull
   public static final PathingService REF = new PathingService();

   @Nullable
   public final PathingRequest compute(@NotNull Automated arg, @NotNull List<Stance> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      BlockFinder.REF.update();
      EntityFollower.REF.update();
      return PathingManager.mU.compute(arg, list);
   }

   @Nullable
   public final Stance compute(@NotNull SafeContext arg, @NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      AccessStances accessStances = AccessStances.REF;
      CoarseVoxelView coarseVoxelView = AccessStances.REF.compute(arg, blockPos);
      Vec3d vec = arg.getClientPlayerEntity().getEntityPos();
      Intrinsics.checkNotNullExpressionValue(vec, "");
      Stance stance = accessStances.compute(coarseVoxelView, blockPos, vec);
      if (stance == null) {
         return null;
      }

      Stance stance2 = stance;
      this.compute(AutomationConfig.REF.get(), CollectionsKt.listOf(stance2));
      return stance2;
   }

   @Nullable
   public final PathingRequest computeAlt(@NotNull Automated arg, @NotNull List<Stance> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      BlockFinder.REF.update();
      EntityFollower.REF.update();
      return PathingManager.mU.computeAlt(arg, list);
   }

   public final void apply(@NotNull String string, @NotNull Predicate<CachedBlockPosition> predicate, boolean bl) {
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(predicate, "");
      EntityFollower.REF.update();
      BlockFinder.REF.apply(string, predicate, bl);
   }

   public static void apply(PathingService arg, String string, Predicate predicate, boolean bl, int i, Object object) {
      if ((i & 4) != 0) {
         bl = false;
      }

      arg.apply(string, predicate, bl);
   }

   public final void apply(@NotNull String string, @NotNull Function1<? super SafeContext, ? extends Entity> function1) {
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(function1, "");
      BlockFinder.REF.update();
      EntityFollower.REF.apply(string, function1);
   }

   @NotNull
   public final String getText() {
      String str = EntityFollower.REF.getText();
      if (str == null) {
         str = BlockFinder.REF.getText();
      }

      return str;
   }

   public final void updateAlt() {
      EntityFollower.REF.update();
      BlockFinder.REF.update();
      PathingManager.mU.updateAlt();
   }

   public final void update() {
      EntityFollower.REF.update();
      BlockFinder.REF.update();
      PathingManager.mU.update();
   }

   @NotNull
   public final PathingSession.State getMain() {
      return PathingManager.mU.getCore();
   }

   @NotNull
   public final Telemetry getAlt() {
      return PathingManager.mU.getAlt();
   }

   public final boolean check() {
      return PathingManager.mU.check();
   }

   @NotNull
   public final PathingRenderConfig getNext() {
      return PathingManager.mU.getSub();
   }

   @Nullable
   public final PathingWorld get() {
      return PathingManager.mU.getEx();
   }
}
