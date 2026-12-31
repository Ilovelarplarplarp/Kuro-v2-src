package kuro.neo.pathing.find;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.NotNull;

public final class BlockQuery {
   @NotNull
   public final String text;
   @NotNull
   public final Predicate<CachedBlockPosition> predicate;
   public final ThreadLocal<BlockQuery.Probe> threadLocal;
   @NotNull
   public final ConcurrentHashMap<BlockState, Boolean> concurrentHashMap;
   @NotNull
   public final ConcurrentHashMap<Block, Boolean> concurrentHashMapAlt;
   @NotNull
   public final ConcurrentHashMap<String, Boolean> concurrentHashMapNext;

   public BlockQuery(@NotNull String string, @NotNull WorldView worldView, @NotNull Predicate<CachedBlockPosition> predicate) {
      super();
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(worldView, "");
      Intrinsics.checkNotNullParameter(predicate, "");
      this.text = string;
      this.predicate = predicate;
      this.threadLocal = ThreadLocal.withInitial(() -> compute(this, worldView));
      this.concurrentHashMap = new ConcurrentHashMap<>();
      this.concurrentHashMapAlt = new ConcurrentHashMap<>();
      this.concurrentHashMapNext = new ConcurrentHashMap<>();
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final boolean matches(@NotNull BlockState blockState) {
      Intrinsics.checkNotNullParameter(blockState, "");
      Object obj = this.concurrentHashMap.computeIfAbsent(blockState, st -> computeBoolean(this, (BlockState)st));
      Intrinsics.checkNotNullExpressionValue(obj, "");
      return (Boolean)obj;
   }

   public final boolean matches(@NotNull Block block) {
      Intrinsics.checkNotNullParameter(block, "");
      Object obj = this.concurrentHashMapAlt.computeIfAbsent(block, (item) -> computeBoolean(this, item));
      Intrinsics.checkNotNullExpressionValue(obj, "");
      return (Boolean)obj;
   }

   public final boolean matches(@NotNull String string) {
      Intrinsics.checkNotNullParameter(string, "");
      Object obj = this.concurrentHashMapNext.computeIfAbsent(string, st -> computeBoolean(this, (String)st));
      Intrinsics.checkNotNullExpressionValue(obj, "");
      return (Boolean)obj;
   }

   public static final BlockQuery.Probe compute(BlockQuery arg, WorldView worldView) {
      return arg.new Probe(worldView);
   }

   public static final Boolean computeBoolean(BlockQuery arg, BlockState blockState) {
      Intrinsics.checkNotNullParameter(blockState, "");
      return arg.threadLocal.get().matches(blockState);
   }

   public static final Boolean computeBooleanNext(Function1 function1, Object object) {
      return (Boolean)function1.invoke(object);
   }

   public static final Boolean computeBoolean(BlockQuery arg, Block block) {
      Intrinsics.checkNotNullParameter(block, "");
      ImmutableList immutableList = block.getStateManager().getStates();
      Intrinsics.checkNotNullExpressionValue(immutableList, "");
      Iterable items = (Iterable)immutableList;
      boolean flag = false;
      boolean flag2;
      if (items instanceof Collection && ((Collection)items).isEmpty()) {
         flag2 = false;
      } else {
         Iterator iter = items.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag2 = false;
               break;
            }

            Object obj = iter.next();
            BlockState state = (BlockState)obj;
            boolean flag3 = false;
            if (arg.matches(state)) {
               flag2 = true;
               break;
            }
         }
      }

      return flag2;
   }

   public static final Boolean computeBoolean(Function1 function1, Object object) {
      return (Boolean)function1.invoke(object);
   }

   public static final Boolean computeBoolean(BlockQuery arg, String string) {
      Intrinsics.checkNotNullParameter(string, "");
      Identifier id = Identifier.tryParse(string);
      if (id != null) {
         Identifier id2 = id;
         boolean flag = false;
         Block block2 = (Block)Registries.BLOCK.getOptionalValue(id2).orElse(null);
         if (block2 != null) {
            Block block3 = block2;
            boolean flag2 = false;
            return arg.matches(block3);
         }
      }

      return false;
   }

   public static final Boolean computeBooleanAlt(Function1 function1, Object object) {
      return (Boolean)function1.invoke(object);
   }

   public final class Probe extends CachedBlockPosition {
      @NotNull
      public BlockState blockState;

      public Probe(@NotNull WorldView worldView) {
         super(worldView, BlockPos.ORIGIN, false);
         Intrinsics.checkNotNullParameter(worldView, "");
         BlockState state = Blocks.AIR.getDefaultState();
         Intrinsics.checkNotNullExpressionValue(state, "");
         this.blockState = state;
      }

      @NotNull
      public BlockState getBlockState() {
         return this.blockState;
      }

      public final boolean matches(@NotNull BlockState blockState) {
         Intrinsics.checkNotNullParameter(blockState, "");
         this.blockState = blockState;
         return BlockQuery.this.predicate.test(this);
      }
   }
}
