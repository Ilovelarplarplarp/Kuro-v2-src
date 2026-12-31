package kuro.neo.pathing.actions.families;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseMoveCosts;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.MotionTemplateId;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.families.jump.JumpMovement;
import kuro.neo.pathing.core.MovementId;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovementCatalog {
   @NotNull
   public static final MovementCatalog.Companion REF = new MovementCatalog.Companion();
   @NotNull
   public final List<Movement> list;
   @NotNull
   public final List<MotionTemplate> listAlt;
   @NotNull
   public final Map<MovementId, Movement> map;
   @NotNull
   public final SimpleMoveOptions ref;
   @NotNull
   public static final List<Movement> LIST;

   public MovementCatalog(List<? extends Movement> list, List<MotionTemplate> list2, Map<MovementId, ? extends Movement> map, SimpleMoveOptions arg) {
      this.list = (List<Movement>)list;
      this.listAlt = list2;
      this.map = (Map)map;
      this.ref = arg;
   }

   @NotNull
   public final List<Movement> getListAlt() {
      return this.list;
   }

   @NotNull
   public final List<MotionTemplate> getList() {
      return this.listAlt;
   }

   @NotNull
   public final SimpleMoveOptions get() {
      return this.ref;
   }

   @Nullable
   public final Movement compute(@NotNull String string) {
      Intrinsics.checkNotNullParameter(string, "");
      return this.map.get(MovementId.compute(string));
   }

   public final boolean matches(@NotNull String string) {
      Intrinsics.checkNotNullParameter(string, "");
      return this.map.containsKey(MovementId.compute(string));
   }

   public MovementCatalog(List list, List list2, Map map, SimpleMoveOptions arg, DefaultConstructorMarker defaultConstructorMarker) {
      this(list, list2, map, arg);
   }

   static {
      Movement[] movementArr = new Movement[]{
         WalkMovement.REF,
         JumpMovement.REF,
         NeoMovement.REF,
         DropMovement.REF,
         ClimbMovement.REF,
         LadderCatchMovement.REF,
         SwimMovement.REF,
         DiveMovement.REF,
         SlimeBounceMovement.REF,
         FallMovement.REF,
         HoneySlideMovement.REF
      };
      LIST = CollectionsKt.listOf(movementArr);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final List<Movement> getList() {
         return MovementCatalog.LIST;
      }

      @NotNull
      public final MovementCatalog compute(@NotNull CoarseMoveCosts arg, @NotNull SimpleMoveOptions arg2, @NotNull List<? extends Movement> list) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(list, "");
         MovementContext movementContext = new MovementContext(arg2, arg);
         LinkedHashMap map2 = new LinkedHashMap();
         ArrayList list3 = new ArrayList();
         List list4 = list;
         boolean flag = false;
         Iterable items = list4;
         ArrayList list5 = new ArrayList();
         boolean flag2 = false;

         for (Object obj : items) {
            Movement movement = (Movement)obj;
            boolean flag3 = false;
            List list6 = movement.computeList(movementContext);
            boolean flag4;
            if (list6.isEmpty() && !movement.matches(arg2)) {
               flag4 = false;
            } else {
               map2.put(MovementId.compute(movement.getText()), movement);
               Iterable items2 = list6;
               boolean flag5 = false;

               for (Object obj2 : items2) {
                  TemplateSpec templateSpec = (TemplateSpec)obj2;
                  boolean flag6 = false;
                  map2.putIfAbsent(MovementId.compute(templateSpec.getText()), movement);
               }

               CollectionsKt.addAll(list3, list6);
               flag4 = true;
            }

            if (flag4) {
               list5.add(obj);
            }
         }

         List list7 = list5;
         Iterable items3 = list3;
         boolean flag7 = false;
         Iterable items4 = items3;
         ArrayList list8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
         boolean flag8 = false;
         int num = 0;

         for (Object obj3 : items4) {
            int num2 = num++;
            if (num2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            TemplateSpec templateSpec2 = (TemplateSpec)obj3;
            int num3 = num2;
            ArrayList list9 = list8;
            boolean flag9 = false;
            list9.add(templateSpec2.compute(MotionTemplateId.computeIntAlt(num3)));
         }

         list4 = list8;
         return new MovementCatalog(list7, list4, map2, arg2, null);
      }

      public static MovementCatalog compute(MovementCatalog.Companion arg, CoarseMoveCosts arg2, SimpleMoveOptions arg3, List list, int i, Object object) {
         if ((i & 4) != 0) {
            list = arg.getList();
         }

         return arg.compute(arg2, arg3, list);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
