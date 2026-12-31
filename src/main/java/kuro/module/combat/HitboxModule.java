package kuro.module.combat;

import kuro.core.io.IoComponent;
import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public class HitboxModule extends RegistryComponent4 implements IoComponent.Contract {
   public final WorldComponent8 ref = new WorldComponent8("Uniform", "Expands the hitbox equally on all axes", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Players Only", "Only expand player hitboxes", true);
   public final WorldComponent8 refNext = new WorldComponent8("Static Hitbox", "Keeps the standing hitbox size while the target is fly-flying", false);
   public final WorldComponent10 refMain = new WorldComponent10("Expand Size", 0.0, 0.0, 2.0, 0.1);
   public final WorldComponent10 refSub = new WorldComponent10("Expand X", 0.0, 0.0, 2.0, 0.1);
   public final WorldComponent10 refExtra = new WorldComponent10("Expand Y", 0.0, 0.0, 2.0, 0.1);
   public final WorldComponent10 refCore = new WorldComponent10("Expand Z", 0.0, 0.0, 2.0, 0.1);
   public final WorldComponent10 refAux = new WorldComponent10("Range", 6.0, 1.0, 20.0, 0.2);
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public HitboxModule() {
      super("Hitbox", "Makes enemy hitboxes bigger so they are easier to hit", RegistryMode.REF);
      this.refMain.compute(() -> this.ref.getBoolean());
      this.refSub.compute(() -> !this.ref.getBoolean());
      this.refExtra.compute(() -> !this.ref.getBoolean());
      this.refCore.compute(() -> !this.ref.getBoolean());
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux);
      IoComponent.apply(this);
   }

   @Override
   public boolean check() {
      return this.ref.getBoolean();
   }

   @Override
   public boolean checkMain() {
      return this.check_36();
   }

   @Override
   public boolean checkNext() {
      return this.refAlt.getBoolean();
   }

   @Override
   public boolean checkAlt() {
      return this.refNext.getBoolean();
   }

   @Override
   public double getDouble() {
      return this.refMain.getDoubleMain();
   }

   @Override
   public double getDoubleAlt() {
      return this.refSub.getDoubleMain();
   }

   @Override
   public double getDoubleNext() {
      return this.refExtra.getDoubleMain();
   }

   @Override
   public double getDoubleMain() {
      return this.refCore.getDoubleMain();
   }

   @Override
   public double getDoubleSub() {
      return this.refAux.getDoubleMain();
   }

   public static HitboxModule get() {
      return RegistryComponent.REF.compute(HitboxModule.class);
   }

   @Override
   public boolean matches(Entity entity) {
      if (entity == null) {
         return false;
      }

      if (entity instanceof PlayerEntity player2) {
         if (player2 == MC.player) {
            return false;
         }

         if (player2.isCreative() || player2.isSpectator()) {
            return false;
         }

         if (RefComponent.REF.matches(player2.getGameProfile().name())) {
            return false;
         }

         TeamsModule teamsModule = RegistryComponent.REF.compute(TeamsModule.class);
         if (teamsModule != null && teamsModule.matches(player2)) {
            return false;
         }

         if (AntiBotModule.matchesMain(player2)) {
            return false;
         }
      }

      return true;
   }
}
