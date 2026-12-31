package kuro.module.combat;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.AudioFormat.Encoding;
import javax.sound.sampled.LineEvent.Type;
import kuro.core.cfg.CfgComponent15;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent3;
import kuro.event.KuroEvent6;
import kuro.hud.widget.WidgetComponent3;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent27;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public class HitSoundsModule extends RegistryComponent4 {
   public static final int COUNT = 8;
   public static final String TEXT = "None";
   public final WorldComponent12 ref = new WorldComponent12("Sound", "Select a .wav file from kuroplus/hitsounds", "None", List.of("None"));
   public final WorldComponent8 refAlt = new WorldComponent8("Refresh", "Rescan kuroplus/hitsounds for new .wav files", false);
   public final WorldComponent8 refNext = new WorldComponent8("Random", "Pick a random .wav file from kuroplus/hitsounds", false);
   public final WorldComponent10 refMain = new WorldComponent10("Volume", "Playback volume (%)", 100.0, 0.0, 200.0, 5.0).computeAlt("%");
   public final WorldComponent8 refSub = new WorldComponent8("Players Only", "Only play hit sounds when hitting players", true).get();
   public final Map<Path, HitSoundsModule.Entry> map = new ConcurrentHashMap<>();
   public final AtomicInteger atomicInteger = new AtomicInteger(0);
   public final ExecutorService executorService = Executors.newSingleThreadExecutor(runnable -> {
      Thread thread = new Thread(runnable, "KuroPlus-HitSounds");
      thread.setDaemon(true);
      return thread;
   });
   public boolean flag = false;

   public HitSoundsModule() {
      super("HitSounds", "Plays a custom .wav sound from kuroplus/hitsounds when hitting an entity", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub);
      this.apply(false);
      this.refAlt.computeAlt(boolean_ -> {
         if (Boolean.TRUE.equals(boolean_)) {
            this.apply(true);
            this.refAlt.apply(false);
         }
      });
   }

   @Override
   public void update() {
      this.flag = false;
      this.apply(false);
   }

   @KuroEvent6(get = KuroEvent3.REFSub)
   public void apply(CfgComponent15 arg) {
      if (!arg.checkSub() && this.mc.player != null && this.mc.world != null) {
         LivingEntity living = arg.getLivingEntity();
         if (living != null) {
            if (!this.refSub.getBoolean() || living instanceof PlayerEntity) {
               float fVal = this.refMain.getDoubleMain().floatValue();
               if (!(fVal <= 0.0F)) {
                  String str = this.ref.getTextMain();
                  boolean flag2 = this.refNext.getBoolean();
                  this.executorService.execute(() -> this.apply(str, flag2, fVal));
               }
            }
         }
      }
   }

   public Path getPath() {
      return WidgetComponent3.get().getPathAux().resolve("hitsounds");
   }

   public void updateNext() {
      try {
         Files.createDirectories(this.getPath());
      } catch (IOException ioErr) {
      }
   }

   public List<Path> computeList(Path path) {
      try (Stream<Path> stream2 = Files.list(path)) {
         return stream2.filter(routeVal -> Files.isRegularFile(routeVal))
            .filter(routeVal -> routeVal.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".wav"))
            .sorted(Comparator.comparing(routeVal -> routeVal.getFileName().toString().toLowerCase(Locale.ROOT)))
            .toList();
      } catch (IOException ioErr) {
         return List.of();
      }
   }

   public void apply(boolean bl) {
      Path filePath = this.getPath();
      this.updateNext();
      this.map.clear();
      List list2 = this.computeList(filePath).stream().map(path -> path.getFileName().toString()).toList();
      if (list2.isEmpty()) {
         this.ref.apply(List.of("None"));
         if (bl && this.mc.player != null) {
            GuiComponent27.apply("§d[HitSounds]§r No .wav files found in §f" + filePath.toAbsolutePath());
         }
      } else {
         this.ref.apply(list2);
         if (bl && this.mc.player != null) {
            GuiComponent27.applyNext("§d[HitSounds]§r Loaded " + list2.size() + " .wav sound(s). Selected: §f" + this.ref.getTextMain());
         }
      }
   }

   public void apply(String string, boolean bl, float f) {
      if (this.atomicInteger.get() < 8) {
         Path filePath = this.getPath();
         this.updateNext();
         Path filePath2 = this.computePath(filePath, string, bl);
         if (filePath2 == null) {
            if (!this.flag) {
               this.flag = true;
               this.mc.execute(() -> GuiComponent27.apply("§d[HitSounds]§r Put a .wav file in: §f" + filePath.toAbsolutePath()));
            }
         } else {
            HitSoundsModule.Entry mapEntry = this.compute(filePath2);
            if (mapEntry != null) {
               try {
                  Clip clip2 = AudioSystem.getClip();
                  this.atomicInteger.incrementAndGet();
                  clip2.addLineListener(lineEvent -> {
                     if (lineEvent.getType() == Type.STOP || lineEvent.getType() == Type.CLOSE) {
                        this.atomicInteger.updateAndGet(i -> Math.max(0, i - 1));
                        clip2.close();
                     }
                  });
                  clip2.open(mapEntry.audioFormatAlt(), mapEntry.byteValArrayAlt(), 0, mapEntry.byteValArrayAlt().length);
                  apply(clip2, f);
                  clip2.start();
               } catch (Throwable err) {
                  this.atomicInteger.updateAndGet(i -> Math.max(0, i - 1));
               }
            }
         }
      }
   }

   public Path computePath(Path path, String string, boolean bl) {
      List list2 = this.computeList(path);
      if (list2.isEmpty()) {
         return null;
      }

      if (bl) {
         return (Path)list2.get(ThreadLocalRandom.current().nextInt(list2.size()));
      }

      if (string != null && !string.isBlank() && !"None".equals(string)) {
         for (Path filePath : (Iterable<Path>)list2) {
            if (filePath.getFileName().toString().equalsIgnoreCase(string)) {
               return filePath;
            }
         }
      }

      return (Path)list2.get(0);
   }

   public HitSoundsModule.Entry compute(Path path) {
      try {
         long longVal2 = Files.getLastModifiedTime(path).toMillis();
         HitSoundsModule.Entry mapEntry = this.map.get(path);
         if (mapEntry != null && mapEntry.longValAlt() == longVal2) {
            return mapEntry;
         }

         try (
            BufferedInputStream bufferedInputStream = new BufferedInputStream(Files.newInputStream(path));
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(bufferedInputStream);
         ) {
            AudioFormat audioFormat2 = audioInputStream.getFormat();
            AudioFormat audioFormat3 = audioFormat2;
            AudioInputStream audioInputStream2 = audioInputStream;
            if (audioFormat2.getEncoding() != Encoding.PCM_SIGNED || audioFormat2.getSampleSizeInBits() != 16) {
               int num = audioFormat2.getChannels() == -1 ? 2 : audioFormat2.getChannels();
               float fVal = audioFormat2.getSampleRate() == -1.0F ? 44100.0F : audioFormat2.getSampleRate();
               audioFormat3 = new AudioFormat(Encoding.PCM_SIGNED, fVal, 16, num, num * 2, fVal, false);
               audioInputStream2 = AudioSystem.getAudioInputStream(audioFormat3, audioInputStream);
            }

            byte[] byteValArr = audioInputStream2.readAllBytes();
            if (audioInputStream2 != audioInputStream) {
               audioInputStream2.close();
            }

            HitSoundsModule.Entry mapEntry2 = new HitSoundsModule.Entry(longVal2, audioFormat3, byteValArr);
            this.map.put(path, mapEntry2);
            return mapEntry2;
         }
      } catch (Throwable err) {
         return null;
      }
   }

   public static void apply(Clip clip, float f) {
      if (clip.isControlSupported(javax.sound.sampled.FloatControl.Type.MASTER_GAIN)) {
         FloatControl floatControl = (FloatControl)clip.getControl(javax.sound.sampled.FloatControl.Type.MASTER_GAIN);
         float fVal = Math.max(1.0E-4F, f / 100.0F);
         float fVal2 = 20.0F * (float)Math.log10(fVal);
         float fVal3 = Math.max(floatControl.getMinimum(), Math.min(floatControl.getMaximum(), fVal2));
         floatControl.setValue(fVal3);
      }
   }

   public record Entry(long longVal, AudioFormat audioFormat, byte[] byteValArray) {

      public long longValAlt() {
         return this.longVal;
      }

      public AudioFormat audioFormatAlt() {
         return this.audioFormat;
      }

      public byte[] byteValArrayAlt() {
         return this.byteValArray;
      }
   }
}
