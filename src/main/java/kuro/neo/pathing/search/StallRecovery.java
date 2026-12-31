package kuro.neo.pathing.search;

import java.util.HashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StallRecovery {
   @NotNull
   public static final StallRecovery.Companion jk = new StallRecovery.Companion();
   @NotNull
   public final Frontier jl;
   @NotNull
   public final Publications jm;
   @Nullable
   public final WorldLink jn;
   public long jo;
   public int jp;
   public int hU;
   @NotNull
   public final HashSet<Integer> jq;
   public static final long jr = 200L;
   public static final long js = 4000L;
   public static final int jt = 2;
   public static final int ju = 5;

   public StallRecovery(@NotNull Frontier arg, @NotNull Publications arg2, @Nullable WorldLink arg3) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.jl = arg;
      this.jm = arg2;
      this.jn = arg3;
      this.jq = new HashSet<>();
   }

   public final void updateNext() {
      this.jo = 0L;
      this.jp = 0;
   }

   public final boolean checkNext() {
      if (this.jl.checkSub() || !this.jl.checkNext() || this.jn == null) {
         return false;
      } else if (this.jo < 4000L && this.jp < 2) {
         this.jo += 200L;
         return true;
      } else {
         return false;
      }
   }

   public final void apply(boolean bl) {
      if (bl) {
         this.jp = 0;
      } else {
         int num = this.jp++;
      }
   }

   public final boolean check() {
      if (this.jn == null) {
         return false;
      }

      Integer numObj = this.jm.getInteger();
      if (numObj == null) {
         if (this.jo >= 4000L) {
            return false;
         }

         this.jo += 200L;
         return true;
      } else {
         int num = numObj.intValue();
         boolean flag = false;
         Publication publication = this.jm.getMain();
         boolean flag2 = false;
         return publication != null && num < publication.getNext().getInt();
      }
   }

   public final int getInt() {
      return this.hU;
   }

   public final void updateAlt() {
      this.update();
   }

   public final void update() {
      this.hU = 0;
      this.jq.clear();
   }

   public final boolean checkAlt() {
      return this.hU < 5 && this.jm.getMain() != null;
   }

   @Nullable
   public final ValueAnchor3 get() {
      if (this.hU >= 5) {
         return null;
      }

      ValueAnchor3 valueAnchor3;
      label56: {
         valueAnchor3 = this.jm.getAlt();
         if (valueAnchor3 != null) {
            valueAnchor3 = valueAnchor3.getExtra();
            if (valueAnchor3 != null) {
               ValueAnchor3 valueAnchor32 = valueAnchor3;
               ValueAnchor3 valueAnchor33 = valueAnchor32;
               boolean flag = false;
               valueAnchor3 = this.jm.matchesAlt(valueAnchor33) && this.jq.add(valueAnchor33.getInt()) ? valueAnchor32 : null;
               if (valueAnchor3 != null) {
                  break label56;
               }
            }
         }

         label40: {
            Publication publication = this.jm.getMain();
            if (publication != null) {
               Integer numObj = this.jm.getInteger();
               valueAnchor3 = publication.compute((numObj != null ? numObj : 0) + 20);
               if (valueAnchor3 != null) {
                  valueAnchor3 = valueAnchor3.get();
                  if (valueAnchor3 != null) {
                     ValueAnchor3 valueAnchor34 = valueAnchor3;
                     Publications publications = this.jm;
                     ValueAnchor3 valueAnchor35 = valueAnchor34;
                     boolean flag2 = false;
                     valueAnchor3 = publications.matchesAlt(valueAnchor35) ? valueAnchor34 : null;
                     break label40;
                  }
               }
            }

            valueAnchor3 = null;
         }

         if (valueAnchor3 == null) {
            return null;
         }
      }

      ValueAnchor3 valueAnchor36 = valueAnchor3;
      int num = this.hU++;
      return valueAnchor36;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
