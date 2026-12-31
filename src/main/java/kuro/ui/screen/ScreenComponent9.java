package kuro.ui.screen;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;
import kuro.core.ref.RefComponent;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent6;
import kuro.hud.widget.WidgetComponent4;
import kuro.module.registry.RegistryComponent;
import kuro.module.world.WorldComponent17;
import kuro.render.gui.GuiComponent22;
import kuro.ui.model.TargetModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.GameOptions;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class ScreenComponent9 {
   public static final ScreenComponent9 abY = new ScreenComponent9();
   public static final int abZ = 34;
   public static final int aca = 100;
   public static final int acb = -41620;
   public static final int[] acc = new int[]{0, -723721, -41620, -1007541, -863140, -10758518, -11482899, -5796870, -754762};
   public final float[] acd = new float[100];
   public final float[] ace = new float[100];
   public final float[] acf = new float[100];
   public int acg;
   public int ach;
   public long aci;
   public int acj;
   public int ack;
   public final DoubleAdder acl = new DoubleAdder();
   public final Map<Integer, Long> acm = new HashMap<>();
   public int acn;
   public int aco = -1;
   public long acp;
   public double value = -1.0;
   public int acq;
   public boolean flag;
   public double[] acr;
   public String acs;
   public long act;
   public int acu;
   public int[] acv;
   public final Map<String, long[]> acw = new LinkedHashMap<>();
   public final Map<String, long[]> acx = new HashMap<>();
   public static boolean flagAlt;
   public static final Pattern acy = Pattern.compile("(?:\\+|received|for|earned|deposited)\\s*\\$\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([kKmMbB])?\\b");
   public static final float acz = 3.0F;
   public final ArrayDeque<Long> acA = new ArrayDeque<>();
   public final ArrayDeque<Long> acB = new ArrayDeque<>();
   public boolean acC;
   public boolean acD;
   public final Map<String, Float> acE = new HashMap<>();

   public static synchronized void update() {
      if (!flagAlt) {
         flagAlt = true;
         KuroEvent2.REF.applyAlt(abY);
      }
   }

   public static void apply(int i, int j) {
      abY.acu++;
      abY.acv = new int[]{i * 16 + 8, j * 16 + 8};
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkAlt()) {
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         if (minecraftClient2.player != null && minecraftClient2.world != null) {
            long longVal = System.currentTimeMillis();
            if (this.aci == 0L) {
               this.aci = longVal;
               this.acj = this.ack = 0;
               this.acl.reset();
               this.acu = 0;
               this.acv = null;
               this.acw.clear();
            }

            ClientPlayerEntity player2 = minecraftClient2.player;
            double dVal = player2.getX() - player2.lastX;
            double dVal2 = player2.getZ() - player2.lastZ;
            this.acd[this.acg] = (float)(Math.sqrt(dVal * dVal + dVal2 * dVal2) * 20.0);
            PlayerListEntry playerListEntry = minecraftClient2.getNetworkHandler() == null ? null : minecraftClient2.getNetworkHandler().getPlayerListEntry(player2.getUuid());
            this.ace[this.acg] = playerListEntry == null ? 0.0F : Math.max(0, playerListEntry.getLatency());
            Double dObj = ScreenComponent23.computeDouble(minecraftClient2.getNetworkHandler(), System.nanoTime());
            this.acf[this.acg] = dObj == null ? 20.0F : dObj.floatValue();
            this.acg = (this.acg + 1) % 100;
            this.ach = Math.min(100, this.ach + 1);
            if (player2.hurtTime > this.acq) {
               this.acn = 0;
            }

            this.acq = player2.hurtTime;
            if (longVal - this.acp > 2500L) {
               this.acn = 0;
            }

            boolean flag2 = player2.isDead();
            if (flag2 && !this.flag) {
               this.ack++;
               this.acr = new double[]{player2.getX(), player2.getY(), player2.getZ()};
               this.acs = minecraftClient2.world.getRegistryKey().getValue().getPath();
               this.act = longVal;
            }

            this.flag = flag2;
            this.acm.entrySet().removeIf(entry -> {
               if (longVal - entry.getValue() > 3000L) {
                  return true;
               } else if (minecraftClient2.world.getEntityById(entry.getKey()) instanceof PlayerEntity player3 && player3 != player2 && player3.isDead()) {
                  this.acj++;
                  return true;
               } else {
                  return false;
               }
            });
            this.acw.values().removeIf(ls -> longVal - ls[1] > 10000L);
         } else {
            this.aci = 0L;
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      LivingEntity living = arg.getLivingEntity();
      if (minecraftClient2.player != null && living != null) {
         long longVal = System.currentTimeMillis();
         this.acn = living.getId() == this.aco && longVal - this.acp < 2500L ? this.acn + 1 : 1;
         this.aco = living.getId();
         this.acp = longVal;
         this.acm.put(living.getId(), longVal);
         Vec3d vec = minecraftClient2.player.getEyePos();
         Box box = living.getBoundingBox();
         double dVal = Math.max(box.minX, Math.min(vec.x, box.maxX));
         double dVal2 = Math.max(box.minY, Math.min(vec.y, box.maxY));
         double dVal3 = Math.max(box.minZ, Math.min(vec.z, box.maxZ));
         this.value = vec.distanceTo(new Vec3d(dVal, dVal2, dVal3));
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (arg.checkAlt()) {
         if (arg.getPacket() instanceof GameMessageS2CPacket gameMessageS2CPacket) {
            double dVal = computeDouble(gameMessageS2CPacket.content().getString());
            if (dVal > 0.0) {
               this.acl.add(dVal);
            }
         } else if (arg.getPacket() instanceof EntityStatusS2CPacket entityStatusS2CPacket && entityStatusS2CPacket.getStatus() == 35) {
            MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
            minecraftClient2.execute(() -> {
               if (minecraftClient2.world != null) {
                  if (entityStatusS2CPacket.getEntity(minecraftClient2.world) instanceof PlayerEntity player2 && player2 != minecraftClient2.player) {
                     long[] longValArr = this.acw.computeIfAbsent(player2.getName().getString(), string -> new long[2]);
                     longValArr[0]++;
                     longValArr[1] = System.currentTimeMillis();
                  }
               }
            });
         }
      }
   }

   public static double computeDouble(String string) {
      String str = string.toLowerCase(Locale.ROOT);
      if (!str.contains("you paid") && !str.contains("you sent") && !str.contains("you have paid")) {
         Matcher matcher2 = acy.matcher(string);
         if (!matcher2.find()) {
            return 0.0;
         }

         double dVal = Double.parseDouble(matcher2.group(1).replace(",", ""));
         String str2 = matcher2.group(2) == null ? "" : matcher2.group(2).toLowerCase(Locale.ROOT);

         return dVal * switch (str2) {
            case "k" -> 1000.0;
            case "m" -> 1000000.0;
            case "b" -> 1.0E9;
            default -> 1.0;
         };
      } else {
         return 0.0;
      }
   }

   public static TargetModule get() {
      return RegistryComponent.REF.compute(TargetModule.class);
   }

   public static int computeInt(String string) {
      TargetModule targetModule = get();
      if (targetModule != null) {
         for (String str : targetModule.ref_52.getText().split(";")) {
            int num = str.indexOf(61);
            if (num > 0 && str.substring(0, num).equals(string)) {
               try {
                  return 0xFF000000 | Integer.parseInt(str.substring(num + 1), 16);
               } catch (NumberFormatException numberFormatException) {
               }
            }
         }
      }

      return ScreenComponent20.count;
   }

   public static boolean matches(String string) {
      TargetModule targetModule = get();
      if (targetModule != null && string.startsWith("x.")) {
         LinkedHashMap map = new LinkedHashMap();

         for (String str : targetModule.ref_52.getText().split(";")) {
            int num = str.indexOf(61);
            if (num > 0) {
               map.put(str.substring(0, num), str.substring(num + 1));
            }
         }

         int num2 = 0;
         String str2 = (String)map.get(string);

         for (int num3 = 1; num3 < acc.length; num3++) {
            if (str2 != null && str2.equalsIgnoreCase(String.format("%06X", acc[num3] & 16777215))) {
               num2 = num3;
            }
         }

         int num4 = (num2 + 1) % acc.length;
         if (num4 == 0) {
            map.remove(string);
         } else {
            map.put(string, String.format("%06X", acc[num4] & 16777215));
         }

         StringBuilder sb = new StringBuilder();
         map.forEach((stringx, string2) -> sb.append(sb.length() == 0 ? "" : ";").append(stringx).append('=').append(string2));
         targetModule.ref_52.apply(sb.toString());
         WidgetComponent4.get().updateExtra();
         return true;
      } else {
         return false;
      }
   }

   public float computeFloat(String string, Object object, boolean bl) {
      TargetModule targetModule = get();
      if (!bl && targetModule != null && targetModule.ref_51.getBoolean()) {
         long longVal = System.currentTimeMillis();
         long longVal2 = object == null ? 0L : object.hashCode();
         long[] longValArr = this.acx.computeIfAbsent(string, stringx -> new long[]{longVal2, longVal});
         if (longValArr[0] != longVal2) {
            longValArr[0] = longVal2;
            longValArr[1] = longVal;
         }

         float fVal = (float)(longVal - longValArr[1]) / 1000.0F;
         return fVal < 5.0F ? 1.0F : Math.max(0.0F, 1.0F - (fVal - 5.0F) / 0.6F);
      } else {
         return 1.0F;
      }
   }

   public static boolean matchesAlt(String string) {
      for (int num = 0; num < string.length(); num++) {
         if (Character.isDigit(string.charAt(num))) {
            return true;
         }
      }

      return false;
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, String string, float f, float g, float h, float i, int j, float k) {
      ScreenComponent20.apply(
         drawContext, textRenderer, string, f, RegionmapModule.computeFloat(g, h, i), i, ScreenComponent20.computeInt(j, k), matchesAlt(string), false
      );
   }

   public static float computeFloat(TextRenderer textRenderer, String string, float f) {
      return ScreenComponent20.computeInt(textRenderer, string, f, matchesAlt(string));
   }

   public static int computeInt(MinecraftClient minecraftClient, Item item) {
      int num = 0;
      PlayerInventory playerInventory = minecraftClient.player.getInventory();

      for (int num2 = 0; num2 < 36; num2++) {
         ItemStack stack = playerInventory.getStack(num2);
         if (stack.isOf(item)) {
            num += stack.getCount();
         }
      }

      ItemStack stack2 = minecraftClient.player.getOffHandStack();
      if (stack2.isOf(item)) {
         num += stack2.getCount();
      }

      return num;
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, int i, int j, boolean bl, boolean bl2) {
      TargetModule targetModule = get();
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      if (targetModule != null && targetModule.check_36() && minecraftClient2.player != null && minecraftClient2.world != null && !bl2) {
         ScreenComponent9 screenComponent9 = abY;
         if (targetModule.ref_21.getBoolean()) {
            ScreenComponent6.apply("hud totems", () -> screenComponent9.apply(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_22.getBoolean()) {
            ScreenComponent6.apply("hud supplies", () -> screenComponent9.applyEx(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_23.getBoolean()) {
            ScreenComponent6.apply("hud combo", () -> screenComponent9.applyAlt(drawContext, textRenderer, i, j, bl));
         }

         if (targetModule.ref_24.getBoolean()) {
            ScreenComponent6.apply("hud armor", () -> screenComponent9.applyNext(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_25.getBoolean()) {
            ScreenComponent6.apply("hud armortracker", () -> screenComponent9.applyMain(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_26.getBoolean()) {
            ScreenComponent6.apply("hud nearby", () -> screenComponent9.applyExt(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_27.getBoolean()) {
            ScreenComponent6.apply("hud session", () -> screenComponent9.apply(drawContext, textRenderer, i, j, bl));
         }

         if (targetModule.ref_28.getBoolean()) {
            ScreenComponent6.apply("hud finds", () -> screenComponent9.applyAux(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_29.getBoolean()) {
            ScreenComponent6.apply("hud world", () -> screenComponent9.applyCore(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_30.getBoolean()) {
            ScreenComponent6.apply("hud speedGraph", () -> screenComponent9.applyNext(drawContext, textRenderer, i, j, bl));
         }

         if (targetModule.ref_31.getBoolean()) {
            ScreenComponent6.apply("hud netGraph", () -> screenComponent9.applyExtra(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_32.getBoolean()) {
            ScreenComponent6.apply("hud compass", () -> screenComponent9.applySub(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_33.getBoolean()) {
            ScreenComponent6.apply("hud death", () -> screenComponent9.applyAlt(drawContext, textRenderer, minecraftClient2, i, j, bl));
         }

         if (targetModule.ref_46.getBoolean()) {
            ScreenComponent6.apply("hud keystrokes", () -> screenComponent9.apply(drawContext, textRenderer, minecraftClient2, i, j));
         }
      }
   }

   public void apply(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.totems";
      int num = computeInt(minecraftClient, Items.TOTEM_OF_UNDYING);
      ArrayList list = new ArrayList<>(this.acw.entrySet());
      int num2 = Math.min(3, list.size());
      float fVal = 132.0F;
      float fVal2 = 34.0F + num2 * 23.0F;
      float fVal3 = this.computeFloat(str, num + "|" + list.size(), bl);
      if (!(fVal3 <= 0.0F)) {
         float[] fValArr = RegionmapModule.compute(str, fVal, fVal2, i / 2.0F + 100.0F, j * 0.7F, i, j);
         int num3 = computeInt(str);
         boolean flag2 = num <= 1;
         float fVal4 = flag2 ? 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 160.0) : 0.0F;
         RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal, 34.0F, fVal3);
         if (flag2) {
            ScreenComponent.apply(
               drawContext, fValArr[0], fValArr[1], fValArr[0] + fVal, fValArr[1] + 34.0F, 12.0F, ScreenComponent20.computeInt(-41620, 0.25F * fVal4 * fVal3)
            );
         }

         if (fVal3 > 0.5F) {
            RegionmapModule.apply(drawContext, textRenderer, new ItemStack(Items.TOTEM_OF_UNDYING), fValArr[0] + 9.0F, fValArr[1] + 9.0F, false);
         }

         apply(drawContext, textRenderer, String.valueOf(num), fValArr[0] + 32.0F, fValArr[1], 34.0F, 13.0F, flag2 ? -41620 : RegionmapModule.count, fVal3);
         apply(
            drawContext,
            textRenderer,
            num == 1 ? "totem" : "totems",
            fValArr[0] + 34.0F + computeFloat(textRenderer, String.valueOf(num), 13.0F),
            fValArr[1],
            34.0F,
            10.0F,
            RegionmapModule.countAlt,
            fVal3
         );
         ScreenComponent.apply(drawContext, fValArr[0] + fVal - 14.0F, fValArr[1] + 17.0F, 3.0F, ScreenComponent20.computeInt(flag2 ? -41620 : num3, fVal3));

         for (int num4 = 0; num4 < num2; num4++) {
            Entry mapEntry = (Entry)list.get(list.size() - 1 - num4);
            float fVal5 = fValArr[1] + 34.0F + 3.0F + num4 * 23.0F;
            RegionmapModule.apply(drawContext, fValArr[0], fVal5, fVal, 20.0F, fVal3);
            String str2 = (String)mapEntry.getKey() + " popped";
            apply(
               drawContext,
               textRenderer,
               ScreenComponent20.formatText(textRenderer, str2, 9.5F, false, fVal - 34.0F),
               fValArr[0] + 8.0F,
               fVal5,
               20.0F,
               9.5F,
               RegionmapModule.adW,
               fVal3
            );
            apply(drawContext, textRenderer, "x" + ((long[])mapEntry.getValue())[0], fValArr[0] + fVal - 22.0F, fVal5, 20.0F, 9.5F, num3, fVal3);
         }
      }
   }

   public void applyEx(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.supplies";
      Item[] itemArr = new Item[]{Items.END_CRYSTAL, Items.OBSIDIAN, Items.RESPAWN_ANCHOR, Items.GLOWSTONE};
      int[] numArr = new int[itemArr.length];
      StringBuilder sb = new StringBuilder();

      for (int num = 0; num < itemArr.length; num++) {
         sb.append(numArr[num] = computeInt(minecraftClient, itemArr[num])).append(',');
      }

      float fVal = this.computeFloat(str, sb.toString(), bl);
      if (!(fVal <= 0.0F)) {
         float fVal2 = 52.0F;
         float fVal3 = fVal2 * itemArr.length;
         float[] fValArr = RegionmapModule.compute(str, fVal3, 34.0F, i / 2.0F - fVal3 / 2.0F, j - 120, i, j);
         RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal3, 34.0F, fVal);

         for (int num2 = 0; num2 < itemArr.length; num2++) {
            float fVal4 = fValArr[0] + num2 * fVal2;
            if (num2 > 0) {
               ScreenComponent.applyNext(
                  drawContext,
                  fVal4,
                  fValArr[1] + 10.0F,
                  fVal4 + 0.5F,
                  fValArr[1] + 34.0F - 10.0F,
                  ScreenComponent20.computeInt(RegionmapModule.count, 0.1F * fVal)
               );
            }

            if (fVal > 0.5F) {
               RegionmapModule.apply(drawContext, textRenderer, new ItemStack(itemArr[num2]), fVal4 + 7.0F, fValArr[1] + 9.0F, false);
            }

            apply(
               drawContext,
               textRenderer,
               String.valueOf(numArr[num2]),
               fVal4 + 28.0F,
               fValArr[1],
               34.0F,
               11.0F,
               numArr[num2] == 0 ? RegionmapModule.countAlt : RegionmapModule.count,
               fVal
            );
         }
      }
   }

   public static int computeInt(ArrayDeque<Long> arrayDeque, boolean bl, boolean bl2, long l) {
      if (bl && !bl2) {
         arrayDeque.addLast(l);
      }

      while (!arrayDeque.isEmpty() && l - arrayDeque.peekFirst() > 1000L) {
         arrayDeque.removeFirst();
      }

      return arrayDeque.size();
   }

   public void apply(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j) {
      TargetModule targetModule = get();
      String str = "x.keystrokes";
      boolean flag2 = targetModule.ref_48.getBoolean();
      boolean flag3 = targetModule.ref_49.getBoolean();
      boolean flag4 = targetModule.ref_50.getBoolean();
      float fVal = 26.0F;
      float fVal2 = 3.0F;
      float fVal3 = fVal * 3.0F + fVal2 * 2.0F;
      float fVal4 = fVal * 2.0F + fVal2 + (flag2 ? fVal + fVal2 : 0.0F) + (flag3 ? 16.0F + fVal2 : 0.0F) + (flag4 ? 16.0F + fVal2 : 0.0F);
      float[] fValArr = RegionmapModule.compute(str, fVal3, fVal4, 24.0F, j * 0.55F, i, j);
      int num = computeInt(str);
      boolean flag5 = targetModule.ref_47.matches("Neon");
      GameOptions gameOptions = minecraftClient.options;
      this.apply(drawContext, textRenderer, "W", fValArr[0] + fVal + fVal2, fValArr[1], fVal, fVal, gameOptions.forwardKey.isPressed(), num, flag5);
      this.apply(drawContext, textRenderer, "A", fValArr[0], fValArr[1] + fVal + fVal2, fVal, fVal, gameOptions.leftKey.isPressed(), num, flag5);
      this.apply(drawContext, textRenderer, "S", fValArr[0] + fVal + fVal2, fValArr[1] + fVal + fVal2, fVal, fVal, gameOptions.backKey.isPressed(), num, flag5);
      this.apply(
         drawContext, textRenderer, "D", fValArr[0] + 2.0F * (fVal + fVal2), fValArr[1] + fVal + fVal2, fVal, fVal, gameOptions.rightKey.isPressed(), num, flag5
      );
      float fVal5 = fValArr[1] + 2.0F * (fVal + fVal2);
      if (flag2) {
         long longVal = System.currentTimeMillis();
         boolean flag6 = gameOptions.attackKey.isPressed();
         boolean flag7 = gameOptions.useKey.isPressed();
         int num2 = computeInt(this.acA, flag6, this.acC, longVal);
         int num3 = computeInt(this.acB, flag7, this.acD, longVal);
         this.acC = flag6;
         this.acD = flag7;
         float fVal6 = (fVal3 - fVal2) / 2.0F;
         this.apply(drawContext, textRenderer, num2 > 0 ? num2 + " L" : "L", fValArr[0], fVal5, fVal6, fVal, flag6, num, flag5);
         this.apply(drawContext, textRenderer, num3 > 0 ? num3 + " R" : "R", fValArr[0] + fVal6 + fVal2, fVal5, fVal6, fVal, flag7, num, flag5);
         fVal5 += fVal + fVal2;
      }

      if (flag3) {
         this.apply(drawContext, textRenderer, "SPACE", fValArr[0], fVal5, fVal3, 16.0F, gameOptions.jumpKey.isPressed(), num, flag5);
         fVal5 += 16.0F + fVal2;
      }

      if (flag4) {
         this.apply(drawContext, textRenderer, "SHIFT", fValArr[0], fVal5, fVal3, 16.0F, gameOptions.sneakKey.isPressed(), num, flag5);
      }
   }

   public void apply(DrawContext drawContext, TextRenderer textRenderer, String string, float f, float g, float h, float i, boolean bl, int j, boolean bl2) {
      String str = string.replaceAll("[0-9 ]", "") + (int)h;
      float fVal = bl ? 1.0F : Math.max(0.0F, this.acE.getOrDefault(str, 0.0F) - 0.12F);
      this.acE.put(str, fVal);
      if (bl2) {
         ScreenComponent.apply(drawContext, f, g, f + h, g + i, 6.0F, ScreenComponent20.computeInt(-16052974, 0.55F));
         if (fVal > 0.01F) {
            ScreenComponent.apply(drawContext, f, g, f + h, g + i, 6.0F, ScreenComponent20.computeInt(j, 0.3F * fVal));
         }

         ScreenComponent.applyAlt(drawContext, f, g, f + h, g + i, 6.0F, 1.2F, ScreenComponent20.computeInt(j, 0.35F + 0.65F * fVal));
      } else {
         RegionmapModule.apply(drawContext, f, g, h, i, 1.0F);
         if (fVal > 0.01F) {
            ScreenComponent.apply(drawContext, f, g, f + h, g + i, 10.0F, ScreenComponent20.computeInt(j, 0.45F * fVal));
         }
      }

      float fVal2 = i < 20.0F ? 8.5F : 10.0F;
      apply(
         drawContext,
         textRenderer,
         string,
         f + (h - computeFloat(textRenderer, string, fVal2)) / 2.0F,
         g,
         i,
         fVal2,
         fVal > 0.5F ? RegionmapModule.count : RegionmapModule.adW,
         1.0F
      );
   }

   public void applyAlt(DrawContext drawContext, TextRenderer textRenderer, int i, int j, boolean bl) {
      String str = "x.combo";
      if (this.acn > 0 || !(this.value < 0.0) || bl) {
         String str2 = Math.max(this.acn, 0) + " combo";
         String str3 = this.value < 0.0 ? "-" : String.format(Locale.ROOT, "%.2f", this.value) + "m";
         float fVal = this.computeFloat(str, str2 + str3, bl);
         if (!(fVal <= 0.0F)) {
            float fVal2 = 20.0F + computeFloat(textRenderer, str2, 12.0F) + 14.0F + computeFloat(textRenderer, str3, 10.0F) + 12.0F;
            float[] fValArr = RegionmapModule.compute(str, fVal2, 34.0F, i / 2.0F + 30.0F, j / 2.0F + 24.0F, i, j);
            int num = computeInt(str);
            RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, 34.0F, fVal);
            apply(drawContext, textRenderer, str2, fValArr[0] + 12.0F, fValArr[1], 34.0F, 12.0F, this.acn >= 3 ? num : RegionmapModule.count, fVal);
            apply(
               drawContext,
               textRenderer,
               str3,
               fValArr[0] + 26.0F + computeFloat(textRenderer, str2, 12.0F),
               fValArr[1],
               34.0F,
               10.0F,
               this.value > 3.0 ? num : RegionmapModule.adW,
               fVal
            );
         }
      }
   }

   public void applyMain(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.armortracker";
      EquipmentSlot[] equipmentSlotArr = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
      float fVal = 208.0F;
      float fVal2 = 24.0F;
      float fVal3 = 34.0F + 4.0F * (fVal2 + 3.0F);
      float[] fValArr = RegionmapModule.compute(str, fVal, fVal3, i / 2.0F - fVal - 24.0F, j * 0.62F, i, j);
      int num = computeInt(str);
      RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal, 34.0F, 1.0F);
      ScreenComponent10.apply(drawContext, "person", fValArr[0] + 16.0F, fValArr[1] + 17.0F, 12.0F, ScreenComponent20.computeInt(num, 1.0F));
      apply(drawContext, textRenderer, "Armor", fValArr[0] + 26.0F, fValArr[1], 34.0F, 11.0F, RegionmapModule.count, 1.0F);
      int num2 = 0;
      float fVal4 = 1.0F;

      for (EquipmentSlot equipmentSlot2 : equipmentSlotArr) {
         ItemStack stack = minecraftClient.player.getEquippedStack(equipmentSlot2);
         if (!stack.isEmpty()) {
            num2++;
            int num3 = GuiComponent22.computeInt(stack);
            if (num3 >= 0) {
               fVal4 = Math.min(fVal4, (float)num3 / stack.getMaxDamage());
            }
         }
      }

      String str2 = num2 + "/4";
      apply(
         drawContext,
         textRenderer,
         str2,
         fValArr[0] + fVal - 14.0F - computeFloat(textRenderer, str2, 10.0F),
         fValArr[1],
         34.0F,
         10.0F,
         RegionmapModule.countAlt,
         1.0F
      );

      for (int num4 = 0; num4 < equipmentSlotArr.length; num4++) {
         ItemStack stack2 = minecraftClient.player.getEquippedStack(equipmentSlotArr[num4]);
         float fVal5 = fValArr[1] + 34.0F + 3.0F + num4 * (fVal2 + 3.0F);
         RegionmapModule.apply(drawContext, fValArr[0], fVal5, fVal, fVal2, 1.0F);
         if (stack2.isEmpty()) {
            apply(drawContext, textRenderer, formatText(equipmentSlotArr[num4]), fValArr[0] + 10.0F, fVal5, fVal2, 10.0F, RegionmapModule.countAlt, 1.0F);
            apply(
               drawContext,
               textRenderer,
               "-",
               fValArr[0] + fVal - 14.0F - computeFloat(textRenderer, "-", 10.5F),
               fVal5,
               fVal2,
               10.5F,
               RegionmapModule.countAlt,
               1.0F
            );
         } else {
            RegionmapModule.apply(drawContext, textRenderer, stack2, fValArr[0] + 6.0F, fVal5 + (fVal2 - 16.0F) / 2.0F, false);
            apply(drawContext, textRenderer, formatText(equipmentSlotArr[num4]), fValArr[0] + 28.0F, fVal5, fVal2, 10.0F, RegionmapModule.count, 1.0F);
            if (stack2.isDamageable() && stack2.getMaxDamage() > 0) {
               int num5 = GuiComponent22.computeInt(stack2);
               if (num5 < 0) {
                  apply(
                     drawContext,
                     textRenderer,
                     "?",
                     fValArr[0] + fVal - 14.0F - computeFloat(textRenderer, "?", 10.5F),
                     fVal5,
                     fVal2,
                     10.5F,
                     RegionmapModule.countAlt,
                     1.0F
                  );
               } else {
                  float fVal6 = (float)num5 / stack2.getMaxDamage();
                  int num6 = fVal6 > 0.5F ? -10758518 : (fVal6 > 0.2F ? -863140 : -41620);
                  String str3 = Math.round(fVal6 * 100.0F) + "%";
                  apply(drawContext, textRenderer, str3, fValArr[0] + fVal - 14.0F - computeFloat(textRenderer, str3, 10.5F), fVal5, fVal2, 10.5F, num6, 1.0F);
                  float fVal7 = fValArr[0] + 96.0F;
                  float fVal8 = fVal - 96.0F - 52.0F;
                  ScreenComponent.apply(drawContext, fVal7, fVal5 + fVal2 / 2.0F - 1.5F, fVal7 + fVal8, fVal5 + fVal2 / 2.0F + 1.5F, 2.0F, 587202559);
                  ScreenComponent.apply(
                     drawContext,
                     fVal7,
                     fVal5 + fVal2 / 2.0F - 1.5F,
                     fVal7 + Math.max(3.0F, fVal8 * fVal6),
                     fVal5 + fVal2 / 2.0F + 1.5F,
                     2.0F,
                     ScreenComponent20.computeInt(num6, 0.9F)
                  );
                  if (fVal6 < 0.15F) {
                     String str4 = num5 + "";
                     apply(drawContext, textRenderer, str4, fVal7 + fVal8 + 4.0F, fVal5, fVal2, 9.0F, -41620, 1.0F);
                  }
               }
            } else {
               apply(
                  drawContext,
                  textRenderer,
                  "n/a",
                  fValArr[0] + fVal - 14.0F - computeFloat(textRenderer, "n/a", 10.0F),
                  fVal5,
                  fVal2,
                  10.0F,
                  RegionmapModule.countAlt,
                  1.0F
               );
            }
         }
      }
   }

   public static String formatText(EquipmentSlot equipmentSlot) {
      return switch (equipmentSlot) {
         case HEAD -> "Helmet";
         case CHEST -> "Chestplate";
         case LEGS -> "Leggings";
         default -> "Boots";
      };
   }

   public void applyNext(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.armor";
      ArrayList list = new ArrayList();
      ArrayList list2 = new ArrayList();

      for (EquipmentSlot equipmentSlot2 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack stack = minecraftClient.player.getEquippedStack(equipmentSlot2);
         int num = GuiComponent22.computeInt(stack);
         if (num >= 0) {
            float fVal = (float)num / stack.getMaxDamage();
            if (fVal < 0.15F) {
               list.add(stack);
               list2.add(fVal);
            }
         }
      }

      if (!list.isEmpty() || bl) {
         float fVal2 = Math.max(1, list.size()) * 64;
         float[] fValArr = RegionmapModule.compute(str, fVal2, 34.0F, i / 2.0F - fVal2 / 2.0F, j * 0.8F, i, j);
         float fVal3 = 0.55F + 0.45F * (float)Math.sin(System.currentTimeMillis() / 140.0);
         if (list.isEmpty()) {
            RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, 34.0F, 1.0F);
            apply(drawContext, textRenderer, "Armor OK", fValArr[0] + 10.0F, fValArr[1], 34.0F, 10.0F, RegionmapModule.countAlt, 1.0F);
         } else {
            for (int num2 = 0; num2 < list.size(); num2++) {
               float fVal4 = fValArr[0] + num2 * 64;
               RegionmapModule.apply(drawContext, fVal4, fValArr[1], 62.0F, 34.0F, 1.0F);
               ScreenComponent.applyAlt(drawContext, fVal4, fValArr[1], fVal4 + 62.0F, fValArr[1] + 34.0F, 12.0F, 1.2F, ScreenComponent20.computeInt(-41620, fVal3));
               RegionmapModule.apply(drawContext, textRenderer, (ItemStack)list.get(num2), fVal4 + 8.0F, fValArr[1] + 9.0F, false);
               apply(drawContext, textRenderer, Math.round((Float)list2.get(num2) * 100.0F) + "%", fVal4 + 29.0F, fValArr[1], 34.0F, 10.5F, -41620, 1.0F);
            }
         }
      }
   }

   public void applyExt(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.nearby";
      ArrayList list = new ArrayList();
      TargetModule targetModule = get();
      double dVal = targetModule.ref_44.getDoubleMain();

      for (PlayerEntity player2 : minecraftClient.world.getPlayers()) {
         if (player2 != minecraftClient.player && player2.distanceTo(minecraftClient.player) <= dVal && !player2.isSpectator()) {
            list.add(player2);
         }
      }

      list.sort(
         (playerEntity, playerEntity2) -> Float.compare(((PlayerEntity)playerEntity).distanceTo(minecraftClient.player), ((PlayerEntity)playerEntity2).distanceTo(minecraftClient.player))
      );
      if (!list.isEmpty() || bl) {
         int num = Math.min(targetModule.ref_43.getDoubleMain().intValue(), list.size());
         StringBuilder sb = new StringBuilder();

         for (int num2 = 0; num2 < num; num2++) {
            sb.append(((PlayerEntity)list.get(num2)).getId())
               .append((int)((PlayerEntity)list.get(num2)).getHealth())
               .append((int)((PlayerEntity)list.get(num2)).distanceTo(minecraftClient.player));
         }

         float fVal = this.computeFloat(str, sb.toString(), bl);
         if (!(fVal <= 0.0F)) {
            float fVal2 = 220.0F;
            float fVal3 = 34.0F + num * 29.0F;
            float[] fValArr = RegionmapModule.compute(str, fVal2, fVal3, i - fVal2 - 24.0F, j * 0.32F, i, j);
            int num3 = computeInt(str);
            RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, 34.0F, fVal);
            ScreenComponent10.apply(drawContext, "person", fValArr[0] + 16.0F, fValArr[1] + 17.0F, 12.0F, ScreenComponent20.computeInt(num3, fVal));
            apply(drawContext, textRenderer, "Nearby", fValArr[0] + 26.0F, fValArr[1], 34.0F, 11.0F, RegionmapModule.count, fVal);
            apply(
               drawContext,
               textRenderer,
               String.valueOf(list.size()),
               fValArr[0] + fVal2 - 14.0F - computeFloat(textRenderer, String.valueOf(list.size()), 10.0F),
               fValArr[1],
               34.0F,
               10.0F,
               RegionmapModule.countAlt,
               fVal
            );

            for (int num4 = 0; num4 < num; num4++) {
               PlayerEntity player3 = (PlayerEntity)list.get(num4);
               float fVal4 = fValArr[1] + 34.0F + 3.0F + num4 * 29.0F;
               RegionmapModule.apply(drawContext, fValArr[0], fVal4, fVal2, 26.0F, fVal);
               String str2 = player3.getName().getString();
               boolean flag2 = RefComponent.REF.matches(str2);
               if (targetModule.ref_45.getBoolean() && player3 instanceof AbstractClientPlayerEntity abstractClientPlayerEntity) {
                  RegionmapModule.apply(drawContext, abstractClientPlayerEntity, (int)fValArr[0] + 7, (int)fVal4 + 5, 16, ScreenComponent20.computeInt(-1, fVal));
               } else if (!player3.getMainHandStack().isEmpty()) {
                  RegionmapModule.apply(drawContext, textRenderer, player3.getMainHandStack(), fValArr[0] + 6.0F, fVal4 + 5.0F, false);
               }

               apply(
                  drawContext,
                  textRenderer,
                  ScreenComponent20.formatText(textRenderer, str2, 10.0F, false, 96.0F),
                  fValArr[0] + 28.0F,
                  fVal4,
                  26.0F,
                  10.0F,
                  flag2 ? num3 : RegionmapModule.count,
                  fVal
               );
               float fVal5 = GuiComponent22.computeFloatAlt(player3) + GuiComponent22.computeFloat(player3);
               String str3 = Float.isNaN(fVal5) ? "?" : String.format(Locale.ROOT, "%.0f", fVal5);
               int num5 = fVal5 <= 6.0F ? -41620 : RegionmapModule.count;
               apply(drawContext, textRenderer, str3 + " hp", fValArr[0] + 132.0F, fVal4, 26.0F, 10.0F, num5, fVal);
               String str4 = Math.round(player3.distanceTo(minecraftClient.player)) + "m";
               apply(
                  drawContext,
                  textRenderer,
                  str4,
                  fValArr[0] + fVal2 - 10.0F - computeFloat(textRenderer, str4, 9.5F),
                  fVal4,
                  26.0F,
                  9.5F,
                  RegionmapModule.countAlt,
                  fVal
               );
            }
         }
      }
   }

   public void apply(DrawContext drawContext, TextRenderer textRenderer, int i, int j, boolean bl) {
      String str = "x.session";
      long longVal = this.aci == 0L ? 0L : (System.currentTimeMillis() - this.aci) / 1000L;
      String str2 = longVal / 3600L + ":" + String.format(Locale.ROOT, "%02d:%02d", longVal / 60L % 60L, longVal % 60L);
      String[][] strArr = new String[][]{
         {"Time", str2}, {"Kills", String.valueOf(this.acj)}, {"Deaths", String.valueOf(this.ack)}, {"Money", "$" + formatText(this.acl.sum())}
      };
      float fVal = this.computeFloat(str, this.acj + "|" + this.ack + "|" + this.acl.sum(), bl);
      if (!(fVal <= 0.0F)) {
         float fVal2 = 160.0F;
         float fVal3 = 34 + strArr.length * 20 + 6;
         float[] fValArr = RegionmapModule.compute(str, fVal2, fVal3, 24.0F, j * 0.52F, i, j);
         int num = computeInt(str);
         RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, fVal3, fVal);
         ScreenComponent10.apply(drawContext, "clock", fValArr[0] + 16.0F, fValArr[1] + 17.0F, 12.0F, ScreenComponent20.computeInt(num, fVal));
         apply(drawContext, textRenderer, "Session", fValArr[0] + 26.0F, fValArr[1], 34.0F, 11.0F, RegionmapModule.count, fVal);

         for (int num2 = 0; num2 < strArr.length; num2++) {
            float fVal4 = fValArr[1] + 34.0F - 4.0F + num2 * 20;
            apply(drawContext, textRenderer, strArr[num2][0], fValArr[0] + 14.0F, fVal4, 20.0F, 10.0F, RegionmapModule.countAlt, fVal);
            apply(
               drawContext,
               textRenderer,
               strArr[num2][1],
               fValArr[0] + fVal2 - 14.0F - computeFloat(textRenderer, strArr[num2][1], 10.5F),
               fVal4,
               20.0F,
               10.5F,
               RegionmapModule.count,
               fVal
            );
         }
      }
   }

   public static String formatText(double d) {
      if (d >= 1.0E9) {
         return String.format(Locale.ROOT, "%.2fB", d / 1.0E9);
      } else if (d >= 1000000.0) {
         return String.format(Locale.ROOT, "%.2fM", d / 1000000.0);
      } else {
         return d >= 1000.0 ? String.format(Locale.ROOT, "%.1fK", d / 1000.0) : String.format(Locale.ROOT, "%.0f", d);
      }
   }

   public static void apply(DrawContext drawContext, MinecraftClient minecraftClient, double d, double e, float f, float g, int i) {
      double dVal = Math.toDegrees(Math.atan2(d - minecraftClient.player.getX(), -(e - minecraftClient.player.getZ())));
      double dVal2 = (minecraftClient.player.getYaw() + 180.0F) % 360.0F;
      double dVal3 = Math.toRadians(dVal - dVal2);
      float fVal = (float)Math.sin(dVal3);
      float fVal2 = (float)Math.cos(dVal3);
      float[] fValArr = new float[]{0.0F, -6.0F, 4.0F, 4.0F, 0.0F, 2.0F, -4.0F, 4.0F};
      float[] fValArr2 = new float[fValArr.length];

      for (byte byteVal = 0; byteVal < fValArr.length; byteVal += 2) {
         fValArr2[byteVal] = f + fValArr[byteVal] * fVal2 - fValArr[byteVal + 1] * fVal;
         fValArr2[byteVal + 1] = g + fValArr[byteVal] * fVal + fValArr[byteVal + 1] * fVal2;
      }

      ScreenComponent.apply(drawContext, i, fValArr2);
   }

   public void applyAux(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.finds";
      String str2 = this.acu + (this.acu == 1 ? " find" : " finds");
      String str3 = this.acv == null
         ? "none yet"
         : Math.round(Math.hypot(this.acv[0] - minecraftClient.player.getX(), this.acv[1] - minecraftClient.player.getZ())) + "m";
      float fVal = this.computeFloat(str, str2 + str3, bl);
      if (!(fVal <= 0.0F)) {
         float fVal2 = 30.0F + computeFloat(textRenderer, str2, 11.0F) + 14.0F + computeFloat(textRenderer, str3, 10.0F) + 14.0F;
         float[] fValArr = RegionmapModule.compute(str, fVal2, 34.0F, 24.0F, j * 0.52F + 130.0F, i, j);
         int num = computeInt(str);
         RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, 34.0F, fVal);
         if (this.acv != null) {
            apply(drawContext, minecraftClient, this.acv[0], this.acv[1], fValArr[0] + 16.0F, fValArr[1] + 17.0F, ScreenComponent20.computeInt(num, fVal));
         } else {
            ScreenComponent10.apply(drawContext, "pin", fValArr[0] + 16.0F, fValArr[1] + 17.0F, 12.0F, ScreenComponent20.computeInt(num, fVal));
         }

         apply(drawContext, textRenderer, str2, fValArr[0] + 30.0F, fValArr[1], 34.0F, 11.0F, RegionmapModule.count, fVal);
         apply(
            drawContext,
            textRenderer,
            str3,
            fValArr[0] + 44.0F + computeFloat(textRenderer, str2, 11.0F),
            fValArr[1],
            34.0F,
            10.0F,
            RegionmapModule.countAlt,
            fVal
         );
      }
   }

   public void applyCore(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.world";
      long longVal = minecraftClient.world.getTimeOfDay();
      long longVal2 = Math.floorMod(longVal, 24000L);
      int num = (int)((longVal2 / 1000L + 6L) % 24L);
      int num2 = (int)(longVal2 % 1000L * 60L / 1000L);
      boolean flag2 = longVal2 >= 13000L && longVal2 < 23000L;
      String str2 = minecraftClient.world.isThundering() ? "Thunder" : (minecraftClient.world.isRaining() ? "Rain" : "Clear");
      String str3 = "Day " + (longVal / 24000L + 1L) + "  " + String.format(Locale.ROOT, "%02d:%02d", num, num2);
      float fVal = this.computeFloat(str, str3.substring(0, str3.length() - 1) + str2, bl);
      if (!(fVal <= 0.0F)) {
         float fVal2 = 34.0F + computeFloat(textRenderer, str3, 11.0F) + 14.0F + computeFloat(textRenderer, str2, 10.0F) + 14.0F;
         float[] fValArr = RegionmapModule.compute(str, fVal2, 34.0F, 24.0F, 104.0F, i, j);
         int num3 = computeInt(str);
         RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, 34.0F, fVal);
         ScreenComponent10.apply(drawContext, flag2 ? "moon" : "sun", fValArr[0] + 17.0F, fValArr[1] + 17.0F, 14.0F, ScreenComponent20.computeInt(num3, fVal));
         apply(drawContext, textRenderer, str3, fValArr[0] + 32.0F, fValArr[1], 34.0F, 11.0F, RegionmapModule.count, fVal);
         apply(
            drawContext,
            textRenderer,
            str2,
            fValArr[0] + 46.0F + computeFloat(textRenderer, str3, 11.0F),
            fValArr[1],
            34.0F,
            10.0F,
            minecraftClient.world.isThundering() ? num3 : RegionmapModule.countAlt,
            fVal
         );
      }
   }

   public void apply(DrawContext drawContext, float[] fs, float f, float g, float h, float i, float j, float k, int l, float m) {
      int num = this.ach;
      if (num >= 2) {
         float[] fValArr = new float[num * 2];

         for (int num2 = 0; num2 < num; num2++) {
            float fVal = fs[Math.floorMod(this.acg - num + num2, 100)];
            float fVal2 = Math.max(0.0F, Math.min(1.0F, (fVal - j) / Math.max(0.001F, k - j)));
            fValArr[num2 * 2] = f + h * num2 / 99.0F + h * (100 - num) / 99.0F;
            fValArr[num2 * 2 + 1] = g + i - fVal2 * i;
         }

         ScreenComponent.apply(drawContext, 1.2F, ScreenComponent20.computeInt(l, m), fValArr);
      }
   }

   public static float computeFloat(float[] fs, int i) {
      return fs[Math.floorMod(i - 1, 100)];
   }

   public static float computeFloat(float[] fs, int i, int j, float f) {
      float fVal = f;

      for (int num = 0; num < i; num++) {
         fVal = Math.max(fVal, fs[Math.floorMod(j - 1 - num, 100)]);
      }

      return fVal;
   }

   public void applyNext(DrawContext drawContext, TextRenderer textRenderer, int i, int j, boolean bl) {
      String str = "x.speed";
      float fVal = computeFloat(this.acd, this.acg);
      String str2 = String.format(Locale.ROOT, "%.1f", fVal);
      float fVal2 = this.computeFloat(str, str2, bl);
      if (!(fVal2 <= 0.0F)) {
         float fVal3 = 160.0F;
         float fVal4 = 52.0F;
         float[] fValArr = RegionmapModule.compute(str, fVal3, fVal4, i - fVal3 - 24.0F, j - 150, i, j);
         int num = computeInt(str);
         RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal3, fVal4, fVal2);
         ScreenComponent10.apply(drawContext, "bolt", fValArr[0] + 16.0F, fValArr[1] + 12.0F, 11.0F, ScreenComponent20.computeInt(num, fVal2));
         apply(drawContext, textRenderer, str2, fValArr[0] + 28.0F, fValArr[1] + 2.0F, 20.0F, 12.0F, RegionmapModule.count, fVal2);
         apply(
            drawContext,
            textRenderer,
            "bps",
            fValArr[0] + 31.0F + computeFloat(textRenderer, str2, 12.0F),
            fValArr[1] + 2.0F,
            20.0F,
            9.0F,
            RegionmapModule.countAlt,
            fVal2
         );
         float fVal5 = computeFloat(this.acd, this.ach, this.acg, 10.0F);
         this.apply(drawContext, this.acd, fValArr[0] + 10.0F, fValArr[1] + 24.0F, fVal3 - 20.0F, 20.0F, 0.0F, fVal5, num, fVal2);
      }
   }

   public void applyExtra(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.net";
      String str2 = Math.round(computeFloat(this.ace, this.acg)) + "ms";
      String str3 = String.format(Locale.ROOT, "%.1f", computeFloat(this.acf, this.acg));
      float fVal = this.computeFloat(str, str2 + str3, bl);
      if (!(fVal <= 0.0F)) {
         float fVal2 = 160.0F;
         float fVal3 = 68.0F;
         float[] fValArr = RegionmapModule.compute(str, fVal2, fVal3, i - fVal2 - 24.0F, j - 230, i, j);
         int num = computeInt(str);
         RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, fVal3, fVal);
         ScreenComponent10.apply(drawContext, "signal", fValArr[0] + 16.0F, fValArr[1] + 10.0F, 10.0F, ScreenComponent20.computeInt(num, fVal));
         apply(drawContext, textRenderer, "Ping", fValArr[0] + 26.0F, fValArr[1] + 2.0F, 16.0F, 9.5F, RegionmapModule.countAlt, fVal);
         apply(
            drawContext,
            textRenderer,
            str2,
            fValArr[0] + fVal2 - 12.0F - computeFloat(textRenderer, str2, 10.0F),
            fValArr[1] + 2.0F,
            16.0F,
            10.0F,
            RegionmapModule.count,
            fVal
         );
         this.apply(
            drawContext,
            this.ace,
            fValArr[0] + 10.0F,
            fValArr[1] + 18.0F,
            fVal2 - 20.0F,
            12.0F,
            0.0F,
            computeFloat(this.ace, this.ach, this.acg, 100.0F),
            num,
            fVal
         );
         ScreenComponent10.apply(drawContext, "clock", fValArr[0] + 16.0F, fValArr[1] + 42.0F, 10.0F, ScreenComponent20.computeInt(num, fVal));
         apply(drawContext, textRenderer, "TPS", fValArr[0] + 26.0F, fValArr[1] + 34.0F, 16.0F, 9.5F, RegionmapModule.countAlt, fVal);
         apply(
            drawContext,
            textRenderer,
            str3,
            fValArr[0] + fVal2 - 12.0F - computeFloat(textRenderer, str3, 10.0F),
            fValArr[1] + 34.0F,
            16.0F,
            10.0F,
            computeFloat(this.acf, this.acg) < 15.0F ? -41620 : RegionmapModule.count,
            fVal
         );
         this.apply(drawContext, this.acf, fValArr[0] + 10.0F, fValArr[1] + 50.0F, fVal2 - 20.0F, 12.0F, 0.0F, 20.0F, num, fVal);
      }
   }

   public void applySub(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.compass";
      double dVal = Math.floorMod(Math.round(minecraftClient.player.getYaw() + 180.0F), 360);
      float fVal = this.computeFloat(str, (int)dVal, bl);
      if (!(fVal <= 0.0F)) {
         float fVal2 = 280.0F;
         float fVal3 = 30.0F;
         float fVal4 = 90.0F;
         float[] fValArr = RegionmapModule.compute(str, fVal2, fVal3, i / 2.0F - fVal2 / 2.0F, 8.0F, i, j);
         int num = computeInt(str);
         RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, fVal3, fVal);
         float fVal5 = fValArr[0] + fVal2 / 2.0F;

         for (short shortVal = 0; shortVal < 360; shortVal += 15) {
            double dVal2 = (shortVal - dVal + 540.0) % 360.0 - 180.0;
            if (!(Math.abs(dVal2) > fVal4)) {
               float fVal6 = fVal5 + (float)(dVal2 / fVal4) * (fVal2 / 2.0F - 14.0F);

               String str2 = switch (shortVal) {
                  case 0 -> "N";
                  case 90 -> "E";
                  case 180 -> "S";
                  case 270 -> "W";
                  default -> null;
               };
               float fVal7 = fVal * (1.0F - (float)Math.abs(dVal2) / fVal4 * 0.7F);
               if (str2 != null) {
                  apply(
                     drawContext,
                     textRenderer,
                     str2,
                     fVal6 - computeFloat(textRenderer, str2, 10.5F) / 2.0F,
                     fValArr[1],
                     fVal3,
                     10.5F,
                     str2.equals("N") ? num : RegionmapModule.count,
                     fVal7
                  );
               } else {
                  ScreenComponent.applyNext(
                     drawContext, fVal6 - 0.4F, fValArr[1] + 12.0F, fVal6 + 0.4F, fValArr[1] + 18.0F, ScreenComponent20.computeInt(RegionmapModule.countAlt, fVal7)
                  );
               }
            }
         }

         ArrayList list = new ArrayList();
         ArrayList list2 = new ArrayList();
         WorldComponent17 worldComponent17 = RegistryComponent.REF.compute(WorldComponent17.class);
         if (worldComponent17 != null && worldComponent17.check_36()) {
            for (WorldComponent17.Entry mapEntry : worldComponent17.getList()) {
               list.add(new double[]{mapEntry.valueNextAlt(), mapEntry.getDoubleAlt()});
               list2.add(mapEntry.countAlt() | 0xFF000000);
            }
         }

         if (this.acr != null && this.acs != null && this.acs.equals(minecraftClient.world.getRegistryKey().getValue().getPath())) {
            list.add(new double[]{this.acr[0], this.acr[2]});
            list2.add(-41620);
         }

         for (int num2 = 0; num2 < list.size(); num2++) {
            double dVal3 = Math.toDegrees(
               Math.atan2(((double[])list.get(num2))[0] - minecraftClient.player.getX(), -(((double[])list.get(num2))[1] - minecraftClient.player.getZ()))
            );
            double dVal4 = (dVal3 - dVal + 540.0) % 360.0 - 180.0;
            if (!(Math.abs(dVal4) > fVal4)) {
               float fVal8 = fVal5 + (float)(dVal4 / fVal4) * (fVal2 / 2.0F - 14.0F);
               ScreenComponent.apply(drawContext, fVal8, fValArr[1] + fVal3 - 5.0F, 2.2F, ScreenComponent20.computeInt((Integer)list2.get(num2), fVal));
            }
         }

         ScreenComponent.apply(drawContext, ScreenComponent20.computeInt(num, fVal), fVal5 - 4.0F, fValArr[1], fVal5 + 4.0F, fValArr[1], fVal5, fValArr[1] + 5.0F);
      }
   }

   public void applyAlt(DrawContext drawContext, TextRenderer textRenderer, MinecraftClient minecraftClient, int i, int j, boolean bl) {
      String str = "x.death";
      boolean flag2 = this.acr != null && this.acs != null && this.acs.equals(minecraftClient.world.getRegistryKey().getValue().getPath());
      double dVal = flag2 ? Math.sqrt(minecraftClient.player.squaredDistanceTo(this.acr[0], this.acr[1], this.acr[2])) : -1.0;
      boolean flag3 = this.acr != null && System.currentTimeMillis() - this.act < 1800000L && (dVal < 0.0 || dVal > 4.0);
      if (flag3 || bl) {
         String str2 = this.acr == null ? "No death yet" : Math.round(this.acr[0]) + " " + Math.round(this.acr[1]) + " " + Math.round(this.acr[2]);
         long longVal = this.acr == null ? 0L : (System.currentTimeMillis() - this.act) / 60000L;
         String str3 = this.acr == null
            ? ""
            : (longVal < 1L ? "just now" : longVal + "m ago") + (dVal >= 0.0 ? "  ·  " + Math.round(dVal) + "m away" : "  ·  other dimension");
         float fVal = this.computeFloat(str, str2 + str3, bl);
         if (!(fVal <= 0.0F)) {
            float fVal2 = 34.0F + computeFloat(textRenderer, str2, 11.0F) + 14.0F + computeFloat(textRenderer, str3, 9.5F) + 14.0F;
            float[] fValArr = RegionmapModule.compute(str, fVal2, 34.0F, i / 2.0F - fVal2 / 2.0F, 46.0F, i, j);
            RegionmapModule.apply(drawContext, fValArr[0], fValArr[1], fVal2, 34.0F, fVal);
            int num = computeInt(str) == ScreenComponent20.count ? -41620 : computeInt(str);
            if (flag2 && dVal > 4.0) {
               apply(drawContext, minecraftClient, this.acr[0], this.acr[2], fValArr[0] + 16.0F, fValArr[1] + 17.0F, ScreenComponent20.computeInt(num, fVal));
            } else {
               ScreenComponent10.apply(drawContext, "cross", fValArr[0] + 16.0F, fValArr[1] + 17.0F, 12.0F, ScreenComponent20.computeInt(num, fVal));
            }

            apply(drawContext, textRenderer, str2, fValArr[0] + 30.0F, fValArr[1], 34.0F, 11.0F, RegionmapModule.count, fVal);
            apply(
               drawContext,
               textRenderer,
               str3,
               fValArr[0] + 44.0F + computeFloat(textRenderer, str2, 11.0F),
               fValArr[1],
               34.0F,
               9.5F,
               RegionmapModule.countAlt,
               fVal
            );
         }
      }
   }
}
