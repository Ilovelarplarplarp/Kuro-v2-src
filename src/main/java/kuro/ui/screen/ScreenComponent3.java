package kuro.ui.screen;

import java.util.ArrayList;
import kuro.core.io.Duration;
import kuro.core.math.MathComponent;
import kuro.core.math.MathComponent4;
import kuro.core.math.MathComponent5;
import kuro.core.math.MathComponent6;
import kuro.core.math.MathMode2;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.ui.model.TargetModule;
import kuro.ui.notify.NotifyComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

public final class ScreenComponent3 {
   public static final MathComponent5 aao = new MathComponent5();
   public static long longVal;
   public static final float aap = 6.0F;

   public static void apply(DrawContext drawContext, int i, int j, boolean bl, boolean bl2) {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule != null) {
         ScreenComponent18 screenComponent18 = new ScreenComponent18(bl, bl2);
         aao.refNext.flag = (bl2 || targetModule.check_36()) && !targetModule.ref.matches("Separate");
         if (targetModule.ref.matches("Separate")) {
            RegionmapModule.applyAlt(drawContext, MinecraftClient.getInstance().textRenderer, i, j);
         }

         aao.refExtra.flag = bl2 || targetModule.check_36() && targetModule.refExtra.getBoolean();
         aao.refCore.flag = bl2 || targetModule.check_36() && targetModule.refCore.getBoolean();
         aao.refSub.flag = bl2 || targetModule.check_36() && targetModule.refAux.getBoolean();
         aao.ref_9.flag = aao.refSub.flag;
         aao.refMain.flag = bl2 || targetModule.check_36() && targetModule.ref_8.getBoolean();
         aao.ref_8.flag = NotifyComponent.check();
         aao.refAlt.count = (int)Duration.REFAlt.getDoubleMain().doubleValue();
         ArrayList list2 = new ArrayList();

         for (NotifyComponent.Entry mapEntry : NotifyComponent.getList()) {
            RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(mapEntry.BOAlt());
            MathMode2 mathMode2 = registryComponent4 == null ? MathMode2.REF_12 : ScreenComponent18.computeAlt(registryComponent4);
            String str = mapEntry.BOAlt() + (mapEntry.getText().isBlank() ? "" : " " + mapEntry.getText());
            String str2 = registryComponent4 != null && registryComponent4.getInt() != -1 ? ScreenComponent22.formatText(registryComponent4.getInt()) : null;
            ItemStack stack = null;
            if (mapEntry.BOAlt().equals("Cooldown expired")) {
               Identifier id = Identifier.tryParse("minecraft:" + mapEntry.getText().replace(' ', '_'));
               if (id != null) {
                  Item item2 = (Item)Registries.ITEM.get(id);
                  if (item2 != null) {
                     stack = new ItemStack(item2);
                  }
               }
            }

            list2.add(MathComponent.Part.compute(mathMode2, stack, str, str2, mapEntry.BSAlt(), mapEntry.getLong(), mapEntry.computeLong(Util.getMeasuringTimeMs())));
         }

         if (bl && list2.isEmpty()) {
            list2.add(MathComponent.Part.compute(MathMode2.REF_12, "Notifications · drag to move", null, false));
         }

         aao.refAlt.apply(list2);
         float fVal = i / 2048.0F;
         Window window = MinecraftClient.getInstance().getWindow();
         float fVal2 = bl2 ? Math.max(fVal, ScreenComponent25.computeFloatAlt(window) / ScreenComponent25.computeFloat(window)) : fVal;
         long longVal2 = System.nanoTime();
         MathComponent6.amount = longVal == 0L ? 0.016666668F : Math.min(0.1F, (float)(longVal2 - longVal) / 1.0E9F);
         longVal = longVal2;

         for (MathComponent4 mathComponent4 : aao.list) {
            if (mathComponent4.flag) {
               ScreenComponent6.apply(
                  "hud widget " + formatText(mathComponent4), () -> apply(drawContext, new ScreenComponent12(drawContext), screenComponent18, mathComponent4, fVal2, fVal, i, j, bl2)
               );
            }
         }
      }
   }

   public static void apply(
      DrawContext drawContext, ScreenComponent12 arg, ScreenComponent18 arg2, MathComponent4 arg3, float f, float g, int i, int j, boolean bl
   ) {
      arg3.apply(arg, arg2);
      if (!(arg3.amountNext <= 0.0F) && !(arg3.amountMain <= 0.0F)) {
         if (arg3.amountSub == 0.0F) {
            arg3.amountExtra = arg3.amountNext;
            arg3.amountCore = arg3.amountMain;
         }

         arg3.amountSub = Math.min(1.0F, arg3.amountSub + MathComponent6.amount / 0.25F);
         arg3.amountExtra = MathComponent6.computeFloat(arg3.amountExtra, arg3.amountNext, 16.0F);
         arg3.amountCore = MathComponent6.computeFloat(arg3.amountCore, arg3.amountMain, 16.0F);
         arg3.amountNext = arg3.amountExtra;
         arg3.amountMain = arg3.amountCore;
         float fVal = MathComponent6.computeFloat(arg3.amountSub);
         float fVal2 = (1.0F - fVal) * 6.0F;
         String str = formatText(arg3);
         float fVal3 = arg3.computeFloat(i / f) * f + (g - f) * arg3.amount * (arg3.ref == MathComponent4.Mode2.REFNext ? -1 : 1);
         float fVal4 = arg3.refAlt == MathComponent4.Mode.REFAlt
            ? (768.0F + arg3.amountAlt) / 1152.0F * j
            : arg3.computeFloatAlt(j / f) * f + (g - f) * arg3.amountAlt * (arg3.refAlt == MathComponent4.Mode.REFNext ? -1 : 1);
         if (bl && arg3 == aao.ref_9) {
            fVal4 = j - 200;
         }

         if (bl && arg3 == aao.refCore) {
            float[] fValArr = RegionmapModule.compute("hud.inventory");
            if (fValArr != null && fVal3 < fValArr[0] + fValArr[2] && fVal3 + arg3.amountNext * f > fValArr[0]) {
               fVal4 = Math.max(fVal4, fValArr[1] + fValArr[3] + 8.0F);
            }
         }

         if (arg3 == aao.refNext) {
            for (int num = 0; num < 2; num++) {
               float fVal5 = aao.refNext.computeFloat(num);
               if (!(fVal5 <= 0.0F)) {
                  float fVal6 = fVal4 + num * 33.0F * f;
                  float[] fValArr2 = RegionmapModule.compute(num == 0 ? "hud.bar" : "hud.location", fVal5 * f, 28.0F * f, fVal3, fVal6, i, j);
                  arg.apply(f);
                  arg.applyAlt(fVal);

                  try {
                     aao.refNext.apply(arg, num, fValArr2[0] / f, fValArr2[1] / f + fVal2);
                  } finally {
                     arg.update();
                     arg.updateAlt();
                     RegionmapModule.updateAlt();
                  }
               }
            }
         } else {
            float[] fValArr3 = RegionmapModule.compute(str, arg3.amountNext * f, arg3.amountMain * f, fVal3, fVal4, i, j);
            arg.apply(f);
            arg.applyAlt(fVal);

            try {
               arg3.apply(arg, arg2, fValArr3[0] / f, fValArr3[1] / f + fVal2);
            } finally {
               arg.update();
               arg.updateAlt();
               RegionmapModule.updateAlt();
            }
         }
      } else {
         arg3.amountSub = 0.0F;
      }
   }

   public static String formatText(MathComponent4 arg) {
      if (arg == aao.refNext) {
         return "hud.bar";
      } else if (arg == aao.refExtra) {
         return "hud.keybinds";
      } else if (arg == aao.refCore) {
         return "hud.potions";
      } else if (arg == aao.refSub) {
         return "hud.inventory";
      } else if (arg == aao.refMain) {
         return "hud.cooldowns";
      } else if (arg == aao.refAux) {
         return "hud.targethud";
      } else if (arg == aao.ref_8) {
         return "notifications";
      } else {
         return arg == aao.ref_9 ? "hud.equipment" : "hud.other";
      }
   }
}
