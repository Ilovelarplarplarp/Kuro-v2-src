package kuro.event;

import dev.kuroplus.api.LicenseGate;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import kuro.core.cfg.CfgComponent11;
import kuro.core.cfg.CfgComponent13;
import kuro.render.gui.DebugModule;
import net.minecraft.client.MinecraftClient;

public final class KuroEvent2 {
   public static final KuroEvent2 REF = new KuroEvent2();
   public static final ThreadLocal<Object> THREADLOCAL = new ThreadLocal<>();
   public final Object obj = new Object();
   public final Map<Object, List<KuroEvent2.Entry2>> map = new LinkedHashMap<>();
   public final Map<Class<?>, KuroEvent2.Entry2[]> mapAlt = new ConcurrentHashMap<>();
   public final AtomicInteger atomicInteger = new AtomicInteger();
   public final Lookup lookup = MethodHandles.lookup();
   public volatile BiConsumer<Throwable, KuroEvent2.Entry> biConsumer;
   public volatile LicenseGate licenseGate = () -> true;

   public void apply(LicenseGate licenseGate) {
      this.licenseGate = Objects.requireNonNull(licenseGate);
   }

   public static KuroEvent2 get() {
      return new KuroEvent2();
   }

   public void apply(BiConsumer<Throwable, KuroEvent2.Entry> biConsumer) {
      this.biConsumer = biConsumer;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void applyAlt(Object object) {
      if (object != null) {
         ArrayList list2 = new ArrayList();
         HashSet set2 = new HashSet();
         Class cls = object.getClass();

         KuroEvent3 kuroEvent3 = null;
         label133:
         while (cls != null && cls != Object.class) {
            Method[] methodArr = cls.getDeclaredMethods();
            Arrays.sort(methodArr, Comparator.comparing(Method::getName).thenComparing(method -> Arrays.toString(method.getParameterTypes())));
            Method[] methodArr2 = methodArr;
            int num = methodArr2.length;
            int num2 = 0;

            label131:
            while (true) {
               if (num2 >= num) {
                  int num3 = 1060013731 - 2138484892;

                  while (true) {
                     switch (num3) {
                        case -2080583481:
                        default:
                           continue label133;
                        case -1078471161:
                           cls = cls.getSuperclass();
                           num3 = 800411667 + 1413972148;
                     }
                  }
               }

               label139: {
                  Method method2 = methodArr2[num2];
                  KuroEvent6 kuroEvent6 = method2.getAnnotation(KuroEvent6.class);
                  if (kuroEvent6 != null) {
                     int num4 = 1678612330 - -12082039;

                     label124:
                     while (true) {
                        switch (num4) {
                           case 361688126:
                           default:
                              if (method2.getParameterCount() != 1) {
                                 break label124;
                              }

                              num4 = -1635227371 - 1915093530;
                              break;
                           case 744646395:
                              Class cls2 = method2.getParameterTypes()[0];
                              if (Event.class.isAssignableFrom(cls2)) {
                                 num4 = -1703046960 - -352359545;

                                 while (true) {
                                    switch (num4) {
                                       case -1350687415:
                                       default:
                                          String str = method2.getName() + Arrays.toString(method2.getParameterTypes());
                                          if (!set2.add(str)) {
                                             break label124;
                                          }

                                          num4 = 1567075167 ^ 1326843746;
                                          break;
                                       case 309439549:
                                          Class cls3 = cls2;
                                          EventConsumer eventConsumer2 = this.computeEventConsumer(object, cls, method2, cls2);
                                          if (eventConsumer2 != null) {
                                             num4 = -1330359000 + -885582577;

                                             label92:
                                             while (true) {
                                                switch (num4) {
                                                   case -31512541:
                                                   default:
                                                      kuroEvent3 = KuroEvent3.REFNext;
                                                      break label92;
                                                   case 2079025719:
                                                }

                                                if (kuroEvent6.get() != null) {
                                                   kuroEvent3 = kuroEvent6.get();
                                                   break;
                                                }

                                                num4 = -1283286539 + 1251773998;
                                             }

                                             KuroEvent3 kuroEvent32 = kuroEvent3;
                                             KuroEvent2.Entry2 entry2 = new KuroEvent2.Entry2(
                                                object, cls3, kuroEvent32, kuroEvent6.check(), this.atomicInteger.getAndIncrement(), eventConsumer2
                                             );
                                             list2.add(entry2);
                                             KuroEvent4.apply(object, cls3, kuroEvent32);
                                             break label139;
                                          }
                                          break label124;
                                    }
                                 }
                              }
                              break label124;
                           case 1690694369:
                              if (Modifier.isStatic(method2.getModifiers()) || method2.isBridge()) {
                                 break label124;
                              }

                              num4 = 2071576038 ^ 1861702104;
                        }
                     }
                  }

                  switch (-765374821 ^ -258771784) {
                     case -1179195603:
                     default:
                        continue;
                     case 586299939:
                  }
               }

               while (true) {
                  num2++;
                  label96:
                  switch (-1424283581 ^ 313380718) {
                     case -1179195603:
                     default:
                        continue label131;
                     case 586299939:
                  }
               }
            }
         }

         int num5 = 339609147 ^ 448442544;

         while (true) {
            switch (num5) {
               case 243578507:
               default:
                  if (list2.isEmpty()) {
                     return;
                  }

                  num5 = 859938726 - -214540450;
                  break;
               case 1074479176:
                  synchronized (this.obj) {
                     this.map.put(object, List.copyOf(list2));
                     this.mapAlt.clear();
                     return;
                  }
            }
         }
      }
   }

   public EventConsumer computeEventConsumer(Object object, Class<?> class_, Method method, Class<?> class2) {
      try {
         method.setAccessible(true);
         Lookup lookup2 = MethodHandles.privateLookupIn(class_, this.lookup);
         MethodHandle methodHandle = lookup2.unreflect(method);

         try {
            CallSite callSite = LambdaMetafactory.metafactory(
               lookup2,
               "accept",
               MethodType.methodType(EventConsumer.class, class_),
               MethodType.methodType(void.class, Event.class),
               methodHandle,
               MethodType.methodType(void.class, class2)
            );
            return (EventConsumer)callSite.getTarget().invoke((Object)object);
         } catch (Throwable err) {
            MethodHandle methodHandle2 = methodHandle.asType(MethodType.methodType(void.class, Object.class, Event.class));
            return event -> {
               try {
                  methodHandle2.invokeExact((Object)object, (Event)event);
               } catch (Throwable elem) {
                  if (elem instanceof RuntimeException err2) {
                     throw err2;
                  } else {
                     throw new RuntimeException("event invoke failed", elem);
                  }
               }
            };
         }
      } catch (Throwable err3) {
         try {
            method.setAccessible(true);
            return event -> {
               try {
                  method.invoke(object, event);
               } catch (Throwable elem2) {
                  Throwable err2 = elem2 instanceof InvocationTargetException elem && elem.getCause() != null ? elem.getCause() : elem2;
                  if (err2 instanceof RuntimeException elem3) {
                     throw elem3;
                  } else {
                     throw new RuntimeException("event invoke failed", err2);
                  }
               }
            };
         } catch (Throwable err4) {
            KuroEvent4.apply("Could not compile listener " + class_.getName() + "#" + method.getName(), err4);
            return null;
         }
      }
   }

   public void apply(Object object) {
      if (object != null) {
         synchronized (this.obj) {
            if (this.map.remove(object) != null) {
               this.mapAlt.clear();
            }
         }
      }
   }

   public boolean matches(Class<? extends Event> class_) {
      return class_ != null && this.compute(class_).length > 0;
   }

   public int getInt() {
      synchronized (this.obj) {
         return this.map.values().stream().mapToInt(List::size).sum();
      }
   }

   public <T extends Event> T computeEvent(T event) {
      if (event == null) {
         return null;
      }

      int num = -11722804 - 826876403;

      label149:
      while (true) {
         switch (num) {
            case -838599207:
            default:
               if (!this.licenseGate.permitted()) {
                  return (T)event;
               }

               num = 1626094172 ^ 2110599587;
               break;
            case -286622472:
               break label149;
            case 488705023:
               if (event instanceof CfgComponent13) {
                  num = -448540776 ^ -610763025;
                  break;
               } else if (!(event instanceof CfgComponent11)) {
                  num = -143358079 + -143264393;
                  break;
               }
            case 1054585207:
               this.updateNext();
               break label149;
         }
      }

      KuroEvent2.Entry2[] entry2Arr = this.compute(event.getClass());
      if (entry2Arr.length == 0) {
         return (T)event;
      }

      KuroEvent4.apply(event, entry2Arr.length);
      boolean flag2 = event.checkMain();
      KuroEvent2.Entry2[] entry2Arr2 = entry2Arr;
      int num2 = entry2Arr2.length;
      int num3 = 0;

      label141:
      while (num3 < num2) {
         KuroEvent2.Entry2 entry2 = entry2Arr2[num3];
         if (!flag2 || !event.checkSub() || entry2.flagAlt()) {
            num = 1863552937 - 741529292;

            label127:
            while (true) {
               switch (num) {
                  case 1122023645:
                  default:
                     if (entry2.objAlt() instanceof KuroEvent kuroEvent && !kuroEvent.check_11()) {
                        break label127;
                     }

                     num = 886835192 - -450280617;
                     break;
                  case 1337115809:
                     Object obj2 = THREADLOCAL.get();
                     THREADLOCAL.set(entry2.objAlt());

                     try {
                        try {
                           entry2.eventConsumerAlt().accept(event);
                        } catch (Throwable err) {
                           Throwable err2 = err;
                           KuroEvent4.apply(
                              "Listener failed: owner="
                                 + entry2.objAlt().getClass().getName()
                                 + " event="
                                 + event.getClass().getName()
                                 + " priority="
                                 + entry2.refAlt(),
                              err
                           );
                           BiConsumer biConsumer2 = this.biConsumer;
                           if (biConsumer2 != null) {
                              try {
                                 biConsumer2.accept(err2, new KuroEvent2.Entry(entry2.objAlt(), entry2.typeClassAlt(), entry2.refAlt(), entry2.flagAlt()));
                              } catch (Throwable err3) {
                              }
                           }
                        }
                        break label127;
                     } finally {
                        THREADLOCAL.set(obj2);
                     }
               }
            }
         }

         num = -545257459 ^ -1915780300;

         while (true) {
            switch (num) {
               case 874429313:
               default:
                  continue label141;
               case 1380944697:
                  num3++;
                  num = -1390567177 + -2029970806;
            }
         }
      }

      return (T)event;
   }

   public void updateNext() {
      try {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client != null && !client.isOnThread()) {
            DebugModule.applyAlt("events", "Render event posted from non-render thread: " + Thread.currentThread().getName());
         }
      } catch (Throwable ignored) {
      }
   }

   public KuroEvent2.Entry2[] compute(Class<?> class_) {
      KuroEvent2.Entry2[] cached = this.mapAlt.get(class_);
      if (cached != null) {
         return cached;
      }

      synchronized (this.obj) {
         cached = this.mapAlt.get(class_);
         if (cached != null) {
            return cached;
         }

         List<KuroEvent2.Entry2> matches = new ArrayList<>();
         for (List<KuroEvent2.Entry2> list : this.map.values()) {
            for (KuroEvent2.Entry2 entry : list) {
               if (entry.typeClassAlt().isAssignableFrom(class_)) {
                  matches.add(entry);
               }
            }
         }

         matches.sort(Comparator.comparingInt((KuroEvent2.Entry2 e) -> e.refAlt().ordinal()).thenComparingInt(KuroEvent2.Entry2::countAlt));
         cached = matches.toArray(KuroEvent2.Entry2[]::new);
         this.mapAlt.put(class_, cached);
         return cached;
      }
   }

   public void update() {
      synchronized (this.obj) {
         this.map.clear();
         this.mapAlt.clear();
      }
   }

   public void updateAlt() {
      synchronized (this.obj) {
         DebugModule.apply("events", "=== Registered Listeners (" + this.getInt() + " total) ===");
         for (java.util.Map.Entry<Object, List<KuroEvent2.Entry2>> mapEntry : this.map.entrySet()) {
            DebugModule.apply("events", " Owner: " + mapEntry.getKey().getClass().getName());
            for (KuroEvent2.Entry2 listener : mapEntry.getValue()) {
               DebugModule.apply(
                  "events",
                  "  - " + listener.typeClassAlt().getSimpleName() + " [" + listener.refAlt() + "] cancel=" + listener.flagAlt() + " order=" + listener.countAlt()
               );
            }
         }

         DebugModule.apply("events", "=== Cache (" + this.mapAlt.size() + " event types) ===");
         for (java.util.Map.Entry<Class<?>, KuroEvent2.Entry2[]> cacheEntry : this.mapAlt.entrySet()) {
            DebugModule.apply("events", " " + cacheEntry.getKey().getSimpleName() + ": " + cacheEntry.getValue().length + " listeners");
         }
      }
   }

   public record Entry(Object obj, Class<? extends Event> typeClass, KuroEvent3 ref, boolean flag) {

      public Object objAlt() {
         return this.obj;
      }

      public Class<? extends Event> typeClassAlt() {
         return this.typeClass;
      }

      public KuroEvent3 refAlt() {
         return this.ref;
      }

      public boolean flagAlt() {
         return this.flag;
      }
   }

   public record Entry2(Object obj, Class<? extends Event> typeClass, KuroEvent3 ref, boolean flag, int count, EventConsumer eventConsumer) {

      public Object objAlt() {
         return this.obj;
      }

      public Class<? extends Event> typeClassAlt() {
         return this.typeClass;
      }

      public KuroEvent3 refAlt() {
         return this.ref;
      }

      public boolean flagAlt() {
         return this.flag;
      }

      public int countAlt() {
         return this.count;
      }

      public EventConsumer eventConsumerAlt() {
         return this.eventConsumer;
      }
   }
}
