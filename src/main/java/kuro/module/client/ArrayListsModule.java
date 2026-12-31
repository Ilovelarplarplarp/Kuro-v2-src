package kuro.module.client;

import java.util.List;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public class ArrayListsModule extends RegistryComponent4 {
   public static final int COUNT = -7895310;
   public static final int COUNTAlt = -15987697;
   public final WorldComponent12 ref = new WorldComponent12("Sort", "Order of the list", "Length", List.of("Length", "A–Z"));
   public final WorldComponent6 refAlt = new WorldComponent6("Color", "Name colour (leave it to follow the theme)", -7895310);
   public final WorldComponent8 refNext = new WorldComponent8("Background", "Dark plate behind each row", true);
   public final WorldComponent6 refMain = new WorldComponent6("Background Color", "Row plate colour and opacity", -15987697);
   public final WorldComponent8 refSub = new WorldComponent8("Gradient", "Names fade through the accent from top to bottom, with a slow wave", false);
   public final WorldComponent8 refExtra = new WorldComponent8("Suffixes", "Show the mode next to the name", true);
   public final WorldComponent8 refCore = new WorldComponent8("Lowercase", "Write module names in lowercase", false);

   public ArrayListsModule() {
      super("ArrayLists", "Lists enabled modules on screen", RegistryMode.REFCore);
      this.refMain.compute(this.refNext::getBoolean);
      this.apply(this.ref, this.refAlt, this.refSub, this.refNext, this.refMain, this.refExtra, this.refCore);
   }
}
