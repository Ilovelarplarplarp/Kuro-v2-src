package kuro.neo;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class NeoComponent {
   public static final String TEXT = "neopathfinder";
   public static final Logger LOGGER = LoggerFactory.getLogger("neopathfinder");
   public static final int COUNT = Math.min(8, Math.max(2, Runtime.getRuntime().availableProcessors()));
   public static final int COUNTAlt = Math.min(4, COUNT);
   public static final int COUNTNext = 512;
   public static final ThreadPoolExecutor THREADPOOLEXECUTOR = getThreadPoolExecutor();

   public static Executor getExecutor() {
      return THREADPOOLEXECUTOR;
   }

   public static ThreadPoolExecutor getThreadPoolExecutor() {
      AtomicInteger atomicInteger = new AtomicInteger(1);
      ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(COUNTAlt, COUNT, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(512), runnable -> {
         Thread thread2 = new Thread(runnable);
         thread2.setName("neopathfinder-worker-" + atomicInteger.getAndIncrement());
         thread2.setDaemon(true);
         thread2.setUncaughtExceptionHandler((thread, throwable) -> LOGGER.error("Uncaught exception in {}", thread.getName(), throwable));
         return thread2;
      }, (runnable, threadPoolExecutor) -> {
         if (!threadPoolExecutor.isShutdown()) {
            LOGGER.warn("NeoPathfinder executor saturated; running task on calling thread");
            runnable.run();
         }
      });
      threadPoolExecutor2.allowCoreThreadTimeOut(true);
      return threadPoolExecutor2;
   }

   public static MinecraftClient getMinecraftClient() {
      return MinecraftClient.getInstance();
   }
}
