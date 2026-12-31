package kuro.neo.pathing.debug;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EntityPosition;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRotationS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ServerCorrections {
   @NotNull
   public static final ServerCorrections REF = new ServerCorrections();
   public static final Logger LOGGER = LoggerFactory.getLogger("NeoPathfinder-Flag");
   @NotNull
   public static volatile List<ServerCorrections.Received> list = CollectionsKt.emptyList();
   @NotNull
   public static final AtomicInteger ATOMICINTEGER = new AtomicInteger();
   @NotNull
   public static final ArrayDeque<String> ARRAYDEQUE = new ArrayDeque<>();
   public static final long LONGVAL = 1000L;
   public static final int COUNT = 4;
   public static final int COUNTAlt = 40;

   // $VF: Extended synchronized range to monitorexit
   public final void apply(@NotNull String string) {
      Intrinsics.checkNotNullParameter(string, "");
      synchronized (ARRAYDEQUE) {
         boolean flag = false;
         ARRAYDEQUE.addLast(string);

         while (ARRAYDEQUE.size() > 40) {
            ARRAYDEQUE.removeFirst();
         }

         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void update() {
      List list2;
      synchronized (ARRAYDEQUE) {
         boolean flag = false;
         List list3 = CollectionsKt.toList(ARRAYDEQUE);
         list2 = list3;
      }

      List list4 = list2;
      if (!list4.isEmpty()) {
         LOGGER.warn("FLAG: the {} packets before it were:", list4.size());

         for (String str : (Iterable<String>)list4) {
            LOGGER.warn("  {}", str);
         }

         synchronized (ARRAYDEQUE) {
            boolean flag2 = false;
            ARRAYDEQUE.clear();
            Unit unit = Unit.INSTANCE;
         }
      }
   }

   public final int getInt() {
      return ATOMICINTEGER.get();
   }

   public final void apply(@NotNull Packet<?> packet, @Nullable Integer integer) {
      Intrinsics.checkNotNullParameter(packet, "");
      if (packet instanceof PlayerPositionLookS2CPacket) {
         ATOMICINTEGER.incrementAndGet();
         this.apply((PlayerPositionLookS2CPacket)packet);
      }

      Packet packet2 = packet;
      String str;
      if (packet2 instanceof PlayerPositionLookS2CPacket) {
         EntityPosition entityPosition = ((PlayerPositionLookS2CPacket)packet).change();
         boolean flag = false;
         ServerCorrections serverCorrections = REF;
         Vec3d vec = entityPosition.position();
         Intrinsics.checkNotNullExpressionValue(vec, "");
         str = serverCorrections.formatText(vec);
         ServerCorrections serverCorrections2 = REF;
         Vec3d vec2 = entityPosition.deltaMovement();
         Intrinsics.checkNotNullExpressionValue(vec2, "");
         String str2 = "teleport to " + str + " velocity " + serverCorrections2.formatText(vec2) + " yaw %.2f pitch %.2f";
         Object[] objArr = new Object[]{entityPosition.yaw(), entityPosition.pitch()};
         objArr = objArr;
         str = String.format(str2, Arrays.copyOf(objArr, objArr.length));
         Intrinsics.checkNotNullExpressionValue(str, "");
         Set set = ((PlayerPositionLookS2CPacket)packet).relatives();
         Set set2 = set;
         String str3 = str;
         boolean flag2 = false;
         Intrinsics.checkNotNull(set2);
         Set set3 = !set2.isEmpty() ? set : null;
         String str4 = set3 != null
            ? CollectionsKt.joinToString(set3, ",", " relative ", "", -1, "...", item -> computeCharSequenceAlt((net.minecraft.network.packet.s2c.play.PositionFlag)item))
            : null;
         if (str4 == null) {
            str4 = "";
         }

         str = str3 + str4;
      } else if (packet2 instanceof PlayerRotationS2CPacket) {
         String str5 = "rotation yaw %.2f%s pitch %.2f%s";
         Object[] objArr2 = new Object[]{
            ((PlayerRotationS2CPacket)packet).yaw(),
            ((PlayerRotationS2CPacket)packet).relativeYaw() ? " relative" : "",
            ((PlayerRotationS2CPacket)packet).pitch(),
            ((PlayerRotationS2CPacket)packet).relativePitch() ? " relative" : ""
         };
         objArr2 = objArr2;
         str = String.format(str5, Arrays.copyOf(objArr2, objArr2.length));
         Intrinsics.checkNotNullExpressionValue(str, "");
      } else {
         str = null;
      }

      if (str != null) {
         String str6 = str;
         long longVal2 = System.currentTimeMillis();
         Iterable items = list;
         boolean flag3 = false;
         Iterable items2 = items;
         ArrayList list2 = new ArrayList();
         boolean flag4 = false;

         for (Object obj : items2) {
            ServerCorrections.Received received = (ServerCorrections.Received)obj;
            boolean flag5 = false;
            if (longVal2 - received.getLong() <= 1000L) {
               list2.add(obj);
            }
         }

         list = CollectionsKt.takeLast(CollectionsKt.plus(list2, new ServerCorrections.Received(longVal2, str6)), 4);
      }
   }

   @NotNull
   public final String getText() {
      long longVal2 = System.currentTimeMillis();
      Iterable items = list;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         ServerCorrections.Received received = (ServerCorrections.Received)obj;
         boolean flag3 = false;
         if (longVal2 - received.getLong() <= 1000L) {
            list2.add(obj);
         }
      }

      return CollectionsKt.joinToString(list2, "", "", "", -1, "...", item -> ((ServerCorrections.Received)item).getText());
   }

   public final void apply(PlayerPositionLookS2CPacket playerPositionLookS2CPacket) {
      ClientPlayerEntity player2;
      EntityPosition entityPosition;
      Vec3d vec;
      Object[] objArr;
      Logger logger;
      String str;
      String str2;
      label63: {
         player2 = MinecraftClient.getInstance().player;
         EntityPosition entityPosition2 = playerPositionLookS2CPacket.change();
         Intrinsics.checkNotNullExpressionValue(entityPosition2, "");
         entityPosition = entityPosition2;
         vec = player2 != null ? player2.getEntityPos() : null;
         logger = LOGGER;
         str = "FLAG: server teleported us -- we were at {} yaw {} pitch {} onGround {}; server says {} (delta {})";
         objArr = new Object[6];
         if (vec != null) {
            str2 = this.formatText(vec);
            if (str2 != null) {
               break label63;
            }
         }

         str2 = "(no player)";
      }

      Object[] objArr2;
      byte byteVal;
      label58: {
         objArr[0] = str2;
         objArr2 = objArr;
         byteVal = 1;
         if (player2 != null) {
            ClientPlayerEntity player3 = player2;
            byte byteVal2 = 1;
            Object[] objArr3 = objArr;
            String str3 = "FLAG: server teleported us -- we were at {} yaw {} pitch {} onGround {}; server says {} (delta {})";
            Logger logger2 = logger;
            boolean flag = false;
            String str4 = "%.2f";
            Object[] objArr4 = new Object[]{player3.getYaw()};
            objArr4 = objArr4;
            String str5 = String.format(str4, Arrays.copyOf(objArr4, objArr4.length));
            Intrinsics.checkNotNullExpressionValue(str5, "");
            String str6 = str5;
            logger = logger2;
            str = str3;
            objArr2 = objArr3;
            byteVal = byteVal2;
            str2 = str6;
            if (str6 != null) {
               break label58;
            }
         }

         str2 = "?";
      }

      label53: {
         objArr2[byteVal] = str2;
         objArr2 = objArr;
         byteVal = 2;
         if (player2 != null) {
            ClientPlayerEntity player4 = player2;
            byte byteVal3 = 2;
            Object[] objArr5 = objArr;
            String str7 = str;
            Logger logger3 = logger;
            boolean flag2 = false;
            String str8 = "%.2f";
            Object[] objArr6 = new Object[]{player4.getPitch()};
            objArr6 = objArr6;
            String str9 = String.format(str8, Arrays.copyOf(objArr6, objArr6.length));
            Intrinsics.checkNotNullExpressionValue(str9, "");
            String str10 = str9;
            logger = logger3;
            str = str7;
            objArr2 = objArr5;
            byteVal = byteVal3;
            str2 = str10;
            if (str10 != null) {
               break label53;
            }
         }

         str2 = "?";
      }

      objArr2[byteVal] = str2;
      objArr[3] = player2 != null ? player2.isOnGround() : false;
      EntityPosition entityPosition3 = entityPosition;
      byte byteVal4 = 4;
      Object[] objArr7 = objArr;
      String str11 = str;
      Logger logger4 = logger;
      boolean flag3 = false;
      ServerCorrections serverCorrections = REF;
      Vec3d vec2 = entityPosition3.position();
      Intrinsics.checkNotNullExpressionValue(vec2, "");
      String str12 = "to " + serverCorrections.formatText(vec2) + " yaw %.2f pitch %.2f";
      Object[] objArr8 = new Object[]{entityPosition3.yaw(), entityPosition3.pitch()};
      objArr8 = objArr8;
      String str13 = String.format(str12, Arrays.copyOf(objArr8, objArr8.length));
      Intrinsics.checkNotNullExpressionValue(str13, "");
      String str14 = str13;
      Set set = playerPositionLookS2CPacket.relatives();
      Set set2 = set;
      str14 = str14;
      byteVal4 = byteVal4;
      objArr7 = objArr7;
      str11 = str11;
      logger4 = logger4;
      boolean flag4 = false;
      Intrinsics.checkNotNull(set2);
      boolean flag5 = !set2.isEmpty();
      logger = logger4;
      str = str11;
      String str15 = (flag5 ? set : null) != null
         ? CollectionsKt.joinToString((Set<net.minecraft.network.packet.s2c.play.PositionFlag>)(flag5 ? set : null), ",", " relative ", "", -1, "...", item -> computeCharSequence((net.minecraft.network.packet.s2c.play.PositionFlag)item))
         : null;
      if (str15 == null) {
         str15 = "";
      }

      label47: {
         objArr7[byteVal4] = str14 + str15;
         objArr2 = objArr;
         byteVal = 5;
         if (vec != null) {
            Vec3d vec3 = vec;
            byteVal4 = 5;
            objArr7 = objArr;
            str11 = str11;
            logger4 = logger4;
            boolean flag6 = false;
            String str16 = "%.4f,%.4f,%.4f";
            Object[] objArr9 = new Object[]{entityPosition.position().x - vec3.x, entityPosition.position().y - vec3.y, entityPosition.position().z - vec3.z};
            objArr9 = objArr9;
            String str17 = String.format(str16, Arrays.copyOf(objArr9, objArr9.length));
            Intrinsics.checkNotNullExpressionValue(str17, "");
            str14 = str17;
            logger = logger4;
            str = str11;
            objArr2 = objArr7;
            byteVal = byteVal4;
            str2 = str14;
            if (str14 != null) {
               break label47;
            }
         }

         str2 = "?";
      }

      objArr2[byteVal] = str2;
      logger.warn(str, objArr);
      this.update();
   }

   public final String formatText(Vec3d vec3d) {
      String str = "(%.4f,%.4f,%.4f)";
      Object[] objArr = new Object[]{vec3d.x, vec3d.y, vec3d.z};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      return str2;
   }

   public static final CharSequence computeCharSequenceAlt(PositionFlag positionFlag) {
      Intrinsics.checkNotNullParameter(positionFlag, "");
      String str = positionFlag.name().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(str, "");
      return str;
   }

   public static final CharSequence computeCharSequence(long l, ServerCorrections.Received arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return "; server " + arg.getText() + " " + (l - arg.getLong()) + " ms ago";
   }

   public static final CharSequence computeCharSequence(PositionFlag positionFlag) {
      Intrinsics.checkNotNullParameter(positionFlag, "");
      String str = positionFlag.name().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(str, "");
      return str;
   }

   public static final class Received {
      public final long longVal;
      @NotNull
      public final String text;

      public Received(long l, @NotNull String string) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.longVal = l;
         this.text = string;
      }

      public final long getLong() {
         return this.longVal;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }
   }
}
