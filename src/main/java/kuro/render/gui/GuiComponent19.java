package kuro.render.gui;

import java.lang.reflect.Field;
import kuro.mixin.ClientPlayerInteractionManagerAccessor;
import kuro.mixin.PlayerInventoryAccessor;
import kuro.module.registry.RegistryComponent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PickItemFromBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PickItemFromEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;

public final class GuiComponent19 {
   public static final MinecraftClient azu = MinecraftClient.getInstance();
   public static final int azv = Integer.MIN_VALUE;
   public static ClientPlayerInteractionManager azw;
   public static int azx = -1;
   public static int azy = Integer.MIN_VALUE;
   public static boolean azz;
   public static boolean azA;
   public static volatile boolean azB;
   public static boolean flag;
   public static Field azC;
   public static boolean azD;
   public static Field azE;
   public static boolean azF;
   public static boolean azG;
   public static boolean azH;

   public static boolean matches(int i) {
      updateNext();
      if (azu.player != null && i >= 0 && i <= 8 && GuiComponent12.check()) {
         i = RegistryComponent5.computeIntAlt(i);
         if (azx == i) {
            return false;
         } else if (getIntAlt() == i) {
            applyAlt(i);
            azx = -1;
            return true;
         } else if (!azz && !flag) {
            apply(i);
            return true;
         } else {
            azx = i;
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean checkAlt() {
      updateNext();
      return azx != -1;
   }

   public static void updateAlt() {
      updateNext();
      if (azu.player != null) {
         if (!azz && !flag) {
            if (azx != -1) {
               updateSub();
            } else {
               int num = getInt();
               if (num >= 0 && num <= 8 && num != getIntAlt()) {
                  apply(num);
               }
            }
         }
      }
   }

   public static boolean check() {
      updateNext();
      if (azx == -1) {
         return true;
      } else if (!azz && !flag) {
         updateSub();
         return azx == -1;
      } else {
         return false;
      }
   }

   public static boolean matchesAlt(Packet<?> packet) {
      updateNext();
      if (packet instanceof UpdateSelectedSlotC2SPacket updateSelectedSlotC2SPacket) {
         if (flag) {
            return false;
         }

         int num = updateSelectedSlotC2SPacket.getSelectedSlot();
         if (!azz) {
            setCarriedIndex(num);
            azy = num;
            if (azx == num) {
               azx = -1;
            }

            return false;
         } else {
            azx = num;
            setCarriedIndex(num);
            return true;
         }
      } else {
         if (matches(packet)) {
            if (azx != -1 && !azz) {
               updateSub();
            }

            azz = true;
         }

         return false;
      }
   }

   public static void update() {
      azB = true;
   }

   public static void apply(Packet<?> packet) {
      updateNext();
      if (packet instanceof UpdateSelectedSlotC2SPacket updateSelectedSlotC2SPacket) {
         azy = updateSelectedSlotC2SPacket.getSelectedSlot();
         if (azx == updateSelectedSlotC2SPacket.getSelectedSlot()) {
            azx = -1;
         }
      } else {
         if (matches(packet)) {
            azz = true;
         }

         if (packet instanceof PlayerMoveC2SPacket) {
            if (azB) {
               azB = false;
               azA = false;
               return;
            }

            azA = true;
            updateMain();
         } else if (packet instanceof ClientTickEndC2SPacket) {
            if (!azA) {
               updateMain();
            }

            azA = false;
         }
      }
   }

   public static void updateMain() {
      azz = false;
   }

   public static void updateSub() {
      int num = azx;
      if (num != -1 && azu.player != null && GuiComponent12.check()) {
         azx = -1;
         applyAlt(num);
         if (getIntAlt() != num) {
            setCarriedIndex(num);
            azy = num;
            flag = true;

            try {
               GuiComponent12.apply(new UpdateSelectedSlotC2SPacket(num));
            } finally {
               flag = false;
            }
         }
      }
   }

   public static void apply(int i) {
      applyAlt(i);
      if (GuiComponent12.check()) {
         if (getIntAlt() != i) {
            setCarriedIndex(i);
            azy = i;
            flag = true;

            try {
               GuiComponent12.apply(new UpdateSelectedSlotC2SPacket(i));
            } finally {
               flag = false;
            }
         }
      }
   }

   public static int getIntAlt() {
      return azy != Integer.MIN_VALUE ? azy : -1;
   }

   public static boolean matches(Packet<?> packet) {
      return packet instanceof PlayerInteractEntityC2SPacket
         || packet instanceof PlayerInteractEntityC2SPacket
         || packet instanceof PlayerInteractItemC2SPacket
         || packet instanceof PlayerInteractBlockC2SPacket
         || packet instanceof PlayerActionC2SPacket
         || packet instanceof ClientCommandC2SPacket
         || packet instanceof PickItemFromBlockC2SPacket
         || packet instanceof PickItemFromEntityC2SPacket
         || packet instanceof ClickSlotC2SPacket
         || packet instanceof CloseHandledScreenC2SPacket;
   }

   public static void updateNext() {
      ClientPlayerInteractionManager clientPlayerInteractionManager = azu.interactionManager;
      if (clientPlayerInteractionManager != azw) {
         azw = clientPlayerInteractionManager;
         azx = -1;
         azy = Integer.MIN_VALUE;
         azz = false;
         azA = false;
         azB = false;
         flag = false;
      }
   }

   public static void setCarriedIndex(int i) {
      if (azu.interactionManager != null) {
         if (!azG) {
            try {
               ((ClientPlayerInteractionManagerAccessor)azu.interactionManager).setCarriedIndex(i);
               return;
            } catch (Throwable err) {
               azG = true;
            }
         }

         Field field = getField();
         if (field != null) {
            try {
               field.setInt(azu.interactionManager, i);
            } catch (Exception err2) {
            }
         }
      }
   }

   public static int getInt() {
      if (azu.player == null) {
         return 0;
      }

      PlayerInventory playerInventory = azu.player.getInventory();
      if (!azH) {
         try {
            return ((PlayerInventoryAccessor)playerInventory).getSelected();
         } catch (Throwable err) {
            azH = true;
         }
      }

      Field field = getFieldAlt();
      if (field != null) {
         try {
            return field.getInt(playerInventory);
         } catch (Exception err2) {
         }
      }

      return 0;
   }

   public static void applyAlt(int i) {
      if (azu.player != null) {
         PlayerInventory playerInventory = azu.player.getInventory();
         if (!azH) {
            try {
               ((PlayerInventoryAccessor)playerInventory).setSelected(i);
               return;
            } catch (Throwable err) {
               azH = true;
            }
         }

         Field field = getFieldAlt();
         if (field != null) {
            try {
               field.setInt(playerInventory, i);
            } catch (Exception err2) {
            }
         }
      }
   }

   public static Field getField() {
      if (azD) {
         return azC;
      }

      azD = true;

      try {
         Field field = ClientPlayerInteractionManager.class.getDeclaredField("carriedIndex");
         field.setAccessible(true);
         azC = field;
      } catch (Exception err) {
         azC = null;
      }

      return azC;
   }

   public static Field getFieldAlt() {
      if (azF) {
         return azE;
      }

      azF = true;

      try {
         Field field = PlayerInventory.class.getDeclaredField("selected");
         field.setAccessible(true);
         azE = field;
      } catch (Exception err) {
         try {
            Field field2 = PlayerInventory.class.getDeclaredField("selectedSlot");
            field2.setAccessible(true);
            azE = field2;
         } catch (Exception err2) {
            azE = null;
         }
      }

      return azE;
   }
}
