package kuro.core.ref;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kuro.hud.widget.WidgetComponent4;

public class RefComponent {
   public static final RefComponent REF = new RefComponent();
   public final Set<String> set = ConcurrentHashMap.newKeySet();

   public void applyAlt(String string) {
      if (string != null && !string.trim().isEmpty()) {
         boolean flag = this.set.add(string.toLowerCase().trim());
         if (flag) {
            this.update();
         }
      }
   }

   public void apply(String string) {
      if (string != null) {
         boolean flag = this.set.remove(string.toLowerCase().trim());
         if (flag) {
            this.update();
         }
      }
   }

   public boolean matches(String string) {
      return string == null ? false : this.set.contains(string.toLowerCase().trim());
   }

   public boolean matchesAlt(String string) {
      if (this.matches(string)) {
         this.apply(string);
         return false;
      } else {
         this.applyAlt(string);
         return true;
      }
   }

   public void updateAlt() {
      if (!this.set.isEmpty()) {
         this.set.clear();
         this.update();
      }
   }

   public Set<String> getSet() {
      return this.set;
   }

   public void update() {
      try {
         WidgetComponent4.get().updateExtra();
      } catch (Throwable err) {
      }
   }
}
