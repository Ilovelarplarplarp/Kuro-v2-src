package kuro.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor {
   @Mutable
   @Accessor("field_1726")
   void kuro$setUser(Session session);

   @Mutable
   @Accessor("field_45899")
   void kuro$setProfileFuture(CompletableFuture<ProfileResult> completableFuture);

   @Mutable
   @Accessor("field_26902")
   void kuro$setUserApiService(UserApiService userApiService);

   @Mutable
   @Accessor("field_47680")
   void kuro$setUserPropertiesFuture(CompletableFuture<UserProperties> completableFuture);

   @Mutable
   @Accessor("field_39068")
   void kuro$setProfileKeyPairManager(ProfileKeys profileKeys);

   @Accessor("field_39492")
   void kuro$setReportingContext(AbuseReportContext abuseReportContext);
}
