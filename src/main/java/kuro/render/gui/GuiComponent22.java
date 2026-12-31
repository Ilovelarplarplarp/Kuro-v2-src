package kuro.render.gui;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.ScoreboardCriterion.RenderType;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public final class GuiComponent22 {
   public static final Map<Integer, GuiComponent22.Entry> ayJ = new HashMap<>();
   public static World ayK;
   public static boolean ayL;
   public static boolean ayM;
   public static final Map<String, GuiComponent22.Entry3> ayN = new HashMap<>();
   public static final long ayO = 10000L;
   public static final Map<Integer, GuiComponent22.Entry2> ayP = new HashMap<>();
   public static boolean ayQ = false;
   public static final Pattern ayR = Pattern.compile("(\\d+(?:[.,]\\d+)?)\\s*[❤♥♡❣❦]|[❤♥♡❣❦]\\s*(\\d+(?:[.,]\\d+)?)");

   public static float computeFloatAlt(LivingEntity livingEntity) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      float fVal = livingEntity.getHealth();
      if (livingEntity == minecraftClient2.player) {
         return fVal;
      }

      apply(minecraftClient2, livingEntity, fVal, fVal + livingEntity.getAbsorptionAmount());
      boolean flag = matches(livingEntity, fVal);
      float fVal2 = computeFloat(minecraftClient2, livingEntity);
      if (Float.isNaN(fVal2)) {
         fVal2 = computeFloat(minecraftClient2, livingEntity, flag);
      }

      if (Float.isNaN(fVal2)) {
         if (!flag) {
            GuiComponent20.apply(livingEntity, fVal, livingEntity.getAbsorptionAmount());
            return fVal;
         } else {
            return GuiComponent20.computeFloat(livingEntity);
         }
      } else {
         float fVal3 = !flag && Math.abs(fVal - fVal2) < 1.01F ? fVal : fVal2;
         GuiComponent20.apply(livingEntity, fVal3, flag ? GuiComponent20.computeFloatAlt(livingEntity) : livingEntity.getAbsorptionAmount());
         return fVal3;
      }
   }

   public static float computeFloat(LivingEntity livingEntity) {
      return livingEntity != MinecraftClient.getInstance().player && matches(livingEntity, livingEntity.getHealth())
         ? GuiComponent20.computeFloatAlt(livingEntity)
         : livingEntity.getAbsorptionAmount();
   }

   public static int computeInt(ItemStack itemStack) {
      if (!itemStack.isEmpty() && itemStack.isDamageable() && itemStack.getMaxDamage() > 0) {
         int num = itemStack.getMaxDamage() - itemStack.getDamage();
         return num <= 0 ? -1 : num;
      } else {
         return -1;
      }
   }

   public static boolean matches(LivingEntity livingEntity, float f) {
      if (!livingEntity.isAlive()) {
         return false;
      } else if (Float.isNaN(f) || f <= 0.0F || f > livingEntity.getMaxHealth() + 0.01F) {
         return true;
      } else if (!(livingEntity instanceof PlayerEntity)) {
         return false;
      } else if (!ayL && ayM) {
         GuiComponent22.Entry mapEntry = ayJ.get(livingEntity.getId());
         return mapEntry != null && mapEntry.getInt() >= 3;
      } else {
         return true;
      }
   }

   public static void apply(MinecraftClient minecraftClient, LivingEntity livingEntity, float f, float g) {
      if (minecraftClient.world != ayK) {
         ayK = minecraftClient.world;
         ayJ.clear();
         ayN.clear();
         ayP.clear();
         ayQ = false;
         ayL = false;
         ayM = false;
      }

      if (livingEntity instanceof PlayerEntity) {
         GuiComponent22.Entry mapEntry = ayJ.get(livingEntity.getId());
         int num = mapEntry == null ? 0 : mapEntry.getInt();
         if (mapEntry != null && livingEntity.isAlive() && Math.abs(f - mapEntry.getFloat()) > 0.01F) {
            ayM = true;
         }

         if (mapEntry != null && livingEntity.hurtTime > mapEntry.ayXAlt()) {
            num = g == mapEntry.ayVAlt() ? num + 1 : 0;
            if (num >= 3) {
               ayL = true;
            }
         }

         if (ayJ.size() > 256) {
            ayJ.clear();
         }

         ayJ.put(livingEntity.getId(), new GuiComponent22.Entry(g, f, livingEntity.hurtTime, num));
      }
   }

   public static float computeFloat(MinecraftClient minecraftClient, LivingEntity livingEntity) {
      if (minecraftClient.world != null && livingEntity instanceof PlayerEntity) {
         long longVal = minecraftClient.world.getTime();
         GuiComponent22.Entry2 entry2 = ayP.get(livingEntity.getId());
         if (entry2 != null && entry2.ayYAlt() == longVal) {
            return entry2.ayZAlt();
         }

         float fVal = Float.NaN;

         for (Entity entity2 : livingEntity.getPassengersDeep()) {
            fVal = computeFloat(entity2, livingEntity);
            if (!Float.isNaN(fVal)) {
               break;
            }
         }

         if (Float.isNaN(fVal)) {
            double dVal = livingEntity.getY() + livingEntity.getHeight();
            Box box = new Box(
               livingEntity.getX() - 0.6, dVal - 0.4, livingEntity.getZ() - 0.6, livingEntity.getX() + 0.6, dVal + 1.6, livingEntity.getZ() + 0.6
            );
            double dVal2 = Double.MAX_VALUE;

            for (Entity entity3 : minecraftClient.world
               .getOtherEntities(livingEntity, box, entity -> entity instanceof TextDisplayEntity || entity.isCustomNameVisible())) {
               float fVal2 = computeFloat(entity3, livingEntity);
               double dVal3 = entity3.squaredDistanceTo(livingEntity.getX(), entity3.getY(), livingEntity.getZ());
               if (!Float.isNaN(fVal2) && dVal3 < dVal2) {
                  dVal2 = dVal3;
                  fVal = fVal2;
               }
            }
         }

         if (ayP.size() > 256) {
            ayP.clear();
         }

         ayP.put(livingEntity.getId(), new GuiComponent22.Entry2(longVal, fVal));
         return fVal;
      } else {
         return Float.NaN;
      }
   }

   public static float computeFloat(Entity entity, LivingEntity livingEntity) {
      Text text2 = null;
      if (entity instanceof TextDisplayEntity textDisplayEntity && textDisplayEntity.getData() != null) {
         text2 = textDisplayEntity.getData().text();
      } else if (entity.hasCustomName()) {
         text2 = entity.getCustomName();
      }

      return text2 == null ? Float.NaN : computeFloat(text2.getString(), livingEntity.getMaxHealth());
   }

   public static float computeFloat(String string, float f) {
      Matcher matcher2 = ayR.matcher(string);
      if (!matcher2.find()) {
         return Float.NaN;
      }

      float fVal;
      try {
         fVal = Float.parseFloat((matcher2.group(1) != null ? matcher2.group(1) : matcher2.group(2)).replace(',', '.'));
      } catch (NumberFormatException numberFormatException) {
         return Float.NaN;
      }

      if (!(fVal < 0.0F) && !(fVal > f + 40.0F)) {
         if (fVal > f / 2.0F + 0.5F) {
            ayQ = true;
         }

         return ayQ ? fVal : fVal * 2.0F;
      } else {
         return Float.NaN;
      }
   }

   public static float computeFloat(MinecraftClient minecraftClient, LivingEntity livingEntity, boolean bl) {
      if (minecraftClient.world != null && livingEntity instanceof PlayerEntity) {
         Scoreboard scoreboard2 = minecraftClient.world.getScoreboard();
         ScoreboardObjective scoreboardObjective2 = scoreboard2.getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
         String str = livingEntity.getNameForScoreboard();
         ReadableScoreboardScore readableScoreboardScore = scoreboardObjective2 == null ? null : scoreboard2.getScore(livingEntity, scoreboardObjective2);
         long longVal = System.currentTimeMillis();
         if (readableScoreboardScore == null) {
            GuiComponent22.Entry3 entry3 = ayN.get(str);
            return entry3 != null && longVal - entry3.ayTAlt() < 10000L && bl ? entry3.aySAlt() : Float.NaN;
         }

         int num = readableScoreboardScore.getScore();
         boolean flag = num >= 0 && num <= livingEntity.getMaxHealth() + 20.0F;
         boolean flag2 = matches(scoreboardObjective2) || bl && flag;
         if (flag2) {
            if (ayN.size() > 256) {
               ayN.clear();
            }

            ayN.put(str, new GuiComponent22.Entry3(num, longVal));
         }

         return flag2 ? num : Float.NaN;
      } else {
         return Float.NaN;
      }
   }

   public static boolean matches(ScoreboardObjective scoreboardObjective) {
      if (scoreboardObjective.getCriterion() == ScoreboardCriterion.HEALTH) {
         return true;
      }

      if (scoreboardObjective.getRenderType() == RenderType.HEARTS) {
         return true;
      }

      String str = scoreboardObjective.getDisplayName().getString().toLowerCase(Locale.ROOT);

      for (char ch : new char[]{'❤', '♥', '♡', '❣', '❦'}) {
         if (str.indexOf(ch) >= 0) {
            return true;
         }
      }

      return str.contains("health") || str.strip().equals("hp");
   }

   public record Entry(float ayU, float ayV, int ayW, int ayX) {

      public float ayVAlt() {
         return this.ayU;
      }

      public float getFloat() {
         return this.ayV;
      }

      public int ayXAlt() {
         return this.ayW;
      }

      public int getInt() {
         return this.ayX;
      }
   }

   public record Entry2(long ayY, float ayZ) {

      public long ayYAlt() {
         return this.ayY;
      }

      public float ayZAlt() {
         return this.ayZ;
      }
   }

   public record Entry3(int ayS, long ayT) {

      public int aySAlt() {
         return this.ayS;
      }

      public long ayTAlt() {
         return this.ayT;
      }
   }
}
