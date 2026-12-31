package kuro.module.combat;

import kuro.core.ref.RefComponent;
import kuro.core.world.WorldComponent8;
import kuro.module.misc.TeamsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiApi;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;

public class TargetFilterModule extends RegistryComponent4 implements GuiApi {
   public final WorldComponent8 ref = new WorldComponent8("Players", "Target players", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Monsters", "Target hostile mobs", true);
   public final WorldComponent8 refNext = new WorldComponent8("Animals", "Target passive animals", false);
   public final WorldComponent8 refMain = new WorldComponent8("Invisibles", "Target invisible entities", true);
   public final WorldComponent8 refSub = new WorldComponent8("Friends", "Target friends", false);
   public final WorldComponent8 refExtra = new WorldComponent8("Teams", "Target teammates", false);
   public final WorldComponent8 refCore = new WorldComponent8("Sleeping", "Target sleeping players", false);
   public final WorldComponent8 refAux = new WorldComponent8("Bots", "Target entities detected as bots", false);
   public final WorldComponent8 ref_8 = new WorldComponent8("Dead", "Target dead or dying entities", false);

   public TargetFilterModule() {
      super("TargetFilter", "Filter entities targeted by combat modules", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
   }

   @Override
   public boolean matches(LivingEntity livingEntity) {
      if (livingEntity == null) {
         return false;
      }

      if (this.ref_8.getBoolean() || livingEntity.isAlive() && !(livingEntity.getHealth() <= 0.0F) && !livingEntity.isDead()) {
         if (!this.refAux.getBoolean() && AntiBotModule.matches(livingEntity)) {
            return false;
         }

         if (!this.refMain.getBoolean() && livingEntity.isInvisible()) {
            return false;
         }

         if (livingEntity instanceof PlayerEntity player2) {
            if (!this.ref.getBoolean()) {
               return false;
            }

            if (player2.isCreative() || player2.isSpectator()) {
               return false;
            }

            if (!this.refSub.getBoolean() && RefComponent.REF.matches(player2.getGameProfile().name())) {
               return false;
            }

            TeamsModule teamsModule = RegistryComponent.REF != null ? RegistryComponent.REF.compute(TeamsModule.class) : null;
            return !this.refExtra.getBoolean() && teamsModule != null && teamsModule.matches(player2) ? false : this.refCore.getBoolean() || !player2.isSleeping();
         } else if (livingEntity instanceof HostileEntity || livingEntity instanceof Monster) {
            return this.refAlt.getBoolean();
         } else {
            return livingEntity instanceof AnimalEntity ? this.refNext.getBoolean() : this.refAlt.getBoolean();
         }
      } else {
         return false;
      }
   }

   public WorldComponent8 getEx() {
      return this.ref;
   }

   public WorldComponent8 getSub() {
      return this.refAlt;
   }

   public WorldComponent8 getExtra() {
      return this.refNext;
   }

   public WorldComponent8 getAlt() {
      return this.refMain;
   }

   public WorldComponent8 getAux() {
      return this.refSub;
   }

   public WorldComponent8 getExt() {
      return this.refExtra;
   }

   public WorldComponent8 getNext() {
      return this.refCore;
   }

   public WorldComponent8 getCore() {
      return this.refAux;
   }

   public WorldComponent8 get() {
      return this.ref_8;
   }
}
