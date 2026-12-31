package kuro.core.world;

import java.util.Objects;
import java.util.function.Consumer;

public class WorldComponent5 extends WorldComponent9<String> {
   public String text;
   public Consumer<String> consumer;

   public WorldComponent5(String string, String string2) {
      this(string, "", string2);
   }

   public WorldComponent5(String string, String string2, String string3) {
      super(string, string2);
      this.text = string3;
   }

   public String getText() {
      return this.text;
   }

   public WorldComponent5 compute(Consumer<String> consumer) {
      this.consumer = consumer;
      return this;
   }

   public void apply(String string) {
      boolean flag = !Objects.equals(this.text, string);
      this.text = string;
      if (flag && this.consumer != null) {
         this.consumer.accept(string);
      }
   }

   @Override
   public String getObject() {
      return this.getText();
   }
}
