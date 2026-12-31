package kuro.script;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import net.kurocrack.script.ScriptWrapFactory;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

public final class DaModule {
   public static final ContextFactory Om = new DaModule.Part();
   public static final Set<String> On = Set.of(
      "java.util.ArrayList", "java.lang.String", "java.lang.Double", "java.lang.Integer", "java.lang.Long", "java.lang.Float", "java.lang.Boolean"
   );
   public static final ThreadLocal<DaModule> Oo = new ThreadLocal<>();
   public final String Op;
   public final String Oq;
   public final List<DaModule.Entry> Or = new CopyOnWriteArrayList<>();
   public final LinkedBlockingQueue<Runnable> Os = new LinkedBlockingQueue<>();
   public final Thread Ot;
   public volatile boolean Ou;
   public volatile boolean flag;
   public volatile String Ov;
   public volatile long Ow;
   public Scriptable Ox;
   public volatile int Oy = -1;

   public static boolean matches(String string) {
      return string.startsWith("kp.da.") || string.equals("kuro.script.ScriptRun$Listener") || On.contains(string);
   }

   public DaModule(String string, String string2) {
      this.Op = string;
      this.Oq = string2;
      this.Ot = new Thread(this::run, "Kuro+ script " + string);
      this.Ot.setDaemon(true);
   }

   public void update() {
      this.Ot.start();
   }

   public void updateAlt() {
      this.Ou = true;
      this.Ot.interrupt();
   }

   public boolean check() {
      return !this.flag;
   }

   public void apply(String string, Map<String, Object> map) {
      if (!this.Ou && !this.flag) {
         for (DaModule.Entry mapEntry : this.Or) {
            if (mapEntry.Oz.equalsIgnoreCase(string)) {
               if (this.Os.size() > 200) {
                  return;
               }

               this.Os.add(() -> this.apply(mapEntry.OA, map));
            }
         }
      }
   }

   public synchronized void updateNext() {
      this.Ow++;
      this.notifyAll();
   }

   public void apply(int i) {
      long longVal = this.Ow + Math.max(1, i);
      synchronized (this) {
         while (this.Ow < longVal) {
            if (this.Ou) {
               throw new DaModule.Part2();
            }

            try {
               this.wait(200L);
            } catch (InterruptedException interruptedException) {
               throw new DaModule.Part2();
            }
         }
      }
   }

   public void apply(long l) {
      try {
         Thread.sleep(Math.max(0L, l));
      } catch (InterruptedException interruptedException) {
         throw new DaModule.Part2();
      }

      if (this.Ou) {
         throw new DaModule.Part2();
      }
   }

   public void apply(Function function, Map<String, Object> map) {
      Context context2 = Context.getCurrentContext();
      Scriptable scriptable = context2.newObject(this.Ox);
      if (map != null) {
         for (Map.Entry mapEntry : map.entrySet()) {
            ScriptableObject.putProperty(scriptable, (String)mapEntry.getKey(), Context.javaToJS(mapEntry.getValue(), this.Ox));
         }
      }

      function.call(context2, this.Ox, this.Ox, new Object[]{scriptable, scriptable});
   }

   public Object computeObject(Function function, Object... objects) {
      Context context2 = Om.enterContext();
      DaModule daModule = Oo.get();
      Oo.set(this);

      try {
         return function.call(context2, this.Ox, this.Ox, objects);
      } finally {
         Oo.set(daModule);
         Context.exit();
      }
   }

   public void run() {
      Oo.set(this);
      Context context2 = Om.enterContext();

      try {
         this.Ox = context2.initSafeStandardObjects();
         ScriptComponent.apply(this, context2, this.Ox);
         context2.evaluateString(this.Ox, this.Oq, this.Op, 1, null);

         while (!this.Ou && !this.Or.isEmpty()) {
            Runnable task = this.Os.poll(250L, TimeUnit.MILLISECONDS);
            if (task != null) {
               try {
                  task.run();
               } catch (RhinoException rhinoException2) {
                  ScriptComponent2.apply(this.Op, "Error: " + this.formatText(rhinoException2), true);
               }
            }
         }
      } catch (DaModule.Part2 | InterruptedException interruptedException) {
      } catch (RhinoException rhinoException3) {
         this.Ov = this.formatText(rhinoException3);
         ScriptComponent2.apply(this.Op, "Error: " + this.Ov, true);
      } catch (Throwable err) {
         if (!(err.getCause() instanceof DaModule.Part2)) {
            this.Ov = String.valueOf(err);
            ScriptComponent2.apply(this.Op, "Error: " + this.Ov, true);
         }
      } finally {
         this.flag = true;
         Context.exit();
         Oo.remove();
         ScriptComponent2.apply(this);
      }
   }

   public String formatText(RhinoException rhinoException) {
      if (rhinoException.getCause() instanceof DaModule.Part2) {
         throw (DaModule.Part2)rhinoException.getCause();
      }

      this.Oy = rhinoException.lineNumber();
      String str = rhinoException.details();
      return (rhinoException.lineNumber() > 0 ? "line " + rhinoException.lineNumber() + ": " : "") + str;
   }

   public static List<String> getList() {
      return new ArrayList<>(List.of("Tick", "Key", "RecvMessage", "Damage", "Death", "JoinServer", "ModuleToggle"));
   }

   public record Entry(String Oz, Function OA) {

      public String OzAlt() {
         return this.Oz;
      }

      public Function OAAlt() {
         return this.OA;
      }
   }

   public static class Part extends ContextFactory {
      public Context makeContext() {
         Context context2 = super.makeContext();
         context2.setLanguageVersion(200);
         context2.setOptimizationLevel(-1);
         context2.setInstructionObserverThreshold(5000);
         context2.setClassShutter(DaModule::matches);
         context2.setWrapFactory(new ScriptWrapFactory());
         return context2;
      }

      public void observeInstructionCount(Context context, int i) {
         DaModule daModule = DaModule.Oo.get();
         if (daModule != null && daModule.Ou) {
            throw new DaModule.Part2();
         }
      }
   }

   public static final class Part2 extends Error {
      public Part2() {
         super("script stopped", null, false, false);
      }
   }
}
