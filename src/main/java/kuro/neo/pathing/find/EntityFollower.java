package kuro.neo.pathing.find;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.core.Loadable;
import kuro.neo.lambda.event.EventFlow;
import kuro.neo.lambda.event.events.ConnectionEvent;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.lambda.event.listener.SafeListener;
import kuro.neo.lambda.event.listener.UnsafeListener;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.session.PathingManager;
import kuro.neo.pathing.session.PathingRequest;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EntityFollower implements Loadable {
   @NotNull
   public static final EntityFollower REF = new EntityFollower();
   @Nullable
   public static EntityFollower.Follow ref;
   public static final double VALUE = 2.5;
   public static final int COUNT = 3;
   public static final int COUNTAlt = 20;
   public static final int COUNTNext = 5;
   public static final int COUNTMain = 100;

   public final void apply(@NotNull String string, @NotNull Function1<? super SafeContext, ? extends Entity> function1) {
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(function1, "");
      this.update();
      ref = new EntityFollower.Follow(string, function1);
   }

   public final void update() {
      if (ref != null) {
         EntityFollower.Follow follow = ref;
         ref = null;
         if (follow.get() != null) {
            PathingManager.mU.updateAlt();
         }
      }
   }

   @Nullable
   public final String getText() {
      String str;
      if (ref != null) {
         EntityFollower.Follow follow = ref;
         boolean flag = false;
         str = "Following " + follow.getText() + ".";
      } else {
         str = null;
      }

      return str;
   }

   public final int computeInt(Stance arg, Stance arg2) {
      int num = arg.getIntExtra() - arg2.getIntExtra();
      int num2 = arg.getIntSub() - arg2.getIntSub();
      int num3 = arg.getInt() - arg2.getInt();
      return num * num + num2 * num2 + num3 * num3;
   }

   static {
      SafeListener.Companion companion = SafeListener.REF;
      Function0 function0 = SafeListener.Companion.Part3.REF;
      boolean flag = false;
      SafeListener safeListener = new SafeListener(((Number)function0.invoke()).intValue(), new EntityFollower$Part());
      EventFlow.REF.apply(TickEvent.Pre.class, safeListener.getInt(), ev -> { safeListener.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
      UnsafeListener.Companion companion2 = UnsafeListener.REF;
      function0 = UnsafeListener.Companion.Part3.REF;
      flag = false;
      UnsafeListener unsafeListener = new UnsafeListener(((Number)function0.invoke()).intValue(), new EntityFollower$Part2());
      EventFlow.REF.apply(ConnectionEvent.Disconnect.class, unsafeListener.getInt(), ev -> { unsafeListener.apply((kuro.neo.lambda.event.Event)ev); return kotlin.Unit.INSTANCE; });
   }

   public static final class Follow {
      @NotNull
      public final String text;
      @NotNull
      public final Function1<SafeContext, Entity> function1;
      @Nullable
      public PathingRequest ref;
      @Nullable
      public Stance refAlt;
      public int count;
      public int countAlt;

      public Follow(@NotNull String string, @NotNull Function1<? super SafeContext, ? extends Entity> function1) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         Intrinsics.checkNotNullParameter(function1, "");
         this.text = string;
         this.function1 = (Function1<SafeContext,Entity>)function1;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @NotNull
      public final Function1<SafeContext, Entity> getFunction1() {
         return this.function1;
      }

      @Nullable
      public final PathingRequest get() {
         return this.ref;
      }

      public final void apply(@Nullable PathingRequest arg) {
         this.ref = arg;
      }

      @Nullable
      public final Stance getAlt() {
         return this.refAlt;
      }

      public final void apply(@Nullable Stance arg) {
         this.refAlt = arg;
      }

      public final int getInt() {
         return this.count;
      }

      public final void apply(int i) {
         this.count = i;
      }

      public final int getIntAlt() {
         return this.countAlt;
      }

      public final void applyAlt(int i) {
         this.countAlt = i;
      }
   }
}
