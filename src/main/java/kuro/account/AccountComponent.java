package kuro.account;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import kuro.mixin.MinecraftClientAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.ReporterEnvironment;
import net.minecraft.util.Util;

public final class AccountComponent {
   public static void apply(AccountComponent2.Entry2 arg) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      MinecraftClientAccessor minecraftClientAccessor = (MinecraftClientAccessor)minecraftClient;
      Session session2 = new Session(arg.textMainAlt(), arg.uUIDAlt(), arg.getTextAlt(), Optional.ofNullable(arg.getText()), Optional.of("00000000402b5328"));

      UserApiService userApiService;
      try {
         userApiService = new YggdrasilAuthenticationService(minecraftClient.getNetworkProxy()).createUserApiService(arg.getTextAlt());
      } catch (Exception err) {
         userApiService = UserApiService.OFFLINE;
      }

      UserApiService userApiService2 = userApiService;
      minecraftClientAccessor.kuro$setUser(session2);
      minecraftClientAccessor.kuro$setProfileFuture(
         CompletableFuture.supplyAsync(() -> minecraftClient.getApiServices().sessionService().fetchProfile(arg.uUIDAlt(), true), Util.getDownloadWorkerExecutor())
      );
      minecraftClientAccessor.kuro$setUserApiService(userApiService);
      minecraftClientAccessor.kuro$setUserPropertiesFuture(CompletableFuture.supplyAsync(() -> {
         try {
            return userApiService2.fetchProperties();
         } catch (Exception elem) {
            return UserApiService.OFFLINE_PROPERTIES;
         }
      }, Util.getDownloadWorkerExecutor()));
      minecraftClientAccessor.kuro$setProfileKeyPairManager(ProfileKeys.create(userApiService, session2, minecraftClient.runDirectory.toPath()));
      minecraftClientAccessor.kuro$setReportingContext(AbuseReportContext.create(ReporterEnvironment.ofIntegratedServer(), userApiService));
      System.out.println("[Kuro+] switched account to " + arg.textMainAlt());
   }
}
