package kuro.neo.pathing.world.store;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kuro.neo.lambda.util.FolderRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.Identifier;
import net.minecraft.util.WorldSavePath;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TerrainStores {
   @NotNull
   public static final TerrainStores yJ = new TerrainStores();
   @Nullable
   public static TerrainStore yK;
   @NotNull
   public static final Regex yL = new Regex("[^a-z0-9._-]");

   @NotNull
   public final TerrainStore compute(@NotNull World world) {
      Intrinsics.checkNotNullParameter(world, "");
      Path filePath = this.computePath(world);
      TerrainStore terrainStore = yK;
      if (terrainStore != null) {
         TerrainStore terrainStore2 = terrainStore;
         TerrainStore terrainStore3 = terrainStore2;
         boolean flag = false;
         TerrainStore terrainStore4 = Intrinsics.areEqual(terrainStore3.getPath(), filePath) ? terrainStore2 : null;
         if (terrainStore4 != null) {
            terrainStore3 = terrainStore4;
            flag = false;
            return terrainStore3;
         }
      }

      this.update();
      terrainStore = new TerrainStore(filePath);
      TerrainStore terrainStore5 = terrainStore;
      boolean flag2 = false;
      yK = terrainStore5;
      return terrainStore;
   }

   @NotNull
   public final Path computePath(@NotNull World world) {
      Intrinsics.checkNotNullParameter(world, "");
      Identifier id = world.getRegistryKey().getValue();
      Intrinsics.checkNotNullExpressionValue(id, "");
      Identifier id2 = id;
      Path filePath = FolderRegistry.REF.getPathMain().resolve("terrain").resolve(this.getText()).resolve(id2.getNamespace()).resolve(id2.getPath());
      Intrinsics.checkNotNullExpressionValue(filePath, "");
      return filePath;
   }

   public final void apply(@NotNull Path path) {
      Intrinsics.checkNotNullParameter(path, "");
      if (yK != null) {
         TerrainStore terrainStore = yK;
         TerrainStore terrainStore2 = terrainStore;
         boolean flag = false;
         TerrainStore terrainStore3 = Intrinsics.areEqual(terrainStore2.getPath(), path) ? terrainStore : null;
         if (terrainStore3 != null) {
            terrainStore3.updateAlt();
         }
      }
   }

   public final void update() {
      if (yK != null) {
         yK.close();
      }

      yK = null;
   }

   public final String getText() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      Intrinsics.checkNotNullExpressionValue(minecraftClient, "");
      MinecraftClient minecraftClient2 = minecraftClient;
      IntegratedServer integratedServer = minecraftClient2.getServer();
      String str;
      if (integratedServer != null) {
         String str2 = integratedServer.getSavePath(WorldSavePath.ROOT).normalize().getFileName() + "-%08x";
         Object[] objArr = new Object[]{Long.hashCode(integratedServer.getOverworld().getSeed())};
         objArr = objArr;
         str = String.format(str2, Arrays.copyOf(objArr, objArr.length));
         Intrinsics.checkNotNullExpressionValue(str, "");
      } else {
         label13: {
            ServerInfo serverInfo = minecraftClient2.getCurrentServerEntry();
            if (serverInfo != null) {
               str = serverInfo.address;
               if (serverInfo.address != null) {
                  break label13;
               }
            }

            str = "unknown";
         }
      }

      String str3 = str;
      String str4 = str3.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(str4, "");
      CharSequence chars = str4;
      Regex regex = yL;
      String str5 = "_";
      return regex.replace(chars, str5);
   }
}
