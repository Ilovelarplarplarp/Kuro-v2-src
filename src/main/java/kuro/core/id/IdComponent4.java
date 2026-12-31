package kuro.core.id;

import kuro.core.cfg.CfgComponent5;
import kuro.core.cfg.CfgComponent7;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent9;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent18;
import kuro.ui.model.ModelComponent2;
import net.minecraft.client.MinecraftClient;

public final class IdComponent4 {
   public static final IdComponent4 REF = new IdComponent4();
   public static final int COUNT = 1000;
   public RegistryComponent4 ref = null;
   public boolean flag = false;

   public synchronized void update() {
      if (!this.flag) {
         KuroEvent2.REF.applyAlt(this);
         this.flag = true;
      }
   }

   public void applyAlt(RegistryComponent4 arg) {
      this.ref = arg;
   }

   public void updateAlt() {
      this.ref = null;
   }

   public RegistryComponent4 get() {
      return this.ref;
   }

   public boolean check() {
      if (this.ref != null) {
         return true;
      }

      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
         for (WorldComponent9 worldComponent9 : registryComponent4.getListNext()) {
            if (worldComponent9 instanceof WorldComponent worldComponent && worldComponent.checkMain()) {
               return true;
            }
         }
      }

      return false;
   }

   @KuroEvent6
   public void apply(CfgComponent5 arg) {
      if (arg.checkNext()) {
         this.apply(arg.getInt(), false);
      } else if (arg.checkAlt()) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient == null || !GuiComponent18.matches(minecraftClient)) {
            if (this.ref != null) {
               if (arg.getInt() != 256) {
                  if (arg.getInt() != 259 && arg.getInt() != 261) {
                     this.ref.applyMain(arg.getInt());
                     this.apply(this.ref);
                  } else {
                     this.ref.applyMain(-1);
                     this.apply(this.ref);
                  }
               }

               this.ref = null;
            } else {
               for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
                  for (WorldComponent9 worldComponent9 : registryComponent4.getListNext()) {
                     if (worldComponent9 instanceof WorldComponent worldComponent && worldComponent.checkMain()) {
                        worldComponent.matches(arg.getInt());
                        return;
                     }
                  }
               }

               if (arg.getInt() != IdComponent3.getInt()) {
                  this.apply(arg.getInt(), true);
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent7 arg) {
      int num = 1000 + arg.getIntAlt();
      if (arg.checkAlt()) {
         if (arg.getIntAlt() != 0) {
            this.apply(num, false);
         }
      } else if (arg.checkNext()) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient == null || !GuiComponent18.matches(minecraftClient)) {
            if (this.ref != null) {
               if (arg.getIntAlt() != 0) {
                  this.ref.applyMain(num);
                  this.apply(this.ref);
                  this.ref = null;
               }
            } else {
               for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
                  for (WorldComponent9 worldComponent9 : registryComponent4.getListNext()) {
                     if (worldComponent9 instanceof WorldComponent worldComponent && worldComponent.checkMain()) {
                        worldComponent.matches(num);
                        return;
                     }
                  }
               }

               if (arg.getIntAlt() != 0 && num != IdComponent3.getInt()) {
                  this.apply(num, true);
               }
            }
         }
      }
   }

   public void apply(RegistryComponent4 arg) {
      if (arg instanceof ModelComponent2) {
         if (arg.getInt() < 0) {
            IdComponent3.apply(341);
         } else {
            IdComponent3.updateNext();
         }
      }
   }

   public void apply(int i, boolean bl) {
      if (i != -1) {
         int num = WorldComponent.getInt();
         boolean flag2 = false;
         if (bl) {
            for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
               int num2 = WorldComponent.computeIntAlt(registryComponent4.getInt());
               if (num2 != 0 && (num & num2) == num2 && this.matches(WorldComponent.computeInt(registryComponent4.getInt()), i)) {
                  flag2 = true;
                  break;
               }
            }
         }

         for (RegistryComponent4 registryComponent42 : RegistryComponent.REF.getList()) {
            int num3 = WorldComponent.computeIntAlt(registryComponent42.getInt());
            if (this.matches(WorldComponent.computeInt(registryComponent42.getInt()), i) && (!bl || (num3 != 0 ? (num & num3) == num3 : !flag2))) {
               if (registryComponent42.checkCore()) {
                  registryComponent42.applyExt(bl);
               } else if (bl) {
                  registryComponent42.updateAux();
               }
            }
         }
      }
   }

   public boolean matches(int i, int j) {
      return i == j || i == 344 && j == 229 || i == 229 && j == 344 || i == 340 && j == 225 || i == 225 && j == 340;
   }
}
