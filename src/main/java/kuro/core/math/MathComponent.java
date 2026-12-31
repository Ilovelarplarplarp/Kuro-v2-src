package kuro.core.math;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class MathComponent {
   public static final long LONGVAL = 180L;
   public static final long LONGVALAlt = 220L;
   public int count = 3;
   public final List<MathComponent.Part> list = new ArrayList<>();

   public synchronized void apply(MathComponent.Part arg) {
      arg.longValAlt = System.currentTimeMillis();
      this.list.add(arg);

      while (this.list.size() > this.count) {
         this.list.remove(0);
      }
   }

   public synchronized void apply(List<MathComponent.Part> list) {
      this.list.clear();
      this.list.addAll(list.subList(Math.max(0, list.size() - this.count), list.size()));
   }

   public synchronized List<MathComponent.Part> getList() {
      Iterator iter = this.list.iterator();

      while (iter.hasNext()) {
         MathComponent.Part part = (MathComponent.Part)iter.next();
         if (part.getLong() > part.longVal + 220L) {
            iter.remove();
         }
      }

      return new ArrayList<>(this.list);
   }

   public static float computeFloatAlt(MathComponent.Part arg) {
      long longVal2 = arg.getLong();
      if (longVal2 < 180L) {
         return (float)longVal2 / 180.0F;
      } else {
         return longVal2 > arg.longVal ? Math.max(0.0F, 1.0F - (float)(longVal2 - arg.longVal) / 220.0F) : 1.0F;
      }
   }

   public static float computeFloat(MathComponent.Part arg) {
      return arg.longVal <= 0L ? 1.0F : Math.max(0.0F, Math.min(1.0F, (float)arg.getLong() / (float)arg.longVal));
   }

   public static MathComponent.Part compute(MathComponent.Part arg) {
      return arg;
   }

   public static final class Part {
      public final MathMode2 ref;
      public final Object obj;
      public final Object objAlt;
      public final String text;
      public final String textAlt;
      public final boolean flag;
      public final long longVal;
      public long longValAlt;

      public Part(MathMode2 arg, Object object, Object object2, String string, String string2, boolean bl, long l) {
         this.ref = arg;
         this.obj = object;
         this.objAlt = object2;
         this.text = string;
         this.textAlt = string2;
         this.flag = bl;
         this.longVal = l;
      }

      public static MathComponent.Part compute(MathMode2 arg, String string, String string2, boolean bl) {
         return new MathComponent.Part(arg, null, null, string, string2, bl, 3000L);
      }

      public static MathComponent.Part computeAlt(Object object, String string, String string2) {
         return new MathComponent.Part(null, object, null, string, string2, false, 3000L);
      }

      public static MathComponent.Part compute(Object object, String string, String string2) {
         return new MathComponent.Part(null, null, object, string, string2, false, 3000L);
      }

      public static MathComponent.Part compute(MathMode2 arg, Object object, String string, String string2, boolean bl, long l, long m) {
         MathComponent.Part part = new MathComponent.Part(object == null ? arg : null, object, null, string, string2, bl, l);
         part.longValAlt = System.currentTimeMillis() - Math.max(0L, m);
         return part;
      }

      public long getLong() {
         return System.currentTimeMillis() - this.longValAlt;
      }
   }
}
