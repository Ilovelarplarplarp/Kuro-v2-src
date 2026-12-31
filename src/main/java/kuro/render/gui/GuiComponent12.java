package kuro.render.gui;

import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.lang.reflect.Field;
import kuro.mixin.ClientPlayerInteractionManagerAccessor;
import kuro.mixin.PlayerInventoryAccessor;
import kuro.module.registry.RegistryComponent5;
import kuro.render.gl.GlComponent10;
import kuro.render.gl.GlComponent5;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdatePlayerAbilitiesC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.sync.ItemStackHash;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class GuiComponent12 {
   public static final MinecraftClient azi = MinecraftClient.getInstance();
   public static Field azj = null;
   public static boolean azk = false;

   public static void apply(Packet<?> packet) {
      ClientPlayNetworkHandler clientPlayNetworkHandler = getClientPlayNetworkHandler();
      if (clientPlayNetworkHandler != null) {
         clientPlayNetworkHandler.sendPacket(packet);
      }
   }

   public static ClientPlayNetworkHandler getClientPlayNetworkHandler() {
      return azi.player == null ? null : azi.player.networkHandler;
   }

   public static boolean check() {
      return getClientPlayNetworkHandler() != null;
   }

   public static void apply(double d, double e, double f, float g, float h, boolean bl) {
      apply(new Full(d, e, f, g, h, bl, false));
   }

   public static void applyMain(double d, double e, double f, boolean bl) {
      apply(new PositionAndOnGround(d, e, f, bl, false));
   }

   public static void apply(float f, float g, boolean bl) {
      apply(new LookAndOnGround(f, g, bl, false));
   }

   public static void applyNext(boolean bl) {
      apply(new OnGroundOnly(bl, false));
   }

   public static void applyAlt(double d, double e, double f, float g, float h, boolean bl) {
      apply(d, e, f, g, h, bl);
   }

   public static void applyAlt(double d, double e, double f, boolean bl) {
      applyMain(d, e, f, bl);
   }

   public static void applyAlt(float f, float g, boolean bl) {
      apply(f, g, bl);
   }

   public static void updateCore() {
      updateExtra();
   }

   public static void apply(double d, double e, double f, boolean bl) {
      applyNext(d, e, f, bl);
   }

   public static void updateExtra() {
      if (azi.player != null) {
         apply(azi.player.getX(), azi.player.getY(), azi.player.getZ(), azi.player.getYaw(), azi.player.getPitch(), azi.player.isOnGround());
      }
   }

   public static void applyNext(double d, double e, double f, boolean bl) {
      if (azi.player != null) {
         applyMain(azi.player.getX() + d, azi.player.getY() + e, azi.player.getZ() + f, bl);
      }
   }

   public static void apply(Entity entity) {
      if (azi.player != null && entity != null) {
         azi.player.attack(entity);
      }
   }

   public static void apply(Entity entity, Hand hand) {
      if (entity != null && azi.player != null) {
         GlComponent10.apply(entity, hand, Vec3d.ZERO, azi.player.isSneaking());
      }
   }

   public static void apply(Entity entity, Hand hand, Vec3d vec3d) {
      if (entity != null && azi.player != null) {
         GlComponent10.apply(entity, hand, vec3d, azi.player.isSneaking());
      }
   }

   public static void apply(Hand hand) {
      GlComponent10.apply(hand);
   }

   public static void updateAlt() {
      GlComponent10.apply(Hand.MAIN_HAND);
   }

   public static boolean matches(int i) {
      return GuiComponent3.matchesAlt(i);
   }

   public static BlockHitResult computeBlockHitResult(BlockHitResult blockHitResult) {
      if (azi.world != null && blockHitResult != null) {
         BlockPos blockPos2 = blockHitResult.getBlockPos();
         BlockState state = azi.world.getBlockState(blockPos2);
         boolean flag = !state.getFluidState().isEmpty();
         if (!state.isAir() && !flag) {
            return blockHitResult;
         }

         for (Direction dir : Direction.values()) {
            BlockPos blockPos3 = blockPos2.offset(dir);
            BlockState state2 = azi.world.getBlockState(blockPos3);
            if (!state2.isAir() && state2.getFluidState().isEmpty() && !state2.isReplaceable()) {
               Direction dir2 = dir.getOpposite();
               Vec3d vec = Vec3d.ofCenter(blockPos3).add(dir2.getOffsetX() * 0.5, dir2.getOffsetY() * 0.5, dir2.getOffsetZ() * 0.5);
               return new BlockHitResult(vec, dir2, blockPos3, false);
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static boolean matchesAlt(BlockHitResult blockHitResult) {
      if (azi.world != null && blockHitResult != null) {
         BlockState state = azi.world.getBlockState(blockHitResult.getBlockPos());
         return state.isAir() ? false : state.getFluidState().isEmpty();
      } else {
         return false;
      }
   }

   public static boolean matches(BlockHitResult blockHitResult) {
      return matches(blockHitResult, Hand.MAIN_HAND);
   }

   public static boolean matches(BlockHitResult blockHitResult, Hand hand) {
      if (azi.interactionManager != null && azi.player != null && azi.world != null && blockHitResult != null) {
         BlockHitResult blockHitResult2 = computeBlockHitResult(blockHitResult);
         if (blockHitResult2 == null) {
            return false;
         } else if (!matchesAlt(blockHitResult2)) {
            return false;
         } else if (!azi.player.canInteractWithBlockAt(blockHitResult2.getBlockPos(), 1.0)) {
            return false;
         } else if (azi.interactionManager.interactBlock(azi.player, hand, blockHitResult2).isAccepted()) {
            GlComponent5.apply(azi.player, hand);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void applyAlt(Entity entity) {
      if (azi.interactionManager != null && azi.player != null && entity != null) {
         azi.interactionManager.attackEntity(azi.player, entity);
         GlComponent5.apply(azi.player, Hand.MAIN_HAND);
      }
   }

   public static void apply(BlockHitResult blockHitResult, Hand hand) {
      if (blockHitResult != null) {
         apply(new PlayerInteractBlockC2SPacket(hand, blockHitResult, 0));
      }
   }

   public static void applyNext(BlockPos blockPos, Direction direction) {
      if (blockPos != null) {
         apply(new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, blockPos, direction));
      }
   }

   public static void applyAlt(BlockPos blockPos, Direction direction) {
      if (blockPos != null) {
         apply(new PlayerActionC2SPacket(Action.ABORT_DESTROY_BLOCK, blockPos, direction));
      }
   }

   public static void apply(BlockPos blockPos, Direction direction) {
      if (blockPos != null) {
         apply(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, blockPos, direction));
      }
   }

   public static void applyAlt(boolean bl) {
      Action action = bl ? Action.DROP_ALL_ITEMS : Action.DROP_ITEM;
      apply(new PlayerActionC2SPacket(action, BlockPos.ORIGIN, Direction.DOWN));
   }

   public static void apply(int i) {
      applyAlt(i);
   }

   public static Field getField() {
      if (azk) {
         return azj;
      }

      azk = true;

      try {
         Field field = PlayerInventory.class.getDeclaredField("selected");
         field.setAccessible(true);
         azj = field;
      } catch (Exception err) {
         try {
            Field field2 = PlayerInventory.class.getDeclaredField("selectedSlot");
            field2.setAccessible(true);
            azj = field2;
         } catch (Exception err2) {
            azj = null;
         }
      }

      return azj;
   }

   public static int getInt() {
      if (azi.player == null) {
         return 0;
      }

      try {
         return ((PlayerInventoryAccessor)azi.player.getInventory()).getSelected();
      } catch (Throwable err) {
         Field field = getField();
         if (field != null) {
            try {
               return field.getInt(azi.player.getInventory());
            } catch (Exception err2) {
            }
         }

         return 0;
      }
   }

   public static void applyAlt(int i) {
      if (azi.player != null) {
         if (i >= 0 && i <= 8) {
            i = RegistryComponent5.computeIntAlt(i);
            if (getInt() != i) {
               try {
                  ((PlayerInventoryAccessor)azi.player.getInventory()).setSelected(i);
               } catch (Throwable err) {
                  Field field = getField();
                  if (field != null) {
                     try {
                        field.setInt(azi.player.getInventory(), i);
                     } catch (Exception err2) {
                     }
                  }
               }
            }

            if (azi.interactionManager != null) {
               try {
                  ((ClientPlayerInteractionManagerAccessor)azi.interactionManager).invokeEnsureHasSentCarriedItem();
                  return;
               } catch (Throwable err3) {
               }
            }

            apply(new UpdateSelectedSlotC2SPacket(i));
         }
      }
   }

   public static void applyAlt(Hand hand) {
      if (azi.player != null) {
         apply(new PlayerInteractItemC2SPacket(hand, 0, azi.player.getYaw(), azi.player.getPitch()));
      }
   }

   public static void apply(Hand hand, float f, float g) {
      if (azi.player != null) {
         apply(new PlayerInteractItemC2SPacket(hand, 0, f, g));
      }
   }

   public static void updateSub() {
      applyAlt(Hand.MAIN_HAND);
   }

   public static void apply(
      int i, int j, short s, byte b, SlotActionType slotActionType, Int2ObjectMap<ItemStackHash> int2ObjectMap, ItemStackHash itemStackHash
   ) {
      apply(new ClickSlotC2SPacket(i, j, s, b, slotActionType, int2ObjectMap, itemStackHash));
   }

   public static void apply(int i, int j, short s, byte b, SlotActionType slotActionType) {
      apply(i, j, s, b, slotActionType, new Int2ObjectArrayMap(), ItemStackHash.EMPTY);
   }

   public static void apply(ScreenHandler screenHandler, int i, int j, SlotActionType slotActionType) {
      if (azi.player != null && screenHandler != null) {
         apply(screenHandler.syncId, screenHandler.getRevision(), (short)i, (byte)j, slotActionType, new Int2ObjectArrayMap(), ItemStackHash.EMPTY);

         try {
            screenHandler.onSlotClick(i, j, slotActionType, azi.player);
         } catch (Exception err) {
         }
      }
   }

   public static void updateAux() {
      if (azi.player != null) {
         apply(new CloseHandledScreenC2SPacket(azi.player.currentScreenHandler.syncId));
      }
   }

   public static void apply(String string) {
      if (azi.player != null && string != null && !string.isEmpty()) {
         azi.player.networkHandler.sendChatMessage(string);
      }
   }

   public static void applyAlt(String string) {
      if (azi.player != null && string != null && !string.isEmpty()) {
         azi.player.networkHandler.sendChatCommand(string.startsWith("/") ? string.substring(1) : string);
      }
   }

   public static void update() {
      if (azi.player != null) {
         apply(new UpdatePlayerAbilitiesC2SPacket(azi.player.getAbilities()));
      }
   }

   public static void apply(boolean bl) {
      if (azi.player != null) {
         Mode mode = bl ? Mode.START_SPRINTING : Mode.STOP_SPRINTING;
         apply(new ClientCommandC2SPacket(azi.player, mode));
      }
   }

   public static void updateNext() {
      if (azi.player != null) {
         apply(new ClientCommandC2SPacket(azi.player, Mode.START_FALL_FLYING));
      }
   }

   public static void updateMain() {
      if (azi.player != null) {
         apply(new ClientCommandC2SPacket(azi.player, Mode.OPEN_INVENTORY));
      }
   }
}
