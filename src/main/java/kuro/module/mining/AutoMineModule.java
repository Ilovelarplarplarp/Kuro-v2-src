package kuro.module.mining;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Predicate;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.core.select.SelectComponent;
import kuro.core.time.TimeComponent3;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.hud.widget.WidgetComponent4;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.input.InputComponent2;
import kuro.input.InputComponent7;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent27;
import kuro.render.gui.GuiComponent4;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AutoMineModule extends RegistryComponent4 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final int COUNT = 100000;
   public static final float AMOUNT = 6.0F;
   public static final float AMOUNTAlt = 45.0F;
   public static final int COUNTAlt = 0;
   public static final int COUNTNext = 10;
   public static final int COUNTMain = 40;
   public static final int COUNTSub = 40;
   public static final int COUNTExtra = 80;
   public static final int COUNTCore = 3;
   public static final double VALUE = 64.0;
   public static final double VALUEAlt = 4096.0;
   public static BlockPos blockPos;
   public static BlockPos blockPosAlt;
   public static int count;
   public final WorldComponent3<AutoMineModule.Mode2> ref = new WorldComponent3<>(
      "Mode", "CLEAR mines the whole box. TUNNEL mines from pos1 toward pos2.", AutoMineModule.Mode2.REF
   );
   public final WorldComponent3<AutoMineModule.Mode> refAlt = new WorldComponent3<>(
      "Pattern", "SWEEP clears lane by lane (recommended). NEAREST mines whatever is closest.", AutoMineModule.Mode.REF
   );
   public final WorldComponent8 refNext = new WorldComponent8(
      "Dig Top Down", "Clear the highest layer first so the bot digs down instead of towering up every layer", true
   );
   public final WorldComponent10 refMain = new WorldComponent10("Tunnel Width", "Tunnel cross-section width", 1.0, 1.0, 5.0, 1.0);
   public final WorldComponent10 refSub = new WorldComponent10("Tunnel Height", "Tunnel cross-section height", 2.0, 1.0, 4.0, 1.0);
   public final WorldComponent10 refExtra = new WorldComponent10("Break Range", "Maximum distance to mine a block", 4.5, 2.0, 6.0, 0.1);
   public final WorldComponent10 refCore = new WorldComponent10("Aim Speed", "Rotation speed; 10 or higher is an instant snap", 7.0, 1.0, 20.0, 0.1);
   public final WorldComponent8 refAux = new WorldComponent8("Auto Walk", "Walk toward the next block automatically", true);
   public final WorldComponent8 ref_8 = new WorldComponent8("Auto Place", "Bridge gaps and pillar up using blocks from your hotbar", true);
   public final WorldComponent10 ref_9 = new WorldComponent10("Max Fall", "Largest safe drop Auto Walk will step off", 3.0, 1.0, 8.0, 1.0);
   public final WorldComponent8 ref_10 = new WorldComponent8("Avoid Hazards", "Never walk or drop into lava, fire, magma, cactus and similar blocks", true);
   public final WorldComponent8 ref_11 = new WorldComponent8("Best Tool", "Switch to the fastest hotbar tool before mining", true);
   public final WorldComponent8 ref_12 = new WorldComponent8("3x3 Pickaxe", "Use DonutSMP Shard/Amethyst pickaxes as 3x3 drills", true);
   public final WorldComponent8 ref_13 = new WorldComponent8("Skip Liquids", "Do not try to mine fluid blocks", true);
   public final WorldComponent10 ref_14 = new WorldComponent10("Place Delay", "Ticks between block placements", 2.0, 0.0, 20.0, 1.0);
   public final WorldComponent10 ref_15 = new WorldComponent10(
      "Break Delay", "Extra ticks between block breaks (vanilla already has its own post-break delay)", 0.0, 0.0, 10.0, 1.0
   );
   public final WorldComponent8 ref_16 = new WorldComponent8("Render Selection", "Draw the selected area and the block being mined", true);
   public final WorldComponent5 ref_17 = new WorldComponent5("Pos1", "Saved corner 1", "");
   public final WorldComponent5 ref_18 = new WorldComponent5("Pos2", "Saved corner 2", "");
   public final Set<BlockPos> set = new HashSet<>();
   public final Map<Integer, List<BlockPos>> map = new HashMap<>();
   public final TreeMap<Integer, Integer> treeMap = new TreeMap<>();
   public final List<BlockPos> list = new ArrayList<>();
   public final Map<BlockPos, Integer> mapAlt = new HashMap<>();
   public final Map<BlockPos, Integer> mapNext = new HashMap<>();
   public final List<BlockPos> listAlt = new ArrayList<>();
   public int countAlt;
   public int countNext = Integer.MIN_VALUE;
   public int countMain = -1;
   public boolean flag;
   public BlockPos blockPosNext;
   public BlockPos blockPosMain;
   public Direction direction;
   public boolean flagAlt;
   public Vec3d vec3d;
   public BlockPos blockPosSub;
   public BlockPos blockPosExtra;
   public int countSub;
   public int countExtra;
   public int countCore;
   public int countAux;
   public int count_8;
   public int count_9;
   public int count_10;
   public boolean flagNext;
   public boolean flagMain;
   public boolean flagSub;
   public int count_11;
   public double value;
   public double valueAlt;
   public int count_12 = Integer.MIN_VALUE;
   public double valueNext;
   public double valueMain;
   public double valueSub;

   public AutoMineModule() {
      super("AutoMine", "Mines a selected area or tunnel with a persistent silent aim, ordered sweeping and auto bridging", RegistryMode.REFSub);
      this.refAlt.compute(() -> this.ref.matches(AutoMineModule.Mode2.REF));
      this.refNext.compute(() -> this.ref.matches(AutoMineModule.Mode2.REF) && this.refAlt.matches(AutoMineModule.Mode.REF));
      this.refMain.compute(() -> this.ref.matches(AutoMineModule.Mode2.REFAlt));
      this.refSub.compute(() -> this.ref.matches(AutoMineModule.Mode2.REFAlt));
      this.ref_9.compute(this.refAux::getBoolean);
      this.ref.computeAlt(arg -> this.updateCore());
      this.refAlt.computeAlt(arg -> this.updateCore());
      this.refNext.computeAlt(boolean_ -> this.updateCore());
      this.refMain.computeAlt(double_ -> this.updateCore());
      this.refSub.computeAlt(double_ -> this.updateCore());
      this.ref_17.compute(() -> false);
      this.ref_18.compute(() -> false);
      this.ref_17.compute(string -> {
         blockPos = computeBlockPos(string);
         count++;
      });
      this.ref_18.compute(string -> {
         blockPosAlt = computeBlockPos(string);
         count++;
      });
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_9,
         this.ref_10,
         this.ref_8,
         this.ref_11,
         this.ref_12,
         this.ref_13,
         this.ref_14,
         this.ref_15,
         this.ref_16,
         this.ref_17,
         this.ref_18
      );
   }

   public static void applyExtra(BlockPos blockPos) {
      AutoMineModule.blockPos = blockPos == null ? null : blockPos.toImmutable();
      count++;
      AutoMineModule autoMineModule = RegistryComponent.REF.compute(AutoMineModule.class);
      if (autoMineModule != null) {
         autoMineModule.ref_17.apply(formatText(blockPos));
      }

      update_14();
   }

   public static void applySub(BlockPos blockPos) {
      blockPosAlt = blockPos == null ? null : blockPos.toImmutable();
      count++;
      AutoMineModule autoMineModule = RegistryComponent.REF.compute(AutoMineModule.class);
      if (autoMineModule != null) {
         autoMineModule.ref_18.apply(formatText(blockPos));
      }

      update_14();
   }

   public static String formatText(BlockPos blockPos) {
      return blockPos == null ? "" : blockPos.getX() + " " + blockPos.getY() + " " + blockPos.getZ();
   }

   public static BlockPos computeBlockPos(String string) {
      if (string != null && !string.isBlank()) {
         String[] strArr = string.trim().split("\\s+");
         if (strArr.length != 3) {
            return null;
         }

         try {
            return new BlockPos(Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1]), Integer.parseInt(strArr[2]));
         } catch (NumberFormatException numberFormatException) {
            return null;
         }
      } else {
         return null;
      }
   }

   public void updateCore() {
      if (this.check_36()) {
         this.countMain = -1;
         this.flag = false;
      }
   }

   public static void update_14() {
      try {
         WidgetComponent4.get().updateExtra();
      } catch (Throwable err) {
      }
   }

   public static BlockPos getBlockPosNext() {
      return blockPos;
   }

   public static BlockPos getBlockPosSub() {
      return blockPosAlt;
   }

   public static boolean check() {
      return blockPos != null && blockPosAlt != null;
   }

   public static boolean checkAlt() {
      AutoMineModule autoMineModule = RegistryComponent.REF.compute(AutoMineModule.class);
      return autoMineModule != null && autoMineModule.blockPosMain != null;
   }

   @Override
   public void update() {
      this.updateNext();
      blockPos = computeBlockPos(this.ref_17.getText());
      blockPosAlt = computeBlockPos(this.ref_18.getText());
      if (!check()) {
         GuiComponent27.applyAlt("AutoMine: set .pos1 and .pos2 first");
         this.applyExt(false);
      }
   }

   @Override
   public void updateAlt() {
      this.updateMain();
      this.update_18();
      RenderComponent9.apply(this);
      if (MC.player != null) {
         InputComponent11.apply(MC.player.getYaw(), MC.player.getPitch(), 10.0F, 20);
      }

      InputComponent11.updateCore();
      TimeComponent3.updateNext();
      this.updateNext();
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      if (this.check_36()) {
         this.applyExt(false);
      }
   }

   public void updateNext() {
      this.update_11();
      this.countSub = 0;
      this.countExtra = 0;
      this.countCore = 0;
      this.countAux = 0;
      this.count_8 = 0;
      this.flagMain = false;
      this.flagSub = false;
      this.count_11 = 0;
      this.value = 0.0;
      this.valueAlt = 0.0;
      this.count_12 = Integer.MIN_VALUE;
      this.blockPosSub = null;
      this.blockPosExtra = null;
      this.countMain = -1;
      this.flag = false;
      this.count_9 = 0;
      this.count_10 = 0;
      this.flagNext = false;
      this.valueNext = this.valueMain = this.valueSub = 0.0;
   }

   public void update_11() {
      this.updateMain();
      this.set.clear();
      this.map.clear();
      this.treeMap.clear();
      this.list.clear();
      this.listAlt.clear();
      this.countAlt = 0;
      this.countNext = Integer.MIN_VALUE;
      this.mapAlt.clear();
      this.mapNext.clear();
      this.blockPosNext = null;
      this.blockPosMain = null;
      this.direction = null;
      this.flagAlt = false;
      this.vec3d = null;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext()) {
         if (MC.player != null && MC.world != null && MC.interactionManager != null) {
            if (GuiComponent18.matches(MC)) {
               this.updateExtra();
            } else {
               this.count_8++;
               if (this.countSub > 0) {
                  this.countSub--;
               }

               if (this.countExtra > 0) {
                  this.countExtra--;
               }

               if (!this.flag || this.countMain != count) {
                  if (!check()) {
                     GuiComponent27.applyAlt("AutoMine: set .pos1 and .pos2 first");
                     this.applyExt(false);
                     return;
                  }

                  this.update_13();
                  this.countMain = count;
                  this.flag = true;
                  if (this.set.isEmpty()) {
                     GuiComponent27.applyAlt("AutoMine: nothing to mine in that area");
                     this.applyExt(false);
                     return;
                  }

                  GuiComponent27.applyNext("AutoMine: " + this.set.size() + " blocks queued");
               }

               if (this.countCore-- <= 0) {
                  this.updateEx();
                  this.countCore = 40;
               }

               if (this.set.isEmpty()) {
                  this.updateExt();
               } else {
                  this.vec3d = null;
                  if (this.blockPosNext != null && (!this.set.contains(this.blockPosNext) || !this.matches_22(this.blockPosNext))) {
                     this.blockPosNext = null;
                  }

                  if (this.blockPosNext == null) {
                     this.blockPosNext = this.getBlockPos();
                     if (this.blockPosNext == null && !this.set.isEmpty()) {
                        this.mapAlt.clear();
                        this.blockPosNext = this.getBlockPos();
                     }

                     if (this.blockPosNext == null) {
                        if (this.set.isEmpty()) {
                           this.updateExt();
                        } else {
                           GuiComponent27.apply("AutoMine: " + this.set.size() + " blocks are unreachable, stopping");
                           this.applyExt(false);
                        }

                        return;
                     }

                     this.countAux = 0;
                     this.blockPosExtra = this.blockPosNext;
                  }

                  this.update_19();
                  boolean flag2 = this.matches_13(this.blockPosNext);
                  if (!flag2 && this.matches(this.blockPosNext, 1.5)) {
                     flag2 = this.matchesAlt(this.blockPosNext);
                  }

                  if (!flag2) {
                     this.applyAlt(this.blockPosNext);
                  }

                  if (this.countAux > 40) {
                     this.update_16();
                  }
               }
            }
         }
      }
   }

   public boolean matches(BlockPos blockPos, double d) {
      if (MC.player != null && blockPos != null) {
         double dVal = this.getDouble() * d;
         return MC.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(blockPos)) <= dVal * dVal;
      } else {
         return false;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (MC.player != null) {
            if (!GuiComponent18.matches(MC)) {
               Vec3d vec = this.getVec3d();
               this.vec3d = null;
               if (vec != null) {
                  float[] fValArr = InputComponent2.compute(MC.player.getEyePos(), vec);
                  InputComponent11.apply(fValArr[0], fValArr[1], this.refCore.getFloat(), 20);
               }
            }
         }
      }
   }

   public void update_19() {
      ClientPlayerEntity player2 = MC.player;
      boolean flag2 = Math.abs(player2.getX() - this.valueNext) > 0.01
         || Math.abs(player2.getY() - this.valueMain) > 0.01
         || Math.abs(player2.getZ() - this.valueSub) > 0.01;
      boolean flag3 = this.blockPosMain != null || this.countSub > 0 || !this.blockPosNext.equals(this.blockPosExtra);
      if (!flag2 && !flag3) {
         this.countAux++;
      } else {
         this.countAux = 0;
      }

      this.valueNext = player2.getX();
      this.valueMain = player2.getY();
      this.valueSub = player2.getZ();
      this.blockPosExtra = this.blockPosNext;
   }

   public void update_16() {
      BlockPos blockPos5 = this.blockPosNext;
      this.countAux = 0;
      if (blockPos5 != null) {
         this.updateMain();
         this.blockPosMain = null;
         this.direction = null;
         this.flagAlt = false;
         this.blockPosNext = null;
         int num = this.mapNext.merge(blockPos5, 1, Integer::sum);
         if (num >= 3) {
            this.applyAux(blockPos5);
         } else {
            this.mapAlt.put(blockPos5, this.count_8 + 80);
         }
      }
   }

   public void applyAux(BlockPos blockPos) {
      if (this.set.contains(blockPos)) {
         this.applyMain(blockPos);
         this.count_9++;
         if (this.count_10 < 5) {
            this.count_10++;
            GuiComponent27.apply("AutoMine: skipping unreachable block at " + blockPos.getX() + " " + blockPos.getY() + " " + blockPos.getZ());
         }
      }
   }

   public void updateExtra() {
      this.update_17();
      this.updateMain();
      this.blockPosMain = null;
      this.direction = null;
      this.flagAlt = false;
      this.vec3d = null;
   }

   public void updateExt() {
      if (this.count_9 > 0) {
         GuiComponent27.apply("AutoMine finished (" + this.count_9 + " unreachable blocks skipped)");
      } else {
         GuiComponent27.applyNext("AutoMine finished");
      }

      this.applyExt(false);
   }

   public void update_13() {
      this.update_11();
      if (check() && MC.world != null) {
         BlockPos blockPos5 = blockPos;
         BlockPos blockPos6 = blockPosAlt;
         if (this.ref.matches(AutoMineModule.Mode2.REF)) {
            this.applyAlt(blockPos5, blockPos6);
         } else {
            this.apply(blockPos5, blockPos6);
         }
      }
   }

   public void applyAlt(BlockPos blockPos, BlockPos blockPos2) {
      int num = Math.min(blockPos.getX(), blockPos2.getX());
      int num2 = Math.max(blockPos.getX(), blockPos2.getX());
      int num3 = Math.min(blockPos.getY(), blockPos2.getY());
      int num4 = Math.max(blockPos.getY(), blockPos2.getY());
      int num5 = Math.min(blockPos.getZ(), blockPos2.getZ());
      int num6 = Math.max(blockPos.getZ(), blockPos2.getZ());

      for (BlockPos blockPos5 : BlockPos.iterate(num, num3, num5, num2, num4, num6)) {
         if (this.set.size() >= 100000) {
            GuiComponent27.applyAlt("AutoMine: area is too large (max 100000 blocks)");
            this.update_11();
            return;
         }

         this.applyNext(blockPos5);
      }
   }

   public void apply(BlockPos blockPos, BlockPos blockPos2) {
      int num = blockPos2.getX() - blockPos.getX();
      int num2 = blockPos2.getZ() - blockPos.getZ();
      boolean flag2 = Math.abs(num) >= Math.abs(num2);
      int num3 = Math.abs(flag2 ? num : num2);
      int num4 = Integer.signum(flag2 ? num : num2);
      if (num4 == 0) {
         num4 = 1;
      }

      int num5 = this.refMain.getInt();
      int num6 = this.refSub.getInt();
      int num7 = num5 / 2;

      for (int num8 = 0; num8 <= num3; num8++) {
         int num9 = blockPos.getY() + Math.round((blockPos2.getY() - blockPos.getY()) * ((float)num8 / Math.max(1, num3)));
         int num10 = flag2 ? blockPos.getX() + num8 * num4 : blockPos.getX();
         int num11 = flag2 ? blockPos.getZ() : blockPos.getZ() + num8 * num4;

         for (int num12 = -num7; num12 <= num5 - 1 - num7; num12++) {
            for (int num13 = 0; num13 < num6; num13++) {
               if (this.set.size() >= 100000) {
                  GuiComponent27.applyAlt("AutoMine: tunnel is too large (max 100000 blocks)");
                  this.update_11();
                  return;
               }

               this.applyNext(new BlockPos(num10 + (flag2 ? 0 : num12), num9 + num13, num11 + (flag2 ? num12 : 0)));
            }
         }
      }

      this.listAlt.addAll(this.list);
      this.countAlt = 0;
   }

   public void applyNext(BlockPos blockPos) {
      if (blockPos != null && this.matchesExtra(blockPos)) {
         BlockPos blockPos5 = blockPos.toImmutable();
         if (this.set.add(blockPos5)) {
            if (this.ref.matches(AutoMineModule.Mode2.REF)) {
               this.map.computeIfAbsent(blockPos5.getY(), integer -> new ArrayList<>()).add(blockPos5);
               this.treeMap.merge(blockPos5.getY(), 1, Integer::sum);
            } else {
               this.list.add(blockPos5);
            }
         }
      }
   }

   public void updateEx() {
      if (MC.world != null) {
         boolean flag2 = false;
         Iterator iter = this.set.iterator();

         while (iter.hasNext()) {
            BlockPos blockPos5 = (BlockPos)iter.next();
            if (!this.matches_22(blockPos5)) {
               iter.remove();
               this.apply(blockPos5);
               flag2 = true;
            }
         }

         if (flag2) {
            this.mapAlt.keySet().removeIf(blockPos -> !this.set.contains(blockPos));
            this.mapNext.keySet().removeIf(blockPos -> !this.set.contains(blockPos));
         }
      }
   }

   public BlockPos getBlockPos() {
      if (this.set.isEmpty() || MC.player == null) {
         return null;
      }

      if (this.ref.matches(AutoMineModule.Mode2.REF) && this.refAlt.matches(AutoMineModule.Mode.REF)) {
         return this.getBlockPosAlt();
      }

      if (this.ref.matches(AutoMineModule.Mode2.REFAlt)) {
         BlockPos blockPos5 = this.getBlockPosMain();
         if (blockPos5 != null) {
            return blockPos5;
         }
      }

      return this.computeBlockPos(blockPos -> true);
   }

   public BlockPos getBlockPosAlt() {
      if (this.treeMap.isEmpty()) {
         return null;
      }

      int num = this.refNext.getBoolean() ? this.treeMap.lastKey() : this.treeMap.firstKey();
      if (num != this.countNext) {
         this.countNext = num;
         this.apply(num);
      }

      BlockPos blockPos5 = this.getBlockPosMain();
      if (blockPos5 != null) {
         return blockPos5;
      }

      this.apply(num);
      blockPos5 = this.getBlockPosMain();
      return blockPos5 != null ? blockPos5 : this.computeBlockPos(blockPos -> blockPos.getY() == num);
   }

   public void apply(int i) {
      this.listAlt.clear();
      this.countAlt = 0;
      List list2 = this.map.get(i);
      if (list2 != null && !list2.isEmpty() && MC.player != null) {
         ArrayList list3 = new ArrayList(list2.size());

         for (BlockPos blockPos5 : (Iterable<BlockPos>)list2) {
            if (this.set.contains(blockPos5)) {
               list3.add(blockPos5);
            }
         }

         this.listAlt.addAll(MiningComponent.computeList(list3, i, MC.player.getX(), MC.player.getZ()));
      }
   }

   public BlockPos getBlockPosMain() {
      while (this.countAlt < this.listAlt.size() && !this.set.contains(this.listAlt.get(this.countAlt))) {
         this.countAlt++;
      }

      for (int num = this.countAlt; num < this.listAlt.size(); num++) {
         BlockPos blockPos5 = this.listAlt.get(num);
         if (this.set.contains(blockPos5)) {
            if (!this.matches_22(blockPos5)) {
               this.applyMain(blockPos5);
            } else if (this.mapAlt.getOrDefault(blockPos5, 0) <= this.count_8) {
               return blockPos5;
            }
         }
      }

      return null;
   }

   public BlockPos computeBlockPos(Predicate<BlockPos> predicate) {
      if (MC.player != null && !this.set.isEmpty()) {
         Vec3d vec = MC.player.getEyePos();
         BlockPos blockPos5 = null;
         double dVal = Double.MAX_VALUE;

         for (BlockPos blockPos6 : this.set) {
            if ((predicate == null || predicate.test(blockPos6)) && this.mapAlt.getOrDefault(blockPos6, 0) <= this.count_8) {
               double dVal2 = vec.squaredDistanceTo(Vec3d.ofCenter(blockPos6));
               if (dVal2 < dVal) {
                  dVal = dVal2;
                  blockPos5 = blockPos6;
               }
            }
         }

         return blockPos5;
      } else {
         return null;
      }
   }

   public void applyMain(BlockPos blockPos) {
      if (blockPos != null) {
         if (this.set.remove(blockPos)) {
            this.apply(blockPos);
         }
      }
   }

   public void apply(BlockPos blockPos) {
      this.mapAlt.remove(blockPos);
      this.mapNext.remove(blockPos);
      Integer numObj = this.treeMap.get(blockPos.getY());
      if (numObj != null) {
         if (numObj <= 1) {
            this.treeMap.remove(blockPos.getY());
         } else {
            this.treeMap.put(blockPos.getY(), numObj - 1);
         }
      }

      if (blockPos.equals(this.blockPosNext)) {
         this.blockPosNext = null;
      }

      if (blockPos.equals(this.blockPosExtra)) {
         this.blockPosExtra = null;
      }

      if (blockPos.equals(this.blockPosMain)) {
         this.updateMain();
         this.blockPosMain = null;
         this.direction = null;
         this.flagAlt = false;
      }
   }

   public boolean matches_13(BlockPos blockPos) {
      return blockPos != null && this.countSub <= 0 ? this.matches_16(blockPos) : false;
   }

   public boolean matchesAlt(BlockPos blockPos) {
      if (this.countSub <= 0 && MC.player != null && MC.world != null) {
         Vec3d vec = MC.player.getEyePos();
         Vec3d vec2 = Vec3d.ofCenter(blockPos);
         BlockHitResult blockHitResult = this.computeBlockHitResult(vec, vec2);
         if (blockHitResult != null && !blockHitResult.getBlockPos().equals(blockPos)) {
            BlockPos blockPos5 = blockHitResult.getBlockPos();
            if (this.matchesExtra(blockPos5) && this.matches_17(blockPos5)) {
               double dVal = this.getDouble();
               return vec.squaredDistanceTo(Vec3d.ofCenter(blockPos5)) > dVal * dVal ? false : this.matches_16(blockPos5);
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean matches_16(BlockPos blockPos) {
      if (blockPos == null || MC.player == null || MC.world == null || MC.interactionManager == null) {
         return false;
      }

      if (this.countSub > 0) {
         return false;
      }

      if (!this.matchesExtra(blockPos)) {
         if (blockPos.equals(this.blockPosMain)) {
            this.updateMain();
            this.blockPosMain = null;
            this.direction = null;
            this.flagAlt = false;
         }

         this.applyMain(blockPos);
         return false;
      } else {
         double dVal = this.getDouble();
         Vec3d vec = MC.player.getEyePos();
         Vec3d vec2 = Vec3d.ofCenter(blockPos);
         if (vec.squaredDistanceTo(vec2) > dVal * dVal) {
            return false;
         }

         if (!this.matches_12(blockPos)) {
            if (blockPos.equals(this.blockPosMain)) {
               this.updateMain();
               this.blockPosMain = null;
               this.direction = null;
               this.flagAlt = false;
            }

            return false;
         } else {
            Direction dir;
            if (blockPos.equals(this.blockPosMain) && this.direction != null) {
               dir = this.direction;
            } else {
               BlockHitResult blockHitResult = this.computeBlockHitResult(vec, vec2);
               if (blockHitResult != null && !blockHitResult.getBlockPos().equals(blockPos)) {
                  return false;
               }

               dir = blockHitResult != null ? blockHitResult.getSide() : this.computeDirection(blockPos, vec);
            }

            Vec3d vec3 = this.computeVec3d(blockPos, dir);
            this.vec3d = vec3;
            if (blockPos.equals(this.blockPosMain)) {
               if (this.flagMain) {
                  this.applyAlt(false);
               }

               if (this.ref_11.getBoolean()) {
                  this.applyCore(blockPos);
               }

               boolean flag2 = MC.interactionManager.updateBlockBreakingProgress(blockPos, this.direction);
               GlComponent5.apply(MC.player, Hand.MAIN_HAND);
               if (MC.world.getBlockState(blockPos).isAir()) {
                  Direction dir2 = this.direction;
                  boolean flag3 = this.flagAlt;
                  this.blockPosMain = null;
                  this.direction = null;
                  this.flagAlt = false;
                  this.vec3d = null;
                  this.countSub = Math.max(this.ref_15.getInt(), 0);
                  this.applyMain(blockPos);
                  if (flag3 && dir2 != null) {
                     this.apply(blockPos, dir2);
                  }

                  this.blockPosNext = null;
                  return true;
               } else if (!flag2) {
                  this.blockPosMain = null;
                  this.direction = null;
                  this.flagAlt = false;
                  this.countSub = 1;
                  return false;
               } else {
                  return true;
               }
            } else {
               if (!this.matchesAlt(vec3)) {
                  this.updateMain();
                  this.blockPosMain = null;
                  this.direction = null;
                  this.flagAlt = false;
                  this.update_17();
                  return true;
               }

               this.updateMain();
               if (this.ref_11.getBoolean()) {
                  this.applyCore(blockPos);
               }

               this.flagAlt = this.ref_12.getBoolean() && matches(MC.player.getMainHandStack());
               if (!MC.interactionManager.attackBlock(blockPos, dir)) {
                  this.countSub = 1;
                  this.flagAlt = false;
                  return false;
               } else {
                  this.blockPosMain = blockPos;
                  this.direction = dir;
                  this.update_17();
                  GlComponent5.apply(MC.player, Hand.MAIN_HAND);
                  return true;
               }
            }
         }
      }
   }

   public boolean matches(Vec3d vec3d) {
      if (MC.player != null && InputComponent17.checkAlt()) {
         float[] fValArr = InputComponent2.compute(MC.player.getEyePos(), vec3d);
         return InputComponent17.matches(fValArr[0], fValArr[1], 6.0F);
      } else {
         return true;
      }
   }

   public boolean matchesAlt(Vec3d vec3d) {
      if (MC.player != null && InputComponent17.checkAlt()) {
         float[] fValArr = InputComponent2.compute(MC.player.getEyePos(), vec3d);
         return InputComponent17.matches(fValArr[0], fValArr[1], 45.0F);
      } else {
         return true;
      }
   }

   public void applyCore(BlockPos blockPos) {
      if (MC.player != null && MC.world != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         int num = -1;
         if (this.ref_12.getBoolean()) {
            num = SelectComponent.computeInt(AutoMineModule::matches);
         }

         if (num < 0) {
            num = InputComponent7.computeInt(state);
         }

         if (num >= 0) {
            GuiComponent12.applyAlt(num);
         }
      }
   }

   public static boolean matches(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty() && itemStack.isIn(ItemTags.PICKAXES)) {
         String str = itemStack.getName().getString().toLowerCase(Locale.ROOT);
         return str.contains("shard pickaxe") || str.contains("amethyst pickaxe") || str.contains("drill");
      } else {
         return false;
      }
   }

   public void apply(BlockPos blockPos, Direction direction) {
      if (MC.world != null) {
         int num = this.count_8 + 10;

         for (BlockPos blockPos5 : MiningComponent.computeList(blockPos, direction)) {
            if (!blockPos5.equals(blockPos) && this.set.contains(blockPos5)) {
               BlockState state = MC.world.getBlockState(blockPos5);
               if (!state.isAir() && !state.isReplaceable()) {
                  this.mapAlt.merge(blockPos5, num, Math::max);
               }
            }
         }
      }
   }

   public void applyAlt(BlockPos blockPos) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && MC.world != null && blockPos != null) {
         if (!this.refAux.getBoolean()) {
            this.updateSub();
         } else {
            BlockPos blockPos5 = player2.getBlockPos();
            double dVal = blockPos.getX() + 0.5 - player2.getX();
            double dVal2 = blockPos.getZ() + 0.5 - player2.getZ();
            double dVal3 = Math.hypot(dVal, dVal2);
            int num = blockPos.getY() - blockPos5.getY();
            if (player2.isOnGround() && this.matches_18(blockPos5)) {
               this.update_17();
               this.applyAlt(false);
               boolean flag2 = blockPos.getY() >= blockPos5.getY();
               if (!flag2 || this.matchesEx(blockPos5)) {
                  this.apply(dVal, dVal2, false);
               } else if (this.ref_8.getBoolean() && this.countExtra == 0 && this.matches_23(blockPos5.down()) && this.matchesCore(blockPos5.down())) {
                  this.countExtra = Math.max(this.ref_14.getInt(), 1);
                  this.count_11 = 0;
               } else if (++this.count_11 > 6) {
                  this.count_11 = 0;
                  this.apply(dVal, dVal2, false);
               }
            } else if (num >= 2) {
               if (dVal3 > 2.2) {
                  this.apply(blockPos, blockPos5, dVal, dVal2);
               } else {
                  this.update_15();
               }
            } else if (num <= -2) {
               if (dVal3 > 2.5) {
                  this.apply(blockPos, blockPos5, dVal, dVal2);
               } else {
                  this.applyNext(blockPos5, blockPos);
               }
            } else if (dVal3 <= 1.2) {
               if (num <= -1) {
                  this.applyNext(blockPos5, blockPos);
               } else {
                  this.update_17();
               }
            } else {
               this.apply(blockPos, blockPos5, dVal, dVal2);
            }
         }
      }
   }

   public void apply(BlockPos blockPos, BlockPos blockPos2, double d, double e) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         int num = Math.abs(d) >= Math.abs(e) ? Integer.signum((int)Math.round(d)) : 0;
         int num2 = num == 0 ? Integer.signum((int)Math.round(e)) : 0;
         if (num == 0 && num2 == 0) {
            this.update_17();
         } else {
            BlockPos blockPos5 = blockPos2.add(num, 0, num2);
            BlockPos blockPos6 = blockPos5.up();
            if (!this.matches_19(blockPos5)) {
               if (!this.set.contains(blockPos5) && this.matches(blockPos5, blockPos6, blockPos, blockPos2)) {
                  this.apply(d, e);
                  this.applyAlt(player2.isOnGround());
               } else if (!this.matchesExt(blockPos5)) {
                  this.update_17();
               }
            } else if (!this.matches_19(blockPos6)) {
               if (!this.matchesExt(blockPos6)) {
                  if (this.matches(blockPos5, blockPos6, blockPos, blockPos2)) {
                     this.apply(d, e);
                     this.applyAlt(player2.isOnGround());
                  } else {
                     this.update_17();
                  }
               }
            } else {
               BlockPos blockPos7 = blockPos5.down();
               if (this.matches_11(blockPos7)) {
                  if (this.ref_8.getBoolean() && this.countExtra == 0 && this.matches_14(blockPos5)) {
                     this.update_17();
                  } else if (!this.matchesExt(blockPos7)) {
                     this.update_17();
                  }
               } else if (!this.matches_15(blockPos5)) {
                  boolean flag2 = blockPos.getY() >= blockPos2.getY();
                  if (flag2 && this.ref_8.getBoolean() && this.countExtra == 0 && this.matches_14(blockPos5)) {
                     this.update_17();
                  } else if (this.matchesEx(blockPos5)) {
                     this.apply(d, e, false);
                  } else if (this.ref_8.getBoolean() && this.countExtra == 0 && this.matches_14(blockPos5)) {
                     this.update_17();
                  } else {
                     this.update_17();
                     if (blockPos.getY() < blockPos2.getY()) {
                        this.applyNext(blockPos2, blockPos);
                     }
                  }
               } else {
                  this.apply(d, e);
                  boolean flag3 = player2.horizontalCollision && player2.isOnGround() && blockPos.getY() > blockPos2.getY();
                  this.applyAlt(flag3);
               }
            }
         }
      }
   }

   public void apply(double d, double e) {
      this.apply(d, e, true);
   }

   public void apply(double d, double e, boolean bl) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         double dVal = Math.hypot(d, e);
         if (dVal > 1.0E-4) {
            double dVal2 = d / dVal;
            double dVal3 = e / dVal;
            if (this.matches(dVal2, dVal3)) {
               TimeComponent3.update();
               return;
            }

            double dVal4 = dVal2 * this.value + dVal3 * this.valueAlt;
            if (dVal4 < -0.5 && this.count_8 - this.count_12 <= 2) {
               TimeComponent3.update();
               return;
            }

            this.value = dVal2;
            this.valueAlt = dVal3;
            this.count_12 = this.count_8;
         }

         this.apply(dVal > 8.0);
         TimeComponent3.apply(d, e, List.of(), bl && player2.isOnGround(), player2.getYaw());
      }
   }

   public boolean matches(double d, double e) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && MC.world != null && this.ref_10.getBoolean()) {
         for (double dVal : new double[]{0.35, 0.75, 1.05}) {
            double dVal2 = player2.getX() + d * dVal;
            double dVal3 = player2.getZ() + e * dVal;
            BlockPos blockPos5 = BlockPos.ofFloored(dVal2, player2.getY() + 0.05, dVal3);
            if (this.matches_11(blockPos5) || this.matches_11(blockPos5.up()) || this.matchesAux(blockPos5)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean matchesAux(BlockPos blockPos) {
      for (int num = 1; num <= this.ref_9.getInt(); num++) {
         BlockPos blockPos5 = blockPos.down(num);
         BlockState state = MC.world.getBlockState(blockPos5);
         if (this.matches(state)) {
            return true;
         }

         if (!state.isAir() && !state.isReplaceable() && state.getFluidState().isEmpty() && !state.getCollisionShape(MC.world, blockPos5).isEmpty()) {
            return false;
         }
      }

      return false;
   }

   public boolean matches(BlockPos blockPos, BlockPos blockPos2, BlockPos blockPos3, BlockPos blockPos4) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null || !player2.isOnGround()) {
         return false;
      } else if (!this.matches_11(blockPos) && this.matches_19(blockPos2)) {
         return blockPos3.getY() <= blockPos4.getY()
            ? false
            : MC.world != null && MC.world.getBlockState(blockPos).isSideSolidFullSquare(MC.world, blockPos, Direction.UP);
      } else {
         return false;
      }
   }

   public boolean matchesExt(BlockPos blockPos) {
      if (blockPos == null || this.countSub > 0) {
         return false;
      } else {
         return this.matchesExtra(blockPos) && this.matches_17(blockPos) ? this.matches_16(blockPos) : false;
      }
   }

   public boolean matches_17(BlockPos blockPos) {
      if (this.set.contains(blockPos)) {
         return true;
      } else if (MC.world == null) {
         return false;
      } else {
         BlockState state = MC.world.getBlockState(blockPos);
         if (!state.getFluidState().isEmpty()) {
            return false;
         } else {
            return InputComponent7.matchesAlt(state) ? false : !this.matches_20(blockPos);
         }
      }
   }

   public boolean matches_20(BlockPos blockPos) {
      if (MC.world == null) {
         return true;
      }

      for (Direction dir : Direction.values()) {
         if (!MC.world.getFluidState(blockPos.offset(dir)).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public void update_15() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         if (!this.ref_8.getBoolean()) {
            this.updateSub();
         } else {
            BlockPos blockPos5 = player2.getBlockPos();
            BlockPos blockPos6 = blockPos5.up(2);
            if (!this.matches_19(blockPos6)) {
               if (!this.matchesExt(blockPos6)) {
                  this.update_17();
               }
            } else if (player2.isOnGround()) {
               this.update_17();
               this.blockPosSub = blockPos5;
               this.applyAlt(true);
            } else if (this.blockPosSub != null && this.countExtra <= 0) {
               if (this.matches_23(this.blockPosSub) && this.matchesNext(this.blockPosSub)) {
                  if (this.matchesCore(this.blockPosSub)) {
                     this.countExtra = Math.max(this.ref_14.getInt(), 1);
                     this.blockPosSub = null;
                     this.applyAlt(false);
                  }
               } else {
                  this.blockPosSub = null;
                  this.applyAlt(false);
               }
            }
         }
      }
   }

   public void applyNext(BlockPos blockPos, BlockPos blockPos2) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && MC.world != null) {
         this.update_17();
         if (player2.isOnGround()) {
            BlockPos blockPos5 = blockPos.down();
            if (!this.matches_11(blockPos5) && !this.matchesMain(blockPos5)) {
               if (this.matchesExtra(blockPos5)) {
                  if (this.matches(blockPos, this.ref_9.getInt())) {
                     if (blockPos2.equals(blockPos5)) {
                        this.matches_16(blockPos2);
                     } else {
                        this.matchesExt(blockPos5);
                     }
                  }
               }
            }
         }
      }
   }

   public boolean matches_14(BlockPos blockPos) {
      BlockPos blockPos5 = blockPos.down();
      if (!this.matches_23(blockPos5)) {
         return false;
      }

      if (!this.matchesCore(blockPos5)) {
         return false;
      }

      this.countExtra = Math.max(this.ref_14.getInt(), 1);
      return true;
   }

   public boolean matchesCore(BlockPos blockPos) {
      if (MC.player != null && MC.world != null && MC.interactionManager != null && blockPos != null) {
         int num = this.getIntAlt();
         if (num < 0) {
            if (!this.flagNext) {
               this.flagNext = true;
               GuiComponent27.apply("AutoMine: no blocks in the hotbar to bridge or tower with");
            }

            return false;
         } else {
            GuiComponent4.Entry mapEntry = GuiComponent4.compute(blockPos, true);
            if (mapEntry == null) {
               mapEntry = GuiComponent4.compute(blockPos, false);
            }

            if (mapEntry == null) {
               return false;
            }

            Vec3d vec = MC.player.getEyePos();
            Vec3d vec2 = mapEntry.axKAlt().getPos();
            if (vec.squaredDistanceTo(vec2) > MC.player.getBlockInteractionRange() * MC.player.getBlockInteractionRange()) {
               return false;
            }

            this.vec3d = vec2;
            if (!this.matches(vec2)) {
               return false;
            }

            int num2 = GuiComponent12.getInt();
            GuiComponent12.applyAlt(num);
            BlockState state = MC.world.getBlockState(mapEntry.axKAlt().getBlockPos());
            boolean flag2 = InputComponent7.matchesAlt(state) && !MC.player.isSneaking();
            if (flag2) {
               InputComponent7.apply(true);
            }

            try {
               ActionResult actionResult = GuiComponent4.computeActionResult(mapEntry.axKAlt(), true);
               return actionResult.isAccepted();
            } finally {
               if (flag2) {
                  InputComponent7.apply(false);
               }

               GuiComponent12.applyAlt(num2);
            }
         }
      } else {
         return false;
      }
   }

   public int getIntAlt() {
      return SelectComponent.computeInt(itemStack -> itemStack.getItem() instanceof BlockItem blockItem && !this.matches(blockItem.getBlock().getDefaultState()));
   }

   public boolean matchesExtra(BlockPos blockPos) {
      if (blockPos != null && MC.world != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         if (state.isAir()) {
            return false;
         } else {
            return state.getHardness(MC.world, blockPos) < 0.0F ? false : !this.ref_13.getBoolean() || state.getFluidState().isEmpty();
         }
      } else {
         return false;
      }
   }

   public boolean matches_22(BlockPos blockPos) {
      return this.matchesExtra(blockPos);
   }

   public boolean matches_23(BlockPos blockPos) {
      if (blockPos != null && MC.world != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         return state.isAir() || state.isReplaceable();
      } else {
         return false;
      }
   }

   public boolean matches_11(BlockPos blockPos) {
      return blockPos != null && MC.world != null ? this.matches(MC.world.getBlockState(blockPos)) : false;
   }

   public boolean matches(BlockState blockState) {
      if (this.ref_10.getBoolean() && blockState != null) {
         if (blockState.getFluidState().isIn(FluidTags.LAVA)) {
            return true;
         }

         Block block2 = blockState.getBlock();
         return block2 == Blocks.FIRE
            || block2 == Blocks.SOUL_FIRE
            || block2 == Blocks.MAGMA_BLOCK
            || block2 == Blocks.LAVA_CAULDRON
            || block2 == Blocks.CAMPFIRE
            || block2 == Blocks.SOUL_CAMPFIRE
            || block2 == Blocks.CACTUS
            || block2 == Blocks.SWEET_BERRY_BUSH
            || block2 == Blocks.POWDER_SNOW
            || block2 == Blocks.WITHER_ROSE
            || block2 == Blocks.POINTED_DRIPSTONE
            || block2 == Blocks.NETHER_PORTAL
            || block2 == Blocks.END_PORTAL
            || block2 == Blocks.END_GATEWAY;
      } else {
         return false;
      }
   }

   public boolean matches_19(BlockPos blockPos) {
      if (blockPos != null && MC.world != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         return this.matches(state) ? false : state.isAir() || state.isReplaceable() || state.getCollisionShape(MC.world, blockPos).isEmpty();
      } else {
         return false;
      }
   }

   public boolean matches_15(BlockPos blockPos) {
      return blockPos != null && this.matchesSub(blockPos.down());
   }

   public boolean matches_18(BlockPos blockPos) {
      return blockPos != null && MC.world != null ? !this.matchesSub(blockPos.down()) && !this.matchesSub(blockPos) : false;
   }

   public boolean matchesSub(BlockPos blockPos) {
      if (blockPos != null && MC.world != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         if (this.matches(state)) {
            return false;
         } else {
            return !state.isAir() && !state.isReplaceable() ? !state.getCollisionShape(MC.world, blockPos).isEmpty() : false;
         }
      } else {
         return false;
      }
   }

   public boolean matchesEx(BlockPos blockPos) {
      return this.matches(blockPos, 1, this.ref_9.getInt());
   }

   public boolean matches(BlockPos blockPos, int i) {
      return this.matches(blockPos, 2, i + 1);
   }

   public boolean matches(BlockPos blockPos, int i, int j) {
      if (MC.world == null) {
         return false;
      }

      for (int num = i; num <= j; num++) {
         BlockPos blockPos5 = blockPos.down(num);
         BlockState state = MC.world.getBlockState(blockPos5);
         if (this.matches(state)) {
            return false;
         }

         if (!state.isAir() && !state.isReplaceable()) {
            boolean flag2 = !state.getCollisionShape(MC.world, blockPos5).isEmpty();
            if (!state.getFluidState().isEmpty() && !flag2) {
               return false;
            }

            if (flag2) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean matchesMain(BlockPos blockPos) {
      if (blockPos != null && MC.world != null) {
         for (Direction dir : Direction.values()) {
            if (MC.world.getFluidState(blockPos.offset(dir)).isIn(FluidTags.LAVA)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public boolean matches_12(BlockPos blockPos) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null && MC.world != null && player2.isOnGround()) {
         BlockPos blockPos5 = player2.getBlockPos();
         if (blockPos.getY() != blockPos5.getY() - 1) {
            return true;
         } else {
            return !(Math.abs(blockPos.getX() + 0.5 - player2.getX()) > 0.8) && !(Math.abs(blockPos.getZ() + 0.5 - player2.getZ()) > 0.8)
               ? this.matches(blockPos5, this.ref_9.getInt())
               : true;
         }
      } else {
         return true;
      }
   }

   public boolean matchesNext(BlockPos blockPos) {
      return blockPos != null && this.matchesSub(blockPos.down());
   }

   public double getDouble() {
      return MC.player == null ? 0.0 : Math.min(this.refExtra.getDoubleMain(), MC.player.getBlockInteractionRange());
   }

   public BlockHitResult computeBlockHitResult(Vec3d vec3d, Vec3d vec3d2) {
      if (MC.world == null) {
         return null;
      }

      BlockHitResult blockHitResult = MC.world.raycast(new RaycastContext(vec3d, vec3d2, ShapeType.COLLIDER, FluidHandling.NONE, MC.player));
      return blockHitResult instanceof BlockHitResult blockHitResult2 && blockHitResult.getType() == Type.BLOCK ? blockHitResult2 : null;
   }

   public Direction computeDirection(BlockPos blockPos, Vec3d vec3d) {
      double dVal = vec3d.x - (blockPos.getX() + 0.5);
      double dVal2 = vec3d.y - (blockPos.getY() + 0.5);
      double dVal3 = vec3d.z - (blockPos.getZ() + 0.5);
      double dVal4 = Math.abs(dVal);
      double dVal5 = Math.abs(dVal2);
      double dVal6 = Math.abs(dVal3);
      if (dVal4 >= dVal5 && dVal4 >= dVal6) {
         return dVal >= 0.0 ? Direction.EAST : Direction.WEST;
      } else if (dVal5 >= dVal6) {
         return dVal2 >= 0.0 ? Direction.UP : Direction.DOWN;
      } else {
         return dVal3 >= 0.0 ? Direction.SOUTH : Direction.NORTH;
      }
   }

   public Vec3d computeVec3d(BlockPos blockPos, Direction direction) {
      return Vec3d.ofCenter(blockPos).add(direction.getOffsetX() * 0.5, direction.getOffsetY() * 0.5, direction.getOffsetZ() * 0.5);
   }

   public Vec3d getVec3d() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null || MC.world == null) {
         return null;
      }

      if (this.vec3d != null) {
         return this.vec3d;
      }

      if (this.blockPosMain != null && this.matchesExtra(this.blockPosMain)) {
         Direction dir = this.direction != null ? this.direction : this.computeDirection(this.blockPosMain, player2.getEyePos());
         return this.computeVec3d(this.blockPosMain, dir);
      }

      if (this.blockPosNext != null && this.set.contains(this.blockPosNext)) {
         Vec3d vec = Vec3d.ofCenter(this.blockPosNext);
         if (player2.getEyePos().squaredDistanceTo(vec) <= 576.0) {
            return this.computeVec3d(this.blockPosNext, this.computeDirection(this.blockPosNext, player2.getEyePos()));
         }

         Vec3d vec2 = this.computeVec3d(this.blockPosNext);
         return vec2 != null ? vec2 : vec;
      } else {
         return null;
      }
   }

   public Vec3d computeVec3d(BlockPos blockPos) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return null;
      }

      double dVal = blockPos.getX() + 0.5 - player2.getX();
      double dVal2 = blockPos.getZ() + 0.5 - player2.getZ();
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 < 1.0E-4) {
         return null;
      }

      double dVal4 = Math.min(4.0, dVal3);
      return new Vec3d(player2.getX() + dVal / dVal3 * dVal4, player2.getEyeY() - 1.0, player2.getZ() + dVal2 / dVal3 * dVal4);
   }

   public void updateMain() {
      if (MC.interactionManager != null && MC.interactionManager.isBreakingBlock()) {
         MC.interactionManager.cancelBlockBreaking();
      }
   }

   public void applyAlt(boolean bl) {
      if (MC.options != null) {
         KeyBinding keyBinding = MC.options.jumpKey;
         if (bl) {
            if (!keyBinding.isPressed()) {
               TimeComponent3.applyAlt(keyBinding, true);
            }

            this.flagMain = true;
         } else if (this.flagMain) {
            TimeComponent3.applyAlt(keyBinding, TimeComponent3.matches(keyBinding));
            this.flagMain = false;
         }
      }
   }

   public void update_17() {
      this.apply(false);
      if (this.flagMain) {
         this.applyAlt(false);
      }

      TimeComponent3.update();
   }

   public void update_18() {
      if (MC.options != null) {
         this.apply(false);
         TimeComponent3.update();
         this.flagMain = false;
      }
   }

   public void updateSub() {
      if (MC.options != null) {
         this.apply(false);
         TimeComponent3.applyAlt(MC.options.leftKey, TimeComponent3.matches(MC.options.leftKey));
         TimeComponent3.applyAlt(MC.options.rightKey, TimeComponent3.matches(MC.options.rightKey));
         TimeComponent3.applyAlt(MC.options.forwardKey, TimeComponent3.matches(MC.options.forwardKey));
         TimeComponent3.applyAlt(MC.options.backKey, TimeComponent3.matches(MC.options.backKey));
         if (this.flagMain) {
            this.applyAlt(false);
         }
      }
   }

   public void apply(boolean bl) {
      if (MC.options != null) {
         KeyBinding keyBinding = MC.options.sprintKey;
         if (bl) {
            if (!keyBinding.isPressed()) {
               TimeComponent3.applyAlt(keyBinding, true);
            }

            this.flagSub = true;
         } else if (this.flagSub) {
            TimeComponent3.applyAlt(keyBinding, TimeComponent3.matches(keyBinding));
            this.flagSub = false;
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.ref_16.getBoolean() && MC.player != null && MC.world != null && check()) {
         try {
            Camera camera = GlComponent2.computeCamera(MC.gameRenderer);
            if (camera == null) {
               return;
            }

            Vec3d vec = camera.getCameraPos();
            net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
            RenderComponent5 renderComponent5 = new RenderComponent5();
            RenderComponent5 renderComponent52 = new RenderComponent5();
            this.applyAlt(mapEntry, renderComponent52, this.getBox(), vec, 0.45F, 1.0F, 0.55F, 0.85F);
            BlockPos blockPos5 = this.blockPosMain != null ? this.blockPosMain : this.blockPosNext;
            if (blockPos5 != null && MC.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(blockPos5)) <= 4096.0) {
               Box box2 = new Box(blockPos5).expand(0.004);
               float fVal = 0.55F + 0.45F * (float)Math.sin(System.currentTimeMillis() * 0.006);
               this.apply(mapEntry, renderComponent5, box2, vec, 1.0F, 0.32F, 0.22F, 0.12F + 0.18F * fVal);
               this.applyAlt(mapEntry, renderComponent52, box2, vec, 1.0F, 0.38F, 0.28F, 0.9F);
            }

            RenderComponent9.apply(this, RenderComponent15.getRenderLayerMain(), renderComponent5);
            RenderComponent9.apply(this, RenderComponent15.getRenderLayerAlt(), renderComponent52);
         } catch (Throwable err) {
         }
      } else {
         RenderComponent9.apply(this);
      }
   }

   public Box getBox() {
      int num = Math.min(blockPos.getX(), blockPosAlt.getX());
      int num2 = Math.min(blockPos.getY(), blockPosAlt.getY());
      int num3 = Math.min(blockPos.getZ(), blockPosAlt.getZ());
      int num4 = Math.max(blockPos.getX(), blockPosAlt.getX());
      int num5 = Math.max(blockPos.getY(), blockPosAlt.getY());
      int num6 = Math.max(blockPos.getZ(), blockPosAlt.getZ());
      return new Box(num, num2, num3, num4 + 1.0, num5 + 1.0, num6 + 1.0);
   }

   public void applyAlt(
      net.minecraft.client.util.math.MatrixStack.Entry entry, VertexConsumer vertexConsumer, Box box, Vec3d vec3d, float f, float g, float h, float i
   ) {
      float fVal = (float)(box.minX - vec3d.x);
      float fVal2 = (float)(box.minY - vec3d.y);
      float fVal3 = (float)(box.minZ - vec3d.z);
      float fVal4 = (float)(box.maxX - vec3d.x);
      float fVal5 = (float)(box.maxY - vec3d.y);
      float fVal6 = (float)(box.maxZ - vec3d.z);
      float[][] fValArr = new float[][]{
         {fVal, fVal2, fVal3},
         {fVal4, fVal2, fVal3},
         {fVal4, fVal2, fVal6},
         {fVal, fVal2, fVal6},
         {fVal, fVal5, fVal3},
         {fVal4, fVal5, fVal3},
         {fVal4, fVal5, fVal6},
         {fVal, fVal5, fVal6}
      };
      int[][] numArr = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};

      for (int[] numArr2 : numArr) {
         for (int num : numArr2) {
            vertexConsumer.vertex(entry, fValArr[num][0], fValArr[num][1], fValArr[num][2]).color(f, g, h, i).normal(0.0F, 1.0F, 0.0F).lineWidth(2.0F);
         }
      }
   }

   public void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry, VertexConsumer vertexConsumer, Box box, Vec3d vec3d, float f, float g, float h, float i
   ) {
      float fVal = (float)(box.minX - vec3d.x);
      float fVal2 = (float)(box.minY - vec3d.y);
      float fVal3 = (float)(box.minZ - vec3d.z);
      float fVal4 = (float)(box.maxX - vec3d.x);
      float fVal5 = (float)(box.maxY - vec3d.y);
      float fVal6 = (float)(box.maxZ - vec3d.z);
      this.apply(entry, vertexConsumer, f, g, h, i, fVal, fVal2, fVal6, fVal4, fVal2, fVal6, fVal4, fVal5, fVal6, fVal, fVal5, fVal6);
      this.apply(entry, vertexConsumer, f, g, h, i, fVal, fVal2, fVal3, fVal, fVal2, fVal6, fVal, fVal5, fVal6, fVal, fVal5, fVal3);
      this.apply(entry, vertexConsumer, f, g, h, i, fVal4, fVal2, fVal3, fVal, fVal2, fVal3, fVal, fVal5, fVal3, fVal4, fVal5, fVal3);
      this.apply(entry, vertexConsumer, f, g, h, i, fVal4, fVal2, fVal6, fVal4, fVal2, fVal3, fVal4, fVal5, fVal3, fVal4, fVal5, fVal6);
      this.apply(entry, vertexConsumer, f, g, h, i, fVal, fVal2, fVal3, fVal4, fVal2, fVal3, fVal4, fVal2, fVal6, fVal, fVal2, fVal6);
      this.apply(entry, vertexConsumer, f, g, h, i, fVal, fVal5, fVal3, fVal4, fVal5, fVal3, fVal4, fVal5, fVal6, fVal, fVal5, fVal6);
   }

   public void apply(
      net.minecraft.client.util.math.MatrixStack.Entry entry,
      VertexConsumer vertexConsumer,
      float f,
      float g,
      float h,
      float i,
      float j,
      float k,
      float l,
      float m,
      float n,
      float o,
      float p,
      float q,
      float r,
      float s,
      float t,
      float u
   ) {
      vertexConsumer.vertex(entry, j, k, l).color(f, g, h, i);
      vertexConsumer.vertex(entry, m, n, o).color(f, g, h, i);
      vertexConsumer.vertex(entry, p, q, r).color(f, g, h, i);
      vertexConsumer.vertex(entry, s, t, u).color(f, g, h, i);
   }

   public enum Mode {
      REF,
      REFAlt;
   }

   public enum Mode2 {
      REF,
      REFAlt;
   }
}
