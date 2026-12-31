package kuro.module.combat;

import kuro.core.cfg.CfgComponent10;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent25;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

public class MaceSwapModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Require Sword/Axe", true);
   public final WorldComponent10 refAlt = new WorldComponent10("Restore Delay", 0.0, 10.0, 0.0, 1.0);
   public final WorldComponent8 refNext = new WorldComponent8("Prioritize Shield Disable", true);
   public final WorldComponent8 refMain = new WorldComponent8(
      "Breach on Ground", "Prefer Breach mace when on ground; skip the swap entirely if no Breach mace is in the hotbar", false
   );
   public final WorldComponent10 refSub = new WorldComponent10("Density Threshold", 0.0, 10.0, 1.5, 0.1);
   public final WorldComponent8 refExtra = new WorldComponent8("Smash Only", "Only swap to a mace while falling for a smash", false);
   public final WorldComponent8 refCore = new WorldComponent8("Stun Slam", "Axe the shield and slam the mace", true);
   public final WorldComponent8 refAux = new WorldComponent8("Fast Stun Slam", "Axe and mace hits in the same tick while airborne, like AutoMace", true);
   public final WorldComponent7 ref_8 = new WorldComponent7("Stun Slam Delay", 1.0, 10.0, 2.0, 2.0, 1.0);
   public int count = -1;
   public int countAlt = -1;
   public int countNext = -1;
   public boolean flag = false;
   public LivingEntity livingEntity = null;
   public int countMain = -1;
   public int countSub = 0;
   public int countExtra = -1;
   public static final int COUNT = 8;
   public static final double VALUE = 4.5;
   public int countCore = 0;

   public MaceSwapModule() {
      super("MaceSwap", "Swaps to a mace at the perfect moment for max damage", RegistryMode.REF);
      this.ref_8.compute(() -> this.refCore.getBoolean() && !this.refAux.getBoolean());
      this.refAux.compute(() -> this.refCore.getBoolean());
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
   }

   @Override
   public void update() {
      this.count = -1;
      this.countAlt = -1;
      this.countNext = -1;
      this.flag = false;
      this.livingEntity = null;
      this.countMain = -1;
      this.countSub = 0;
      this.countExtra = -1;
      this.countCore = 0;
   }

   @Override
   public void updateAlt() {
      if (this.countExtra != -1 && this.mc.player != null) {
         GuiComponent25.apply(this.countExtra);
      } else if (this.flag && this.countMain != -1 && this.mc.player != null) {
         GuiComponent25.apply(this.countMain);
      }

      this.flag = false;
      this.livingEntity = null;
      this.countMain = -1;
      this.countSub = 0;
      this.countExtra = -1;
      this.countCore = 0;
      if (this.count != -1 && this.mc.player != null) {
         GuiComponent25.apply(this.count);
      }

      this.count = -1;
      this.countAlt = -1;
   }

   @KuroEvent6
   public void apply(CfgComponent10 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (!AutoMaceModule.check()) {
            if (!this.check()) {
               if (!this.flag && this.countExtra == -1) {
                  if (this.mc.player.age != this.countNext) {
                     if (this.mc.crosshairTarget instanceof EntityHitResult entityHitResult) {
                        if (entityHitResult.getEntity() instanceof LivingEntity living) {
                           if (living != this.mc.player && living.isAlive()) {
                              int num = GuiComponent25.getInt();
                              if (this.refNext.getBoolean() && this.matches(living) && GuiComponent25.matches(living)) {
                                 if (this.checkNext()) {
                                    return;
                                 }

                                 int num2 = this.getIntNext();
                                 boolean flag2 = this.mc.player.getMainHandStack().isIn(ItemTags.AXES);
                                 int num3 = this.getIntSub();
                                 boolean flag3 = this.refCore.getBoolean() && num3 != -1 && GuiComponent25.matches(this.mc.player);
                                 if ((num2 != -1 && num2 != num || flag2 && flag3) && this.checkMain()) {
                                    arg.check();
                                    if (!flag2) {
                                       GuiComponent25.apply(num2);
                                    }

                                    this.countNext = this.mc.player.age;
                                    this.apply(living);
                                    if (flag3 && this.refAux.getBoolean()) {
                                       GuiComponent25.apply(num3);
                                       this.apply(living);
                                       this.count = num;
                                       this.countAlt = this.refAlt.getDoubleMain().intValue() + 1;
                                    } else if (flag3) {
                                       this.apply(living, num);
                                    } else {
                                       this.count = num;
                                       this.countAlt = this.refAlt.getDoubleMain().intValue() + 1;
                                    }

                                    return;
                                 }

                                 if (num2 != -1) {
                                    return;
                                 }
                              } else if (this.matches(living) && GuiComponent25.matches(living) && this.checkNext()) {
                                 return;
                              }

                              int num4 = -1;
                              boolean flag4 = this.mc.player.fallDistance >= this.refSub.getDoubleMain();
                              if (!flag4 && this.refMain.getBoolean()) {
                                 num4 = this.computeInt("breach");
                              } else {
                                 int num5 = flag4 ? this.computeInt("density") : this.computeInt("breach");
                                 int num6 = flag4 ? this.computeInt("breach") : this.computeInt("density");
                                 num4 = num5 != -1 ? num5 : (num6 != -1 ? num6 : this.getIntAlt());
                              }

                              if (num4 != -1 && num4 != num) {
                                 if (!this.checkMain()) {
                                    return;
                                 }

                                 if (this.refExtra.getBoolean() && !GuiComponent25.matches(this.mc.player)) {
                                    return;
                                 }

                                 GuiComponent25.apply(num4);
                                 this.countNext = this.mc.player.age;
                                 this.count = num;
                                 this.countAlt = this.refAlt.getDoubleMain().intValue() + 1;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean check() {
      AutoMaceModule autoMaceModule = RegistryComponent.REF.compute(AutoMaceModule.class);
      return autoMaceModule != null && autoMaceModule.check_36() && autoMaceModule.checkAlt() && autoMaceModule.getCore() != AutoMaceModule.Mode2.REF;
   }

   public boolean checkNext() {
      if (this.refCore.getBoolean()) {
         return false;
      }

      AutoShieldBreakerModule autoShieldBreakerModule = RegistryComponent.REF.compute(AutoShieldBreakerModule.class);
      return autoShieldBreakerModule != null && autoShieldBreakerModule.check_36();
   }

   @KuroEvent6(get = KuroEvent3.REFAlt)
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (!AutoMaceModule.check()) {
            if (!this.check()) {
               if (!this.flag && this.countExtra == -1) {
                  if (this.mc.player.age != this.countNext) {
                     LivingEntity living = arg.getLivingEntity();
                     if (living != null && living != this.mc.player && living.isAlive()) {
                        int num = GuiComponent25.getInt();
                        if (this.refNext.getBoolean() && this.matches(living) && GuiComponent25.matches(living)) {
                           if (this.checkNext()) {
                              return;
                           }

                           int num2 = this.getIntNext();
                           if (num2 != -1 && num2 != num) {
                              if (!this.checkMain()) {
                                 return;
                              }

                              int num3 = this.getIntSub();
                              arg.check();
                              GuiComponent25.apply(num2);
                              this.countNext = this.mc.player.age;
                              this.apply(living);
                              boolean flag2 = GuiComponent25.matches(this.mc.player);
                              if (this.refCore.getBoolean() && num3 != -1 && this.refAux.getBoolean() && flag2) {
                                 GuiComponent25.apply(num3);
                                 this.apply(living);
                                 this.count = num;
                                 this.countAlt = this.refAlt.getDoubleMain().intValue() + 1;
                              } else if (this.refCore.getBoolean() && num3 != -1 && flag2) {
                                 this.apply(living, num);
                              } else {
                                 this.count = num;
                                 this.countAlt = this.refAlt.getDoubleMain().intValue() + 1;
                              }

                              return;
                           }

                           if (num2 != -1
                              && this.refCore.getBoolean()
                              && this.mc.player.getMainHandStack().isIn(ItemTags.AXES)
                              && this.getIntSub() != -1
                              && GuiComponent25.matches(this.mc.player)) {
                              if (this.refAux.getBoolean()) {
                                 int num4 = this.getIntSub();
                                 GuiComponent25.apply(num4);
                                 this.countNext = this.mc.player.age;
                                 this.apply(living);
                                 this.count = num;
                                 this.countAlt = this.refAlt.getDoubleMain().intValue() + 1;
                              } else {
                                 this.apply(living, num);
                              }

                              return;
                           }

                           if (num2 != -1) {
                              return;
                           }
                        }

                        int num5 = -1;
                        boolean flag3 = this.mc.player.fallDistance >= this.refSub.getDoubleMain();
                        if (!flag3 && this.refMain.getBoolean()) {
                           num5 = this.computeInt("breach");
                        } else {
                           int num6 = flag3 ? this.computeInt("density") : this.computeInt("breach");
                           int num7 = flag3 ? this.computeInt("breach") : this.computeInt("density");
                           num5 = num6 != -1 ? num6 : (num7 != -1 ? num7 : this.getIntAlt());
                        }

                        if (num5 != -1 && num5 != num) {
                           if (!this.checkMain()) {
                              return;
                           }

                           if (this.refExtra.getBoolean() && !GuiComponent25.matches(this.mc.player)) {
                              return;
                           }

                           arg.check();
                           GuiComponent25.apply(num5);
                           this.countNext = this.mc.player.age;
                           this.apply(living);
                           this.count = num;
                           this.countAlt = this.refAlt.getDoubleMain().intValue() + 1;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.mc.player != null) {
         if (this.countExtra != -1) {
            if (!GuiComponent18.matches(this.mc)) {
               GuiComponent25.apply(this.countExtra);
               this.countExtra = -1;
            }
         } else if (this.flag) {
            if (!GuiComponent18.matches(this.mc)) {
               if (this.livingEntity != null && this.livingEntity.isAlive()) {
                  if (this.countSub > 0) {
                     this.countSub--;
                     if (this.countSub > 0) {
                        return;
                     }
                  }

                  if (GuiComponent25.computeDouble(this.mc.player, this.livingEntity) > 4.5) {
                     this.updateNext();
                  } else if (!GuiComponent25.matches(this.mc.player)) {
                     this.updateNext();
                  } else {
                     int num = this.getIntSub();
                     if (num == -1) {
                        this.updateNext();
                     } else {
                        if (GuiComponent25.getInt() != num) {
                           GuiComponent25.apply(num);
                        }

                        double dVal = GuiComponent25.computeDouble(this.mc.player);
                        if (!GuiComponent25.matches(this.mc.player, this.livingEntity, dVal)) {
                           if (this.countCore > 0) {
                              this.countCore--;
                           } else {
                              this.updateNext();
                           }
                        } else {
                           this.apply(this.livingEntity);
                           this.updateNext();
                        }
                     }
                  }
               } else {
                  this.updateNext();
               }
            }
         } else {
            if (this.count != -1) {
               if (this.countAlt > 0) {
                  this.countAlt--;
               } else {
                  GuiComponent25.apply(this.count);
                  this.count = -1;
                  this.countAlt = -1;
               }
            }
         }
      }
   }

   public void apply(LivingEntity livingEntity) {
      if (this.mc.interactionManager != null && this.mc.player != null && livingEntity != null) {
         this.mc.interactionManager.attackEntity(this.mc.player, livingEntity);
         GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
      }
   }

   public boolean checkMain() {
      if (!this.ref.getBoolean()) {
         return true;
      }

      ItemStack stack = this.mc.player.getMainHandStack();
      return stack.isIn(ItemTags.SWORDS) || stack.isIn(ItemTags.AXES);
   }

   public void apply(LivingEntity livingEntity, int i) {
      this.flag = true;
      this.livingEntity = livingEntity;
      this.countMain = i;
      this.countSub = Math.max(1, this.ref_8.getInt());
      this.countCore = 8;
   }

   public void updateNext() {
      this.countExtra = this.countMain;
      this.flag = false;
      this.livingEntity = null;
      this.countMain = -1;
      this.countSub = 0;
      this.countCore = 0;
   }

   public boolean checkAlt() {
      return this.refCore.getBoolean();
   }

   public boolean checkSub() {
      return this.flag || this.countExtra != -1;
   }

   public boolean matches(LivingEntity livingEntity) {
      return GuiComponent25.matchesNext(livingEntity);
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.getItem() == Items.MACE) {
            return num;
         }
      }

      return -1;
   }

   public int computeInt(String string) {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.getItem() == Items.MACE) {
            ItemEnchantmentsComponent itemEnchantmentsComponent = stack.getEnchantments();
            if (itemEnchantmentsComponent != null) {
               String str = itemEnchantmentsComponent.toString().toLowerCase();
               if (str.contains(string.toLowerCase())) {
                  return num;
               }

               for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry mapEntry : itemEnchantmentsComponent.getEnchantmentEntries()) {
                  String str2 = ((RegistryEntry)mapEntry.getKey()).getIdAsString().toLowerCase();
                  if (str2.contains(string.toLowerCase())) {
                     return num;
                  }
               }
            }
         }
      }

      return -1;
   }

   public int getIntNext() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isIn(ItemTags.AXES)) {
            return num;
         }
      }

      return -1;
   }

   public int getIntSub() {
      boolean flag2 = this.mc.player.fallDistance >= this.refSub.getDoubleMain();
      int num = flag2 ? this.computeInt("density") : this.computeInt("breach");
      int num2 = flag2 ? this.computeInt("breach") : this.computeInt("density");
      return num != -1 ? num : (num2 != -1 ? num2 : this.getIntAlt());
   }
}
