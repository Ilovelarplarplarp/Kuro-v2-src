package kuro.neo.lambda.interaction.managers.rotating;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.TickEvent;
import net.minecraft.client.network.ClientPlayerEntity;

public final class RotationManager$Part implements Function2<SafeContext, TickEvent.Pre, Unit> {
   @Override
   public Unit invoke(SafeContext arg, TickEvent.Pre arg2) {
      this.apply(arg, arg2);
      return Unit.INSTANCE;
   }

   public final void apply(SafeContext arg, Event arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      TickEvent.Pre pre = (TickEvent.Pre)arg2;
      boolean flag = false;
      RotationManager.apply(RotationManager.getLong() + 1L);
      RotationManager.applyAlt(RotationManager.REF);
      if (RotationManager.REF.getExtra() == null) {
         RotationManager.getMain().update();
         ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
         if (player2 != null) {
            RotationManager.apply(new Rotation(player2.getYaw(), player2.getPitch()));
         }
      } else {
         RotationManager.apply(RotationManager.REF);
      }
   }
}
