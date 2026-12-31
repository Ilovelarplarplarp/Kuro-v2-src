package kuro.module.world;

import java.util.List;
import kuro.module.render.RenderComponent19;
import kuro.render.fx.FxComponent3;
import kuro.render.fx.FxComponent4;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;

public class WorldComponent31 extends FxComponent4 {
   public static final List<String> LIST = List.of("Nebula", "Galaxy", "Aurora", "Inferno", "Frost", "Plasma", "Prism", "Void");
   public final kuro.core.world.WorldComponent12 ref = this.compute("Skin", LIST.toArray(String[]::new));
   public final kuro.core.world.WorldComponent8 refAlt = this.compute("Sword", true);
   public final kuro.core.world.WorldComponent8 refNext = this.compute("Armour", true);
   public final kuro.core.world.WorldComponent12 refMain = this.compute("Motion", "Flow", "Parallax");
   public static WorldComponent31 refSub;

   public WorldComponent31() {
      super("GearOverlay", "Animated 3D nebula, galaxy, fire and more skins on swords and armour");
      refSub = this;
   }

   @Override
   public void apply(FxComponent3 arg) {
      RenderComponent19.apply(getIntAlt());
   }

   public static int getIntAlt() {
      WorldComponent31 worldComponent31 = refSub;
      return worldComponent31 != null && worldComponent31.check_36() ? LIST.indexOf(worldComponent31.ref.getTextMain()) : -1;
   }

   public static boolean check() {
      return refSub != null && "Parallax".equals(refSub.refMain.getTextMain());
   }

   public static int getIntNext() {
      return refSub != null && refSub.refNext.getBoolean() ? getIntAlt() : -1;
   }

   public static int computeInt(ItemStack itemStack) {
      return refSub != null && refSub.refAlt.getBoolean() && itemStack.isIn(ItemTags.SWORDS) ? getIntAlt() : -1;
   }
}
