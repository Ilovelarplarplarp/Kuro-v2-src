package kuro.core.data;

import kuro.render.gl.GlComponent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.Hand;

public final class DataComponent7 {
   public static final DataComponent7 REF = new DataComponent7();

   public void apply(Hand hand, String string) {
      if (string == null || !string.equalsIgnoreCase("packet")) {
         ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
         if (player2 != null) {
            GlComponent5.apply(player2, hand);
         }
      }
   }
}
