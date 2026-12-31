package kuro.neo.lambda.event.events;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import net.minecraft.network.packet.Packet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract sealed class PacketEvent implements Event permits PacketEvent.Receive {
   public PacketEvent() {
   }

   public PacketEvent(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }

   public abstract static sealed class Receive extends PacketEvent permits PacketEvent.Receive.Pre {
      public Receive() {
         super(null);
      }

      public Receive(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }

      public static final class Pre extends PacketEvent.Receive {
         @NotNull
         public final Packet<?> packet;

         public Pre(@NotNull Packet<?> packet) {
            super(null);
            Intrinsics.checkNotNullParameter(packet, "");
            this.packet = packet;
         }

         @NotNull
         public final Packet<?> getPacketAlt() {
            return this.packet;
         }

         @NotNull
         public final Packet<?> getPacket() {
            return this.packet;
         }

         @NotNull
         public final PacketEvent.Receive.Pre compute(@NotNull Packet<?> packet) {
            Intrinsics.checkNotNullParameter(packet, "");
            return new PacketEvent.Receive.Pre(packet);
         }

         public static PacketEvent.Receive.Pre compute(PacketEvent.Receive.Pre arg, Packet packet, int i, Object object) {
            if ((i & 1) != 0) {
               packet = arg.packet;
            }

            return arg.compute(packet);
         }

         @NotNull
         @Override
         public String toString() {
            return "Pre(packet=" + this.packet + ")";
         }

         @Override
         public int hashCode() {
            return this.packet.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object object) {
            if (this == object) {
               return true;
            } else {
               return !(object instanceof PacketEvent.Receive.Pre pre) ? false : Intrinsics.areEqual(this.packet, pre.packet);
            }
         }
      }
   }
}
