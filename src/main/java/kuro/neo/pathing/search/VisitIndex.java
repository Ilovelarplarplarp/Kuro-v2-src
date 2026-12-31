package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VisitIndex {
   @NotNull
   public static final VisitIndex.Companion kC = new VisitIndex.Companion();
   @NotNull
   public final Function0<ValueAnchor3> kD;
   @Nullable
   public ValueAnchor3 kE;
   @NotNull
   public final HashMap<Stance, Integer> kF;
   @Deprecated
   public static final int kG = 300;

   public VisitIndex(@NotNull Function0<ValueAnchor3> function0) {
      super();
      Intrinsics.checkNotNullParameter(function0, "");
      this.kD = function0;
      this.kF = new HashMap<>();
   }

   public final void update() {
      this.kE = null;
      this.kF.clear();
   }

   public final boolean matches(@NotNull ValueAnchor3 arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      ValueAnchor3 valueAnchor3 = (ValueAnchor3)this.kD.invoke();
      if (valueAnchor3 == null) {
         this.update();
      } else if (valueAnchor3 != this.kE) {
         this.apply(valueAnchor3);
      }

      for (ValueAnchor3 valueAnchor32 = arg; valueAnchor32 != null; valueAnchor32 = valueAnchor32.getSub()) {
         if (valueAnchor32 == this.kE) {
            Integer numObj = this.kF.get(arg2);
            if (numObj != null) {
               return numObj >= valueAnchor32.getInt() - 300;
            }

            return false;
         }

         if (Intrinsics.areEqual(valueAnchor32.getMain(), arg2)) {
            return true;
         }

         if (valueAnchor32.checkAlt()) {
            return false;
         }
      }

      return false;
   }

   public final void apply(ValueAnchor3 arg) {
      ValueAnchor3 valueAnchor3 = this.kE;
      ArrayList list = new ArrayList();
      ValueAnchor3 valueAnchor32 = arg;
      boolean flag = false;

      while (valueAnchor32 != null) {
         if (valueAnchor32 == valueAnchor3) {
            flag = true;
            break;
         }

         list.add(valueAnchor32);
         if (valueAnchor32.checkAlt()) {
            break;
         }

         valueAnchor32 = valueAnchor32.getSub();
      }

      if (!flag) {
         this.kF.clear();
      }

      Iterator iter = list.iterator();
      Intrinsics.checkNotNullExpressionValue(iter, "");

      while (iter.hasNext()) {
         ValueAnchor3 valueAnchor33 = (ValueAnchor3)iter.next();
         Intrinsics.checkNotNullExpressionValue(valueAnchor33, "");
         ValueAnchor3 valueAnchor34 = valueAnchor33;
         this.kF.merge(valueAnchor34.getMain(), valueAnchor34.getInt(), (a, b) -> Math.min((Integer)a, (Integer)b));
      }

      this.kE = arg;
   }

   public static final Integer computeInteger(Function2 function2, Object object, Object object2) {
      return (Integer)function2.invoke(object, object2);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
