package kuro.core.io;

import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.entity.Entity;

public final class IoComponent6 {
   public static final int COUNT = 0;
   public static final CopyOnWriteArrayList<IoComponent6.Contract> COPYONWRITEARRAYLIST = new CopyOnWriteArrayList<>();
   public static volatile IoComponent6.Contract ref;

   public static void applyAlt(IoComponent6.Contract arg) {
      ref = arg;
   }

   public static void apply(IoComponent6.Contract arg) {
      COPYONWRITEARRAYLIST.addIfAbsent(arg);
   }

   public static void applyNext(IoComponent6.Contract arg) {
      COPYONWRITEARRAYLIST.remove(arg);
   }

   public static int outlineColor(Entity entity) {
      if (entity == null) {
         return 0;
      }

      IoComponent6.Contract contract = ref;
      if (contract != null) {
         int num = contract.outlineColor(entity);
         if (num != 0) {
            return num;
         }
      }

      for (IoComponent6.Contract contract2 : COPYONWRITEARRAYLIST) {
         int num2 = contract2.outlineColor(entity);
         if (num2 != 0) {
            return num2;
         }
      }

      return 0;
   }

   @FunctionalInterface
   public interface Contract {
      int outlineColor(Entity entity);
   }
}
