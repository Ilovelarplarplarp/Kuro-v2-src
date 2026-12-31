package kuro.ui.notify;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import kuro.core.io.Duration;
import kuro.module.misc.NotificationsModule;
import kuro.module.registry.RegistryComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Util;

public final class NotifyComponent {
   public static final NotifyComponent BK = new NotifyComponent();
   public static final int BL = 32;
   public final Deque<NotifyComponent.Entry> BM = new ArrayDeque<>();

   public long getLong() {
      return (long)(Duration.REF.getDoubleMain() * 1000.0);
   }

   public static void applyNext(String string, String string2) {
      BK.applyAlt(string, string2, NotifyComponent.Mode.BT, BK.getLong());
   }

   public static void apply(String string, String string2, NotifyComponent.Mode arg) {
      BK.applyAlt(string, string2, arg, BK.getLong());
   }

   public static void apply(String string, String string2, long l) {
      BK.applyAlt(string, string2, NotifyComponent.Mode.BT, l);
   }

   public static void apply(String string, String string2, NotifyComponent.Mode arg, long l) {
      BK.applyAlt(string, string2, arg, l);
   }

   public static void apply(String string, boolean bl) {
      BK.apply(string, bl ? "Enabled" : "Disabled", bl ? NotifyComponent.Mode.BU : NotifyComponent.Mode.BT, BK.getLong(), true);
   }

   public void applyAlt(String string, String string2, NotifyComponent.Mode arg, long l) {
      this.apply(string, string2, arg, l, false);
   }

   public synchronized void apply(String string, String string2, NotifyComponent.Mode arg, long l, boolean bl) {
      if (check() && l > 0L) {
         this.apply(getInt() - 1);
         NotifyComponent.Mode mode = arg != null ? arg : NotifyComponent.Mode.BT;
         this.BM.addLast(new NotifyComponent.Entry(string == null ? "" : string, string2 == null ? "" : string2, mode, Util.getMeasuringTimeMs(), l, bl));
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         if (minecraftClient2 != null && Duration.REFMain.getBoolean()) {
            minecraftClient2.execute(() -> apply(minecraftClient2));
         }
      }
   }

   public static boolean check() {
      NotificationsModule notificationsModule = RegistryComponent.REF.compute(NotificationsModule.class);
      return notificationsModule == null || notificationsModule.check_36();
   }

   public static void apply(MinecraftClient minecraftClient) {
      if (check() && minecraftClient.getSoundManager() != null) {
         minecraftClient.getSoundManager().play(PositionedSoundInstance.ui((SoundEvent)SoundEvents.UI_BUTTON_CLICK.value(), 1.6F, 0.4F));
      }
   }

   public static void applyExtra(String string, String string2) {
      apply(string, string2, NotifyComponent.Mode.BT);
   }

   public static void applySub(String string, String string2) {
      apply(string, string2, NotifyComponent.Mode.BU);
   }

   public static void applyAlt(String string, String string2) {
      apply(string, string2, NotifyComponent.Mode.BV);
   }

   public static void applyMain(String string, String string2) {
      apply(string, string2, NotifyComponent.Mode.BV);
   }

   public static void apply(String string, String string2) {
      apply(string, string2, NotifyComponent.Mode.BW);
   }

   public static List<NotifyComponent.Entry> getList() {
      return BK.getListAlt();
   }

   public static void update() {
      BK.updateMain();
   }

   public static void updateNext() {
      BK.updateAlt();
   }

   public synchronized List<NotifyComponent.Entry> getListAlt() {
      this.updateMain();
      return new ArrayList<>(this.BM);
   }

   public synchronized void updateMain() {
      this.apply(getInt());
   }

   public static int getInt() {
      return Math.min(32, Math.max(1, Duration.REFAlt.getInt()));
   }

   public void apply(int i) {
      long longVal = Util.getMeasuringTimeMs();
      this.BM.removeIf(arg -> arg.matches(longVal));

      while (this.BM.size() > i) {
         this.BM.removeFirst();
      }
   }

   public synchronized void updateAlt() {
      this.BM.clear();
   }

   public record Entry(String BN, String BO, NotifyComponent.Mode BP, long BQ, long BR, boolean BS) {

      public long computeLong(long l) {
         return l - this.BQ;
      }

      public boolean matches(long l) {
         return this.computeLong(l) >= this.BR;
      }

      public String BOAlt() {
         return this.BN;
      }

      public String getText() {
         return this.BO;
      }

      public NotifyComponent.Mode BPAlt() {
         return this.BP;
      }

      public long BRAlt() {
         return this.BQ;
      }

      public long getLong() {
         return this.BR;
      }

      public boolean BSAlt() {
         return this.BS;
      }
   }

   public enum Mode {
      BT,
      BU,
      BV,
      BW;
   }
}
