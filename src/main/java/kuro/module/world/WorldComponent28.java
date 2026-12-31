package kuro.module.world;

import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public class WorldComponent28 extends RegistryComponent4 {
   public static WorldComponent28 ref;
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("No Particles", "Stops every particle from spawning", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("No Weather", "No rain, snow or storm darkening", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8(
      "No Fire Overlay", "Hides the flames over your screen while burning", true
   );
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8("No Scoreboard", "Hides the scoreboard sidebar", false);
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("No Title", "Hides big title and subtitle text", false);
   public final kuro.core.world.WorldComponent8 refCore = new kuro.core.world.WorldComponent8(
      "No Hotbar Text", "Hides action-bar messages above the hotbar", false
   );
   public final kuro.core.world.WorldComponent8 refAux = new kuro.core.world.WorldComponent8(
      "No Background Tint", "No dark tint or blur behind menus while in a world", false
   );
   public final kuro.core.world.WorldComponent8 ref_8 = new kuro.core.world.WorldComponent8(
      "Short Loading Screen", "Closes the world loading screen as soon as you're in", false
   );

   public WorldComponent28() {
      super("Render Optimizer", "Turns off render work and screen clutter for more FPS", RegistryMode.REFMain);
      this.apply(this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
      ref = this;
   }

   public static boolean matches(kuro.core.world.WorldComponent8 arg) {
      WorldComponent28 worldComponent28 = ref;
      return worldComponent28 != null && worldComponent28.check_36() && arg.getBoolean();
   }

   public static boolean checkSub() {
      return ref != null && matches(ref.refAlt);
   }

   public static boolean checkAlt() {
      return ref != null && matches(ref.refNext);
   }

   public static boolean checkEx() {
      return ref != null && matches(ref.refMain);
   }

   public static boolean checkAux() {
      return ref != null && matches(ref.refSub);
   }

   public static boolean checkMain() {
      return ref != null && matches(ref.refExtra);
   }

   public static boolean check() {
      return ref != null && matches(ref.refCore);
   }

   public static boolean checkNext() {
      return ref != null && matches(ref.refAux);
   }

   public static boolean checkExtra() {
      return ref != null && matches(ref.ref_8);
   }
}
