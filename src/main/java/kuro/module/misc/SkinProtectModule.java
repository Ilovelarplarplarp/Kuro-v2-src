package kuro.module.misc;

import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;
import net.minecraft.util.AssetInfo.TextureAssetInfo;

public class SkinProtectModule extends RegistryComponent4 {
   public static final SkinTextures SKINTEXTURES = new SkinTextures(
      new TextureAssetInfo(Identifier.of("kuroplus", "entity/skinprotect"), Identifier.of("kuroplus", "textures/entity/skinprotect.png")),
      null,
      null,
      PlayerSkinType.WIDE,
      true
   );
   public static volatile boolean flag;

   public SkinProtectModule() {
      super("SkinProtect", "Replaces your skin with a black Kuro+ skin", RegistryMode.REFAlt);
   }

   @Override
   public void update() {
      flag = true;
   }

   @Override
   public void updateAlt() {
      flag = false;
   }

   public static boolean check() {
      return flag;
   }

   public static SkinTextures getSkinTextures() {
      return SKINTEXTURES;
   }
}
