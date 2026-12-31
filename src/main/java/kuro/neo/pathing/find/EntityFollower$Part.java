package kuro.neo.pathing.find;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.config.automation.AutomationConfig;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.lambda.util.CommunicationUtils;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.session.PathingManager;
import kuro.neo.pathing.session.PathingRequest;
import kuro.neo.pathing.session.PathingSession;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public final class EntityFollower$Part implements Function2<SafeContext, TickEvent.Pre, Unit> {
   @Override
   public Unit invoke(SafeContext ctx, TickEvent.Pre ev) {
      this.apply(ctx, ev);
      return Unit.INSTANCE;
   }
   public final void apply(SafeContext arg, Event arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      TickEvent.Pre pre = (TickEvent.Pre)arg2;
      SafeContext safeContext = arg;
      boolean flag = false;
      EntityFollower.Follow follow = EntityFollower.ref;
      if (follow != null) {
         EntityFollower.Follow follow2 = follow;
         Entity entity2 = (Entity)follow2.getFunction1().invoke(safeContext);
         if (entity2 == null) {
            follow2.applyAlt(follow2.getIntAlt() + 1);
            if (follow2.getIntAlt() >= 100) {
               CommunicationUtils.REF.applyNext(safeContext, "Lost sight of " + follow2.getText() + "; stopped following.", "Pathing");
               EntityFollower.REF.update();
            }
         } else {
            follow2.applyAlt(0);
            if (!(safeContext.getClientPlayerEntity().squaredDistanceTo(entity2.getEntityPos()) <= 6.25)) {
               Stance.Companion companion = Stance.REF;
               Vec3d vec = entity2.getEntityPos();
               Intrinsics.checkNotNullExpressionValue(vec, "");
               Stance stance = companion.compute(vec, entity2.isOnGround());
               PathingRequest pathingRequest = follow2.get();
               PathingSession.State state;
               if (pathingRequest != null) {
                  PathingRequest pathingRequest2 = pathingRequest;
                  PathingManager pathingManager = PathingManager.mU;
                  PathingRequest pathingRequest3 = pathingRequest2;
                  boolean flag2 = false;
                  state = pathingManager.compute(pathingRequest3);
               } else {
                  state = null;
               }

               PathingSession.State state2 = state;
               boolean flag3 = state2 != null
                  && !(state2 instanceof PathingSession.State.Complete)
                  && !(state2 instanceof PathingSession.State.Failed)
                  && !Intrinsics.areEqual(state2, PathingSession.State.Idle.nY);
               Stance stance2 = follow2.getAlt();
               boolean flag4;
               if (stance2 != null) {
                  Stance stance3 = stance2;
                  boolean flag5 = false;
                  flag4 = EntityFollower.REF.computeInt(stance3, stance) > 9;
               } else {
                  flag4 = true;
               }

               boolean flag6 = flag4;
               if (!flag3 || flag6) {
                  PathingRequest pathingRequest4 = follow2.get();
                  if (flag3 && pathingRequest4 != null) {
                     if (safeContext.getClientPlayerEntity().age - follow2.getInt() < 5) {
                        return;
                     }

                     follow2.apply(safeContext.getClientPlayerEntity().age);
                     PathingManager pathingManager2 = PathingManager.mU;
                     boolean flag7 = false;
                     if (pathingManager2.matches(safeContext, pathingRequest4, stance)) {
                        follow2.apply(stance);
                        return;
                     }
                  }

                  if (safeContext.getClientPlayerEntity().age - follow2.getInt() >= 20 || pathingRequest4 == null) {
                     follow2.apply(stance);
                     follow2.apply(safeContext.getClientPlayerEntity().age);
                     follow2.apply(PathingManager.mU.compute(AutomationConfig.REF.get(), CollectionsKt.listOf(stance)));
                  }
               }
            }
         }
      }
   }
}
