package kuro.core.world;

import java.util.LinkedHashSet;
import java.util.List;

public class WorldComponent12 extends WorldComponent9<String> {
   public List<String> list;
   public int count;

   public WorldComponent12(String string, String string2, String... strings) {
      super(string, "");
      this.list = computeList(strings.length == 0 ? List.of("None") : List.of(strings));
      this.count = Math.max(0, this.list.indexOf(string2));
   }

   public WorldComponent12(String string, String string2, String string3, List<String> list) {
      super(string, string2);
      this.list = computeList(list);
      this.count = Math.max(0, this.list.indexOf(string3));
   }

   public void apply(List<String> list) {
      String str = this.getTextMain();
      this.list = computeList(list);
      int num = this.list.indexOf(str);
      this.count = Math.max(0, num);
   }

   public static List<String> computeList(List<String> list) {
      return list != null && !list.isEmpty() ? List.copyOf(new LinkedHashSet<>(list)) : List.of("None");
   }

   public String getTextMain() {
      return this.list.get(this.count);
   }

   public void apply(String string) {
      int num = this.list.indexOf(string);
      if (num >= 0) {
         this.count = num;
      }

      this.applyAlt(this.getTextMain());
   }

   public List<String> getList() {
      return this.list;
   }

   public int getInt() {
      return this.count;
   }

   public void updateAlt() {
      this.count = (this.count + 1) % this.list.size();
      this.applyAlt(this.getTextMain());
   }

   public void update() {
      this.count = (this.count - 1 + this.list.size()) % this.list.size();
      this.applyAlt(this.getTextMain());
   }

   public boolean matches(String string) {
      return this.getTextMain().equals(string);
   }

   @Override
   public String getObject() {
      return this.getTextMain();
   }
}
