package kuro.event;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kuro.core.cfg.CfgComponent;
import kuro.core.cfg.CfgComponent10;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent13;
import kuro.core.cfg.CfgComponent14;
import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent17;
import kuro.core.cfg.CfgComponent18;
import kuro.core.cfg.CfgComponent19;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent20;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent22;
import kuro.core.cfg.CfgComponent23;
import kuro.core.cfg.CfgComponent4;
import kuro.core.cfg.CfgComponent5;
import kuro.core.cfg.CfgComponent6;
import kuro.core.cfg.CfgComponent7;
import kuro.core.cfg.CfgComponent9;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryComponent5;
import kuro.render.gui.DebugModule;
import kuro.render.gui.GuiComponent19;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.PlayerInput;

public final class KuroEvent5 {
   public static final AtomicBoolean ATOMICBOOLEAN = new AtomicBoolean();
   public static final AtomicBoolean ATOMICBOOLEANAlt = new AtomicBoolean();
   public static final AtomicBoolean ATOMICBOOLEANNext = new AtomicBoolean();
   public static volatile long longVal = Long.MIN_VALUE;
   public static volatile long longValAlt = Long.MIN_VALUE;
   public static volatile long longValNext = Long.MIN_VALUE;
   public static volatile long longValMain;
   public static volatile String text = null;
   public static final AtomicLong ATOMICLONG = new AtomicLong();
   public static final AtomicLong ATOMICLONGAlt = new AtomicLong();
   public static final AtomicLong ATOMICLONGNext = new AtomicLong();
   public static final AtomicLong ATOMICLONGMain = new AtomicLong();
   public static final AtomicLong ATOMICLONGSub = new AtomicLong();
   public static final AtomicLong ATOMICLONGExtra = new AtomicLong();
   public static final AtomicLong ATOMICLONGCore = new AtomicLong();

   public static void updateMain() {
      ATOMICBOOLEAN.set(false);
      ATOMICBOOLEANAlt.set(false);
      ATOMICBOOLEANNext.set(false);
   }

   public static void updateSub() {
      apply("fabric");
   }

   public static void apply(String string) {
      if (text == null) {
         synchronized (KuroEvent5.class) {
            if (text == null) {
               text = string;
               DebugModule.apply("events", "Tick source selected: " + string);
            }
         }
      }

      if (text.equals(string)) {
         try {
            RegistryComponent5.update();
            GuiComponent19.updateAlt();
         } catch (Throwable err) {
         }

         longValMain++;
         ATOMICLONG.incrementAndGet();
         longVal = Long.MIN_VALUE;
         longValAlt = Long.MIN_VALUE;
         longValNext = Long.MIN_VALUE;
         KuroEvent2.REF.computeEvent(new CfgComponent9(CfgComponent9.Mode.REF));
      }
   }

   public static void updateAlt() {
      applyAlt("fabric");
   }

   public static void applyAlt(String string) {
      if (text == null || text.equals(string)) {
         KuroEvent2.REF.computeEvent(new CfgComponent9(CfgComponent9.Mode.REFAlt));
      }
   }

   public static long getLongAlt() {
      return longValMain;
   }

   public static void update() {
      KuroEvent2.REF.computeEvent(new CfgComponent());
   }

   public static CfgComponent16 compute(ClientPlayerEntity clientPlayerEntity) {
      long longVal2 = longValMain;
      if (longVal == longVal2) {
         return null;
      }

      longVal = longVal2;
      longValAlt = longVal2;
      ATOMICLONGAlt.incrementAndGet();
      ATOMICLONGNext.incrementAndGet();
      KuroEvent2.REF.computeEvent(new CfgComponent18());
      CfgComponent16 cfgComponent16 = new CfgComponent16(
         CfgComponent16.Mode.REF,
         clientPlayerEntity.getX(),
         clientPlayerEntity.getY(),
         clientPlayerEntity.getZ(),
         clientPlayerEntity.getYaw(),
         clientPlayerEntity.getPitch(),
         clientPlayerEntity.isOnGround()
      );
      return KuroEvent2.REF.computeEvent(cfgComponent16);
   }

   public static CfgComponent16 computeAlt(ClientPlayerEntity clientPlayerEntity) {
      long longVal2 = longValMain;
      if (longValNext == longVal2) {
         return null;
      }

      longValNext = longVal2;
      ATOMICLONGMain.incrementAndGet();
      CfgComponent16 cfgComponent16 = new CfgComponent16(
         CfgComponent16.Mode.REFAlt,
         clientPlayerEntity.getX(),
         clientPlayerEntity.getY(),
         clientPlayerEntity.getZ(),
         clientPlayerEntity.getYaw(),
         clientPlayerEntity.getPitch(),
         clientPlayerEntity.isOnGround()
      );
      return KuroEvent2.REF.computeEvent(cfgComponent16);
   }

   public static void apply(float f) {
      if (ATOMICBOOLEANNext.compareAndSet(false, true)) {
         ATOMICLONGCore.incrementAndGet();
         KuroEvent2.REF.computeEvent(new CfgComponent11(f));
      }
   }

   public static void apply(DrawContext drawContext, RenderTickCounter renderTickCounter) {
      if (ATOMICBOOLEAN.compareAndSet(false, true)) {
         ATOMICLONGSub.incrementAndGet();
         KuroEvent2.REF.computeEvent(new CfgComponent13(drawContext, renderTickCounter));
      }
   }

   public static void apply(DrawContext drawContext) {
      if (drawContext != null) {
         if (ATOMICBOOLEANAlt.compareAndSet(false, true)) {
            ATOMICLONGExtra.incrementAndGet();
            KuroEvent2.REF.computeEvent(new CfgComponent23(drawContext));
         }
      }
   }

   public static CfgComponent5 compute(int i, int j) {
      return KuroEvent2.REF.computeEvent(new CfgComponent5(i, j));
   }

   public static CfgComponent7 computeAlt(int i, int j) {
      return KuroEvent2.REF.computeEvent(new CfgComponent7(i, j));
   }

   public static CfgComponent15 compute(LivingEntity livingEntity) {
      return KuroEvent2.REF.computeEvent(new CfgComponent15(livingEntity));
   }

   public static CfgComponent22 getMain() {
      return KuroEvent2.REF.computeEvent(new CfgComponent22());
   }

   public static CfgComponent10 getCore() {
      return KuroEvent2.REF.computeEvent(new CfgComponent10());
   }

   public static PlayerInput computePlayerInput(PlayerInput playerInput) {
      CfgComponent6 cfgComponent6 = new CfgComponent6(playerInput);
      KuroEvent2.REF.computeEvent(cfgComponent6);
      return cfgComponent6.getPlayerInput();
   }

   public static CfgComponent17 get() {
      return KuroEvent2.REF.computeEvent(new CfgComponent17());
   }

   public static CfgComponent2 computeAlt(Packet<?> packet) {
      return KuroEvent2.REF.computeEvent(new CfgComponent2(CfgComponent2.Mode.REFAlt, packet));
   }

   public static CfgComponent2 compute(Packet<?> packet) {
      return KuroEvent2.REF.computeEvent(new CfgComponent2(CfgComponent2.Mode.REF, packet));
   }

   public static CfgComponent20 getSub() {
      return KuroEvent2.REF.computeEvent(new CfgComponent20());
   }

   public static CfgComponent4 getExtra() {
      return KuroEvent2.REF.computeEvent(new CfgComponent4());
   }

   public static CfgComponent19 getAlt() {
      return KuroEvent2.REF.computeEvent(new CfgComponent19());
   }

   public static CfgComponent21 getNext() {
      return KuroEvent2.REF.computeEvent(new CfgComponent21());
   }

   public static CfgComponent14 compute(RegistryComponent4 arg, boolean bl) {
      return KuroEvent2.REF.computeEvent(new CfgComponent14(arg, bl));
   }

   public static long getLong() {
      return ATOMICLONG.get();
   }

   public static long getLongNext() {
      return ATOMICLONGAlt.get();
   }

   public static long getLongExtra() {
      return ATOMICLONGNext.get();
   }

   public static long getLongMain() {
      return ATOMICLONGMain.get();
   }

   public static long getLongSub() {
      return ATOMICLONGSub.get();
   }

   public static long getLongCore() {
      return ATOMICLONGCore.get();
   }

   public static void updateNext() {
      ATOMICLONG.set(0L);
      ATOMICLONGAlt.set(0L);
      ATOMICLONGNext.set(0L);
      ATOMICLONGMain.set(0L);
      ATOMICLONGSub.set(0L);
      ATOMICLONGCore.set(0L);
   }
}
