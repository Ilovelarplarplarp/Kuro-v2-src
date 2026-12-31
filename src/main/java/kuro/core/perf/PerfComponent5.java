package kuro.core.perf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import kuro.core.cfg.CfgComponent12;
import kuro.core.err.ErrComponent;
import kuro.core.err.ErrComponent2;
import kuro.core.err.ErrComponent3;
import kuro.module.combat.hunter.HunterComponent;
import kuro.module.economy.EconomyComponent;
import kuro.render.esp.EspComponent;
import kuro.render.gl.GlComponent3;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PerfComponent5 {
   public static final int COUNT = 16731482;
   public static final int COUNTAlt = 12588063;
   public static final int COUNTNext = 15262435;
   public static final int COUNTMain = 7234664;
   public static final int COUNTSub = 200;
   public static final int COUNTExtra = 200;
   public static final int COUNTCore = 50;
   public static final int COUNTAux = 100;
   public static final int COUNT_8 = 1200;
   public static final int COUNT_9 = 300;
   public static final int COUNT_10 = 1200;
   public static final int COUNT_11 = 5;
   public static final int COUNT_12 = 200;
   public static final int COUNT_13 = 40;
   public static final int COUNT_14 = 6;
   public static final int COUNT_15 = 10;
   public static final int COUNT_16 = 40;
   public static final int COUNT_17 = 6;
   public static final double VALUE = 4.4;
   public static final double VALUEAlt = 3.0;
   public static final int COUNT_18 = 16;
   public static final Logger LOGGER = LoggerFactory.getLogger("AnchorHunter");
   public static PerfComponent5 ref;
   public final ErrComponent refAlt;
   public final PerfComponent4 refNext;
   public final PerfComponent3 refMain = new PerfComponent3();
   public final Random random = new Random();
   public PerfComponent5.Mode refSub = PerfComponent5.Mode.REF;
   public int count;
   public int countAlt;
   public int countNext;
   public int countMain;
   public int countSub;
   public int countExtra;
   public int countCore;
   public int countAux;
   public int count_8;
   public int count_9;
   public String text;
   public int count_10 = -100;
   public int count_11;
   public int count_12;
   public int count_13;
   public int count_14;
   public int count_15;
   public int count_16;
   public int count_17;
   public int count_18;
   public int count_19;
   public int count_20;
   public int count_21;
   public final Set<Long> set = new HashSet<>();
   public int count_22;
   public Vec3d vec3d;
   public int count_23;
   public final List<BlockPos> list = new ArrayList<>();
   public int count_24;
   public static final int COUNT_19 = 6;
   public final Map<Long, Integer> map = new HashMap<>();
   public final Set<Long> setAlt = new HashSet<>();
   public static final ThreadPoolExecutor THREADPOOLEXECUTOR = new ThreadPoolExecutor(
      1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<>(), runnable -> {
         Thread thread = new Thread(runnable, "Grimoire anchor planner");
         thread.setDaemon(true);
         return thread;
      }
   );
   public static final AtomicInteger ATOMICINTEGER = new AtomicInteger();
   public CompletableFuture<PerfComponent5.Entry3> completableFuture;
   public BlockPos blockPos;
   public int count_25;
   public boolean flag;
   public CompletableFuture<PerfComponent5.Entry3> completableFutureAlt;
   public BlockPos blockPosAlt;
   public double value = Double.MAX_VALUE;
   public int count_26;
   public int count_27 = -1;
   public int count_28;
   public boolean flagAlt;
   public int count_29;
   public boolean flagNext;
   public boolean flagMain;
   public boolean flagSub;
   public Boolean booleanVal;
   public int count_30;
   public int count_31;
   public int count_32;
   public int count_33;
   public int count_34;
   public int count_35;
   public final EconomyComponent refExtra = new EconomyComponent();
   public long longVal;
   public int count_36;
   public boolean flagExtra;
   public double valueAlt = Double.MAX_VALUE;
   public boolean flagCore;
   public boolean flagAux;
   public double valueNext = Double.MAX_VALUE;
   public long longValAlt;
   public float amount = -1.0F;
   public BlockPos blockPosNext;
   public Vec3d vec3dAlt;
   public RegistryKey<World> registryKey;
   public boolean flag_8;
   public boolean flag_9;
   public List<BlockPos> listAlt = List.of();
   public final Set<BlockPos> setNext = new HashSet<>();
   public BlockPos blockPosMain;
   public PerfComponent2.Entry refCore;
   public int count_37;
   public ItemEntity itemEntity;
   public BlockPos blockPosSub;
   public BlockPos blockPosExtra;
   public final ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
   public final ArrayDeque<Integer> arrayDequeAlt = new ArrayDeque<>();
   public int count_38 = -1;
   public float amountAlt = -1.0F;
   public String textAlt = "Off";
   public List<EspComponent.Entry> listNext = List.of();
   public List<String> listMain;
   public List<Item> listSub = List.of();
   public int count_39;
   public BlockPos blockPosCore;
   public int count_40;
   public int count_41;
   public int count_42;
   public int count_43;
   public static final Pattern PATTERN = Pattern.compile("wait (?:another )?([0-9]+(?:[.,][0-9]+)?) ?(?:seconds?|secs?|s)\\b");

   public void apply(CfgComponent12 arg) {
      this.refMain.apply(arg);
   }

   public PerfComponent5(ErrComponent arg, PerfComponent4 arg2) {
      this.refAlt = arg;
      this.refNext = arg2;
      ref = this;
   }

   public static boolean checkNext() {
      PerfComponent5 perfComponent5 = ref;
      if (perfComponent5 != null && perfComponent5.refSub != PerfComponent5.Mode.REF && perfComponent5.blockPosNext != null) {
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         return GuiComponent18.computeScreen(minecraftClient2) == null
            && minecraftClient2.crosshairTarget instanceof BlockHitResult blockHitResult
            && blockHitResult.getType() == Type.BLOCK
            && blockHitResult.getBlockPos().equals(perfComponent5.blockPosNext);
      } else {
         return false;
      }
   }

   public static boolean checkAlt() {
      return ref != null && ref.refSub != PerfComponent5.Mode.REF;
   }

   public static String getText() {
      PerfComponent5 perfComponent5 = ref;
      return perfComponent5 != null && perfComponent5.refSub != PerfComponent5.Mode.REF ? perfComponent5.textAlt + "  -  " + perfComponent5.count_11 + " mined" : "Off";
   }

   public static PerfComponent5.Entry get() {
      PerfComponent5 perfComponent5 = ref;
      return perfComponent5 != null && perfComponent5.refSub != PerfComponent5.Mode.REF
         ? new PerfComponent5.Entry(perfComponent5.textAlt, perfComponent5.count_11, System.currentTimeMillis() - perfComponent5.longValAlt, perfComponent5.count_12, perfComponent5.listAlt.size())
         : null;
   }

   public static PerfComponent5.Entry4 getAlt() {
      PerfComponent5 perfComponent5 = ref;
      return perfComponent5 != null && perfComponent5.refSub != PerfComponent5.Mode.REF && perfComponent5.blockPosMain != null && perfComponent5.refAlt.refAlt.flagMain
         ? new PerfComponent5.Entry4(perfComponent5.blockPosMain, perfComponent5.refSub == PerfComponent5.Mode.REFExtra ? perfComponent5.amount : -1.0F, perfComponent5.textAlt)
         : null;
   }

   public static List<EspComponent.Entry> getList() {
      PerfComponent5 perfComponent5 = ref;
      return perfComponent5 != null && perfComponent5.refSub != PerfComponent5.Mode.REF ? perfComponent5.listNext : List.of();
   }

   public void applyMain(MinecraftClient minecraftClient) {
      ClientPlayerEntity player2 = minecraftClient.player;
      ErrComponent2 errComponent2 = this.refAlt.refAlt;
      if (player2 != null && minecraftClient.world != null && minecraftClient.interactionManager != null && minecraftClient.getNetworkHandler() != null) {
         if (!errComponent2.flag) {
            if (this.refSub != PerfComponent5.Mode.REF) {
               this.applyAlt(minecraftClient, "Stopped");
            }
         } else {
            if (this.refSub == PerfComponent5.Mode.REF) {
               this.apply(player2);
            }

            this.blockPosNext = null;
            this.count++;
            this.countAlt++;
            if (!this.matchesAlt(minecraftClient, player2, errComponent2)) {
               if ((player2.isTouchingWater() || player2.isSwimming()) && player2.isSprinting()) {
                  player2.setSprinting(false);
                  minecraftClient.options.sprintKey.setPressed(false);
               }

               if (PerfComponent.checkAlt()) {
                  this.applyNext(minecraftClient, errComponent2);
               } else {
                  boolean flag2 = this.flagSub || player2.getAir() < player2.getMaxAir() / 3;
                  if (this.refSub != PerfComponent5.Mode.REFAlt && this.refSub != PerfComponent5.Mode.REFNext
                     || !flag2
                     || !this.matchesNext(minecraftClient, player2)) {
                     if (this.refSub == PerfComponent5.Mode.REFAlt && player2.isInLava()) {
                        if (this.vec3dAlt == null) {
                           this.applySub(minecraftClient, player2, errComponent2);
                        }

                        this.applyNext(minecraftClient, player2);
                        this.updateAlt();
                     } else if (this.refSub == PerfComponent5.Mode.REFAlt) {
                        this.applySub(minecraftClient, player2, errComponent2);
                        this.updateAlt();
                     } else if (this.refSub == PerfComponent5.Mode.REFAux) {
                        this.applyNext(minecraftClient, player2, errComponent2);
                        this.updateAlt();
                     } else if (this.refSub == PerfComponent5.Mode.REF_8) {
                        this.applyExtra(minecraftClient);
                        this.updateAlt();
                     } else if (GuiComponent18.computeScreen(minecraftClient) != null) {
                        this.applyCore(minecraftClient);
                     } else if (!this.matches(minecraftClient)) {
                        if (this.refNext.checkNext()) {
                           this.applyAux(minecraftClient);
                        } else if (!this.matchesNext(minecraftClient, player2, errComponent2)) {
                           boolean flag3 = this.flagSub
                              || this.refSub == PerfComponent5.Mode.REFExtra
                              || this.refSub == PerfComponent5.Mode.REFCore && this.count_26 < 40
                              || this.refSub == PerfComponent5.Mode.REFSub && this.count_19 < 40;
                           this.count_20 = player2.isTouchingWater() && this.refSub != PerfComponent5.Mode.REFNext && !flag3 ? this.count_20 + 1 : 0;
                           if (this.count_20 > 200) {
                              this.count_20 = 0;
                              HunterComponent.apply(
                                 "Anchor Hunter", "Stuck in water  -  teleporting with /" + errComponent2.getTextAlt(), 16731482, new ItemStack(Items.RESPAWN_ANCHOR)
                              );
                              this.applyCore(minecraftClient);
                              this.blockPosMain = null;
                              this.refCore = null;
                              this.itemEntity = null;
                              this.vec3dAlt = null;
                              this.apply(PerfComponent5.Mode.REFAlt);
                           } else if (this.matchesNext(minecraftClient, player2)) {
                              this.updateAlt();
                           } else {
                              switch (this.refSub) {
                                 case REFNext:
                                    this.applyAlt(minecraftClient, player2);
                                    break;
                                 case REFMain:
                                    this.applyAlt(minecraftClient, player2, errComponent2);
                                    break;
                                 case REFSub:
                                    this.applyExtra(minecraftClient, player2, errComponent2);
                                    break;
                                 case REFExtra:
                                    this.apply(minecraftClient, player2, errComponent2);
                                    break;
                                 case REFCore:
                                    this.applyMain(minecraftClient, player2, errComponent2);
                              }

                              this.updateAlt();
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         if (this.refSub != PerfComponent5.Mode.REF) {
            this.applyAlt(minecraftClient, (String)null);
         }

         errComponent2.flag = false;
      }
   }

   public void applySub(MinecraftClient minecraftClient) {
      if (GuiComponent18.computeScreen(minecraftClient) == null) {
         if (!this.flagExtra) {
            this.flagExtra = true;
            minecraftClient.mouse.unlockCursor();
         } else {
            this.flagExtra = false;
            minecraftClient.mouse.lockCursor();
         }
      }
   }

   public static boolean check() {
      PerfComponent5 perfComponent5 = ref;
      return perfComponent5 != null && perfComponent5.flagExtra && perfComponent5.refSub != PerfComponent5.Mode.REF;
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      GameOptions gameOptions = MinecraftClient.getInstance().options;
      if (this.booleanVal == null) {
         this.booleanVal = gameOptions.pauseOnLostFocus;
      }

      gameOptions.pauseOnLostFocus = false;
      PerfComponent.apply(this.refAlt);
      this.count_33 = 0;
      this.refSub = PerfComponent5.Mode.REFMain;
      this.countAlt = 0;
      this.countNext = 0;
      this.countMain = 40;
      this.countAux = 0;
      this.count_8 = 0;
      this.count_9 = 0;
      this.text = null;
      this.count_10 = -100;
      this.flag = false;
      this.count_25 = 0;
      this.count_11 = 0;
      this.count_12 = 0;
      this.count_13 = 0;
      this.longValAlt = System.currentTimeMillis();
      this.setNext.clear();
      this.list.clear();
      this.setAlt.clear();
      this.map.clear();
      this.arrayDeque.clear();
      this.arrayDequeAlt.clear();
      this.count_38 = -1;
      this.amountAlt = clientPlayerEntity.getHealth();
      this.blockPosMain = null;
      this.refCore = null;
      this.flag_9 = true;
      this.refMain.update();
      this.textAlt = "Scanning";
      HunterComponent.apply("Anchor Hunter", "Started  -  scanning for respawn anchors", 16731482, new ItemStack(Items.RESPAWN_ANCHOR));
   }

   public void applyAlt(MinecraftClient minecraftClient, String string) {
      this.applyCore(minecraftClient);
      if (this.refExtra.check()) {
         this.refExtra.update();
      }

      PerfComponent.updateAlt();
      if (this.booleanVal != null) {
         minecraftClient.options.pauseOnLostFocus = this.booleanVal;
         this.booleanVal = null;
      }

      this.flagExtra = false;
      this.refSub = PerfComponent5.Mode.REF;
      this.refAlt.refAlt.flag = false;
      this.blockPosMain = null;
      this.refCore = null;
      this.completableFuture = null;
      this.blockPos = null;
      ATOMICINTEGER.incrementAndGet();
      this.itemEntity = null;
      this.listNext = List.of();
      this.textAlt = "Off";
      if (string != null) {
         HunterComponent.apply("Anchor Hunter", string, 16731482, new ItemStack(Items.RESPAWN_ANCHOR));
      }
   }

   public void applyAlt(MinecraftClient minecraftClient) {
      if (this.refSub != PerfComponent5.Mode.REF) {
         this.applyAlt(minecraftClient, (String)null);
      }

      this.refAlt.refAlt.flag = false;
   }

   public void applyNext(MinecraftClient minecraftClient, String string) {
      this.applyAlt(minecraftClient, (String)null);
      if (minecraftClient.world != null) {
         minecraftClient.world.disconnect(Text.literal("[AnchorHunter] " + string));
      }
   }

   public void apply(PerfComponent5.Mode arg) {
      if (this.refSub == PerfComponent5.Mode.REF_8 && arg != PerfComponent5.Mode.REF_8 && this.refExtra.check()) {
         this.refExtra.update();
      }

      this.refSub = arg;
      this.countAlt = 0;
      this.count_25 = 0;
      this.countSub = 0;
      this.countExtra = 0;
      this.count_14 = 0;
      this.count_15 = 0;
      this.count_17 = 0;
      this.value = Double.MAX_VALUE;
      this.count_26 = 0;
      this.count_27 = -1;
      this.count_28 = 0;
      this.flagAlt = false;
      this.count_29 = 0;
      this.count_18 = 0;
      this.flagCore = false;
      this.flagAux = false;
      this.valueNext = Double.MAX_VALUE;
      this.amount = -1.0F;
      this.count_19 = 0;
      this.valueAlt = Double.MAX_VALUE;
   }

   public boolean matchesAlt(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      if (clientPlayerEntity.isDead()) {
         this.applyAlt(minecraftClient, "You died");
         return true;
      }

      boolean flag2 = this.count_12 == 0
         && (this.refSub == PerfComponent5.Mode.REFAlt || this.refSub == PerfComponent5.Mode.REFNext || this.refSub == PerfComponent5.Mode.REFMain);
      if (arg.flagSub && !flag2) {
         for (PlayerEntity player2 : minecraftClient.world.getPlayers()) {
            if (player2 != clientPlayerEntity && !player2.getUuid().equals(clientPlayerEntity.getUuid()) && player2.distanceTo(clientPlayerEntity) <= arg.countSub) {
               String str = player2.getName().getString();
               this.applyNext(minecraftClient, str + " came within " + Math.round(player2.distanceTo(clientPlayerEntity)) + " blocks");
               return true;
            }
         }
      }

      float fVal = clientPlayerEntity.getHealth();
      if (this.amountAlt >= 0.0F && fVal < this.amountAlt - 0.01F) {
         this.count_38 = this.count;
      }

      this.amountAlt = fVal;
      if (this.count_38 >= 0) {
         DamageSource damageSource = clientPlayerEntity.getRecentDamageSource();
         if (damageSource != null || this.count - this.count_38 > 3) {
            Entity entity2 = damageSource == null ? null : damageSource.getAttacker();
            this.count_38 = -1;
            if (entity2 instanceof PlayerEntity player3 && player3 != clientPlayerEntity) {
               if (arg.flagExtra) {
                  this.applyNext(minecraftClient, "hit by " + player3.getName().getString());
                  return true;
               }
            } else if (entity2 instanceof LivingEntity) {
               this.arrayDequeAlt.addLast(this.count);
            } else if (damageSource == null || !damageSource.isIn(DamageTypeTags.IS_FIRE) && !damageSource.isIn(DamageTypeTags.IS_DROWNING)) {
               this.arrayDeque.addLast(this.count);
            }
         }
      }

      while (!this.arrayDeque.isEmpty() && this.count - this.arrayDeque.peekFirst() > 200) {
         this.arrayDeque.pollFirst();
      }

      while (!this.arrayDequeAlt.isEmpty() && this.count - this.arrayDequeAlt.peekFirst() > 200) {
         this.arrayDequeAlt.pollFirst();
      }

      if (arg.flagExtra && this.arrayDeque.size() >= arg.countExtra) {
         this.applyNext(minecraftClient, "took damage " + this.arrayDeque.size() + " times in a row");
         return true;
      }

      if (this.arrayDequeAlt.size() >= arg.countExtra && this.refSub != PerfComponent5.Mode.REFAlt) {
         this.arrayDequeAlt.clear();
         if (arg.flagCore) {
            this.applyAlt(minecraftClient, arg);
            return true;
         }

         if (arg.flagExtra) {
            this.applyNext(minecraftClient, "attacked by mobs");
            return true;
         }
      }

      if (arg.flagExtra && fVal <= arg.countCore) {
         this.applyNext(minecraftClient, "health dropped to " + Math.round(fVal) + "/20");
         return true;
      } else if (clientPlayerEntity.isInLava() && this.refSub != PerfComponent5.Mode.REFAlt) {
         LOGGER.info("Fell into lava; teleporting away");
         HunterComponent.apply("Anchor Hunter", "Fell into lava  -  escaping with /" + arg.getTextAlt(), 16731482, new ItemStack(Items.RESPAWN_ANCHOR));
         this.applyCore(minecraftClient);
         this.blockPosMain = null;
         this.refCore = null;
         this.itemEntity = null;
         this.vec3dAlt = null;
         this.apply(PerfComponent5.Mode.REFAlt);
         return true;
      } else {
         return false;
      }
   }

   public boolean matches(MinecraftClient minecraftClient) {
      GameOptions gameOptions = minecraftClient.options;
      boolean flag2 = minecraftClient.isWindowFocused()
         && (
            matches(minecraftClient, gameOptions.forwardKey)
               || matches(minecraftClient, gameOptions.backKey)
               || matches(minecraftClient, gameOptions.leftKey)
               || matches(minecraftClient, gameOptions.rightKey)
               || matches(minecraftClient, gameOptions.jumpKey)
               || matches(minecraftClient, gameOptions.attackKey)
               || matches(minecraftClient, gameOptions.useKey)
         );
      if (flag2) {
         if (this.count_13 == 0) {
            this.applyCore(minecraftClient);
            this.refMain.update();
         }

         this.count_13 = 40;
      }

      if (this.count_13 <= 0) {
         return false;
      }

      if (--this.count_13 == 0) {
         this.refCore = null;
      }

      this.textAlt = "Manual";
      return true;
   }

   public void applyNext(MinecraftClient minecraftClient, ErrComponent2 arg) {
      PerfComponent.applyAlt(minecraftClient, this.refAlt);
      String str = PerfComponent.checkNext() ? "break, back in " + PerfComponent.formatText(arg.getLong()) : "done";
      this.applyNext(minecraftClient, "session over (" + this.count_11 + " anchors mined), " + str);
   }

   public void applyNext(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
      this.textAlt = "Out of lava";
      PerfComponent2 perfComponent2 = this.compute(minecraftClient, clientPlayerEntity, this.refAlt.refAlt);
      BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);
      BlockPos blockPos4 = null;
      double dVal = Double.MAX_VALUE;

      for (int num = -4; num <= 4; num++) {
         for (int num2 = -1; num2 <= 2; num2++) {
            for (int num3 = -4; num3 <= 4; num3++) {
               BlockPos blockPos5 = blockPos3.add(num, num2, num3);
               if (perfComponent2.matches_15(blockPos5.down()) && perfComponent2.matchesAux(blockPos5) && perfComponent2.matchesAux(blockPos5.up())) {
                  double dVal2 = blockPos5.getSquaredDistance(blockPos3);
                  if (dVal2 < dVal) {
                     dVal = dVal2;
                     blockPos4 = blockPos5;
                  }
               }
            }
         }
      }

      minecraftClient.options.jumpKey.setPressed(true);
      minecraftClient.options.sprintKey.setPressed(false);
      minecraftClient.options.sneakKey.setPressed(false);
      if (blockPos4 == null) {
         this.applyAux(minecraftClient);
         minecraftClient.options.jumpKey.setPressed(true);
      } else {
         this.refMain.computeFloat(clientPlayerEntity, Vec3d.ofCenter(blockPos4).add(0.0, 0.6, 0.0), 25.0F);
         this.apply(minecraftClient, clientPlayerEntity, blockPos4.getX() + 0.5, blockPos4.getZ() + 0.5, false, 0.1);
      }
   }

   public void applyAlt(MinecraftClient minecraftClient, ErrComponent2 arg) {
      HunterComponent.apply("Anchor Hunter", "Attacked by mobs  -  escaping with /" + arg.getTextAlt(), 16731482, new ItemStack(Items.RESPAWN_ANCHOR));
      this.applyCore(minecraftClient);
      this.blockPosMain = null;
      this.refCore = null;
      this.itemEntity = null;
      this.vec3dAlt = null;
      this.apply(PerfComponent5.Mode.REFAlt);
   }

   public boolean matchesNext(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
      int num = clientPlayerEntity.getAir();
      if (num < clientPlayerEntity.getMaxAir() / 3) {
         this.flagSub = true;
      } else if (num >= clientPlayerEntity.getMaxAir() - 10) {
         this.flagSub = false;
      }

      if (this.flagSub && clientPlayerEntity.isTouchingWater() && !clientPlayerEntity.isSubmergedInWater()) {
         this.textAlt = "Breathing";
         this.blockPosNext = null;
         this.applyAux(minecraftClient);
         minecraftClient.options.jumpKey.setPressed(true);
         return true;
      }

      if (!clientPlayerEntity.isSubmergedInWater()) {
         return false;
      }

      if (!this.flagSub && this.matchesAlt(minecraftClient)) {
         return false;
      }

      if (this.flagSub || !clientPlayerEntity.isOnGround() || this.refSub != PerfComponent5.Mode.REFSub && this.refSub != PerfComponent5.Mode.REFCore) {
         this.textAlt = "Swimming up";
         this.blockPosNext = null;
         minecraftClient.options.sneakKey.setPressed(false);
         minecraftClient.options.sprintKey.setPressed(false);
         minecraftClient.options.jumpKey.setPressed(true);
         PerfComponent2 perfComponent2 = this.compute(minecraftClient, clientPlayerEntity, this.refAlt.refAlt);
         BlockPos blockPos3 = BlockPos.ofFloored(clientPlayerEntity.getX(), clientPlayerEntity.getBoundingBox().maxY + 0.1, clientPlayerEntity.getZ());
         if (!perfComponent2.matchesAux(blockPos3) && !matches((BlockView)minecraftClient.world, blockPos3)) {
            double dVal = clientPlayerEntity.getAir() < clientPlayerEntity.getMaxAir() / 3 ? 200.0 : 20.0;
            if (perfComponent2.matches_10(blockPos3) || perfComponent2.computeDouble(blockPos3) >= 0.0 && perfComponent2.computeDouble(blockPos3) < dVal) {
               this.textAlt = "Clearing the surface";
               this.applyAux(minecraftClient);
               minecraftClient.options.jumpKey.setPressed(true);
               this.apply(clientPlayerEntity, minecraftClient.world.getBlockState(blockPos3));
               this.matches(minecraftClient, clientPlayerEntity, blockPos3);
               return true;
            }

            BlockPos blockPos4 = computeBlockPos(minecraftClient.world, perfComponent2, computeBlockPos(clientPlayerEntity));
            if (blockPos4 != null) {
               this.refMain.computeFloat(clientPlayerEntity, clientPlayerEntity.getYaw(), -15.0F, 12.0F);
               this.apply(minecraftClient, clientPlayerEntity, blockPos4.getX() + 0.5, blockPos4.getZ() + 0.5, false, 0.2);
               return true;
            }
         }

         this.refMain.computeFloat(clientPlayerEntity, clientPlayerEntity.getYaw(), -15.0F, 12.0F);
         if (this.refCore != null && this.count_37 + 1 < this.refCore.listAlt().size()) {
            BlockPos blockPos5 = this.refCore.listAlt().get(this.count_37 + 1).blockPosAlt();
            this.apply(minecraftClient, clientPlayerEntity, blockPos5.getX() + 0.5, blockPos5.getZ() + 0.5, false, 0.2);
         } else {
            minecraftClient.options.forwardKey.setPressed(false);
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean matches(BlockView blockView, BlockPos blockPos) {
      FluidState fluidState2 = blockView.getFluidState(blockPos);
      return fluidState2.isIn(FluidTags.WATER);
   }

   public static BlockPos computeBlockPos(ClientWorld clientWorld, PerfComponent2 arg, BlockPos blockPos) {
      BlockPos blockPos3 = null;
      double dVal = Double.MAX_VALUE;

      for (int num = -5; num <= 5; num++) {
         for (int num2 = -5; num2 <= 5; num2++) {
            BlockPos blockPos4 = blockPos.add(num, 0, num2);
            if (matches((BlockView)clientWorld, blockPos4)) {
               for (int num3 = 0; num3 < 10 && matches((BlockView)clientWorld, blockPos4); num3++) {
                  blockPos4 = blockPos4.up();
               }

               if (arg.matchesAux(blockPos4)) {
                  double dVal2 = num * num + num2 * num2;
                  if (dVal2 < dVal) {
                     dVal = dVal2;
                     blockPos3 = blockPos4;
                  }
               }
            }
         }
      }

      return blockPos3;
   }

   public boolean matches(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
      if (this.count_24 < 6 && clientPlayerEntity.isTouchingWater() && this.refAlt.refAlt.flagNext) {
         if (!this.flagMain && (this.blockPosMain == null || !PerfComponent2.matches(minecraftClient.world, this.blockPosMain))) {
            ClientWorld world2 = minecraftClient.world;
            BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);
            BlockPos blockPos4 = matches(world2, blockPos3) ? blockPos3 : (matches(world2, blockPos3.up()) ? blockPos3.up() : null);
            if (blockPos4 == null) {
               this.count_43 = 0;
               return false;
            }

            PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
            int num = -1;

            for (int num2 = 0; num2 < PlayerInventory.getHotbarSize() && num < 0; num2++) {
               if (this.matchesNext(playerInventory2.getStack(num2))) {
                  num = num2;
               }
            }

            if (num < 0) {
               return false;
            }

            ArrayList list2 = new ArrayList();

            for (BlockPos blockPos5 = blockPos4; blockPos5 != null && list2.size() < 10; blockPos5 = computeBlockPos(world2, blockPos5)) {
               list2.add(blockPos5);
            }

            if (matchesNext(world2, (BlockPos)list2.getLast())) {
               return false;
            }

            Vec3d vec = clientPlayerEntity.getEyePos();

            for (int num3 = list2.size() - 1; num3 >= 0; num3--) {
               BlockPos blockPos6 = (BlockPos)list2.get(num3);
               if (!clientPlayerEntity.getBoundingBox().intersects(new Box(blockPos6))
                  && !blockPos6.equals(this.blockPosMain)
                  && !this.matches(blockPos6)
                  && (this.blockPosMain == null || !matches(vec, Vec3d.ofCenter(this.blockPosMain), Vec3d.ofCenter(blockPos6)))) {
                  PerfComponent5.Entry2 entry2 = compute(world2, vec, blockPos6);
                  if (entry2 != null) {
                     if (++this.count_43 > 40) {
                        LOGGER.info("Could not plug the water at {}", blockPos6.toShortString());
                        this.count_24 = 6;
                        this.count_43 = 0;
                        return false;
                     }

                     this.textAlt = "Plugging water";
                     this.blockPosNext = null;
                     float fVal = this.refMain.computeFloat(clientPlayerEntity, entry2.vec3dAlt(), 16.0F);
                     if (fVal < 6.0F
                        && minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult
                        && blockHitResult.getType() == Type.BLOCK
                        && blockHitResult.getBlockPos().equals(entry2.blockPosAlt())
                        && blockHitResult.getSide() == entry2.directionAlt()) {
                        playerInventory2.setSelectedSlot(num);
                        if (minecraftClient.interactionManager.interactBlock(clientPlayerEntity, Hand.MAIN_HAND, blockHitResult).isAccepted()) {
                           GlComponent5.apply(clientPlayerEntity, Hand.MAIN_HAND);
                           this.count_24++;
                           this.count_43 = 0;
                           LOGGER.info("Plugged the water at {}", blockPos6.toShortString());
                        }
                     }

                     return true;
                  }
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean matchesNext(ClientWorld clientWorld, BlockPos blockPos) {
      if (!clientWorld.getFluidState(blockPos).isStill()) {
         return false;
      }

      int num = 0;

      for (Direction dir : Direction.values()) {
         if (clientWorld.getFluidState(blockPos.offset(dir)).isStill()) {
            num++;
         }
      }

      return num >= 2;
   }

   public static boolean matches(Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3) {
      if (vec3d3.distanceTo(vec3d2) < 2.5) {
         return true;
      }

      Vec3d vec = vec3d2.subtract(vec3d);
      double dVal = Math.clamp(vec3d3.subtract(vec3d).dotProduct(vec) / vec.lengthSquared(), 0.0, 1.0);
      return vec3d.add(vec.multiply(dVal)).distanceTo(vec3d3) < 1.2;
   }

   public static boolean matches(ClientWorld clientWorld, BlockPos blockPos) {
      FluidState fluidState2 = clientWorld.getFluidState(blockPos);
      return fluidState2.isIn(FluidTags.WATER) && !fluidState2.isStill();
   }

   public static BlockPos computeBlockPos(ClientWorld clientWorld, BlockPos blockPos) {
      FluidState fluidState2 = clientWorld.getFluidState(blockPos);
      if (fluidState2.isIn(FluidTags.WATER) && !fluidState2.isStill()) {
         if (matches(fluidState2) && matches((BlockView)clientWorld, blockPos.up())) {
            return blockPos.up();
         }

         BlockPos blockPos3 = null;
         int num = fluidState2.getLevel();

         for (Direction dir : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
            BlockPos blockPos4 = blockPos.offset(dir);
            FluidState fluidState3 = clientWorld.getFluidState(blockPos4);
            if (fluidState3.isIn(FluidTags.WATER) && fluidState3.getLevel() > num) {
               num = fluidState3.getLevel();
               blockPos3 = blockPos4;
            }
         }

         return blockPos3;
      } else {
         return null;
      }
   }

   public boolean matches(BlockPos blockPos) {
      if (this.refCore == null) {
         return false;
      }

      List list2 = this.refCore.listAlt();

      for (int num = this.count_37; num < list2.size(); num++) {
         BlockPos blockPos3 = ((PerfComponent2.Entry5)list2.get(num)).blockPosAlt();
         if (blockPos3.equals(blockPos) || blockPos3.up().equals(blockPos)) {
            return true;
         }
      }

      return false;
   }

   public static PerfComponent5.Entry2 compute(ClientWorld clientWorld, Vec3d vec3d, BlockPos blockPos) {
      PerfComponent5.Entry2 entry2 = null;
      double dVal = 19.360000000000003;

      for (Direction dir : Direction.values()) {
         BlockPos blockPos3 = blockPos.offset(dir);
         BlockState state = clientWorld.getBlockState(blockPos3);
         if (state.isFullCube(clientWorld, blockPos3)
            && !state.hasBlockEntity()
            && !state.isOf(Blocks.RESPAWN_ANCHOR)
            && state.createScreenHandlerFactory(clientWorld, blockPos3) == null) {
            Direction dir2 = dir.getOpposite();
            Vec3d vec = new Vec3d(dir2.getOffsetX(), dir2.getOffsetY(), dir2.getOffsetZ());
            Vec3d vec2 = Vec3d.ofCenter(blockPos3).add(vec.multiply(0.49));
            if (!(vec3d.subtract(vec2).dotProduct(vec) <= 0.0)) {
               double dVal2 = vec3d.squaredDistanceTo(vec2);
               if (!(dVal2 > dVal)) {
                  BlockHitResult blockHitResult = clientWorld.raycast(
                     new RaycastContext(vec3d, vec2.subtract(vec.multiply(0.02)), ShapeType.COLLIDER, FluidHandling.NONE, ShapeContext.absent())
                  );
                  if (blockHitResult.getType() == Type.BLOCK && blockHitResult.getBlockPos().equals(blockPos3) && blockHitResult.getSide() == dir2) {
                     entry2 = new PerfComponent5.Entry2(blockPos3, dir2, vec2);
                     dVal = dVal2;
                  }
               }
            }
         }
      }

      return entry2;
   }

   public boolean matchesAlt(MinecraftClient minecraftClient) {
      if ((this.refSub == PerfComponent5.Mode.REFSub || this.refSub == PerfComponent5.Mode.REFExtra) && this.blockPosMain != null) {
         return PerfComponent2.matches(minecraftClient.world, this.blockPosMain);
      } else {
         return this.refSub == PerfComponent5.Mode.REFMain && minecraftClient.player != null && matchesAlt(minecraftClient.player)
            ? this.computeBlockPos(minecraftClient, minecraftClient.player, 6.0) != null
            : this.refSub == PerfComponent5.Mode.REFCore && this.itemEntity != null && this.itemEntity.isTouchingWater();
      }
   }

   public static boolean matchesAlt(ClientPlayerEntity clientPlayerEntity) {
      return clientPlayerEntity.getAir() > clientPlayerEntity.getMaxAir() / 2;
   }

   public BlockPos computeBlockPos(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, double d) {
      BlockPos blockPos3 = null;
      double dVal = d * d;

      for (BlockPos blockPos4 : this.listAlt) {
         if (!blockPos4.equals(this.blockPosMain)
            && !this.setNext.contains(blockPos4)
            && minecraftClient.world.getBlockState(blockPos4).isOf(Blocks.RESPAWN_ANCHOR)
            && PerfComponent2.matches(minecraftClient.world, blockPos4)) {
            double dVal2 = blockPos4.getSquaredDistance(clientPlayerEntity.getEyePos());
            if (dVal2 < dVal) {
               dVal = dVal2;
               blockPos3 = blockPos4;
            }
         }
      }

      return blockPos3;
   }

   public boolean matchesNext(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      int num = clientPlayerEntity.getHungerManager().getFoodLevel();
      if (num <= arg.countAux && !clientPlayerEntity.getAbilities().invulnerable) {
         Predicate pred = itemStack -> PerfComponent4.matches((ItemStack)itemStack, this.refAlt.ref);
         if (!matches(clientPlayerEntity.getInventory(), pred)
            && !pred.test(clientPlayerEntity.getOffHandStack())
            && this.matches(minecraftClient, clientPlayerEntity, pred)) {
            this.applyCore(minecraftClient);
            return true;
         } else if (this.refNext.matches(minecraftClient)) {
            this.applyCore(minecraftClient);
            this.textAlt = "Eating";
            return true;
         } else if (num <= 6) {
            this.applyNext(minecraftClient, "out of food");
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void applySub(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      this.applyCore(minecraftClient);
      int num = this.count_8 > 0 ? this.count_8 : Math.max(20, arg.countAlt * 20);
      if (this.vec3dAlt != null && this.countAlt <= num) {
         this.textAlt = this.text != null ? this.text : "Teleporting";
         if (GuiComponent18.computeScreen(minecraftClient) instanceof HandledScreen handledScreen && arg.count >= 0 && !this.flag_8 && this.countAlt > 6) {
            ScreenHandler screenHandler2 = handledScreen.getScreenHandler();
            if (arg.count < screenHandler2.slots.size()) {
               apply(minecraftClient, screenHandler2.syncId, arg.count, 0, SlotActionType.PICKUP, clientPlayerEntity);
               this.flag_8 = true;
            }
         }

         if (clientPlayerEntity.getEntityWorld().getRegistryKey() != this.registryKey || clientPlayerEntity.getEntityPos().distanceTo(this.vec3dAlt) > 48.0) {
            if (GuiComponent18.computeScreen(minecraftClient) instanceof HandledScreen) {
               clientPlayerEntity.closeHandledScreen();
            }

            this.vec3dAlt = null;
            this.countAux = 0;
            this.count_9 = 0;
            this.text = null;
            this.count_8 = 0;
            this.count_12++;
            this.setNext.clear();
            this.list.clear();
            this.setAlt.clear();
            this.map.clear();
            this.completableFuture = null;
            this.blockPos = null;
            ATOMICINTEGER.incrementAndGet();
            this.listAlt = List.of();
            this.flag_9 = true;
            this.apply(PerfComponent5.Mode.REFNext);
         }
      } else if (++this.countAux > 10) {
         LOGGER.warn("Giving up after {} teleports: /{} never moved the player", this.countAux - 1, arg.getTextAlt());
         this.applyAlt(minecraftClient, "Gave up: /" + arg.getTextAlt() + " did not teleport");
      } else {
         this.apply(minecraftClient, arg, false);
      }
   }

   public void apply(MinecraftClient minecraftClient, ErrComponent2 arg, boolean bl) {
      ClientPlayerEntity player2 = minecraftClient.player;
      if (player2 != null && minecraftClient.getNetworkHandler() != null) {
         String str = arg.getTextAlt();
         this.vec3dAlt = player2.getEntityPos();
         this.registryKey = player2.getEntityWorld().getRegistryKey();
         this.flag_8 = false;
         this.countAlt = 0;
         this.count_8 = Math.max(20, arg.countAlt * 20);
         this.text = null;
         this.count_10 = this.count;
         this.textAlt = "RTP";
         this.refSub = PerfComponent5.Mode.REFAlt;

         try {
            minecraftClient.getNetworkHandler().sendChatCommand(str);
            LOGGER.info("Sent /{} to teleport{}", str, bl ? " (manual)" : "");
            HunterComponent.apply(
               "anchor-hunter-rtp", bl ? "Manual RTP" : "RTP", "/" + str + " sent  -  waiting for the teleport", 8049663, new ItemStack(Items.ENDER_PEARL)
            );
         } catch (RuntimeException err2) {
            LOGGER.warn("Could not send /{}", str, err2);
            HunterComponent.apply("Anchor Hunter", "Could not send /" + str, 16731482, new ItemStack(Items.RESPAWN_ANCHOR));
         }

         if (!this.flag && !this.matches(minecraftClient, str)) {
            this.flag = true;
            LOGGER.warn("The server does not offer /{} as a command; sending it anyway", str);
         }
      }
   }

   public boolean matches(MinecraftClient minecraftClient, String string) {
      if (minecraftClient.getNetworkHandler() == null) {
         return false;
      }

      String str = string.split(" ", 2)[0];
      return minecraftClient.getNetworkHandler().getCommandDispatcher().getRoot().getChild(str) != null;
   }

   public void apply(String string) {
      if (string != null && this.refSub == PerfComponent5.Mode.REFAlt) {
         String str = string.toLowerCase(Locale.ROOT);
         if (!str.contains("couldn't find a location")
            && !str.contains("could not find a location")
            && !str.contains("couldn't find a spot")
            && !str.contains("could not find a spot")
            && !str.contains("no location found")
            && !str.contains("no suitable location")
            && !str.contains("try again later")) {
            Matcher matcher2 = PATTERN.matcher(str.replace(',', '.'));
            if (matcher2.find()) {
               double dVal;
               try {
                  dVal = Double.parseDouble(matcher2.group(1));
               } catch (NumberFormatException numberFormatException) {
                  dVal = 2.0;
               }

               this.count_8 = Math.max(10, this.countAlt + (int)Math.ceil(dVal * 20.0) + 10);
               this.text = "Command cooldown";
               HunterComponent.apply("anchor-hunter-rtp", "Command cooldown", "Waiting " + dVal + "s before retrying", 16761963, new ItemStack(Items.CLOCK));
            } else if (str.contains("wait a moment") || str.contains("please wait")) {
               this.count_8 = Math.max(10, this.countAlt + 60);
               this.text = "Command cooldown";
            }
         } else {
            this.count_9++;
            if (this.count_9 >= 10) {
               LOGGER.warn("RTP was refused {} times; stopping", this.count_9);
               this.applyAlt(MinecraftClient.getInstance(), "RTP unavailable (no location found)");
            } else {
               this.count_8 = Math.max(20, this.countAlt + 80 + this.random.nextInt(40));
               this.text = "No location - retrying " + this.count_9 + "/10";
               HunterComponent.apply(
                  "anchor-hunter-rtp", "RTP refused", "No location found - retrying (" + this.count_9 + "/10)", 16743034, new ItemStack(Items.ENDER_PEARL)
               );
            }
         }
      }
   }

   public void applyNext(MinecraftClient minecraftClient) {
      if (this.refSub != PerfComponent5.Mode.REF) {
         ClientPlayerEntity player2 = minecraftClient.player;
         if (player2 != null && minecraftClient.getNetworkHandler() != null && this.count - this.count_10 >= 20) {
            this.applyCore(minecraftClient);
            this.blockPosMain = null;
            this.refCore = null;
            this.completableFuture = null;
            this.blockPos = null;
            ATOMICINTEGER.incrementAndGet();
            this.setNext.clear();
            this.list.clear();
            this.setAlt.clear();
            this.map.clear();
            this.listAlt = List.of();
            this.countAux = 0;
            this.vec3dAlt = null;
            this.flag_8 = false;
            this.flag_9 = true;
            this.apply(PerfComponent5.Mode.REFAlt);
            this.apply(minecraftClient, this.refAlt.refAlt, true);
         }
      }
   }

   public void applyAlt(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
      this.applyCore(minecraftClient);
      this.textAlt = "Landing";
      if (this.countAlt >= 50 && (clientPlayerEntity.isOnGround() || clientPlayerEntity.isTouchingWater())) {
         this.countMain = 80;
         this.countNext = 0;
         this.apply(PerfComponent5.Mode.REFMain);
      }
   }

   public void applyAlt(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      this.applyCore(minecraftClient);
      this.textAlt = "Scanning";
      if (matches(clientPlayerEntity)) {
         if (arg.flag_10 && computeInt(clientPlayerEntity.getInventory(), Items.RESPAWN_ANCHOR) > 0 && this.count_33 < 3) {
            this.applyAlt(clientPlayerEntity);
         } else {
            this.apply(minecraftClient, arg);
         }
      } else if (!this.matches(minecraftClient, clientPlayerEntity, arg)) {
         if (--this.countNext <= 0) {
            this.apply(minecraftClient.world, clientPlayerEntity, arg);
            this.countNext = 10;
         }

         BlockPos blockPos3 = this.computeBlockPos(minecraftClient.world, clientPlayerEntity, arg, (BlockPos)null);
         PerfComponent5.Mode2 mode2 = blockPos3 == null ? PerfComponent5.Mode2.REFNext : this.compute(minecraftClient, clientPlayerEntity, blockPos3, arg);
         if (mode2 == PerfComponent5.Mode2.REFAlt) {
            this.textAlt = "Planning";
            if (++this.count_25 > 240) {
               LOGGER.warn("Planning to {} is taking too long; dropping it", blockPos3);
               this.count_25 = 0;
               if (blockPos3 != null) {
                  this.setNext.add(blockPos3);
               }

               this.completableFuture = null;
               this.blockPos = null;
               ATOMICINTEGER.incrementAndGet();
            }
         } else if (mode2 == PerfComponent5.Mode2.REF) {
            this.count_25 = 0;
            this.set.clear();
            this.count_22 = 0;
            this.count_24 = 0;
            LOGGER.info(
               "Going for the anchor at {} ({} steps{})",
               new Object[]{blockPos3.toShortString(), this.refCore.listAlt().size(), this.refCore.flagAlt() ? "" : ", partial"}
            );
            this.blockPosMain = blockPos3;
            this.countCore = 0;
            if (this.flag_9) {
               this.flag_9 = false;
               HunterComponent.apply(
                  "anchor-hunter",
                  "Anchors found",
                  this.listAlt.size() + " here  -  nearest worth it " + Math.round(Math.sqrt(blockPos3.getSquaredDistance(clientPlayerEntity.getEntityPos()))) + "m",
                  16731482,
                  new ItemStack(Items.RESPAWN_ANCHOR)
               );
            }

            this.apply(PerfComponent5.Mode.REFSub);
         } else if (this.countAlt > this.countMain) {
            Logger logger = LOGGER;
            Integer numObj = this.listAlt.size();
            Stream stream2 = this.listAlt.stream();
            Set set2 = this.setNext;
            logger.info("Teleporting: nothing worth it here ({} anchors seen, {} skipped)", numObj, stream2.filter(set2::contains).count());
            HunterComponent.apply("anchor-hunter-rtp", "Nothing here", "Leaving with /" + arg.getTextAlt(), 8049663, new ItemStack(Items.ENDER_PEARL));
            this.vec3dAlt = null;
            this.blockPosMain = null;
            this.refCore = null;
            this.countAux = 0;
            this.apply(PerfComponent5.Mode.REFAlt);
         }
      }
   }

   public void applyExtra(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      ClientWorld world2 = minecraftClient.world;
      if (!world2.getBlockState(this.blockPosMain).isOf(Blocks.RESPAWN_ANCHOR)) {
         this.blockPosMain = null;
         this.update();
      } else {
         if (this.countAlt % 40 == 0 && clientPlayerEntity.isOnGround() && this.completableFuture == null) {
            this.apply(world2, clientPlayerEntity, arg);
            BlockPos blockPos3 = this.computeBlockPos(world2, clientPlayerEntity, arg, this.blockPosMain);
            if (blockPos3 != null && !blockPos3.equals(this.blockPosMain)) {
               this.apply(minecraftClient, clientPlayerEntity, blockPos3, arg);
            }
         }

         if (this.completableFuture != null && this.blockPos != null && !this.blockPos.equals(this.blockPosMain) && this.completableFuture.isDone()) {
            BlockPos blockPos4 = this.blockPos;
            if (this.compute(minecraftClient, clientPlayerEntity, blockPos4, arg) == PerfComponent5.Mode2.REF) {
               this.blockPosMain = blockPos4;
               this.countCore = 0;
               this.count_22 = 0;
               this.count_24 = 0;
               this.set.clear();
            }
         }

         PerfComponent2 perfComponent2 = this.compute(minecraftClient, clientPlayerEntity, arg);
         boolean flag2 = perfComponent2.matches(computeBlockPos(clientPlayerEntity), new PerfComponent2.Entry2(this.blockPosMain, true), this.flagMain)
            || PerfComponent2.computeVec3d(world2, clientPlayerEntity.getEyePos(), this.blockPosMain, 4.0) != null;
         boolean flag3 = clientPlayerEntity.isOnGround()
               && !clientPlayerEntity.isSubmergedInWater()
               && perfComponent2.matches_15(computeBlockPos(clientPlayerEntity).down())
            || clientPlayerEntity.isTouchingWater() && PerfComponent2.matches(world2, this.blockPosMain);
         if (flag2 && flag3) {
            this.applyAux(minecraftClient);
            this.count_16 = computeInt(clientPlayerEntity.getInventory(), Items.RESPAWN_ANCHOR);
            this.vec3d = clientPlayerEntity.getEntityPos();
            this.count_23 = 0;
            this.apply(PerfComponent5.Mode.REFExtra);
         } else {
            double dVal = Math.sqrt(this.blockPosMain.getSquaredDistance(clientPlayerEntity.getEntityPos()));
            if (dVal < this.valueAlt - 1.0) {
               this.valueAlt = dVal;
               this.count_19 = 0;
            } else if (++this.count_19 > 200) {
               this.apply(minecraftClient, "no closer in 10 seconds");
               return;
            }

            boolean flag4 = clientPlayerEntity.isOnGround() || clientPlayerEntity.isTouchingWater() || clientPlayerEntity.isClimbing();
            if (this.refCore == null) {
               this.applyAux(minecraftClient);
               if (!flag4) {
                  return;
               }

               PerfComponent5.Mode2 mode2 = this.compute(minecraftClient, clientPlayerEntity, this.blockPosMain, arg);
               if (mode2 == PerfComponent5.Mode2.REFNext) {
                  this.apply(minecraftClient, "no way there from " + computeBlockPos(clientPlayerEntity).toShortString());
                  return;
               }

               if (mode2 == PerfComponent5.Mode2.REFAlt) {
                  this.textAlt = "Planning";
                  this.count_19 = Math.max(0, this.count_19 - 1);
                  return;
               }
            }

            if (this.count_22 > 0 && this.matches(minecraftClient, clientPlayerEntity)) {
               this.count_19 = 0;
            } else {
               double dVal2 = Math.sqrt(this.blockPosMain.getSquaredDistance(clientPlayerEntity.getEntityPos()));
               this.textAlt = "Walking " + Math.round(dVal2) + "m";
               this.flagNext = false;
               PerfComponent5.Mode3 mode3 = this.compute(minecraftClient, clientPlayerEntity, perfComponent2, Vec3d.ofCenter(this.blockPosMain));
               if (this.flagNext) {
                  this.count_19 = 0;
               }

               switch (mode3) {
                  case REF:
                  default:
                     break;
                  case REFAlt:
                  case REFNext:
                     this.refCore = null;
                     if (flag4 && ++this.countCore > 6) {
                        this.apply(minecraftClient, "lost the way " + this.countCore + " times");
                     }
               }
            }
         }
      }
   }

   public void apply(MinecraftClient minecraftClient, String string) {
      LOGGER.info("Skipping anchor at {}: {}", this.blockPosMain.toShortString(), string);
      this.setNext.add(this.blockPosMain);
      this.blockPosMain = null;
      this.refCore = null;
      this.applyAux(minecraftClient);
      this.countMain = 20;
      this.apply(PerfComponent5.Mode.REFMain);
   }

   public void apply(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      this.applyAux(minecraftClient);
      minecraftClient.options
         .jumpKey
         .setPressed(
            clientPlayerEntity.isTouchingWater()
               && !clientPlayerEntity.isSubmergedInWater()
               && !this.compute(minecraftClient, clientPlayerEntity, arg).matches_15(computeBlockPos(clientPlayerEntity).down())
         );
      minecraftClient.options.sneakKey.setPressed(clientPlayerEntity.isSubmergedInWater() && !clientPlayerEntity.isOnGround() && !this.flagSub);
      BlockState state = minecraftClient.world.getBlockState(this.blockPosMain);
      if (!state.isOf(Blocks.RESPAWN_ANCHOR)) {
         this.count_11++;
         LOGGER.info("Mined the anchor at {}", this.blockPosMain.toShortString());
         minecraftClient.interactionManager.cancelBlockBreaking();
         HunterComponent.apply("anchor-hunter", "Anchor mined", this.count_11 + " so far", 16731482, new ItemStack(Items.RESPAWN_ANCHOR));
         this.setNext.add(this.blockPosMain);
         BlockPos blockPos3 = clientPlayerEntity.isTouchingWater() && matchesAlt(clientPlayerEntity)
            ? this.computeBlockPos(minecraftClient, clientPlayerEntity, 5.4)
            : null;
         if (blockPos3 != null && PerfComponent2.computeVec3d(minecraftClient.world, clientPlayerEntity.getEyePos(), blockPos3, 4.4) != null) {
            LOGGER.info("Mining the anchor at {} too before picking up", blockPos3.toShortString());
            this.list.add(this.blockPosMain);
            this.blockPosMain = blockPos3;
            this.flagMain = true;
            this.vec3d = clientPlayerEntity.getEntityPos();
            this.count_23 = 0;
            this.refCore = null;
            this.apply(PerfComponent5.Mode.REFExtra);
         } else {
            this.list.add(this.blockPosMain);
            this.apply(minecraftClient, clientPlayerEntity);
         }
      } else {
         boolean flag2 = PerfComponent2.computeVec3d(minecraftClient.world, clientPlayerEntity.getEyePos(), this.blockPosMain, 4.4) != null
            || this.compute(minecraftClient, clientPlayerEntity, arg)
               .matches(computeBlockPos(clientPlayerEntity), new PerfComponent2.Entry2(this.blockPosMain, true), this.flagMain);
         if (!flag2) {
            minecraftClient.interactionManager.cancelBlockBreaking();
            if (this.vec3d != null
               && clientPlayerEntity.isTouchingWater()
               && this.count_23++ < 60
               && Math.hypot(this.vec3d.x - clientPlayerEntity.getX(), this.vec3d.z - clientPlayerEntity.getZ()) < 4.0) {
               this.textAlt = "Holding position";
               this.apply(minecraftClient, clientPlayerEntity, this.vec3d.x, this.vec3d.z, false, 0.08);
            } else if (clientPlayerEntity.isTouchingWater() && ++this.count_22 > 4) {
               this.apply(minecraftClient, "moving water keeps pushing us away");
            } else {
               this.refCore = null;
               this.apply(PerfComponent5.Mode.REFSub);
            }
         } else {
            this.count_23 = 0;
            if (this.vec3d != null) {
               double dVal = Math.hypot(this.vec3d.x - clientPlayerEntity.getX(), this.vec3d.z - clientPlayerEntity.getZ());
               if (dVal > (clientPlayerEntity.isTouchingWater() ? 0.15 : 0.4)) {
                  this.apply(minecraftClient, clientPlayerEntity, this.vec3d.x, this.vec3d.z, false, 0.08);
               }
            }

            if (this.matches(minecraftClient, clientPlayerEntity)) {
               minecraftClient.interactionManager.cancelBlockBreaking();
            } else if (this.countAlt > 1200) {
               minecraftClient.interactionManager.cancelBlockBreaking();
               this.apply(minecraftClient, "mining took too long");
            } else {
               PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
               int num = this.computeInt(playerInventory2, state, true);
               if (num < 0) {
                  Predicate pred = itemStack -> ((ItemStack)itemStack).isSuitableFor(state) && !this.matches((ItemStack)itemStack);
                  if (!this.matches(minecraftClient, clientPlayerEntity, pred)) {
                     this.applyAlt(minecraftClient, "No usable diamond or netherite pickaxe left");
                  }
               } else {
                  playerInventory2.setSelectedSlot(num);
                  this.textAlt = "Mining";
                  if (this.countAlt % 100 == 0 && this.countAlt > 0) {
                     Logger logger = LOGGER;
                     Object[] objArr = new Object[]{
                        this.blockPosMain.toShortString(),
                        computeBlockPos(clientPlayerEntity).toShortString(),
                        Math.round(clientPlayerEntity.getYaw()),
                        Math.round(clientPlayerEntity.getPitch()),
                        null
                     };
                     Object obj;
                     if (minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult) {
                        obj = blockHitResult.getBlockPos().toShortString() + " " + blockHitResult.getType();
                     } else {
                        obj = minecraftClient.crosshairTarget;
                     }

                     objArr[4] = obj;
                     logger.info("Still mining {} from {} (yaw {}, pitch {}), crosshair on {}", objArr);
                  }

                  if (this.matches(minecraftClient, clientPlayerEntity, this.blockPosMain)) {
                     this.amount = Math.min(
                        1.0F, Math.max(0.0F, this.amount) + state.calcBlockBreakingDelta(clientPlayerEntity, minecraftClient.world, this.blockPosMain)
                     );
                  }
               }
            }
         }
      }
   }

   public void applyMain(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      this.textAlt = "Picking up";
      if (computeInt(clientPlayerEntity.getInventory(), Items.RESPAWN_ANCHOR) > this.count_16) {
         this.apply(minecraftClient);
      } else {
         if (this.itemEntity != null) {
            double dVal = this.itemEntity.getEntityPos().distanceTo(clientPlayerEntity.getEntityPos());
            int num = this.refCore == null ? -1 : this.count_37;
            if (!(dVal < this.value - 0.5) && num <= this.count_27) {
               this.count_26++;
            } else {
               this.value = Math.min(this.value, dVal);
               this.count_26 = 0;
            }

            this.count_27 = this.refCore == null ? -1 : Math.max(num, this.count_27);
         }

         if (this.count_26 <= 300 && this.countAlt <= 1200) {
            if (this.itemEntity != null && this.countAlt % 40 == 0) {
               LOGGER.info(
                  "Drop at {} ({}), feet at {}, {}",
                  new Object[]{
                     String.format(Locale.ROOT, "%.1f %.1f %.1f", this.itemEntity.getX(), this.itemEntity.getY(), this.itemEntity.getZ()),
                     this.itemEntity.isTouchingWater() ? "in water" : (this.itemEntity.isOnGround() ? "on ground" : "falling"),
                     computeBlockPos(clientPlayerEntity).toShortString(),
                     this.flagCore ? "planned way only" : (this.refCore != null ? "following a way" : "walking straight")
                  }
               );
            }

            if (this.itemEntity == null || this.itemEntity.isRemoved()) {
               this.itemEntity = this.computeItemEntity(minecraftClient, clientPlayerEntity);
               this.refCore = null;
               this.blockPosExtra = null;
               if (this.itemEntity == null) {
                  this.applyAux(minecraftClient);
                  if (this.countAlt > 25) {
                     this.apply(minecraftClient);
                  }

                  return;
               }
            }

            Vec3d vec = this.itemEntity.getEntityPos();
            if (vec.y < clientPlayerEntity.getY() - 20.0) {
               LOGGER.info("Leaving the drop: it fell to y {}", Math.round(vec.y));
               this.apply(minecraftClient);
            } else {
               Vec3d vec2 = vec.add(0.0, 0.2, 0.0);
               if (this.countAlt < 5) {
                  this.refMain.computeFloat(clientPlayerEntity, vec2, 12.0F);
                  this.applyAux(minecraftClient);
               } else if (clientPlayerEntity.getBoundingBox().expand(1.0, 0.5, 1.0).intersects(this.itemEntity.getBoundingBox()) && ++this.count_14 < 12) {
                  this.refMain.computeFloat(clientPlayerEntity, vec2, 12.0F);
                  this.applyAux(minecraftClient);
               } else if (!this.itemEntity.isOnGround() && !this.itemEntity.isTouchingWater()) {
                  this.refMain.computeFloat(clientPlayerEntity, vec2, 12.0F);
                  this.applyAux(minecraftClient);
               } else {
                  BlockPos blockPos3 = BlockPos.ofFloored(vec.x, vec.y + 0.1, vec.z);
                  BlockPos blockPos4 = computeBlockPos(clientPlayerEntity);
                  double dVal2 = vec.x - clientPlayerEntity.getX();
                  double dVal3 = vec.z - clientPlayerEntity.getZ();
                  double dVal4 = Math.sqrt(dVal2 * dVal2 + dVal3 * dVal3);
                  PerfComponent2 perfComponent2 = this.compute(minecraftClient, clientPlayerEntity, arg);
                  minecraftClient.options.jumpKey.setPressed(false);
                  double dVal5 = vec.y - clientPlayerEntity.getY();
                  BlockPos blockPos5 = dVal4 < 5.0
                        && Math.abs(dVal5) < 2.5
                        && (this.itemEntity.isTouchingWater() || clientPlayerEntity.isTouchingWater())
                        && this.count_28 < 160
                     ? computeBlockPos(perfComponent2, clientPlayerEntity, blockPos3)
                     : null;
                  if (blockPos5 == null || !(dVal4 < 1.2) && !matches(perfComponent2, clientPlayerEntity, Vec3d.ofBottomCenter(blockPos5))) {
                     if (!this.flagAlt) {
                        minecraftClient.options.sneakKey.setPressed(false);
                        if (!this.flagCore && blockPos3.getY() < blockPos4.getY() && dVal4 < 1.6 && perfComponent2.matchesAux(blockPos3) && perfComponent2.matchesAux(blockPos3.up())) {
                           this.apply(minecraftClient, clientPlayerEntity, perfComponent2, blockPos3.getX() + 0.5, blockPos3.getZ() + 0.5, 0.08);
                        } else if (!this.flagCore
                           && Math.abs(vec.y - clientPlayerEntity.getY()) < 0.6
                           && dVal4 < 5.0
                           && matchesAlt(perfComponent2, clientPlayerEntity, vec)) {
                           this.apply(minecraftClient, clientPlayerEntity, perfComponent2, vec.x, vec.z, 0.05);
                        } else if (this.flagAux && blockPos3.equals(this.blockPosExtra)) {
                           this.apply(minecraftClient, clientPlayerEntity, perfComponent2, vec.x, vec.z, 0.05);
                           if (this.flagCore) {
                              this.flagAux = false;
                           }
                        } else {
                           if (this.refCore == null || !blockPos3.equals(this.blockPosExtra)) {
                              if (!clientPlayerEntity.isOnGround() && !clientPlayerEntity.isTouchingWater()) {
                                 this.applyAux(minecraftClient);
                                 return;
                              }

                              boolean flag2 = this.completableFutureAlt != null && blockPos3.equals(this.blockPosAlt);
                              PerfComponent2.Entry mapEntry = !flag2 && ++this.count_17 <= 12
                                 ? perfComponent2.compute(
                                    computeBlockPos(perfComponent2, clientPlayerEntity, this.itemEntity.isTouchingWater()), new PerfComponent2.Entry2(blockPos3, false)
                                 )
                                 : null;
                              if (mapEntry == null) {
                                 PerfComponent5.Mode2 mode2 = !flag2 && this.count_17 > 12
                                    ? PerfComponent5.Mode2.REFNext
                                    : this.compute(minecraftClient, clientPlayerEntity, blockPos3, this.itemEntity.isTouchingWater());
                                 if (mode2 == PerfComponent5.Mode2.REFAlt) {
                                    this.textAlt = "Planning";
                                    this.refMain.computeFloat(clientPlayerEntity, vec2, 12.0F);
                                    this.applyAux(minecraftClient);
                                    return;
                                 }

                                 if (mode2 == PerfComponent5.Mode2.REFNext
                                    && this.itemEntity.isTouchingWater()
                                    && clientPlayerEntity.distanceTo(this.itemEntity) < 12.0F) {
                                    LOGGER.info("No way planned to the drop at {} in the water; swimming straight for it", blockPos3.toShortString());
                                    this.flagAlt = true;
                                    return;
                                 }

                                 if (mode2 == PerfComponent5.Mode2.REFNext) {
                                    LOGGER.info("Leaving the drop at {}: no way to it", blockPos3.toShortString());
                                    this.apply(minecraftClient);
                                    return;
                                 }

                                 mapEntry = this.refCore;
                              }

                              this.apply(mapEntry);
                              this.blockPosExtra = blockPos3;
                              this.flagAux = false;
                           }

                           this.valueNext = Double.MAX_VALUE;
                           this.count_18 = 0;
                           PerfComponent5.Mode3 mode3 = this.compute(minecraftClient, clientPlayerEntity, perfComponent2, vec);
                           if (mode3 == PerfComponent5.Mode3.REFAlt) {
                              this.flagAux = true;
                              this.refCore = null;
                              this.apply(minecraftClient, clientPlayerEntity, perfComponent2, vec.x, vec.z, 0.05);
                           } else if (mode3 == PerfComponent5.Mode3.REFNext) {
                              this.refCore = null;
                           }
                        }
                     } else if (++this.count_29 > 200) {
                        LOGGER.info("Leaving the drop at {}: could not swim to it", blockPos3.toShortString());
                        this.apply(minecraftClient);
                     } else {
                        this.textAlt = "Swimming to the drop";
                        this.refMain.computeFloat(clientPlayerEntity, vec2, 12.0F);
                        this.apply(minecraftClient, clientPlayerEntity, vec.x, vec.z, false, 0.02);
                        minecraftClient.options
                           .jumpKey
                           .setPressed(
                              clientPlayerEntity.isTouchingWater() && (dVal5 > 0.3 || clientPlayerEntity.horizontalCollision)
                                 || clientPlayerEntity.horizontalCollision && clientPlayerEntity.isOnGround()
                           );
                        minecraftClient.options.sneakKey.setPressed(clientPlayerEntity.isTouchingWater() && dVal5 < -0.6);
                     }
                  } else {
                     this.count_28++;
                     this.refMain.computeFloat(clientPlayerEntity, vec2, 12.0F);
                     double dVal6 = blockPos5.getX() + 0.5;
                     double dVal7 = blockPos5.getZ() + 0.5;
                     if (!blockPos5.equals(blockPos3) && !(Math.hypot(dVal6 - clientPlayerEntity.getX(), dVal7 - clientPlayerEntity.getZ()) < 0.2)) {
                        this.apply(minecraftClient, clientPlayerEntity, dVal6, dVal7, false, 0.05);
                     } else {
                        this.apply(minecraftClient, clientPlayerEntity, vec.x, vec.z, false, 0.02);
                     }

                     minecraftClient.options.jumpKey.setPressed(clientPlayerEntity.isTouchingWater() && dVal5 > 0.3);
                     minecraftClient.options.sneakKey.setPressed(clientPlayerEntity.isTouchingWater() && dVal5 < -0.4);
                  }
               }
            }
         } else {
            LOGGER.info(
               "Gave up on the drop{} after {}s", this.itemEntity == null ? "" : " at " + this.itemEntity.getBlockPos().toShortString(), this.countAlt / 20
            );
            this.apply(minecraftClient);
         }
      }
   }

   public void apply(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, PerfComponent2 arg, double d, double e, double f) {
      if (this.itemEntity != null) {
         this.refMain.computeFloat(clientPlayerEntity, this.itemEntity.getEntityPos().add(0.0, 0.2, 0.0), 12.0F);
      }

      this.apply(minecraftClient, clientPlayerEntity, d, e, false, f);
      minecraftClient.options.jumpKey.setPressed(false);
      double dVal = Math.hypot(d - clientPlayerEntity.getX(), e - clientPlayerEntity.getZ());
      if (dVal < this.valueNext - 0.03) {
         this.valueNext = dVal;
         this.count_18 = 0;
      } else {
         this.count_18++;
      }

      boolean flag2 = dVal > f && (this.count_18 > 12 || clientPlayerEntity.horizontalCollision && this.count_18 > 3);
      if (flag2) {
         Direction dir = Direction.getFacing(d - clientPlayerEntity.getX(), 0.0, e - clientPlayerEntity.getZ());
         BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);
         BlockPos blockPos4 = blockPos3.offset(dir);
         BlockPos blockPos5 = blockPos4.up();
         boolean flag3 = !arg.matchesAux(blockPos4);
         boolean flag4 = !arg.matchesAux(blockPos5);
         if (flag3 && !flag4 && arg.matchesAux(blockPos5.up()) && arg.matchesAux(blockPos3.up(2))) {
            minecraftClient.options.jumpKey.setPressed(clientPlayerEntity.isOnGround());
            if (clientPlayerEntity.isOnGround()) {
               this.count_18 = 0;
            }
         } else {
            BlockPos blockPos6 = flag4 && arg.matchesExtra(blockPos5) ? blockPos5 : (!flag4 && flag3 && arg.matchesExtra(blockPos4) ? blockPos4 : null);
            if (blockPos6 == null) {
               LOGGER.info("Blocked on the way to the drop at {}; planning a way around", blockPos3.offset(dir).toShortString());
               this.flagCore = true;
               this.refCore = null;
               this.applyAux(minecraftClient);
            } else {
               this.applyAux(minecraftClient);
               this.apply(clientPlayerEntity, minecraftClient.world.getBlockState(blockPos6));
               if (!this.matches(minecraftClient, clientPlayerEntity, blockPos6) && !minecraftClient.interactionManager.isBreakingBlock()) {
                  if (++this.count_41 > 40) {
                     Logger logger = LOGGER;
                     String str = blockPos6.toShortString();
                     String str2;
                     if (minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult) {
                        str2 = blockHitResult.getBlockPos().toShortString();
                     } else {
                        str2 = "nothing";
                     }

                     logger.info("Cannot get at {} by the drop (crosshair on {}); planning a way", str, str2);
                     this.count_41 = 0;
                     this.flagCore = true;
                     this.refCore = null;
                     return;
                  }
               } else {
                  this.count_41 = 0;
               }

               this.count_18 = 0;
            }
         }
      }
   }

   public ItemEntity computeItemEntity(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
      Vec3d vec = this.blockPosSub != null ? Vec3d.ofCenter(this.blockPosSub) : clientPlayerEntity.getEntityPos();
      ItemEntity itemEntity2 = null;

      for (ItemEntity itemEntity3 : minecraftClient.world
         .getEntitiesByClass(
            ItemEntity.class,
            new Box(vec, vec).expand(10.0, 8.0, 10.0).stretch(0.0, 14.0, 0.0),
            itemEntity -> itemEntity.getStack().isOf(Items.RESPAWN_ANCHOR)
         )) {
         if (itemEntity2 == null || itemEntity3.squaredDistanceTo(vec) < itemEntity2.squaredDistanceTo(vec)) {
            itemEntity2 = itemEntity3;
         }
      }

      return itemEntity2;
   }

   public static BlockPos computeBlockPos(PerfComponent2 arg, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
      if (arg.matchesAux(blockPos) && arg.matchesAux(blockPos.up())) {
         return blockPos;
      }

      BlockPos blockPos3 = null;
      double dVal = Double.MAX_VALUE;

      for (Direction dir : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
         BlockPos blockPos4 = blockPos.offset(dir);
         if (arg.matchesAux(blockPos4) && arg.matchesAux(blockPos4.up())) {
            double dVal2 = clientPlayerEntity.getEntityPos().squaredDistanceTo(Vec3d.ofBottomCenter(blockPos4));
            if (dVal2 < dVal) {
               dVal = dVal2;
               blockPos3 = blockPos4;
            }
         }
      }

      return blockPos3;
   }

   public static boolean matches(PerfComponent2 arg, ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      Vec3d vec = clientPlayerEntity.getEntityPos();
      double dVal = Math.hypot(vec3d.x - vec.x, vec3d.z - vec.z);

      for (double dVal2 = 0.3; dVal2 < dVal - 0.3; dVal2 += 0.3) {
         double dVal3 = dVal2 / dVal;
         BlockPos blockPos3 = BlockPos.ofFloored(vec.x + (vec3d.x - vec.x) * dVal3, vec.y + (vec3d.y - vec.y) * dVal3 + 0.2, vec.z + (vec3d.z - vec.z) * dVal3);
         if (!arg.matchesAux(blockPos3) || dVal - dVal2 > 1.2 && !arg.matchesAux(blockPos3.up())) {
            return false;
         }
      }

      return true;
   }

   public static boolean matchesAlt(PerfComponent2 arg, ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
      Vec3d vec = clientPlayerEntity.getEntityPos();
      double dVal = Math.sqrt((vec3d.x - vec.x) * (vec3d.x - vec.x) + (vec3d.z - vec.z) * (vec3d.z - vec.z));
      int num = computeBlockPos(clientPlayerEntity).getY();

      for (double dVal2 = 0.0; dVal2 <= dVal; dVal2 += 0.3) {
         double dVal3 = dVal == 0.0 ? 0.0 : dVal2 / dVal;
         BlockPos blockPos3 = BlockPos.ofFloored(vec.x + (vec3d.x - vec.x) * dVal3, num, vec.z + (vec3d.z - vec.z) * dVal3);
         if (!arg.matchesAux(blockPos3) || !arg.matchesAux(blockPos3.up()) || !arg.matches_15(blockPos3.down())) {
            return false;
         }
      }

      return true;
   }

   public void applyAlt(BlockPos blockPos) {
      ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
      if (this.refSub != PerfComponent5.Mode.REF && player2 != null) {
         this.blockPosSub = blockPos;
         this.blockPosMain = null;
         this.itemEntity = null;
         this.blockPosExtra = null;
         this.refCore = null;
         this.count_16 = computeInt(player2.getInventory(), Items.RESPAWN_ANCHOR);
         this.apply(PerfComponent5.Mode.REFCore);
      }
   }

   public void apply(MinecraftClient minecraftClient) {
      this.itemEntity = null;
      this.blockPosMain = null;
      this.applyAux(minecraftClient);
      if (!this.list.isEmpty() && minecraftClient.player != null) {
         this.apply(minecraftClient, minecraftClient.player);
      } else {
         this.update();
      }
   }

   public void apply(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
      this.blockPosSub = this.list.removeFirst();
      this.count_16 = computeInt(clientPlayerEntity.getInventory(), Items.RESPAWN_ANCHOR);
      this.itemEntity = null;
      this.blockPosExtra = null;
      this.refCore = null;
      this.apply(PerfComponent5.Mode.REFCore);
   }

   public void update() {
      this.countNext = 0;
      this.countMain = 20;
      this.refCore = null;
      this.apply(PerfComponent5.Mode.REFMain);
   }

   public boolean matches(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      if (arg.flagNext && !arg.list.isEmpty()) {
         PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
         int num = this.computeInt(playerInventory2);
         if (num >= 16) {
            return false;
         }

         if (computeInt(playerInventory2, this::matchesNext) > num && this.matchesAlt(minecraftClient, clientPlayerEntity)) {
            return true;
         }

         if (arg.flag_11 && !this.refExtra.check() && System.currentTimeMillis() >= this.longVal && playerInventory2.getEmptySlot() >= 0) {
            List list2 = this.getListAlt();
            if (list2.isEmpty()) {
               return false;
            }

            Item item2 = (Item)list2.get(Math.floorMod(this.count_36, list2.size()));
            LOGGER.info("Low on pillar blocks ({}); buying a stack of {} on /ah", num, Registries.ITEM.getId(item2).getPath());
            this.apply(PerfComponent5.Mode.REF_8);
            this.applyAux(minecraftClient);
            this.refExtra.apply(List.of(new EconomyComponent.Entry2(item2, item2.getMaxCount())), 0L, argVal -> this.apply(item2, list2.size(), argVal));
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean matchesAlt(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
      PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
      int num = -1;

      for (int num2 = PlayerInventory.getHotbarSize(); num2 < 36 && num < 0; num2++) {
         if (this.matchesNext(playerInventory2.getStack(num2))) {
            num = num2;
         }
      }

      if (num < 0) {
         return false;
      }

      int num3 = -1;

      for (int num4 = 0; num4 < PlayerInventory.getHotbarSize() && num3 < 0; num4++) {
         if (playerInventory2.getStack(num4).isEmpty()) {
            num3 = num4;
         }
      }

      for (int num5 = 0; num5 < PlayerInventory.getHotbarSize() && num3 < 0; num5++) {
         ItemStack stack = playerInventory2.getStack(num5);
         boolean flag2 = stack.isDamageable() || stack.contains(DataComponentTypes.FOOD) || stack.isOf(Items.RESPAWN_ANCHOR) || this.matchesNext(stack);
         if (!flag2) {
            num3 = num5;
         }
      }

      if (num3 < 0) {
         return false;
      }

      apply(minecraftClient, clientPlayerEntity.playerScreenHandler.syncId, num, num3, SlotActionType.SWAP, clientPlayerEntity);
      return true;
   }

   public void applyExtra(MinecraftClient minecraftClient) {
      this.textAlt = this.refExtra.check() && !this.refExtra.getText().isEmpty() ? "Buying blocks  -  " + this.refExtra.getText() : "Buying blocks";
      if (GuiComponent18.computeScreen(minecraftClient) == null || GuiComponent18.computeScreen(minecraftClient) instanceof HandledScreen) {
         this.applyAux(minecraftClient);
      }

      if (!this.refExtra.check() && this.countAlt > 40) {
         this.update();
      }
   }

   public void apply(Item item, int i, EconomyComponent.Entry arg) {
      if (this.refSub == PerfComponent5.Mode.REF_8) {
         int num = arg.mapAlt().getOrDefault(item, 0);
         long longVal2 = System.currentTimeMillis();
         if (num > 0) {
            LOGGER.info("Bought {} pillar blocks on /ah for ${}", num, arg.longValAlt());
            HunterComponent.apply("Anchor Hunter", "Bought " + num + " blocks on /ah", 16731482, new ItemStack(item));
            this.longVal = longVal2 + 30000L;
         } else {
            LOGGER.info("Could not buy pillar blocks: {}", arg.listAlt());
            boolean flag2 = arg.listAlt().stream().anyMatch(string -> string.contains("money"));
            this.count_36++;
            this.longVal = longVal2 + (!flag2 && i >= 2 ? 15000 : 120000);
         }

         this.update();
      }
   }

   public void applyAlt(ClientPlayerEntity clientPlayerEntity) {
      LOGGER.info("Inventory full; selling the anchors");
      this.count_35 = computeInt(clientPlayerEntity.getInventory(), Items.RESPAWN_ANCHOR);
      this.count_30 = 0;
      this.count_34 = 0;
      this.blockPosMain = null;
      this.refCore = null;
      this.apply(PerfComponent5.Mode.REFAux);
   }

   public void applyNext(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      this.textAlt = "Selling";
      if (GuiComponent18.computeScreen(minecraftClient) == null || GuiComponent18.computeScreen(minecraftClient) instanceof HandledScreen) {
         this.applyAux(minecraftClient);
      }

      this.count_31++;
      ScreenHandler screenHandler2;
      if (GuiComponent18.computeScreen(minecraftClient) instanceof HandledScreen handledScreen
         && !(GuiComponent18.computeScreen(minecraftClient) instanceof InventoryScreen)) {
         screenHandler2 = handledScreen.getScreenHandler();
      } else {
         screenHandler2 = null;
      }

      ScreenHandler screenHandler3 = screenHandler2;
      switch (this.count_30) {
         case 0:
            minecraftClient.getNetworkHandler().sendChatCommand(arg.getText());
            this.count_33++;
            this.count_30 = 1;
            this.count_31 = 0;
            break;
         case 1:
            if (screenHandler3 != null && computeInt(screenHandler3, clientPlayerEntity) >= 9) {
               this.count_30 = 2;
               this.count_31 = 0;
               this.count_32 = 6 + this.random.nextInt(5);
            } else if (this.count_31 > 100) {
               LOGGER.info("The sell window did not open");
               this.apply(minecraftClient, clientPlayerEntity, arg, false);
            }
            break;
         case 2:
            if (screenHandler3 == null) {
               this.apply(minecraftClient, clientPlayerEntity, arg, false);
               return;
            }

            if (this.count_31 < this.count_32) {
               return;
            }

            Slot slot2 = null;

            for (Slot slot3 : screenHandler3.slots) {
               if (slot3.inventory == clientPlayerEntity.getInventory() && slot3.getStack().isOf(Items.RESPAWN_ANCHOR)) {
                  slot2 = slot3;
                  break;
               }
            }

            if (slot2 != null && this.count_34 < 40) {
               apply(minecraftClient, screenHandler3.syncId, slot2.id, 0, SlotActionType.QUICK_MOVE, clientPlayerEntity);
               this.count_34++;
               this.count_32 = this.count_31 + 3 + this.random.nextInt(3);
               return;
            }

            this.count_30 = 3;
            this.count_31 = 0;
            break;
         case 3:
            if (screenHandler3 == null) {
               this.apply(minecraftClient, clientPlayerEntity, arg, false);
               return;
            }

            if (this.count_31 < 10) {
               return;
            }

            Slot slot4 = computeSlot(screenHandler3, clientPlayerEntity);
            if (slot4 != null) {
               apply(minecraftClient, screenHandler3.syncId, slot4.id, 0, SlotActionType.PICKUP, clientPlayerEntity);
            } else {
               LOGGER.info("No sell button found in the window");
            }

            this.count_30 = 4;
            this.count_31 = 0;
            break;
         case 4:
            if (this.count_31 < 12) {
               return;
            }

            if (screenHandler3 != null) {
               clientPlayerEntity.closeHandledScreen();
            }

            this.apply(minecraftClient, clientPlayerEntity, arg, true);
      }
   }

   public void apply(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg, boolean bl) {
      int num = computeInt(clientPlayerEntity.getInventory(), Items.RESPAWN_ANCHOR);
      int num2 = Math.max(0, this.count_35 - num);
      if (GuiComponent18.computeScreen(minecraftClient) instanceof HandledScreen && !(GuiComponent18.computeScreen(minecraftClient) instanceof InventoryScreen)
         )
       {
         clientPlayerEntity.closeHandledScreen();
      }

      if (num2 > 0) {
         this.count_33 = 0;
         LOGGER.info("Sold {} anchors", num2);
         HunterComponent.apply("Anchor Hunter", "Sold " + num2 + " anchors", 16731482, new ItemStack(Items.RESPAWN_ANCHOR));
      } else {
         LOGGER.info("Selling did not take any anchors ({})", bl ? "after pressing sell" : "no window");
      }

      if (matches(clientPlayerEntity) && this.count_33 >= 3) {
         this.apply(minecraftClient, arg);
      } else {
         this.update();
      }
   }

   public static int computeInt(ScreenHandler screenHandler, ClientPlayerEntity clientPlayerEntity) {
      int num = 0;

      for (Slot slot2 : screenHandler.slots) {
         if (slot2.inventory != clientPlayerEntity.getInventory()) {
            num++;
         }
      }

      return num;
   }

   public static Slot computeSlot(ScreenHandler screenHandler, ClientPlayerEntity clientPlayerEntity) {
      Slot slot2 = null;

      for (Slot slot3 : screenHandler.slots) {
         if (slot3.inventory != clientPlayerEntity.getInventory()) {
            slot2 = slot3;
            String str = Registries.ITEM.getId(slot3.getStack().getItem()).getPath();
            if (str.endsWith("glass_pane") && (str.contains("lime") || str.contains("green"))) {
               return slot3;
            }
         }
      }

      return slot2;
   }

   public void apply(MinecraftClient minecraftClient, ErrComponent2 arg) {
      if (arg.flagAux) {
         this.applyNext(minecraftClient, "inventory full (" + this.count_11 + " anchors mined)");
      } else {
         this.applyAlt(minecraftClient, "Inventory full  -  " + this.count_11 + " anchors mined");
      }
   }

   public void apply(ClientWorld clientWorld, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      int num = Math.min(MinecraftClient.getInstance().options.getClampedViewDistance(), arg.countNext / 16 + 1);
      ChunkPos chunkPos = clientPlayerEntity.getChunkPos();
      ArrayList list2 = new ArrayList();

      for (int num2 = -num; num2 <= num; num2++) {
         for (int num3 = -num; num3 <= num; num3++) {
            WorldChunk worldChunk = clientWorld.getChunkManager().getChunk((chunkPos.getStartX() >> 4) + num2, (chunkPos.getStartZ() >> 4) + num3, ChunkStatus.FULL, false);
            if (worldChunk instanceof WorldChunk worldChunk2) {
               ChunkSection[] chunkSectionArr = worldChunk.getSectionArray();
               int num4 = worldChunk.getPos().getStartX();
               int num5 = worldChunk.getPos().getStartZ();

               for (int num6 = 0; num6 < chunkSectionArr.length; num6++) {
                  ChunkSection chunkSection = chunkSectionArr[num6];
                  if (!chunkSection.isEmpty() && chunkSection.hasAny(blockState -> blockState.isOf(Blocks.RESPAWN_ANCHOR))) {
                     int num7 = worldChunk2.sectionIndexToCoord(num6) << 4;

                     for (int num8 = 0; num8 < 16; num8++) {
                        for (int num9 = 0; num9 < 16; num9++) {
                           for (int num10 = 0; num10 < 16; num10++) {
                              if (chunkSection.getBlockState(num10, num8, num9).isOf(Blocks.RESPAWN_ANCHOR) && list2.size() < 512) {
                                 list2.add(new BlockPos(num4 + num10, num7 + num8, num5 + num9));
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      this.listAlt = List.copyOf(list2);
   }

   public BlockPos computeBlockPos(ClientWorld clientWorld, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg, BlockPos blockPos) {
      BlockPos blockPos3 = null;
      double dVal = Double.MAX_VALUE;

      for (BlockPos blockPos4 : this.listAlt) {
         double dVal2 = this.computeDouble(clientWorld, clientPlayerEntity, arg, blockPos4);
         if (dVal2 != Double.MAX_VALUE) {
            if (blockPos4.equals(blockPos)) {
               dVal2 -= 3.0;
            }

            if (dVal2 < dVal) {
               dVal = dVal2;
               blockPos3 = blockPos4;
            }
         }
      }

      return blockPos3;
   }

   public double computeDouble(ClientWorld clientWorld, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg, BlockPos blockPos) {
      if (!this.setNext.contains(blockPos) && clientWorld.getBlockState(blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
         double dVal = Math.sqrt(blockPos.getSquaredDistance(clientPlayerEntity.getEyePos()));
         if (dVal > arg.countNext) {
            return Double.MAX_VALUE;
         }

         int num = clientWorld.getTopY(net.minecraft.world.Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, blockPos.getX(), blockPos.getZ());
         int num2 = Math.min(Math.max(0, num - 1 - blockPos.getY()), Math.max(0, clientPlayerEntity.getBlockY() - blockPos.getY()));
         return num2 <= arg.countMain && !matchesAlt(clientWorld, blockPos) ? dVal + num2 * 1.5 : Double.MAX_VALUE;
      } else {
         return Double.MAX_VALUE;
      }
   }

   public static boolean matchesAlt(ClientWorld clientWorld, BlockPos blockPos) {
      for (Direction dir : Direction.values()) {
         FluidState fluidState2 = clientWorld.getFluidState(blockPos.offset(dir));
         if (fluidState2.isIn(FluidTags.LAVA)) {
            return true;
         }
      }

      return false;
   }

   public PerfComponent5.Mode2 compute(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, ErrComponent2 arg) {
      if (this.completableFuture == null || !blockPos.equals(this.blockPos)) {
         this.apply(minecraftClient, clientPlayerEntity, blockPos, arg);
         return PerfComponent5.Mode2.REFAlt;
      }

      if (!this.completableFuture.isDone()) {
         return PerfComponent5.Mode2.REFAlt;
      }

      PerfComponent5.Entry3 entry3;
      try {
         entry3 = this.completableFuture.join();
      } catch (RuntimeException err2) {
         LOGGER.warn("Planning the way to {} failed", blockPos.toShortString(), err2);
         entry3 = null;
      }

      this.completableFuture = null;
      this.blockPos = null;
      if (entry3 != null && entry3.check()) {
         this.apply(minecraftClient, clientPlayerEntity, blockPos, arg);
         return PerfComponent5.Mode2.REFAlt;
      }

      if (entry3 != null && entry3.refAlt() != null) {
         BlockPos blockPos3 = entry3.refAlt().listAlt().getFirst().blockPosAlt();
         BlockPos blockPos4 = computeBlockPos(this.compute(minecraftClient, clientPlayerEntity, arg), clientPlayerEntity, entry3.flagAltAlt());
         if (blockPos3.getManhattanDistance(blockPos4) > 1 && this.count_39++ < 3) {
            LOGGER.info("Moved from {} to {} while planning; planning again", blockPos3.toShortString(), blockPos4.toShortString());
            this.apply(minecraftClient, clientPlayerEntity, blockPos, arg);
            return PerfComponent5.Mode2.REFAlt;
         } else {
            this.count_39 = 0;
            this.apply(entry3.refAlt());
            this.flagMain = entry3.flagAltAlt();
            LOGGER.info(
               "Planned {} steps to {}{}: {}",
               new Object[]{entry3.refAlt().listAlt().size(), blockPos.toShortString(), entry3.refAlt().flagAlt() ? "" : " (partial)", formatText(entry3.refAlt())}
            );
            return PerfComponent5.Mode2.REF;
         }
      } else {
         LOGGER.info("Skipping anchor at {}: no way there from {}", blockPos.toShortString(), computeBlockPos(clientPlayerEntity).toShortString());
         this.setNext.add(blockPos);
         return PerfComponent5.Mode2.REFNext;
      }
   }

   public PerfComponent5.Mode2 compute(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, boolean bl) {
      if (this.completableFutureAlt == null || !blockPos.equals(this.blockPosAlt)) {
         PerfComponent2 perfComponent2 = this.compute(
            compute(minecraftClient.world, computeBlockPos(clientPlayerEntity), blockPos), clientPlayerEntity, this.refAlt.refAlt
         );
         BlockPos blockPos3 = computeBlockPos(perfComponent2, clientPlayerEntity, bl);
         this.blockPosAlt = blockPos;
         int num = ATOMICINTEGER.incrementAndGet();
         BooleanSupplier booleanSupplier = () -> ATOMICINTEGER.get() != num;
         this.completableFutureAlt = CompletableFuture.supplyAsync(() -> {
            if (booleanSupplier.getAsBoolean()) {
               return PerfComponent5.Entry3.REF;
            }

            PerfComponent2.Entry mapEntry = perfComponent2.compute(blockPos3, new PerfComponent2.Entry2(blockPos, false), true, PerfComponent2.Entry3.REFAlt, booleanSupplier);
            return booleanSupplier.getAsBoolean() ? PerfComponent5.Entry3.REF : new PerfComponent5.Entry3(mapEntry, false, false);
         }, THREADPOOLEXECUTOR);
         return PerfComponent5.Mode2.REFAlt;
      }

      if (!this.completableFutureAlt.isDone()) {
         return PerfComponent5.Mode2.REFAlt;
      }

      PerfComponent5.Entry3 entry3;
      try {
         entry3 = this.completableFutureAlt.join();
      } catch (RuntimeException err2) {
         entry3 = null;
      }

      this.completableFutureAlt = null;
      this.blockPosAlt = null;
      if (entry3 != null && entry3.check()) {
         return this.compute(minecraftClient, clientPlayerEntity, blockPos, bl);
      }

      PerfComponent2.Entry mapEntry2 = entry3 == null ? null : entry3.refAlt();
      if (mapEntry2 == null) {
         return PerfComponent5.Mode2.REFNext;
      }

      this.refCore = mapEntry2;
      return PerfComponent5.Mode2.REF;
   }

   public static String formatText(PerfComponent2.Entry arg) {
      StringBuilder sb = new StringBuilder();
      PerfComponent2.Mode mode = null;
      int num = 0;

      for (PerfComponent2.Entry5 entry5 : arg.listAlt()) {
         if (entry5.refAlt() != PerfComponent2.Mode.REF) {
            if (entry5.refAlt() == mode) {
               num++;
            } else {
               if (mode != null) {
                  sb.append(mode).append(num > 1 ? " x" + num : "").append(", ");
               }

               mode = entry5.refAlt();
               num = 1;
            }
         }
      }

      if (mode != null) {
         sb.append(mode).append(num > 1 ? " x" + num : "");
      }

      return sb.toString();
   }

   public void apply(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, ErrComponent2 arg) {
      BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);
      PerfComponent2 perfComponent2 = this.compute(compute(minecraftClient.world, blockPos3, blockPos), clientPlayerEntity, arg);
      boolean flag2 = PerfComponent2.matches(minecraftClient.world, blockPos);
      BlockPos blockPos4 = computeBlockPos(perfComponent2, clientPlayerEntity, false);
      BlockPos blockPos5 = computeBlockPos(perfComponent2, clientPlayerEntity, flag2);
      boolean flag3 = flag2 && clientPlayerEntity.isSubmergedInWater() && matchesAlt(clientPlayerEntity);
      this.blockPos = blockPos;
      int num = ATOMICINTEGER.incrementAndGet();
      BooleanSupplier booleanSupplier = () -> ATOMICINTEGER.get() != num;
      if (THREADPOOLEXECUTOR.getQueue().size() > 2) {
         LOGGER.warn("{} plans waiting for the planner thread", THREADPOOLEXECUTOR.getQueue().size());
      }

      this.completableFuture = CompletableFuture.supplyAsync(() -> {
         if (booleanSupplier.getAsBoolean()) {
            return PerfComponent5.Entry3.REF;
         }

         PerfComponent2.Entry2 elem = new PerfComponent2.Entry2(blockPos, true);
         PerfComponent2.Entry elem2 = null;
         boolean elem3 = false;
         if (flag3) {
            PerfComponent2.Entry elem4 = perfComponent2.compute(blockPos5, elem, true, PerfComponent2.Entry3.REFAlt, booleanSupplier);
            if (elem4 != null && elem4.flagAlt()) {
               return booleanSupplier.getAsBoolean() ? PerfComponent5.Entry3.REF : new PerfComponent5.Entry3(elem4, true, false);
            }
         }

         if (flag2) {
            elem2 = perfComponent2.compute(blockPos4, elem, false, PerfComponent2.Entry3.REFAlt, booleanSupplier);
         }

         if ((elem2 == null || !elem2.flagAlt()) && !booleanSupplier.getAsBoolean()) {
            PerfComponent2.Entry elem5 = perfComponent2.compute(blockPos5, elem, true, PerfComponent2.Entry3.REFAlt, booleanSupplier);
            if (elem5 != null && (elem2 == null || elem5.flagAlt())) {
               elem2 = elem5;
               elem3 = flag2;
            }
         }

         return booleanSupplier.getAsBoolean() ? PerfComponent5.Entry3.REF : new PerfComponent5.Entry3(elem2, elem3, false);
      }, THREADPOOLEXECUTOR);
   }

   public static PerfComponent6 compute(ClientWorld clientWorld, BlockPos blockPos, BlockPos blockPos2) {
      int[] numArr = compute(blockPos.getX(), blockPos2.getX(), 20, 112);
      int[] numArr2 = compute(blockPos.getZ(), blockPos2.getZ(), 20, 112);
      int num = Math.min(blockPos.getY(), blockPos2.getY()) - 14;
      int num2 = Math.max(blockPos.getY(), blockPos2.getY()) + 14;
      if (num2 - num > 72) {
         num = blockPos.getY() - 32;
         num2 = blockPos.getY() + 40;
      }

      return PerfComponent6.compute(clientWorld, numArr[0], num, numArr2[0], numArr[1], num2, numArr2[1]);
   }

   public static int[] compute(int i, int j, int k, int l) {
      int num = Math.min(i, j) - k;
      int num2 = Math.max(i, j) + k;
      if (num2 - num <= l) {
         return new int[]{num, num2};
      } else {
         return i < j ? new int[]{i - k, i - k + l} : new int[]{i + k - l, i + k};
      }
   }

   public void apply(PerfComponent2.Entry arg) {
      this.count_42 = this.count;
      this.refCore = arg;
      this.count_37 = 0;
      this.countSub = 0;
      this.countExtra = 0;
   }

   public PerfComponent2 compute(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      return this.compute(minecraftClient.world, clientPlayerEntity, arg);
   }

   public PerfComponent2 compute(BlockView blockView, ClientPlayerEntity clientPlayerEntity, ErrComponent2 arg) {
      int num = arg.flagNext ? this.computeInt(clientPlayerEntity.getInventory()) : 0;
      return new PerfComponent2(blockView, clientPlayerEntity.getInventory(), arg.flagAlt, num, new HashSet<>(this.listAlt), this.set)
         .compute(this.count_22 > 0 ? 40.0 : 10.0)
         .compute(this.setAlt);
   }

   public PerfComponent5.Mode3 compute(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, PerfComponent2 arg, Vec3d vec3d) {
      if (this.refCore == null) {
         return PerfComponent5.Mode3.REFNext;
      }

      List list2 = this.refCore.listAlt();
      BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);

      for (int num = this.count_37 + 1; num < Math.min(list2.size(), this.count_37 + 8); num++) {
         PerfComponent2.Entry5 entry5 = (PerfComponent2.Entry5)list2.get(num);
         if (matches(clientPlayerEntity, blockPos3, entry5.blockPosAlt(), !arg.matches_11(entry5.blockPosAlt()))
            && (!PerfComponent2.matches(entry5.refAlt()) || arg.matches_15(entry5.blockPosAlt().down()))) {
            if (this.count - this.count_42 > 30) {
               LOGGER.info("Slow step: {} to {} took {} ticks", new Object[]{entry5.refAlt(), entry5.blockPosAlt().toShortString(), this.count - this.count_42});
            }

            this.count_42 = this.count;
            this.count_37 = num;
            this.countSub = 0;
            this.countExtra = 0;
         }
      }

      if (this.count_37 >= list2.size() - 1) {
         this.applyAux(minecraftClient);
         return PerfComponent5.Mode3.REFAlt;
      }

      PerfComponent2.Entry5 entry52 = (PerfComponent2.Entry5)list2.get(this.count_37);
      PerfComponent2.Entry5 entry53 = (PerfComponent2.Entry5)list2.get(this.count_37 + 1);
      BlockPos blockPos4 = entry52.blockPosAlt();
      BlockPos blockPos5 = entry53.blockPosAlt();
      double dVal = blockPos5.getX() + 0.5 - clientPlayerEntity.getX();
      double dVal2 = blockPos5.getZ() + 0.5 - clientPlayerEntity.getZ();
      double dVal3 = Math.sqrt(dVal * dVal + dVal2 * dVal2);
      double dVal4 = clientPlayerEntity.getY() - blockPos5.getY();
      boolean flag2 = entry53.refAlt() == PerfComponent2.Mode.REFMain;
      double dVal5 = clientPlayerEntity.isTouchingWater() ? (flag2 ? -7.0 : -4.5) : -2.5;
      double dVal6 = flag2 ? blockPos4.getY() - blockPos5.getY() + 3 : 5.0;
      if (!(dVal3 > 3.0) && !(dVal4 > dVal6) && !(dVal4 < dVal5) && ++this.countSub <= 100) {
         ArrayList list3 = new ArrayList<>(computeList(entry52, entry53));

         for (BlockPos blockPos6 : new BlockPos[]{blockPos4.up(2), blockPos5.up(2)}) {
            if (arg.matches_10(blockPos6)) {
               list3.addFirst(blockPos6);
            }
         }

         for (BlockPos blockPos7 : (Iterable<BlockPos>)list3) {
            if (!arg.matchesAux(blockPos7)) {
               this.applyAux(minecraftClient);
               if (this.countExtra > 0 && this.countExtra % 100 == 0) {
                  Logger logger = LOGGER;
                  Object[] objArr = new Object[]{
                     blockPos7.toShortString(), minecraftClient.world.getBlockState(blockPos7).getBlock().getName().getString(), blockPos5.toShortString(), null
                  };
                  Object obj;
                  if (minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult) {
                     obj = blockHitResult.getBlockPos().toShortString() + " " + blockHitResult.getType();
                  } else {
                     obj = minecraftClient.crosshairTarget;
                  }

                  objArr[3] = obj;
                  logger.info("Still breaking {} ({}) on the way to {}; crosshair on {}", objArr);
               }

               if (arg.matchesExtra(blockPos7) && ++this.countExtra <= 400) {
                  this.countSub = 0;
                  this.flagNext = true;
                  this.apply(clientPlayerEntity, minecraftClient.world.getBlockState(blockPos7));
                  if (!this.matches(minecraftClient, clientPlayerEntity, blockPos7) && !minecraftClient.interactionManager.isBreakingBlock()) {
                     if (++this.count_41 > 40) {
                        Logger logger2 = LOGGER;
                        Object[] objArr2 = new Object[]{blockPos7.toShortString(), blockPos5.toShortString(), null};
                        String str;
                        if (minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult2) {
                           str = blockHitResult2.getBlockPos().toShortString();
                        } else {
                           str = "nothing";
                        }

                        objArr2[2] = str;
                        logger2.info("Cannot get at {} on the way to {} (crosshair on {}); planning another way", objArr2);
                        this.count_41 = 0;
                        this.set.add(PerfComponent2.computeLong(blockPos4, blockPos5));
                        this.apply(blockPos3);
                        this.applyAux(minecraftClient);
                        return PerfComponent5.Mode3.REFNext;
                     }
                  } else {
                     this.count_41 = 0;
                  }

                  return PerfComponent5.Mode3.REF;
               }

               LOGGER.info("Cannot clear {} on the way to {}", blockPos7.toShortString(), blockPos5.toShortString());
               this.set.add(PerfComponent2.computeLong(blockPos4, blockPos5));
               this.apply(blockPos3);
               return PerfComponent5.Mode3.REFNext;
            }
         }

         if (minecraftClient.interactionManager.isBreakingBlock()) {
            minecraftClient.interactionManager.cancelBlockBreaking();
         }

         minecraftClient.options.sneakKey.setPressed(false);
         switch (entry53.refAlt()) {
            case REFSub:
               this.refMain.computeFloat(clientPlayerEntity, clientPlayerEntity.getYaw(), 70.0F, 14.0F);
               this.apply(minecraftClient, clientPlayerEntity, blockPos5.getX() + 0.5, blockPos5.getZ() + 0.5, false, 0.12);
               minecraftClient.options.jumpKey.setPressed(false);
               return PerfComponent5.Mode3.REF;
            case REFExtra:
               BlockState state = minecraftClient.world.getBlockState(blockPos4);
               if (!PerfComponent2.matchesNext(state) && PerfComponent2.matchesMain(state)) {
                  this.flagNext = true;
                  this.apply(clientPlayerEntity, state);
                  this.matches(minecraftClient, clientPlayerEntity, blockPos4);
                  return PerfComponent5.Mode3.REF;
               }

               return this.compute(minecraftClient, clientPlayerEntity, blockPos4);
            case REFCore:
               if (!arg.matches_15(blockPos5.down())) {
                  return this.compute(minecraftClient, clientPlayerEntity, blockPos4, blockPos5);
               }
            default:
               Vec3d vec = this.computeVec3d(clientPlayerEntity, list2, vec3d);
               if (vec != null) {
                  this.refMain.computeFloat(clientPlayerEntity, vec, 16.0F);
               }

               this.count_21 = clientPlayerEntity.horizontalCollision && clientPlayerEntity.isOnGround() ? this.count_21 + 1 : 0;
               BlockPos blockPos8 = this.count_21 > 0 ? blockPos5 : this.computeBlockPos(arg, clientPlayerEntity, list2, blockPos5);
               double dVal7 = Math.hypot(blockPos8.getX() + 0.5 - clientPlayerEntity.getX(), blockPos8.getZ() + 0.5 - clientPlayerEntity.getZ());
               boolean flag3 = entry53.refAlt() == PerfComponent2.Mode.REFCore
                  || entry53.refAlt() == PerfComponent2.Mode.REFAlt
                     && this.count_37 + 2 < list2.size()
                     && ((PerfComponent2.Entry5)list2.get(this.count_37 + 2)).refAlt() == PerfComponent2.Mode.REFCore;
               minecraftClient.options.sneakKey.setPressed(flag3);
               boolean flag4 = flag2
                  || this.count_37 + 2 < list2.size() && ((PerfComponent2.Entry5)list2.get(this.count_37 + 2)).refAlt() == PerfComponent2.Mode.REFMain;
               boolean flag5 = !flag3 && !flag4 && !clientPlayerEntity.isTouchingWater() && !this.matches(arg, list2) && dVal7 > 3.0;
               this.apply(minecraftClient, clientPlayerEntity, blockPos8.getX() + 0.5, blockPos8.getZ() + 0.5, flag5, 0.08);
               double dVal8 = clientPlayerEntity.isTouchingWater() ? blockPos5.getY() + 0.05 : blockPos5.getY() - 0.5;
               boolean flag6 = entry53.refAlt() == PerfComponent2.Mode.REFNext
                  && clientPlayerEntity.getY() < dVal8
                  && (dVal3 < 1.3 || clientPlayerEntity.horizontalCollision || clientPlayerEntity.isTouchingWater() && dVal3 < 2.0);
               boolean flag7 = this.count_21 > 2
                  && !flag6
                  && (matches(arg, clientPlayerEntity, blockPos5) || matchesAlt(minecraftClient, clientPlayerEntity, blockPos5));
               if (this.count_21 > 30) {
                  LOGGER.info("Blocked at {} on the way to {}; planning another way", blockPos3.toShortString(), blockPos5.toShortString());
                  this.set.add(PerfComponent2.computeLong(blockPos4, blockPos5));
                  this.apply(blockPos3);
                  this.count_21 = 0;
                  this.applyAux(minecraftClient);
                  return PerfComponent5.Mode3.REFNext;
               }

               boolean flag8 = clientPlayerEntity.isTouchingWater() && (!arg.matches_15(blockPos5.down()) || flag6 || this.flagSub);
               minecraftClient.options.jumpKey.setPressed(flag8 || clientPlayerEntity.isOnGround() && (flag6 || flag7));
               return PerfComponent5.Mode3.REF;
            case REF_8:
               Vec3d vec2 = this.computeVec3d(clientPlayerEntity, list2, vec3d);
               if (vec2 != null) {
                  this.refMain.computeFloat(clientPlayerEntity, vec2, 14.0F);
               }

               this.apply(minecraftClient, clientPlayerEntity, blockPos5.getX() + 0.5, blockPos5.getZ() + 0.5, false, 0.12);
               minecraftClient.options.jumpKey.setPressed(blockPos5.getY() > blockPos4.getY());
               minecraftClient.options.sprintKey.setPressed(false);
               return PerfComponent5.Mode3.REF;
            case REFAux:
               Vec3d vec3 = this.computeVec3d(clientPlayerEntity, list2, vec3d);
               if (vec3 != null) {
                  this.refMain.computeFloat(clientPlayerEntity, vec3, 14.0F);
               }

               this.apply(minecraftClient, clientPlayerEntity, blockPos5.getX() + 0.5, blockPos5.getZ() + 0.5, false, 0.15);
               double dVal9 = blockPos5.getY() + 0.1;
               minecraftClient.options.jumpKey.setPressed(clientPlayerEntity.getY() < dVal9 - 0.15);
               minecraftClient.options.sneakKey.setPressed(clientPlayerEntity.getY() > dVal9 + 0.35);
               return PerfComponent5.Mode3.REF;
         }
      } else {
         if (this.countSub > 100) {
            this.set.add(PerfComponent2.computeLong(blockPos4, blockPos5));
            this.apply(blockPos3);
         }

         if (clientPlayerEntity.isTouchingWater() && arg.matchesNext(blockPos3)) {
            this.count_22++;
         }

         LOGGER.info("Off the way at {} heading {} ({}), stuck {}", new Object[]{blockPos3.toShortString(), blockPos5.toShortString(), entry53.refAlt(), this.countSub});
         this.applyAux(minecraftClient);
         return PerfComponent5.Mode3.REFNext;
      }
   }

   public void apply(BlockPos blockPos) {
      if (this.map.merge(blockPos.asLong(), 1, Integer::sum) == 2) {
         LOGGER.info("Dead end at {}; planning around it from now on", blockPos.toShortString());

         for (int num = -1; num <= 1; num++) {
            for (int num2 = -1; num2 <= 1; num2++) {
               for (int num3 = -1; num3 <= 1; num3++) {
                  this.setAlt.add(blockPos.add(num, num2, num3).asLong());
               }
            }
         }
      }
   }

   public Vec3d computeVec3d(ClientPlayerEntity clientPlayerEntity, List<PerfComponent2.Entry5> list, Vec3d vec3d) {
      double dVal = 0.0;
      double dVal2 = 0.0;
      double dVal3 = 0.0;
      int num = 0;

      for (int num2 = this.count_37 + 2; num2 <= Math.min(list.size() - 1, this.count_37 + 4); num2++) {
         BlockPos blockPos3 = ((PerfComponent2.Entry5)list.get(num2)).blockPosAlt();
         dVal += blockPos3.getX() + 0.5;
         dVal2 += blockPos3.getY() + 1.1;
         dVal3 += blockPos3.getZ() + 0.5;
         num++;
      }

      Vec3d vec = num < 2 && vec3d != null ? vec3d : (num == 0 ? null : new Vec3d(dVal / num, dVal2 / num, dVal3 / num));
      if (vec == null) {
         return null;
      }

      double dVal4 = vec.x - clientPlayerEntity.getX();
      double dVal5 = vec.z - clientPlayerEntity.getZ();
      return dVal4 * dVal4 + dVal5 * dVal5 < 2.5600000000000005 && vec != vec3d ? null : vec;
   }

   public static boolean matchesAlt(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
      BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);
      Direction dir = Direction.getFacing(blockPos.getX() + 0.5 - clientPlayerEntity.getX(), 0.0, blockPos.getZ() + 0.5 - clientPlayerEntity.getZ());
      BlockPos blockPos4 = blockPos3.offset(dir);
      BlockState state = minecraftClient.world.getBlockState(blockPos4);
      if (!PerfComponent2.matchesMain(state)) {
         return false;
      }

      VoxelShape voxelShape = state.getCollisionShape(minecraftClient.world, blockPos4);
      if (voxelShape.isEmpty()) {
         return false;
      }

      double dVal = blockPos4.getY() + voxelShape.getMax(Axis.Y) - clientPlayerEntity.getY();
      BlockPos blockPos5 = blockPos3.up(2);
      return dVal > 0.55 && minecraftClient.world.getBlockState(blockPos5).getCollisionShape(minecraftClient.world, blockPos5).isEmpty();
   }

   public static boolean matches(PerfComponent2 arg, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
      BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);
      Direction dir = Direction.getFacing(blockPos.getX() + 0.5 - clientPlayerEntity.getX(), 0.0, blockPos.getZ() + 0.5 - clientPlayerEntity.getZ());
      BlockPos blockPos4 = blockPos3.offset(dir);
      return !arg.matchesAux(blockPos4) && arg.matches_15(blockPos4) && arg.matchesAux(blockPos4.up()) && arg.matchesAux(blockPos4.up(2)) && arg.matchesAux(blockPos3.up(2));
   }

   public boolean matches(PerfComponent2 arg, List<PerfComponent2.Entry5> list) {
      for (int num = this.count_37 + 1; num < Math.min(list.size(), this.count_37 + 5); num++) {
         BlockPos blockPos3 = ((PerfComponent2.Entry5)list.get(num)).blockPosAlt();
         if (arg.matchesExt(blockPos3) || arg.matchesExt(blockPos3.down())) {
            return true;
         }
      }

      return false;
   }

   public BlockPos computeBlockPos(PerfComponent2 arg, ClientPlayerEntity clientPlayerEntity, List<PerfComponent2.Entry5> list, BlockPos blockPos) {
      BlockPos blockPos3 = blockPos;
      if (((PerfComponent2.Entry5)list.get(this.count_37 + 1)).refAlt() == PerfComponent2.Mode.REFAlt && clientPlayerEntity.isOnGround()) {
         for (int num = this.count_37 + 2; num < Math.min(list.size(), this.count_37 + 8); num++) {
            PerfComponent2.Entry5 entry5 = (PerfComponent2.Entry5)list.get(num);
            if (entry5.refAlt() != PerfComponent2.Mode.REFAlt
               || entry5.blockPosAlt().getY() != blockPos.getY()
               || !matches(arg, clientPlayerEntity.getEntityPos(), Vec3d.ofBottomCenter(entry5.blockPosAlt()), blockPos.getY())) {
               break;
            }

            blockPos3 = entry5.blockPosAlt();
         }

         return blockPos3;
      } else {
         return blockPos;
      }
   }

   public static boolean matches(PerfComponent2 arg, Vec3d vec3d, Vec3d vec3d2, int i) {
      double dVal = vec3d2.x - vec3d.x;
      double dVal2 = vec3d2.z - vec3d.z;
      double dVal3 = Math.sqrt(dVal * dVal + dVal2 * dVal2);
      if (dVal3 < 0.001) {
         return true;
      }

      double dVal4 = -dVal2 / dVal3 * 0.32;
      double dVal5 = dVal / dVal3 * 0.32;

      for (double dVal6 = 0.0; dVal6 <= dVal3; dVal6 += 0.25) {
         double dVal7 = dVal6 / dVal3;

         for (int num = -1; num <= 1; num++) {
            BlockPos blockPos3 = BlockPos.ofFloored(vec3d.x + dVal * dVal7 + dVal4 * num, i, vec3d.z + dVal2 * dVal7 + dVal5 * num);
            if (!arg.matchesAux(blockPos3) || !arg.matchesAux(blockPos3.up()) || !arg.matches_15(blockPos3.down())) {
               return false;
            }
         }
      }

      return true;
   }

   public PerfComponent5.Mode3 compute(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, BlockPos blockPos2) {
      this.textAlt = "Bridging";
      this.flagNext = true;
      PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
      int num = -1;

      for (int num2 = 0; num2 < PlayerInventory.getHotbarSize() && num < 0; num2++) {
         if (this.matchesNext(playerInventory2.getStack(num2))) {
            num = num2;
         }
      }

      if (num < 0) {
         LOGGER.info("Out of bridge blocks in the hotbar");
         this.applyAux(minecraftClient);
         return PerfComponent5.Mode3.REFNext;
      }

      Direction dir = Direction.getFacing(blockPos2.getX() - blockPos.getX(), 0.0F, blockPos2.getZ() - blockPos.getZ());
      BlockPos blockPos3 = blockPos.down();
      minecraftClient.options.sneakKey.setPressed(true);
      minecraftClient.options.jumpKey.setPressed(false);
      minecraftClient.options.sprintKey.setPressed(false);
      this.apply(
         minecraftClient,
         clientPlayerEntity,
         blockPos.getX() + 0.5 + dir.getOffsetX() * 0.85,
         blockPos.getZ() + 0.5 + dir.getOffsetZ() * 0.85,
         false,
         0.02,
         false
      );
      double dVal = (clientPlayerEntity.getX() - blockPos.getX() - 0.5) * dir.getOffsetX()
         + (clientPlayerEntity.getZ() - blockPos.getZ() - 0.5) * dir.getOffsetZ();
      if (dVal < 0.5) {
         this.refMain.computeFloat(clientPlayerEntity, (float)Math.toDegrees(Math.atan2(-dir.getOffsetZ(), -dir.getOffsetX())) - 90.0F, 78.0F, 16.0F);
         return PerfComponent5.Mode3.REF;
      }

      Vec3d vec = Vec3d.ofCenter(blockPos3).add(dir.getOffsetX() * 0.48, 0.0, dir.getOffsetZ() * 0.48);
      float fVal = this.refMain.computeFloat(clientPlayerEntity, vec, 12.0F);
      if (fVal < 8.0F
         && minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult
         && blockHitResult.getType() == Type.BLOCK
         && blockHitResult.getBlockPos().equals(blockPos3)
         && blockHitResult.getSide() == dir) {
         playerInventory2.setSelectedSlot(num);
         if (minecraftClient.interactionManager.interactBlock(clientPlayerEntity, Hand.MAIN_HAND, blockHitResult).isAccepted()) {
            GlComponent5.apply(clientPlayerEntity, Hand.MAIN_HAND);
         }
      }

      return PerfComponent5.Mode3.REF;
   }

   public PerfComponent5.Mode3 compute(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
      PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
      int num = -1;

      for (int num2 = 0; num2 < PlayerInventory.getHotbarSize() && num < 0; num2++) {
         if (this.matchesNext(playerInventory2.getStack(num2))) {
            num = num2;
         }
      }

      if (num < 0) {
         LOGGER.info("Out of pillar blocks in the hotbar");
         this.applyAux(minecraftClient);
         return PerfComponent5.Mode3.REFNext;
      }

      this.textAlt = "Building up";
      this.flagNext = true;
      float fVal = this.refMain.computeFloat(clientPlayerEntity, clientPlayerEntity.getYaw(), 84.0F, 18.0F);
      double dVal = blockPos.getX() + 0.5 - clientPlayerEntity.getX();
      double dVal2 = blockPos.getZ() + 0.5 - clientPlayerEntity.getZ();
      if (clientPlayerEntity.isOnGround() && dVal * dVal + dVal2 * dVal2 > 0.04000000000000001) {
         this.apply(minecraftClient, clientPlayerEntity, blockPos.getX() + 0.5, blockPos.getZ() + 0.5, false, 0.1);
         minecraftClient.options.jumpKey.setPressed(false);
         return PerfComponent5.Mode3.REF;
      }

      this.apply(minecraftClient, clientPlayerEntity, clientPlayerEntity.getX(), clientPlayerEntity.getZ(), false, 1.0);
      minecraftClient.options.jumpKey.setPressed(clientPlayerEntity.isOnGround() && fVal < 20.0F);
      if (!clientPlayerEntity.isOnGround()
         && clientPlayerEntity.getY() >= blockPos.getY() + 1.02
         && PerfComponent2.matchesNext(minecraftClient.world.getBlockState(blockPos))) {
         playerInventory2.setSelectedSlot(num);
         BlockHitResult blockHitResult = new BlockHitResult(
            new Vec3d(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5), Direction.UP, blockPos.down(), false
         );
         if (minecraftClient.interactionManager.interactBlock(clientPlayerEntity, Hand.MAIN_HAND, blockHitResult).isAccepted()) {
            GlComponent5.apply(clientPlayerEntity, Hand.MAIN_HAND);
         }
      }

      return PerfComponent5.Mode3.REF;
   }

   public static List<BlockPos> computeList(PerfComponent2.Entry5 arg, PerfComponent2.Entry5 arg2) {
      BlockPos blockPos3 = arg.blockPosAlt();
      BlockPos blockPos4 = arg2.blockPosAlt();

      return switch (arg2.refAlt()) {
         case REFSub -> List.of(blockPos4);
         case REFExtra -> List.of(blockPos3.up(2));
         case REFCore -> List.of(blockPos4.up(), blockPos4);
         case REF_8, REF -> List.of();
         case REFAux -> List.of(blockPos4);
         case REFAlt -> List.of(blockPos4.up(), blockPos4);
         case REFNext -> List.of(blockPos3.up(2), blockPos4.up(), blockPos4);
         case REFMain -> {
            ArrayList list2 = new ArrayList();

            for (int num = blockPos3.getY() + 1; num >= blockPos4.getY(); num--) {
               list2.add(new BlockPos(blockPos4.getX(), num, blockPos4.getZ()));
            }

            yield list2;
         }
      };
   }

   public void apply(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, double d, double e, boolean bl, double f) {
      this.apply(minecraftClient, clientPlayerEntity, d, e, bl, f, true);
   }

   public void apply(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, double d, double e, boolean bl, double f, boolean bl2) {
      GameOptions gameOptions = minecraftClient.options;
      if (bl2 && clientPlayerEntity.isTouchingWater()) {
         BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);
         Vec3d vec = clientPlayerEntity.getEntityWorld().getFluidState(blockPos3).getVelocity(clientPlayerEntity.getEntityWorld(), blockPos3);
         d -= vec.x * 0.6;
         e -= vec.z * 0.6;
      }

      double dVal = d - clientPlayerEntity.getX();
      double dVal2 = e - clientPlayerEntity.getZ();
      double dVal3 = Math.sqrt(dVal * dVal + dVal2 * dVal2);
      if (dVal3 < f) {
         gameOptions.forwardKey.setPressed(false);
         gameOptions.backKey.setPressed(false);
         gameOptions.leftKey.setPressed(false);
         gameOptions.rightKey.setPressed(false);
         gameOptions.sprintKey.setPressed(false);
      } else {
         double dVal4 = Math.toRadians(clientPlayerEntity.getYaw());
         double dVal5 = (dVal * -Math.sin(dVal4) + dVal2 * Math.cos(dVal4)) / dVal3;
         double dVal6 = (dVal * Math.cos(dVal4) + dVal2 * Math.sin(dVal4)) / dVal3;
         gameOptions.forwardKey.setPressed(dVal5 > 0.38);
         gameOptions.backKey.setPressed(dVal5 < -0.38);
         gameOptions.leftKey.setPressed(dVal6 > 0.38);
         gameOptions.rightKey.setPressed(dVal6 < -0.38);
         gameOptions.sprintKey.setPressed(bl && dVal5 > 0.92 && !clientPlayerEntity.isTouchingWater());
      }
   }

   public boolean matches(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
      if (clientPlayerEntity.isSwimming()) {
         clientPlayerEntity.setSprinting(false);
         minecraftClient.options.sprintKey.setPressed(false);
         if (minecraftClient.interactionManager.isBreakingBlock()) {
            minecraftClient.interactionManager.cancelBlockBreaking();
         }

         return false;
      } else {
         Vec3d vec = clientPlayerEntity.getEyePos();
         Vec3d vec2 = Vec3d.ofCenter(blockPos);
         Vec3d vec3 = PerfComponent2.computeVec3d(minecraftClient.world, vec, blockPos, 4.9);
         if (vec3 == null) {
            vec3 = PerfComponent2.computeVec3d(minecraftClient.world, blockPos, Direction.getFacing(vec.subtract(vec2)));
         }

         float fVal = this.refMain.computeFloat(clientPlayerEntity, vec3, 22.0F);
         if (minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult && blockHitResult.getType() == Type.BLOCK) {
            BlockPos blockPos3 = blockHitResult.getBlockPos();
            this.count_40 = blockPos3.equals(this.blockPosCore) ? this.count_40 + 1 : 0;
            this.blockPosCore = blockPos3;
            boolean flag2 = fVal < 4.0F || this.count_40 >= 3 || minecraftClient.interactionManager.isBreakingBlock();
            if (blockPos3.equals(blockPos)) {
               if (flag2) {
                  this.blockPosNext = blockPos;
               }

               return flag2;
            } else {
               if (flag2 && this.matches(minecraftClient, blockPos3)) {
                  this.blockPosNext = blockPos3;
               }

               return false;
            }
         } else {
            this.count_40 = 0;
            return false;
         }
      }
   }

   public boolean matches(MinecraftClient minecraftClient, BlockPos blockPos) {
      BlockState state = minecraftClient.world.getBlockState(blockPos);
      if (!state.isOf(Blocks.RESPAWN_ANCHOR) && !state.hasBlockEntity()) {
         boolean flag2 = state.getCollisionShape(minecraftClient.world, blockPos).isEmpty() && state.getHardness(minecraftClient.world, blockPos) == 0.0F;
         return flag2 || this.compute(minecraftClient, minecraftClient.player, this.refAlt.refAlt).matchesExtra(blockPos);
      } else {
         return false;
      }
   }

   public static BlockPos computeBlockPos(PerfComponent2 arg, ClientPlayerEntity clientPlayerEntity, boolean bl) {
      BlockPos blockPos3 = computeBlockPos(clientPlayerEntity);
      if (clientPlayerEntity.isTouchingWater() && !bl) {
         for (BlockPos blockPos4 : new BlockPos[]{blockPos3, blockPos3.down(), blockPos3.up(), blockPos3.down(2)}) {
            if (arg.matches_11(blockPos4) || arg.matches_15(blockPos4.down()) && !arg.matches_14(blockPos4)) {
               return blockPos4;
            }
         }
      }

      for (int num = 0; num < 8 && !bl && arg.matches_14(blockPos3); num++) {
         blockPos3 = blockPos3.up();
      }

      return blockPos3;
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, BlockPos blockPos2, boolean bl) {
      return blockPos2.equals(blockPos)
         ? true
         : !bl
            && clientPlayerEntity.isTouchingWater()
            && blockPos2.getX() == blockPos.getX()
            && blockPos2.getZ() == blockPos.getZ()
            && Math.abs(blockPos2.getY() - blockPos.getY()) <= 1;
   }

   public static BlockPos computeBlockPos(ClientPlayerEntity clientPlayerEntity) {
      return BlockPos.ofFloored(clientPlayerEntity.getX(), clientPlayerEntity.getY() + 0.2, clientPlayerEntity.getZ());
   }

   public void applyAux(MinecraftClient minecraftClient) {
      GameOptions gameOptions = minecraftClient.options;

      for (KeyBinding keyBinding2 : new KeyBinding[]{gameOptions.forwardKey, gameOptions.backKey, gameOptions.leftKey, gameOptions.rightKey, gameOptions.jumpKey, gameOptions.sprintKey, gameOptions.sneakKey}) {
         keyBinding2.setPressed(GuiComponent18.computeScreen(minecraftClient) == null && matches(minecraftClient, keyBinding2));
      }
   }

   public void applyCore(MinecraftClient minecraftClient) {
      this.blockPosNext = null;
      this.applyAux(minecraftClient);
      if (minecraftClient.interactionManager != null && minecraftClient.interactionManager.isBreakingBlock()) {
         minecraftClient.interactionManager.cancelBlockBreaking();
      }
   }

   public static boolean matches(MinecraftClient minecraftClient, KeyBinding keyBinding) {
      Key key = InputUtil.fromTranslationKey(keyBinding.getBoundKeyTranslationKey());
      if (key.equals(InputUtil.UNKNOWN_KEY)) {
         return false;
      } else {
         return key.getCategory() == net.minecraft.client.util.InputUtil.Type.MOUSE
            ? GuiComponent3.matchesAlt(1000 + GlComponent3.computeIntAlt(key.getCode()))
            : GuiComponent3.matchesAlt(GlComponent3.computeIntNext(key.getCode()));
      }
   }

   public boolean matchesNext(ItemStack itemStack) {
      return !itemStack.isEmpty() && this.getListAlt().contains(itemStack.getItem());
   }

   public List<Item> getListAlt() {
      List list2 = this.refAlt.refAlt.list;
      if (!list2.equals(this.listMain)) {
         this.listMain = List.copyOf(list2);
         LinkedHashSet set2 = new LinkedHashSet();

         for (String str : (Iterable<String>)list2) {
            Identifier id2 = Identifier.tryParse(str);
            if (id2 != null) {
               Optional opt = Registries.BLOCK.getOptionalValue(id2).<Item>map(Block::asItem).filter(item -> item != Items.AIR);
               opt.ifPresent(set2::add);
            }
         }

         this.listSub = List.copyOf(set2);
      }

      return this.listSub;
   }

   public int computeInt(PlayerInventory playerInventory) {
      int num = 0;

      for (int num2 = 0; num2 < PlayerInventory.getHotbarSize(); num2++) {
         ItemStack stack = playerInventory.getStack(num2);
         if (this.matchesNext(stack)) {
            num += stack.getCount();
         }
      }

      return num;
   }

   public void apply(ClientPlayerEntity clientPlayerEntity, BlockState blockState) {
      int num = this.computeInt(clientPlayerEntity.getInventory(), blockState, false);
      if (num >= 0) {
         clientPlayerEntity.getInventory().setSelectedSlot(num);
      }
   }

   public int computeInt(PlayerInventory playerInventory, BlockState blockState, boolean bl) {
      int num = -1;
      float fVal = bl ? 0.0F : 1.0F;

      for (int num2 = 0; num2 < PlayerInventory.getHotbarSize(); num2++) {
         ItemStack stack = playerInventory.getStack(num2);
         if (!this.matches(stack) && (!bl || stack.isSuitableFor(blockState))) {
            float fVal2 = stack.getMiningSpeedMultiplier(blockState);
            if (fVal2 > fVal) {
               fVal = fVal2;
               num = num2;
            }
         }
      }

      return num;
   }

   public boolean matches(ItemStack itemStack) {
      ErrComponent3 errComponent3 = this.refAlt.ref;
      return errComponent3.flagSub && itemStack.isDamageable() && itemStack.getMaxDamage() - itemStack.getDamage() <= errComponent3.countAlt;
   }

   public static boolean matches(PlayerInventory playerInventory, Predicate<ItemStack> predicate) {
      for (int num = 0; num < PlayerInventory.getHotbarSize(); num++) {
         if (predicate.test(playerInventory.getStack(num))) {
            return true;
         }
      }

      return false;
   }

   public static int computeInt(PlayerInventory playerInventory, Item item) {
      return computeInt(playerInventory, itemStack -> itemStack.isOf(item));
   }

   public static int computeInt(PlayerInventory playerInventory, Predicate<ItemStack> predicate) {
      int num = 0;

      for (int num2 = 0; num2 < 36; num2++) {
         ItemStack stack = playerInventory.getStack(num2);
         if (predicate.test(stack)) {
            num += stack.getCount();
         }
      }

      return num;
   }

   public boolean matches(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, Predicate<ItemStack> predicate) {
      PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();

      for (int num = PlayerInventory.getHotbarSize(); num < 36; num++) {
         if (predicate.test(playerInventory2.getStack(num))) {
            int num2 = 8;

            for (int num3 = 0; num3 < PlayerInventory.getHotbarSize(); num3++) {
               if (playerInventory2.getStack(num3).isEmpty()) {
                  num2 = num3;
                  break;
               }
            }

            apply(minecraftClient, clientPlayerEntity.playerScreenHandler.syncId, num, num2, SlotActionType.SWAP, clientPlayerEntity);
            return true;
         }
      }

      return false;
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity) {
      PlayerInventory playerInventory2 = clientPlayerEntity.getInventory();
      if (playerInventory2.getEmptySlot() >= 0) {
         return false;
      }

      for (int num = 0; num < 36; num++) {
         ItemStack stack = playerInventory2.getStack(num);
         if (stack.isOf(Items.RESPAWN_ANCHOR) && stack.getCount() < stack.getMaxCount()) {
            return false;
         }
      }

      return true;
   }

   public void updateAlt() {
      ArrayList list2 = new ArrayList();

      for (BlockPos blockPos3 : this.listAlt) {
         if (!blockPos3.equals(this.blockPosMain)) {
            list2.add(new EspComponent.Entry(EspComponent.Mode.REF, blockPos3, 1, this.setNext.contains(blockPos3) ? 7234664 : 12588063));
         }
      }

      if (this.blockPosMain != null) {
         list2.add(new EspComponent.Entry(EspComponent.Mode.REF, this.blockPosMain, 1, 16731482));
         if (this.refAlt.refAlt.flagMain) {
            list2.add(new EspComponent.Entry(EspComponent.Mode.REFAux, this.blockPosMain, 64, 16731482));
         }
      }

      if (this.refCore != null && (this.refSub == PerfComponent5.Mode.REFSub || this.refSub == PerfComponent5.Mode.REFCore)) {
         List list3 = this.refCore.listAlt();

         for (int num = this.count_37 + 1; num < Math.min(list3.size(), this.count_37 + 48); num++) {
            list2.add(new EspComponent.Entry(EspComponent.Mode.REFCore, ((PerfComponent2.Entry5)list3.get(num)).blockPosAlt(), 1, 15262435));
         }
      }

      this.listNext = List.copyOf(list2);
   }

   public static void apply(MinecraftClient minecraftClient, int i, int j, int k, SlotActionType slotActionType, ClientPlayerEntity clientPlayerEntity) {
      minecraftClient.interactionManager.clickSlot(i, j, k, slotActionType, clientPlayerEntity);
   }

   public static boolean matches(FluidState fluidState) {
      return (Boolean)fluidState.get(FlowableFluid.FALLING);
   }

   public record Entry(String text, int count, long longVal, int countAlt, int countNext) {

      public String textAlt() {
         return this.text;
      }

      public int countNextAlt() {
         return this.count;
      }

      public long longValAlt() {
         return this.longVal;
      }

      public int getIntAlt() {
         return this.countAlt;
      }

      public int getInt() {
         return this.countNext;
      }
   }

   public record Entry2(BlockPos blockPos, Direction direction, Vec3d vec3d) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public Direction directionAlt() {
         return this.direction;
      }

      public Vec3d vec3dAlt() {
         return this.vec3d;
      }
   }

   public record Entry3(PerfComponent2.Entry ref, boolean flag, boolean flagAlt) {
      public static final PerfComponent5.Entry3 REF = new PerfComponent5.Entry3((PerfComponent2.Entry)null, false, true);

      public PerfComponent2.Entry refAlt() {
         return this.ref;
      }

      public boolean flagAltAlt() {
         return this.flag;
      }

      public boolean check() {
         return this.flagAlt;
      }
   }

   public record Entry4(BlockPos blockPos, float amount, String text) {

      public BlockPos blockPosAlt() {
         return this.blockPos;
      }

      public float amountAlt() {
         return this.amount;
      }

      public String textAlt() {
         return this.text;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra,
      REFCore,
      REFAux,
      REF_8;

      public static PerfComponent5.Mode[] get() {
         return new PerfComponent5.Mode[]{REF, REFAlt, REFNext, REFMain, REFSub, REFExtra, REFCore, REFAux, REF_8};
      }
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext;

      public static PerfComponent5.Mode2[] get() {
         return new PerfComponent5.Mode2[]{REF, REFAlt, REFNext};
      }
   }

   public enum Mode3 {
      REF,
      REFAlt,
      REFNext;

      public static PerfComponent5.Mode3[] get() {
         return new PerfComponent5.Mode3[]{REF, REFAlt, REFNext};
      }
   }
}
