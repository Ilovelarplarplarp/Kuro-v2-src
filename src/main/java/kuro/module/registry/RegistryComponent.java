package kuro.module.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kuro.core.io.Duration;
import kuro.event.KuroEvent5;
import kuro.render.gui.DebugModule;
import kuro.ui.notify.NotifyComponent;

public final class RegistryComponent {
   public static final RegistryComponent REF = new RegistryComponent();
   public final List<RegistryComponent4> list = new CopyOnWriteArrayList<>();
   public final List<RegistryComponent4> listAlt = new CopyOnWriteArrayList<>();
   public final Map<Class<? extends RegistryComponent4>, RegistryComponent4> map = new ConcurrentHashMap<>();
   public final Map<String, RegistryComponent4> mapAlt = new ConcurrentHashMap<>();
   public final Map<String, RegistryComponent4> mapNext = new ConcurrentHashMap<>();
   public final Map<RegistryMode, List<RegistryComponent4>> mapMain = new ConcurrentHashMap<>();
   public final Set<String> set = ConcurrentHashMap.newKeySet();
   public volatile boolean flag;

   public synchronized void apply(RegistryComponent4 arg) {
      this.apply(arg, (String)null);
   }

   public synchronized void apply(RegistryComponent4 arg, String string) {
      if (arg != null) {
         String str = string != null && !string.isBlank() ? string : arg.getClass().getName();

         try {
            arg.applyAlt(str);
            RegistryComponent5.applyAlt(arg);
         } catch (Throwable err) {
            DebugModule.apply("loader", "Failed to attach module id '" + str + "' to " + arg.getTextNext(), err);
            this.apply(arg, err);
            return;
         }

         if (this.mapNext.containsKey(str)) {
            DebugModule.applyMain("loader", "Duplicate module id rejected: " + str + " for class " + arg.getClass().getName());
         } else {
            String str2 = arg.getTextNext().toLowerCase(Locale.ROOT);
            if (this.mapAlt.containsKey(str2)) {
               DebugModule.applyAlt("loader", "Duplicate module display name: " + arg.getTextNext());
            }

            this.list.add(arg);
            this.map.put((Class<? extends RegistryComponent4>)arg.getClass(), arg);
            this.mapAlt.put(str2, arg);
            this.mapNext.put(str, arg);
            this.mapMain.computeIfAbsent(arg.getMain(), argVal -> new CopyOnWriteArrayList<>()).add(arg);

            try {
               arg.update_23();
            } catch (Throwable err2) {
               DebugModule.apply("loader", "Failed to capture defaults for module " + str, err2);
            }

            if (arg.check_36() && !this.listAlt.contains(arg)) {
               this.listAlt.add(arg);
            }
         }
      }
   }

   public synchronized void apply(RegistryComponent4... args) {
      for (RegistryComponent4 registryComponent4 : args) {
         this.apply(registryComponent4);
      }
   }

   public void apply(RegistryComponent4 arg, Throwable throwable) {
      if (arg != null) {
         String str = arg.getId();
         this.set.add(str);
         DebugModule.apply("module", "Module quarantined due to error: " + str + " (" + arg.getTextNext() + ")", throwable);

         try {
            if (arg.check_36()) {
               arg.applyExt(false);
            }
         } catch (Throwable err) {
         }
      }
   }

   public boolean matches(RegistryComponent4 arg) {
      return arg != null && this.set.contains(arg.getId());
   }

   public boolean matches(String string) {
      return string != null && this.set.contains(string);
   }

   public Set<String> getSet() {
      return Collections.unmodifiableSet(this.set);
   }

   public synchronized void update() {
      for (RegistryComponent4 registryComponent4 : this.list) {
         if (registryComponent4.check_36()) {
            registryComponent4.applyExt(false);
         }
      }

      this.list.clear();
      this.listAlt.clear();
      this.map.clear();
      this.mapAlt.clear();
      this.mapNext.clear();
      this.mapMain.clear();
      this.set.clear();
   }

   public List<RegistryComponent4> getList() {
      ArrayList list2 = new ArrayList<>(this.list);
      list2.sort(
         Comparator.<RegistryComponent4>comparingInt(arg -> arg.getMain().ordinal())
            .thenComparing(RegistryComponent4::getTextNext, String.CASE_INSENSITIVE_ORDER)
      );
      return Collections.unmodifiableList(list2);
   }

   public List<RegistryComponent4> computeListAlt(RegistryMode arg) {
      List list2 = this.mapMain.get(arg);
      if (list2 == null) {
         return Collections.emptyList();
      }

      ArrayList list3 = new ArrayList(list2);
      list3.sort(Comparator.comparing(RegistryComponent4::getTextNext, String.CASE_INSENSITIVE_ORDER));
      return Collections.unmodifiableList(list3);
   }

   public List<RegistryComponent4> getListAlt() {
      return Collections.unmodifiableList(this.listAlt);
   }

   public <T extends RegistryComponent4> T compute(Class<T> class_) {
      return (T)this.map.get(class_);
   }

   public RegistryComponent4 compute(String string) {
      return string == null ? null : this.mapAlt.get(string.toLowerCase(Locale.ROOT));
   }

   public RegistryComponent4 computeAlt(String string) {
      return string == null ? null : this.mapNext.get(string);
   }

   public void apply(boolean bl) {
      this.flag = bl;
   }

   public boolean check() {
      return this.flag;
   }

   public void applyAlt(RegistryComponent4 arg) {
      if (arg != null) {
         if (arg.check_36()) {
            if (!this.listAlt.contains(arg)) {
               this.listAlt.add(arg);
            }
         } else {
            this.listAlt.remove(arg);
         }

         KuroEvent5.compute(arg, arg.check_36());
         if (!this.flag) {
            try {
               if (Duration.REFNext.getBoolean()) {
                  String str = arg.getTextNext();
                  if ("Notifications".equalsIgnoreCase(str) || "ClickGUI".equalsIgnoreCase(str)) {
                     return;
                  }

                  NotifyComponent.apply(str, arg.check_36());
               }
            } catch (Throwable err) {
            }
         }
      }
   }
}
