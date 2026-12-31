package kuro.module.combat.mace;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import kuro.module.combat.AutoMaceModule;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;

public class MaceComponent2 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final AutoMaceModule ref;
   public int count = 0;
   public long longVal = 0L;

   public MaceComponent2(AutoMaceModule arg) {
      this.ref = arg;
   }

   public int getInt() {
      return this.count;
   }

   public void apply(int i) {
      this.count = i;
   }

   public void update() {
      this.count = 0;
      this.longVal = 0L;
   }

   public boolean matches(Entity entity, double d) {
      if (MC.interactionManager != null && MC.player != null) {
         boolean flag = entity instanceof LivingEntity && ((LivingEntity)entity).isBlocking();
         if ((flag || this.count > 0) && this.ref.checkSub()) {
            int num = this.getIntAlt();
            if (num != -1 && this.ref.get_21().getBoolean()) {
               if (this.count == 0) {
                  if (this.ref.getIntNext() == -1) {
                     this.ref.apply(GuiComponent12.getInt());
                  }

                  GuiComponent12.applyAlt(num);
                  this.ref.apply(entity);
                  this.count = 1;
                  this.longVal = System.currentTimeMillis();
                  if (this.ref.get_12().getBoolean()) {
                     this.apply(d);
                     this.ref.apply(entity);
                     this.count = 2;
                     this.ref.updateMain();
                  }

                  return true;
               }

               if (this.count == 1) {
                  if (System.currentTimeMillis() - this.longVal >= this.ref.get_26().getDoubleMain().longValue()) {
                     this.apply(d);
                     this.ref.apply(entity);
                     this.count = 2;
                     this.ref.updateMain();
                  }

                  return true;
               }

               if (this.count == 2) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public int getIntAlt() {
      if (MC.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         ItemStack stack = MC.player.getInventory().getStack(num);
         if (stack.getItem() instanceof AxeItem) {
            return num;
         }
      }

      return -1;
   }

   public void apply(double d) {
      boolean flag = d >= this.ref.get_25().getDoubleMain().floatValue();
      int num = flag ? this.computeInt("density") : this.computeInt("breach");
      int num2 = flag ? this.computeInt("breach") : this.computeInt("density");
      int num3 = num != -1 ? num : (num2 != -1 ? num2 : this.getIntNext());
      if (num3 != -1) {
         GuiComponent12.applyAlt(num3);
      }
   }

   public int computeInt(String string) {
      if (MC.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         ItemStack stack = MC.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.getItem() == Items.MACE) {
            ItemEnchantmentsComponent itemEnchantmentsComponent = stack.getEnchantments();
            if (itemEnchantmentsComponent != null) {
               String str = itemEnchantmentsComponent.toString().toLowerCase();
               if (str.contains(string.toLowerCase())) {
                  return num;
               }

               for (Entry mapEntry : itemEnchantmentsComponent.getEnchantmentEntries()) {
                  String str2 = ((RegistryEntry)mapEntry.getKey()).getIdAsString().toLowerCase();
                  if (str2.contains(string.toLowerCase())) {
                     return num;
                  }
               }
            }
         }
      }

      return -1;
   }

   public int getIntNext() {
      if (MC.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         ItemStack stack = MC.player.getInventory().getStack(num);
         if (stack.getItem() == Items.MACE) {
            return num;
         }
      }

      return -1;
   }

   public boolean check() {
      if (MC.player == null) {
         return false;
      }

      ItemStack stack = MC.player.getInventory().getStack(GuiComponent12.getInt());
      return !stack.isEmpty() && stack.isOf(Items.MACE);
   }
}
