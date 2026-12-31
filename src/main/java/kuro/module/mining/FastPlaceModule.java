package kuro.module.mining;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SpawnEggItem;

public class FastPlaceModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Delay", "Delay in ticks between placements (0 = instant, vanilla = 4)", 0.0, 0.0, 4.0, 1.0);
   public final WorldComponent3<FastPlaceModule.Mode> refAlt = new WorldComponent3<>(
      "Filter Mode", "Which items fast place applies to", FastPlaceModule.Mode.REF
   );
   public final WorldComponent8 refNext = new WorldComponent8("Blocks", "Apply to placeable blocks", true);
   public final WorldComponent8 refMain = new WorldComponent8("End Crystals", "Apply to End Crystals", true);
   public final WorldComponent8 refSub = new WorldComponent8("Exp Bottles", "Apply to Bottles of Enchanting", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Projectiles", "Apply to Pearls, Snowballs, Eggs, Wind Charges", true);
   public final WorldComponent8 refCore = new WorldComponent8("Potions", "Apply to Splash & Lingering Potions", true);
   public final WorldComponent8 refAux = new WorldComponent8("Fireworks", "Apply to Firework Rockets", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Spawn Eggs", "Apply to Spawn Eggs", true);
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public FastPlaceModule() {
      super("FastPlace", "Lets you place blocks and use items without delay", RegistryMode.REFSub);
      this.refNext.compute(() -> this.refAlt.getEnum() == FastPlaceModule.Mode.REFNext);
      this.refMain.compute(() -> this.refAlt.getEnum() == FastPlaceModule.Mode.REFNext);
      this.refSub.compute(() -> this.refAlt.getEnum() == FastPlaceModule.Mode.REFNext);
      this.refExtra.compute(() -> this.refAlt.getEnum() == FastPlaceModule.Mode.REFNext);
      this.refCore.compute(() -> this.refAlt.getEnum() == FastPlaceModule.Mode.REFNext);
      this.refAux.compute(() -> this.refAlt.getEnum() == FastPlaceModule.Mode.REFNext);
      this.ref_8.compute(() -> this.refAlt.getEnum() == FastPlaceModule.Mode.REFNext);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
   }

   @Override
   public void updateAlt() {
      if (MC.player != null) {
         try {
            ((MinecraftClientAccessor2)MC).setRightClickDelay(4);
         } catch (Throwable err) {
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.get() == CfgComponent9.Mode.REF) {
         if (this.check_36() && MC.player != null && MC.world != null) {
            if (this.matches(MC.player.getMainHandStack()) || this.matches(MC.player.getOffHandStack())) {
               int num = this.ref.getDoubleMain().intValue();

               try {
                  MinecraftClientAccessor2 minecraftClientAccessor2 = (MinecraftClientAccessor2)MC;
                  if (minecraftClientAccessor2.getRightClickDelay() > num) {
                     minecraftClientAccessor2.setRightClickDelay(num);
                  }
               } catch (Throwable err) {
               }
            }
         }
      }
   }

   public boolean matches(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty()) {
         Item item2 = itemStack.getItem();
         FastPlaceModule.Mode mode = this.refAlt.getEnum();
         if (mode == FastPlaceModule.Mode.REF) {
            return true;
         }

         if (mode == FastPlaceModule.Mode.REFAlt) {
            return item2 instanceof BlockItem;
         }

         if (this.refNext.getBoolean() && item2 instanceof BlockItem) {
            return true;
         }

         if (this.refMain.getBoolean() && item2.equals(Items.END_CRYSTAL)) {
            return true;
         }

         if (this.refSub.getBoolean() && item2.equals(Items.EXPERIENCE_BOTTLE)) {
            return true;
         }

         if (!this.refExtra.getBoolean()
            || !item2.equals(Items.ENDER_PEARL) && !item2.equals(Items.SNOWBALL) && !item2.equals(Items.EGG) && !item2.equals(Items.WIND_CHARGE)) {
            if (!this.refCore.getBoolean() || !item2.equals(Items.SPLASH_POTION) && !item2.equals(Items.LINGERING_POTION)) {
               return this.refAux.getBoolean() && item2.equals(Items.FIREWORK_ROCKET) ? true : this.ref_8.getBoolean() && item2 instanceof SpawnEggItem;
            } else {
               return true;
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }
}
