package kuro.ui.screen;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kuro.core.io.IoComponent8;
import kuro.core.math.MathApi;
import kuro.core.math.MathComponent2;
import kuro.core.math.MathMode2;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent22;
import kuro.ui.model.ModelComponent;
import kuro.ui.model.TargetModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public final class ScreenComponent18 implements MathApi {
   public final MinecraftClient aai = MinecraftClient.getInstance();
   public final TargetModule aaj = RegistryComponent.REF.compute(TargetModule.class);
   public final boolean aak;
   public final boolean aal;

   public ScreenComponent18(boolean bl) {
      this(bl, false);
   }

   public ScreenComponent18(boolean bl, boolean bl2) {
      this.aak = bl;
      this.aal = bl2;
   }

   @Override
   public boolean check() {
      return this.aal || this.aak;
   }

   @Override
   public boolean matches(String string) {
      if (this.aal && !string.equals("tps")) {
         return !string.equals("coords") || this.aai.player != null;
      }

      return switch (string) {
         case "watermark" -> this.aaj.ref_9.getBoolean();
         case "fps" -> this.aaj.ref_10.getBoolean();
         case "speed" -> this.aaj.ref_16.getBoolean();
         case "tps" -> this.aaj.ref_11.getBoolean() && ScreenComponent23.computeDouble(this.aai.getNetworkHandler(), System.nanoTime()) != null;
         case "time" -> this.aaj.ref_17.getBoolean();
         case "coords" -> this.aaj.ref_13.getBoolean() && this.aai.player != null;
         case "ping" -> this.aaj.ref_12.getBoolean();
         default -> true;
      };
   }

   @Override
   public String getTextNext() {
      return this.aaj.ref_36.getBoolean() ? "Kuro+  " + IoComponent8.formatText(this.aai.getSession().getUsername()) : "Kuro+";
   }

   @Override
   public boolean checkAlt() {
      return this.aaj.ref_37.getBoolean();
   }

   @Override
   public String getTextMain() {
      return this.aaj.getTextAlt();
   }

   @Override
   public int getInt() {
      return this.aai.getCurrentFps();
   }

   @Override
   public float getFloat() {
      return this.aai.player == null
         ? 0.0F
         : (float)Math.hypot(this.aai.player.getX() - this.aai.player.lastX, this.aai.player.getZ() - this.aai.player.lastZ) * 20.0F;
   }

   @Override
   public float getFloatAlt() {
      Double dObj = ScreenComponent23.computeDouble(this.aai.getNetworkHandler(), System.nanoTime());
      return dObj == null ? 0.0F : dObj.floatValue();
   }

   @Override
   public String getTextSub() {
      return LocalTime.now().format(DateTimeFormatter.ofPattern(this.aaj.ref_53.getBoolean() ? "h:mm:ss a" : "HH:mm:ss"));
   }

   @Override
   public double getDouble() {
      return this.aai.player == null ? 0.0 : this.aai.player.getX();
   }

   @Override
   public double getDoubleNext() {
      return this.aai.player == null ? 0.0 : this.aai.player.getY();
   }

   @Override
   public double getDoubleAlt() {
      return this.aai.player == null ? 0.0 : this.aai.player.getZ();
   }

   @Override
   public int getIntAlt() {
      if (this.aai.player != null && this.aai.getNetworkHandler() != null && this.aai.getServer() == null) {
         PlayerListEntry playerListEntry = this.aai.getNetworkHandler().getPlayerListEntry(this.aai.player.getUuid());
         return playerListEntry == null ? -1 : playerListEntry.getLatency();
      } else {
         return -1;
      }
   }

   @Override
   public String getTextAlt() {
      if (this.aai.player != null && this.aaj.ref_38.getBoolean()) {
         Direction dir = this.aai.player.getHorizontalFacing();

         String str = switch (dir) {
            case NORTH -> "-Z";
            case SOUTH -> "+Z";
            case EAST -> "+X";
            case WEST -> "-X";
            default -> "";
         };
         return dir.getId().substring(0, 1).toUpperCase(Locale.ROOT) + " " + str;
      } else {
         return null;
      }
   }

   @Override
   public String getText() {
      if (this.aai.player != null && this.aai.world != null && this.aaj.ref_15.getBoolean()) {
         boolean flag = this.aai.world.getRegistryKey().equals(World.OVERWORLD);
         if (!flag && !this.aai.world.getRegistryKey().equals(World.NETHER)) {
            return null;
         }

         double dVal = flag ? 0.125 : 8.0;
         return (flag ? "nether " : "overworld ") + (long)Math.floor(this.aai.player.getX() * dVal) + " " + (long)Math.floor(this.aai.player.getZ() * dVal);
      } else {
         return null;
      }
   }

   public static MathMode2 computeAlt(RegistryComponent4 arg) {
      String str = arg.getTextNext().toLowerCase(Locale.ROOT);
      if (str.contains("totem")) {
         return MathMode2.REF_8;
      }

      if (str.contains("nametag")) {
         return MathMode2.REF_9;
      }

      if (str.contains("aura")) {
         return MathMode2.REF_10;
      }

      if (str.contains("timer")) {
         return MathMode2.REF_11;
      }

      return switch (arg.getMain()) {
         case REF -> MathMode2.REF_10;
         case REFNext -> MathMode2.REFNext;
         case REFMain -> MathMode2.REF_9;
         default -> MathMode2.REF_12;
      };
   }

   public static ItemStack computeItemStack(RegistryComponent4 arg) {
      String str = arg.getTextNext().toLowerCase(Locale.ROOT);
      if (str.contains("pearl")) {
         return new ItemStack(Items.ENDER_PEARL);
      }

      if (str.contains("totem")) {
         return new ItemStack(Items.TOTEM_OF_UNDYING);
      }

      return new ItemStack(switch (arg.getMain()) {
         case REF -> Items.IRON_SWORD;
         case REFNext -> Items.FEATHER;
         case REFMain -> Items.NAME_TAG;
         case REFSub -> Items.GRASS_BLOCK;
         default -> Items.CHEST;
      });
   }

   @Override
   public List<MathComponent2.Part4> getList() {
      return !this.aal && !this.aaj.refExtra.getBoolean()
         ? List.of()
         : RegistryComponent.REF
            .getList()
            .stream()
            .filter(arg -> arg.getInt() != -1 && !(arg instanceof ClickGUIModule))
            .sorted(
               Comparator.<RegistryComponent4, Boolean>comparing(arg -> !arg.check_36())
                  .thenComparing(RegistryComponent4::getTextNext, String.CASE_INSENSITIVE_ORDER)
            )
            .map(arg -> new MathComponent2.Part4(arg.getTextNext(), ScreenComponent22.formatText(arg.getInt()), computeAlt(arg), arg.check_36()))
            .toList();
   }

   @Override
   public List<MathComponent2.Part6> getListMain() {
      return this.aai.player != null && (this.aal || this.aaj.refCore.getBoolean())
         ? this.aai
            .player
            .getStatusEffects()
            .stream()
            .map(
               statusEffectInstance -> new MathComponent2.Part6(
                  statusEffectInstance.getEffectType(),
                  ((StatusEffect)statusEffectInstance.getEffectType().value()).getName().getString(),
                  statusEffectInstance.getAmplifier() + 1,
                  statusEffectInstance.isInfinite() ? Integer.MAX_VALUE : (statusEffectInstance.getDuration() + 19) / 20
               )
            )
            .toList()
         : List.of();
   }

   @Override
   public List<MathComponent2.Part2> getListNext() {
      if (this.aai.player != null && (this.aal || this.aaj.ref_8.getBoolean())) {
         ArrayList list = new ArrayList();

         for (ScreenComponent27.Entry mapEntry : ScreenComponent27.computeList(this.aai.player.getItemCooldownManager())) {
            ItemStack stack = ItemStack.EMPTY;

            for (int num = 0; num < 36; num++) {
               ItemStack stack2 = this.aai.player.getInventory().getStack(num);
               if (!stack2.isEmpty() && this.aai.player.getItemCooldownManager().getGroup(stack2).equals(mapEntry.aaDAlt())) {
                  stack = stack2;
                  break;
               }
            }

            if (stack.isEmpty()) {
               Item item2 = (Item)Registries.ITEM.get(mapEntry.aaDAlt());
               if (item2 != null) {
                  stack = new ItemStack(item2);
               }
            }

            list.add(new MathComponent2.Part2(stack, mapEntry.aaFAlt() / 20.0F, mapEntry.getInt() / 20.0F));
         }

         return list;
      } else {
         return List.of();
      }
   }

   @Override
   public MathComponent2.Part3[][] get() {
      if (this.aai.player != null && (this.aal || this.aaj.refAux.getBoolean())) {
         boolean flag = this.aaj.ref_18.matches("Hotbar only");
         int num = flag ? 9 : (this.aaj.ref_18.matches("Inventory only") ? 27 : 36);
         MathComponent2.Part3[][] part3Arr = new MathComponent2.Part3[num / 9][9];

         for (int num2 = 0; num2 < num; num2++) {
            int num3 = flag ? num2 : (num2 < 27 ? num2 + 9 : num2 - 27);
            ItemStack stack = this.aai.player.getInventory().getStack(num3);
            part3Arr[num2 / 9][num2 % 9] = new MathComponent2.Part3(stack.isEmpty() ? null : stack.copy(), stack.getCount());
         }

         return part3Arr;
      } else {
         return new MathComponent2.Part3[0][];
      }
   }

   @Override
   public MathComponent2.Part getAlt() {
      ModelComponent modelComponent = RegistryComponent.REF.compute(ModelComponent.class);
      if (this.aal || modelComponent != null && modelComponent.check_36()) {
         LivingEntity living = this.aal ? this.aai.player : modelComponent.getLivingEntityAlt();
         if (living == null && this.aak) {
            living = this.aai.player;
         }

         if (living == null) {
            return null;
         }

         EquipmentSlot[] equipmentSlotArr = new EquipmentSlot[]{
            EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
         };
         Object[] objArr = new Object[6];

         for (int num = 0; num < 6; num++) {
            ItemStack stack = living.getEquippedStack(equipmentSlotArr[num]);
            objArr[num] = stack.isEmpty() ? null : stack;
         }

         float fVal = this.aai.player != null && living != this.aai.player ? this.aai.player.distanceTo((Entity)living) : -1.0F;
         float fVal2 = this.aai.player != null && living != this.aai.player ? this.aai.player.getHealth() + this.aai.player.getAbsorptionAmount() : -1.0F;
         return new MathComponent2.Part(
            living,
            IoComponent8.formatText(living.getName().getString()),
            GuiComponent22.computeFloatAlt((LivingEntity)living) + GuiComponent22.computeFloat((LivingEntity)living),
            living.getMaxHealth(),
            objArr,
            fVal,
            fVal2
         );
      } else {
         return null;
      }
   }

   @Override
   public List<MathComponent2.Part5> getListAlt() {
      if (!this.aal && !this.aaj.refAux.getBoolean()) {
         return List.of();
      }

      if (this.aai.player == null) {
         return List.of();
      }

      ArrayList list = new ArrayList();

      for (EquipmentSlot equipmentSlot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack stack = this.aai.player.getEquippedStack(equipmentSlot);
         if (!stack.isEmpty()) {
            int num = GuiComponent22.computeInt(stack);
            float fVal = num < 0 ? -1.0F : (float)num / stack.getMaxDamage();
            list.add(new MathComponent2.Part5(stack, fVal, num));
         }
      }

      return list;
   }
}
