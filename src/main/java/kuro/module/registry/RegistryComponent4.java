package kuro.module.registry;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.event.KuroEvent;
import kuro.event.KuroEvent2;
import kuro.hud.widget.WidgetComponent;
import kuro.hud.widget.WidgetComponent4;
import kuro.render.gui.DebugModule;
import net.minecraft.client.MinecraftClient;

public abstract class RegistryComponent4 implements KuroEvent {
   public final MinecraftClient mc = MinecraftClient.getInstance();
   public final String text;
   public final String textAlt;
   public final RegistryMode ref;
   public String textNext;
   public int count;
   public boolean flag;
   public RegistryComponent4 refAlt;
   public final List<RegistryComponent4> list = new ArrayList<>();
   public boolean flagAlt;
   public boolean flagNext;
   public boolean flagMain;
   public boolean flagSub;
   public final List<WorldComponent9<?>> listAlt = new ArrayList<>();
   public boolean flagExtra;
   public boolean flagCore;
   public int countAlt;
   public WorldComponent5 refNext;
   public WorldComponent5 refMain;
   public WorldComponent12 refSub;
   public WorldComponent10 refExtra;
   public WorldComponent5 refCore;
   public WorldComponent10 refAux;
   public boolean flagAux;
   public long longVal = -1L;
   public boolean flag_8 = true;
   public boolean flag_9;
   public final List<RegistryComponent4.Entry> listNext = new ArrayList<>();
   public Supplier<Boolean> supplier;
   public WorldComponent8 ref_8;

   @Override
   public final boolean check_11() {
      if (this.refNext == null && this.refMain == null && this.supplier == null) {
         return true;
      }

      if (!this.flag) {
         return true;
      }

      long longVal2 = System.nanoTime() / 10000000L;
      if (longVal2 == this.longVal) {
         return this.flag_8;
      }

      this.longVal = longVal2;
      boolean flag2 = (this.supplier == null || this.supplier.get()) && RegistryComponent5.matches(this);
      if (!flag2 && !this.flagAux) {
         this.flagAux = true;
         this.apply(this::updateAlt);
      } else if (flag2 && this.flagAux) {
         this.flagAux = false;
         this.apply(this::update);
      }

      this.flag_8 = flag2;
      return flag2;
   }

   public void apply(Runnable runnable) {
      Object obj = KuroEvent2.THREADLOCAL.get();
      KuroEvent2.THREADLOCAL.set(this);

      try {
         runnable.run();
      } catch (Throwable err) {
         DebugModule.apply("Conditions pause failed for " + this.text, err);
      } finally {
         KuroEvent2.THREADLOCAL.set(obj);
      }
   }

   public RegistryComponent4(String string, String string2, RegistryMode arg) {
      this(string, string2, arg, -1);
   }

   public RegistryComponent4(String string, String string2, RegistryMode arg, int i) {
      this.text = string;
      this.textAlt = string2;
      this.ref = arg;
      this.count = i;
      this.countAlt = i;
      this.flagCore = false;
   }

   public final String getId() {
      return this.textNext != null ? this.textNext : this.getClass().getName();
   }

   public final void applyAlt(String string) {
      if (this.textNext != null && !this.textNext.equals(string)) {
         throw new IllegalStateException("Module id already attached: " + this.textNext);
      }

      if (string != null && !string.isBlank()) {
         this.textNext = string;
      } else {
         throw new IllegalArgumentException("Blank module id for " + this.getClass().getName());
      }
   }

   public final void updateAux() {
      this.applyExt(!this.flag);
   }

   public final void applyExt(boolean bl) {
      if (this.flag != bl) {
         if (this.flagAlt) {
            if (!bl) {
               this.flagMain = true;
            }
         } else {
            this.flagAlt = true;

            label335: {
               try {
                  if (!bl) {
                     this.flag = false;
                     boolean flag2 = this.flagAux;
                     this.flagAux = false;
                     Object obj = KuroEvent2.THREADLOCAL.get();
                     KuroEvent2.THREADLOCAL.set(this);

                     try {
                        try {
                           if (!flag2) {
                              this.updateAlt();
                           }
                        } catch (Throwable err) {
                           DebugModule.apply("onDisable failed for " + this.text, err);
                        }
                        break label335;
                     } finally {
                        KuroEvent2.THREADLOCAL.set(obj);
                        RegistryComponent5.apply(this);
                        if (this.flagNext) {
                           KuroEvent2.REF.apply(this);
                           this.flagNext = false;
                        }
                     }
                  }

                  this.flag = true;
                  this.flagAux = false;
                  this.longVal = -1L;
                  Object obj2 = KuroEvent2.THREADLOCAL.get();
                  KuroEvent2.THREADLOCAL.set(this);

                  try {
                     this.update();
                     if (this.flagMain) {
                        this.flagMain = false;
                        this.flag = false;
                        if (this.flagNext) {
                           KuroEvent2.REF.apply(this);
                           this.flagNext = false;
                        }

                        return;
                     }

                     if (!this.flagNext) {
                        KuroEvent2.REF.applyAlt(this);
                        this.flagNext = true;
                     }
                     break label335;
                  } catch (Throwable err2) {
                     this.flag = false;
                     this.flagMain = false;
                     if (this.flagNext) {
                        KuroEvent2.REF.apply(this);
                        this.flagNext = false;
                     }

                     try {
                        this.updateAlt();
                     } catch (Throwable err3) {
                        DebugModule.apply("onDisable cleanup failed for " + this.text, err3);
                     }

                     DebugModule.apply("onEnable failed for " + this.text, err2);
                  } finally {
                     KuroEvent2.THREADLOCAL.set(obj2);
                  }
               } finally {
                  this.flagAlt = false;
               }

               return;
            }

            if (this.ref_8 != null && this.ref_8.getBoolean() && !WidgetComponent.flag) {
               for (RegistryComponent4 registryComponent4 : this.list) {
                  registryComponent4.applyExt(this.flag);
               }
            }

            if (RegistryComponent.REF != null) {
               RegistryComponent.REF.applyAlt(this);
            }
         }
      }
   }

   public final void apply(RegistryComponent4 arg) {
      if (arg.refAlt == null && arg != this) {
         arg.refAlt = this;
         this.list.add(arg);
      } else {
         throw new IllegalStateException(arg.getTextNext() + " already has a host");
      }
   }

   public final RegistryComponent4 get_41() {
      return this.refAlt;
   }

   public final void apply(Supplier<Boolean> supplier) {
      this.supplier = supplier;
   }

   public final boolean check_10() {
      return this.refAlt != null || this.flag_9;
   }

   public final void update_10() {
      this.flag_9 = true;
   }

   public final void apply(WorldComponent9<?> arg, List<WorldComponent9<?>> list, Supplier<Boolean> supplier) {
      this.listNext.add(new RegistryComponent4.Entry(arg, List.copyOf(list), supplier));
   }

   public final List<WorldComponent9<?>> getListMain() {
      if (this.listNext.isEmpty()) {
         return this.getListNext();
      }

      ArrayList list2 = new ArrayList<>(this.getListNext());

      for (RegistryComponent4.Entry mapEntry : this.listNext) {
         if (mapEntry.supplierAlt().get()) {
            int num = list2.indexOf(mapEntry.refAlt());
            list2.addAll(num < 0 ? list2.size() : num + 1, mapEntry.listAlt());
         }
      }

      return list2;
   }

   public final List<RegistryComponent4> getListExtra() {
      return this.list;
   }

   public final void apply_10(boolean bl) {
      if (this.ref_8 == null) {
         this.ref_8 = new WorldComponent8("Switch Group", "Turning this module on or off (or its keybind) does the same to every module below it", bl);
         this.ref_8.compute("Group");
         this.apply(new WorldComponent9[]{this.ref_8});
      }
   }

   public final void apply_13(boolean bl) {
      this.applyExt(bl);
   }

   public void update() {
   }

   public void updateAlt() {
   }

   public void apply(WorldComponent9<?> arg) {
      if (arg != null && !(arg instanceof WorldComponent8 worldComponent8 && worldComponent8.check())) {
         for (WorldComponent9 worldComponent9 : this.listAlt) {
            if (worldComponent9.getTextAlt().equalsIgnoreCase(arg.getTextAlt())) {
               DebugModule.applyAlt("Duplicate setting name '" + arg.getTextAlt() + "' in module " + this.getTextNext());
               return;
            }
         }

         this.listAlt.add(arg);
         arg.updateMain();
      }
   }

   public void apply(WorldComponent9<?>... args) {
      for (WorldComponent9 worldComponent9 : args) {
         this.apply(worldComponent9);
      }
   }

   public void applyAlt(WorldComponent9<?>... args) {
      this.apply(args);
   }

   public List<WorldComponent9<?>> getListNext() {
      return this.listAlt;
   }

   public <T extends WorldComponent9<?>> T computeMain(String string) {
      for (WorldComponent9 worldComponent9 : this.listAlt) {
         if (worldComponent9.getTextAlt().equals(string)) {
            return (T)worldComponent9;
         }
      }

      return null;
   }

   public String getTextNext() {
      return this.text;
   }

   public String getText() {
      return this.textAlt;
   }

   public RegistryMode getMain() {
      return this.ref;
   }

   public int getInt() {
      return this.count;
   }

   public void applyMain(int i) {
      if (this.count != i) {
         this.count = i;
         WidgetComponent4.get().updateExtra();
      }
   }

   public boolean check_36() {
      return this.flag;
   }

   public boolean checkCore() {
      return this.flagSub;
   }

   public void applyMain(boolean bl) {
      this.flagSub = bl;
   }

   public int getIntMain() {
      return this.countAlt;
   }

   public void update_12() {
      this.applyMain(this.countAlt);
      this.flagSub = false;

      for (WorldComponent9 worldComponent9 : this.listAlt) {
         worldComponent9.updateNext();
      }
   }

   public void update_23() {
      this.flagExtra = true;
      this.flagCore = this.flag;
      this.countAlt = this.count;

      for (WorldComponent9 worldComponent9 : this.listAlt) {
         worldComponent9.updateMain();
      }
   }

   public boolean check_23() {
      return this.flag != this.flagCore;
   }

   public boolean check_26() {
      return this.count != this.countAlt;
   }

   public boolean check_20() {
      for (WorldComponent9 worldComponent9 : this.listAlt) {
         if (worldComponent9.checkAlt()) {
            return true;
         }
      }

      return false;
   }

   public boolean check_28() {
      if (this.check_23()) {
         return true;
      } else if (this.check_26()) {
         return true;
      } else if (this.checkCore()) {
         return true;
      } else {
         return this.check_20() ? true : WidgetComponent.matchesAlt(this);
      }
   }

   public void update_21() {
      if (this.flag != this.flagCore) {
         this.applyExt(this.flagCore);
      }

      this.update_12();
      WidgetComponent.apply(WidgetComponent.formatText(this));
   }

   public record Entry(WorldComponent9<?> ref, List<WorldComponent9<?>> list, Supplier<Boolean> supplier) {

      public WorldComponent9<?> refAlt() {
         return this.ref;
      }

      public List<WorldComponent9<?>> listAlt() {
         return this.list;
      }

      public Supplier<Boolean> supplierAlt() {
         return this.supplier;
      }
   }
}
