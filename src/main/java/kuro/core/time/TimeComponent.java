package kuro.core.time;

import java.util.ArrayList;
import java.util.List;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;

public abstract class TimeComponent {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public double value;
   public double valueAlt;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public boolean flagMain;
   public boolean flagSub;
   public boolean flagExtra = true;
   public boolean flagCore;
   public boolean flagAux;
   public double valueNext = 0.2;
   public List<KeyBinding> list = new ArrayList<>();

   public abstract boolean check();

   public void update() {
      if (!GuiComponent18.matches(MC)) {
         ClientPlayerEntity player2 = MC.player;
         if (player2 != null) {
            if (this.check()) {
               this.flagAlt = true;
               this.applySub(true);
            } else {
               if (this.flagAlt && (!this.flagAux || player2.isOnGround())) {
                  this.applySub(true);
               }
            }
         }
      }
   }

   public void updateAlt() {
      if (MC.player != null && MC.world != null) {
         if (this.value != 0.0 || this.valueAlt != 0.0) {
            KeyBinding keyBinding = MC.options.sneakKey;
            if (this.flagCore && Math.abs(this.value) < 2.0 && Math.abs(this.valueAlt) < 2.0) {
               TimeComponent3.applyAlt(keyBinding, true);
            } else {
               TimeComponent3.applyAlt(keyBinding, TimeComponent3.matches(keyBinding));
            }

            TimeComponent3.apply(this.value, this.valueAlt, this.list, this.flag);
         }
      }
   }

   public boolean checkSub() {
      return this.flagNext;
   }

   public void applySub(boolean bl) {
      this.flagNext = bl;
   }

   public boolean checkAux() {
      return this.flagExtra;
   }

   public void applyExtra(boolean bl) {
      this.flagExtra = bl;
   }

   public boolean checkAlt() {
      return this.flagAux;
   }

   public void applyMain(boolean bl) {
      this.flagAux = bl;
   }

   public double getDouble() {
      return this.valueNext;
   }

   public void apply(double d) {
      this.valueNext = d;
   }

   public boolean checkCore() {
      return this.flagCore;
   }

   public void applyCore(boolean bl) {
      this.flagCore = bl;
   }

   public boolean checkMain() {
      return this.flagMain;
   }

   public void apply(boolean bl) {
      this.flagMain = bl;
   }

   public boolean checkExtra() {
      return this.flagSub;
   }

   public void applyNext(boolean bl) {
      this.flagSub = bl;
   }

   public boolean checkNext() {
      return this.flag;
   }

   public void applyAlt(boolean bl) {
      this.flag = bl;
   }

   public List<KeyBinding> getList() {
      return this.list;
   }

   public void apply(List<KeyBinding> list) {
      this.list = list == null ? new ArrayList<>() : list;
   }

   public double getDoubleAlt() {
      return this.value;
   }

   public double getDoubleNext() {
      return this.valueAlt;
   }
}
