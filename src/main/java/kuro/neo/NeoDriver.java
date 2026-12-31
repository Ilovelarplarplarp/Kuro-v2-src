package kuro.neo;

import kotlin.jvm.internal.Intrinsics;
import kuro.core.net.NetApi;
import kuro.neo.lambda.config.blocks.DefaultPathingConfig;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import kuro.neo.pathing.api.PathingService;
import kuro.neo.pathing.find.EntityFollower;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public final class NeoDriver implements NetApi {
   @NotNull
   public static final NeoDriver REF = new NeoDriver();
   public static int count = Integer.MIN_VALUE;

   @Override
   public void apply(@NotNull LivingEntity livingEntity, boolean bl) {
      Intrinsics.checkNotNullParameter(livingEntity, "");
      if (count != livingEntity.getId() || EntityFollower.REF.getText() == null) {
         DefaultPathingConfig defaultPathingConfig = DefaultPathingConfig.REF;
         DefaultPathingConfig defaultPathingConfig2 = defaultPathingConfig;
         boolean flag = false;
         defaultPathingConfig2.applyNext(false);
         defaultPathingConfig2.applyExtra(false);
         defaultPathingConfig2.apply_10(true);
         defaultPathingConfig2.applyExt(bl);
         defaultPathingConfig2.apply_17(bl);
         defaultPathingConfig2.applyMain(bl);
         defaultPathingConfig2.applyEx(bl);
         defaultPathingConfig2.applyCore(!bl);
         int num = livingEntity.getId();
         PathingService pathingService = PathingService.REF;
         String str = livingEntity.getName().getString();
         Intrinsics.checkNotNullExpressionValue(str, "");
         pathingService.apply(str, ctx -> computeEntity(num, (SafeContext)ctx));
         count = num;
      }
   }

   @Override
   public void update() {
      if (count != Integer.MIN_VALUE) {
         count = Integer.MIN_VALUE;
         PathingService.REF.updateAlt();
      }
   }

   @Override
   public boolean check() {
      return count != Integer.MIN_VALUE && (PathingService.REF.check() || RotationManager.checkNext());
   }

   public static final Entity computeEntity(int i, SafeContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Entity entity2 = arg.getClientWorld().getEntityById(i);
      LivingEntity living = entity2 instanceof LivingEntity ? (LivingEntity)entity2 : null;
      if ((entity2 instanceof LivingEntity ? (LivingEntity)entity2 : null) != null) {
         LivingEntity living2 = living;
         LivingEntity living3 = living2;
         boolean flag = false;
         living = living3.isAlive() ? living2 : null;
      } else {
         living = null;
      }

      return (Entity)living;
   }
}
