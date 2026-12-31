package kuro.module.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.entity.player.PlayerEntity;

public class WorldComponent18 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent12 ref = new kuro.core.world.WorldComponent12(
      "Players", "Whose jumps spawn rings", "Self", List.of("Self", "All")
   );
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Theme Color", "Follow the ClickGUI accent", true);
   public final kuro.core.world.WorldComponent6 refNext = new kuro.core.world.WorldComponent6("Color", "Ring colour", -11563777);
   public final kuro.core.world.WorldComponent10 refMain = new kuro.core.world.WorldComponent10("Max Radius", "Max ring radius", 1.3, 0.5, 15.0, 0.1);
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10(
      "Duration", "Fade time in milliseconds", 850.0, 200.0, 2000.0, 50.0
   );
   public final kuro.core.world.WorldComponent10 refExtra = new kuro.core.world.WorldComponent10("Line Width", "Ring line thickness", 1.5, 0.5, 3.5, 0.25);
   public final List<WorldComponent18.Entry> list = new ArrayList<>();
   public final Map<UUID, WorldComponent18.Entry2> map = new HashMap<>();

   public WorldComponent18() {
      super("JumpCircles", "Expanding ground rings when jumping", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
      this.refNext.compute(() -> !this.refAlt.getBoolean());
   }

   public List<WorldComponent18.Entry> getList() {
      long longVal2 = System.nanoTime();
      long longVal3 = this.refSub.getLong() * 1000000L;
      synchronized (this.list) {
         this.list.removeIf(arg -> longVal2 - arg.longVal > longVal3);
         return List.copyOf(this.list);
      }
   }

   @Override
   public void updateAlt() {
      synchronized (this.list) {
         this.list.clear();
      }

      this.map.clear();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.updateAlt();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (!arg.checkNext() && this.mc.world != null && this.mc.player != null) {
         if (this.ref.matches("Self")) {
            this.map.keySet().removeIf(uUID -> !uUID.equals(this.mc.player.getUuid()));
            this.apply(this.mc.player);
         } else {
            HashSet set = new HashSet();

            for (PlayerEntity player2 : this.mc.world.getPlayers()) {
               set.add(player2.getUuid());
               this.apply(player2);
            }

            this.map.keySet().retainAll(set);
         }
      }
   }

   public void apply(PlayerEntity playerEntity) {
      boolean flag2 = playerEntity.isOnGround();
      WorldComponent18.Entry2 entry2 = this.map.get(playerEntity.getUuid());
      if (!flag2 && entry2 != null && entry2.playerEntity == playerEntity && entry2.flag && playerEntity.getY() - entry2.value > 0.05) {
         synchronized (this.list) {
            this.list.add(new WorldComponent18.Entry(playerEntity.getX(), entry2.value + 0.02, playerEntity.getZ(), System.nanoTime()));
            if (this.list.size() > 32) {
               this.list.remove(0);
            }
         }
      }

      this.map.put(playerEntity.getUuid(), new WorldComponent18.Entry2(playerEntity, flag2, playerEntity.getY()));
   }

   public record Entry(double value, double valueAlt, double valueNext, long longVal) {

      public double valueNextAlt() {
         return this.value;
      }

      public double getDoubleAlt() {
         return this.valueAlt;
      }

      public double getDouble() {
         return this.valueNext;
      }

      public long longValAlt() {
         return this.longVal;
      }
   }

   public record Entry2(PlayerEntity playerEntity, boolean flag, double value) {

      public PlayerEntity playerEntityAlt() {
         return this.playerEntity;
      }

      public boolean flagAlt() {
         return this.flag;
      }

      public double valueAlt() {
         return this.value;
      }
   }
}
