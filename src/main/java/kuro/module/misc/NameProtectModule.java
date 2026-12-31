package kuro.module.misc;

import kuro.core.io.IoComponent8;
import kuro.core.world.WorldComponent5;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public class NameProtectModule extends RegistryComponent4 {
   public final WorldComponent5 ref = new WorldComponent5("Alias", "Text rendered instead of your username", "Kuro+");
   public final IoComponent8.Contract refAlt = new NameProtectModule.Part();

   public NameProtectModule() {
      super("NameProtect", "Hides your username in chat, tab list, and nametags", RegistryMode.REFAlt);
      this.apply(this.ref);
   }

   @Override
   public void update() {
      IoComponent8.applyAlt(this.refAlt);
   }

   @Override
   public void updateAlt() {
      IoComponent8.apply(this.refAlt);
   }

   public class Part implements IoComponent8.Contract {
      public kuro.module.misc.NameProtectModule ref;

      @Override
      public boolean check() {
         return NameProtectModule.this.check_36();
      }

      @Override
      public String getTextAlt() {
         return NameProtectModule.this.mc.player != null ? NameProtectModule.this.mc.player.getGameProfile().name() : "";
      }

      @Override
      public String getText() {
         return NameProtectModule.this.ref.getText() == null ? "" : NameProtectModule.this.ref.getText();
      }
   }
}
