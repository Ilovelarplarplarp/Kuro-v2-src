package kuro.neo.lambda.event.events;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract sealed class WorldEvent implements Event permits WorldEvent.BlockUpdate, WorldEvent.ChunkEvent {
   public WorldEvent() {
   }

   public WorldEvent(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }

   public abstract static sealed class BlockUpdate extends WorldEvent permits WorldEvent.BlockUpdate.Client {
      public BlockUpdate() {
         super(null);
      }

      public BlockUpdate(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }

      public static final class Client extends WorldEvent.BlockUpdate {
         @NotNull
         public final World world;
         @NotNull
         public final BlockPos blockPos;
         @NotNull
         public final BlockState blockState;
         @NotNull
         public final BlockState blockStateAlt;

         public Client(@NotNull World world, @NotNull BlockPos blockPos, @NotNull BlockState blockState, @NotNull BlockState blockState2) {
            super(null);
            Intrinsics.checkNotNullParameter(world, "");
            Intrinsics.checkNotNullParameter(blockPos, "");
            Intrinsics.checkNotNullParameter(blockState, "");
            Intrinsics.checkNotNullParameter(blockState2, "");
            this.world = world;
            this.blockPos = blockPos;
            this.blockState = blockState;
            this.blockStateAlt = blockState2;
         }

         @NotNull
         public final World getWorld() {
            return this.world;
         }

         @NotNull
         public final BlockPos getBlockPos() {
            return this.blockPos;
         }

         @NotNull
         public final BlockState getBlockState() {
            return this.blockState;
         }

         @NotNull
         public final BlockState getBlockStateAlt() {
            return this.blockStateAlt;
         }

         @NotNull
         public final World getWorldAlt() {
            return this.world;
         }

         @NotNull
         public final BlockPos getBlockPosAlt() {
            return this.blockPos;
         }

         @NotNull
         public final BlockState getBlockStateNext() {
            return this.blockState;
         }

         @NotNull
         public final BlockState getBlockStateMain() {
            return this.blockStateAlt;
         }

         @NotNull
         public final WorldEvent.BlockUpdate.Client compute(
            @NotNull World world, @NotNull BlockPos blockPos, @NotNull BlockState blockState, @NotNull BlockState blockState2
         ) {
            Intrinsics.checkNotNullParameter(world, "");
            Intrinsics.checkNotNullParameter(blockPos, "");
            Intrinsics.checkNotNullParameter(blockState, "");
            Intrinsics.checkNotNullParameter(blockState2, "");
            return new WorldEvent.BlockUpdate.Client(world, blockPos, blockState, blockState2);
         }

         public static WorldEvent.BlockUpdate.Client compute(
            WorldEvent.BlockUpdate.Client arg, World world, BlockPos blockPos, BlockState blockState, BlockState blockState2, int i, Object object
         ) {
            if ((i & 1) != 0) {
               world = arg.world;
            }

            if ((i & 2) != 0) {
               blockPos = arg.blockPos;
            }

            if ((i & 4) != 0) {
               blockState = arg.blockState;
            }

            if ((i & 8) != 0) {
               blockState2 = arg.blockStateAlt;
            }

            return arg.compute(world, blockPos, blockState, blockState2);
         }

         @NotNull
         @Override
         public String toString() {
            return "Client(world=" + this.world + ", pos=" + this.blockPos + ", oldState=" + this.blockState + ", newState=" + this.blockStateAlt + ")";
         }

         @Override
         public int hashCode() {
            int num = this.world.hashCode();
            num = num * 31 + this.blockPos.hashCode();
            num = num * 31 + this.blockState.hashCode();
            return num * 31 + this.blockStateAlt.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else if (!(object instanceof WorldEvent.BlockUpdate.Client client)) {
               return false;
            } else if (!Intrinsics.areEqual(this.world, client.world)) {
               return false;
            } else if (!Intrinsics.areEqual(this.blockPos, client.blockPos)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.blockState, client.blockState) ? false : Intrinsics.areEqual(this.blockStateAlt, client.blockStateAlt);
            }
         }
      }
   }

   public abstract static sealed class ChunkEvent extends WorldEvent permits WorldEvent.ChunkEvent.Load, WorldEvent.ChunkEvent.Unload {
      public ChunkEvent() {
         super(null);
      }

      public ChunkEvent(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }

      public static final class Load extends WorldEvent.ChunkEvent {
         @NotNull
         public final WorldChunk worldChunk;

         public Load(@NotNull WorldChunk worldChunk) {
            super(null);
            Intrinsics.checkNotNullParameter(worldChunk, "");
            this.worldChunk = worldChunk;
         }

         @NotNull
         public final WorldChunk getWorldChunkAlt() {
            return this.worldChunk;
         }

         @NotNull
         public final WorldChunk getWorldChunk() {
            return this.worldChunk;
         }

         @NotNull
         public final WorldEvent.ChunkEvent.Load compute(@NotNull WorldChunk worldChunk) {
            Intrinsics.checkNotNullParameter(worldChunk, "");
            return new WorldEvent.ChunkEvent.Load(worldChunk);
         }

         public static WorldEvent.ChunkEvent.Load compute(WorldEvent.ChunkEvent.Load arg, WorldChunk worldChunk, int i, Object object) {
            if ((i & 1) != 0) {
               worldChunk = arg.worldChunk;
            }

            return arg.compute(worldChunk);
         }

         @NotNull
         @Override
         public String toString() {
            return "Load(chunk=" + this.worldChunk + ")";
         }

         @Override
         public int hashCode() {
            return this.worldChunk.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof WorldEvent.ChunkEvent.Load load) ? false : Intrinsics.areEqual(this.worldChunk, load.worldChunk);
            }
         }
      }

      public static final class Unload extends WorldEvent.ChunkEvent {
         @NotNull
         public final WorldChunk worldChunk;

         public Unload(@NotNull WorldChunk worldChunk) {
            super(null);
            Intrinsics.checkNotNullParameter(worldChunk, "");
            this.worldChunk = worldChunk;
         }

         @NotNull
         public final WorldChunk getWorldChunkAlt() {
            return this.worldChunk;
         }

         @NotNull
         public final WorldChunk getWorldChunk() {
            return this.worldChunk;
         }

         @NotNull
         public final WorldEvent.ChunkEvent.Unload compute(@NotNull WorldChunk worldChunk) {
            Intrinsics.checkNotNullParameter(worldChunk, "");
            return new WorldEvent.ChunkEvent.Unload(worldChunk);
         }

         public static WorldEvent.ChunkEvent.Unload compute(WorldEvent.ChunkEvent.Unload arg, WorldChunk worldChunk, int i, Object object) {
            if ((i & 1) != 0) {
               worldChunk = arg.worldChunk;
            }

            return arg.compute(worldChunk);
         }

         @NotNull
         @Override
         public String toString() {
            return "Unload(chunk=" + this.worldChunk + ")";
         }

         @Override
         public int hashCode() {
            return this.worldChunk.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof WorldEvent.ChunkEvent.Unload load) ? false : Intrinsics.areEqual(this.worldChunk, load.worldChunk);
            }
         }
      }
   }
}
