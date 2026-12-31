package kuro.core.perf;

import java.util.Locale;
import kuro.core.err.ErrComponent;
import kuro.module.combat.hunter.HunterComponent;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.CookieStorage;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PerfComponent {
   public static final Logger LOGGER = LoggerFactory.getLogger("AnchorHunter");
   public static final long LONGVAL = 5000L;
   public static final long LONGVALAlt = 60000L;
   public static long longVal = -1L;
   public static long longValAlt = -1L;
   public static long longValNext = -1L;
   public static long longValMain = -1L;
   public static ServerInfo serverInfo;
   public static boolean flag;

   public static void apply(ErrComponent arg) {
      long longVal2 = arg.refAlt.getLongAlt();
      longVal = arg.refAlt.flag_8 && longVal2 > 0L ? System.currentTimeMillis() + longVal2 : -1L;
      flag = arg.refAlt.flag_9;
   }

   public static void updateAlt() {
      longVal = -1L;
   }

   public static long getLong() {
      return longVal < 0L ? -1L : Math.max(0L, longVal - System.currentTimeMillis());
   }

   public static long getLongAlt() {
      return longValAlt < 0L ? -1L : Math.max(0L, longValAlt - System.currentTimeMillis());
   }

   public static String getText() {
      return serverInfo == null ? "" : serverInfo.address;
   }

   public static boolean checkNext() {
      return longValAlt >= 0L || longValNext >= 0L;
   }

   public static boolean check() {
      return flag;
   }

   public static boolean checkAlt() {
      return longVal >= 0L && System.currentTimeMillis() >= longVal;
   }

   public static void applyAlt(MinecraftClient minecraftClient, ErrComponent arg) {
      longVal = -1L;
      if (arg.refAlt.flag_9) {
         serverInfo = minecraftClient.getCurrentServerEntry();
         if (serverInfo != null) {
            longValAlt = System.currentTimeMillis() + arg.refAlt.getLong();
            LOGGER.info("Session over; reconnecting to {} in {} minutes", serverInfo.address, arg.refAlt.getLong() / 60000L);
         }
      }
   }

   public static void update() {
      longValAlt = -1L;
      longValNext = -1L;
      longValMain = -1L;
      serverInfo = null;
   }

   public static void apply(MinecraftClient minecraftClient, ErrComponent arg) {
      long longVal2 = System.currentTimeMillis();
      if (longValAlt >= 0L
         && longVal2 >= longValAlt
         && minecraftClient.world == null
         && serverInfo != null
         && !(GuiComponent18.computeScreen(minecraftClient) instanceof ConnectScreen)) {
         longValAlt = -1L;
         longValMain = longVal2;
         longValNext = -1L;
         LOGGER.info("Break over; reconnecting to {}", serverInfo.address);
         ConnectScreen.connect(new TitleScreen(), minecraftClient, ServerAddress.parse(serverInfo.address), serverInfo, false, (CookieStorage)null);
      } else {
         if (longValMain >= 0L) {
            if (minecraftClient.player != null && minecraftClient.world != null) {
               longValMain = -1L;
               longValNext = longVal2 + 5000L;
            } else if (longVal2 - longValMain > 60000L && !(GuiComponent18.computeScreen(minecraftClient) instanceof ConnectScreen)) {
               LOGGER.info("Could not reconnect; trying again in a minute");
               longValMain = -1L;
               longValAlt = longVal2 + 60000L;
            }
         }

         if (longValNext >= 0L && longVal2 >= longValNext && minecraftClient.player != null) {
            longValNext = -1L;
            serverInfo = null;
            arg.refAlt.flag = true;
            HunterComponent.apply("Anchor Hunter", "Back from the break  -  starting again", 16731482, new ItemStack(Items.RESPAWN_ANCHOR));
         }
      }
   }

   public static String formatText(long l) {
      long longVal2 = (l + 999L) / 1000L;
      return longVal2 >= 3600L
         ? String.format(Locale.ROOT, "%d:%02d:%02d", longVal2 / 3600L, longVal2 / 60L % 60L, longVal2 % 60L)
         : String.format(Locale.ROOT, "%d:%02d", longVal2 / 60L, longVal2 % 60L);
   }
}
