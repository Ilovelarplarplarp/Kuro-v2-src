package kuro.script;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import kuro.config.QolConfig;
import kuro.core.color.ColorComponent2;
import kuro.module.misc.ScriptSettingsModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent27;
import kuro.ui.notify.NotifyComponent;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.mozilla.javascript.ConsString;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

public final class ScriptComponent {
   public static final ScriptComponent.Part11 NS = new ScriptComponent.Part11();

   public static void apply(DaModule arg, Context context, Scriptable scriptable) {
      apply(scriptable, "Chat", new ScriptComponent.Part2(arg));
      apply(scriptable, "Player", new ScriptComponent.Part10());
      apply(scriptable, "KeyBind", new ScriptComponent.Part12());
      apply(scriptable, "Client", new ScriptComponent.Part6(arg));
      apply(scriptable, "World", new ScriptComponent.Part9());
      apply(scriptable, "Time", new ScriptComponent.Part7(arg));
      apply(scriptable, "GlobalVars", NS);
      apply(scriptable, "JsMacros", new ScriptComponent.Part(arg));
      apply(scriptable, "JavaWrapper", new ScriptComponent.Part3());
      apply(scriptable, "Kuro", new ScriptComponent.Part4(arg));
      apply(scriptable, "console", new ScriptComponent.Part8(arg));
      context.evaluateString(scriptable, "function print(){ console.log(Array.prototype.join.call(arguments, ' ')); }", "kuro", 1, null);
   }

   public static void apply(Scriptable scriptable, String string, Object object) {
      ScriptableObject.putProperty(scriptable, string, Context.javaToJS(object, scriptable));
   }

   public static <T> T computeObject(Supplier<T> supplier) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      return (T)(minecraftClient.isOnThread() ? supplier.get() : minecraftClient.submit(supplier).join());
   }

   public static void apply(Runnable runnable) {
      computeObject(() -> {
         runnable.run();
         return null;
      });
   }

   public static String formatText(Object object) {
      return object == null ? "null" : Context.toString(object);
   }

   public static final class Part {
      public final DaModule NX;

      public Part(DaModule arg) {
         this.NX = arg;
      }

      public Object on(String string, Function function) {
         if (DaModule.getList().stream().noneMatch(string2 -> string2.equalsIgnoreCase(string))) {
            throw new IllegalArgumentException("unknown event " + string + "; try " + String.join(", ", DaModule.getList()));
         }

         DaModule.Entry mapEntry = new DaModule.Entry(string, function);
         this.NX.Or.add(mapEntry);
         return mapEntry;
      }

      public boolean removeListener(Object object) {
         return this.NX.Or.remove(object);
      }

      public List<String> getEvents() {
         return DaModule.getList();
      }
   }

   public static final class Part10 {
      public ScriptComponent.Part5 getPlayer() {
         return MinecraftClient.getInstance().player == null ? null : new ScriptComponent.Part5();
      }
   }

   public static final class Part11 {
      public final Map<String, Object> NW = new ConcurrentHashMap<>();

      public Object computeObject(String string, Object object) {
         return object == null ? this.NW.remove(string) : this.NW.put(string, object);
      }

      public Object putString(String string, String string2) {
         return this.computeObject(string, string2);
      }

      public Object putInt(String string, int i) {
         return this.computeObject(string, i);
      }

      public Object put(String string, double d) {
         return this.computeObject(string, d);
      }

      public Object put(String string, boolean bl) {
         return this.computeObject(string, bl);
      }

      public Object put(String string, Object object) {
         return this.computeObject(string, object);
      }

      public String getString(String string) {
         Object obj = this.NW.get(string);
         return obj == null ? null : String.valueOf(obj);
      }

      public int getInt(String string) {
         return this.NW.get(string) instanceof Number obj ? obj.intValue() : 0;
      }

      public double getDouble(String string) {
         return this.NW.get(string) instanceof Number obj ? obj.doubleValue() : 0.0;
      }

      public boolean getBoolean(String string) {
         return Boolean.TRUE.equals(this.NW.get(string));
      }

      public Object get(String string) {
         return this.NW.get(string);
      }

      public Object removeVariable(String string) {
         return this.NW.remove(string);
      }

      public int inc(String string) {
         return (Integer)this.NW.merge(string, 1, (object, object2) -> (object instanceof Number obj ? obj.intValue() : 0) + 1);
      }

      public int dec(String string) {
         return (Integer)this.NW.merge(string, -1, (object, object2) -> (object instanceof Number obj ? obj.intValue() : 0) - 1);
      }

      public boolean toggle(String string) {
         return (Boolean)this.NW.merge(string, true, (object, object2) -> !Boolean.TRUE.equals(object));
      }
   }

   public static final class Part12 {
      public static final Map<String, String> NY = Map.ofEntries(
         Map.entry("forward", "key.forward"),
         Map.entry("back", "key.back"),
         Map.entry("left", "key.left"),
         Map.entry("right", "key.right"),
         Map.entry("jump", "key.jump"),
         Map.entry("sneak", "key.sneak"),
         Map.entry("sprint", "key.sprint"),
         Map.entry("attack", "key.attack"),
         Map.entry("use", "key.use"),
         Map.entry("drop", "key.drop"),
         Map.entry("inventory", "key.inventory"),
         Map.entry("swap", "key.swapOffhand"),
         Map.entry("chat", "key.chat"),
         Map.entry("pick", "key.pickItem")
      );

      public static KeyBinding computeKeyBinding(String string) {
         String str = NY.getOrDefault(string.toLowerCase(Locale.ROOT), string);

         for (KeyBinding keyBinding : MinecraftClient.getInstance().options.allKeys) {
            if (keyBinding.getId().equals(str)) {
               return keyBinding;
            }
         }

         return null;
      }

      public void keyBind(String string, boolean bl) {
         ScriptComponent.apply(() -> {
            KeyBinding keyBinding2 = computeKeyBinding(string);
            if (keyBinding2 == null) {
               throw new IllegalArgumentException("no key binding called " + string);
            }

            ColorComponent2.apply(keyBinding2, bl, bl);
         });
      }

      public void keyDown(String string) {
         this.keyBind(string, true);
      }

      public void keyUp(String string) {
         this.keyBind(string, false);
      }

      public boolean isPressed(String string) {
         return ScriptComponent.computeObject(() -> {
            KeyBinding str = computeKeyBinding(string);
            return str != null && str.isPressed();
         });
      }

      public List<String> getKeys() {
         ArrayList str = new ArrayList();

         for (KeyBinding keyBinding : MinecraftClient.getInstance().options.allKeys) {
            str.add(keyBinding.getId());
         }

         return str;
      }
   }

   public static final class Part2 {
      public final DaModule NU;

      public Part2(DaModule arg) {
         this.NU = arg;
      }

      public void log(Object object) {
         String str = ScriptComponent.formatText(object);
         ScriptComponent2.apply(this.NU.Op, str, false);
         ScriptComponent.apply(() -> GuiComponent27.apply(Text.literal(str)));
      }

      public void say(Object object) {
         String str = ScriptComponent.formatText(object);
         ScriptComponent.apply(() -> {
            ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
            if (player2 != null && !str.isBlank()) {
               if (str.startsWith("/")) {
                  player2.networkHandler.sendChatCommand(str.substring(1));
               } else {
                  player2.networkHandler.sendChatMessage(str);
               }
            }
         });
      }

      public void toast(Object object, Object object2) {
         NotifyComponent.applyNext(ScriptComponent.formatText(object), ScriptComponent.formatText(object2));
      }
   }

   public static final class Part3 {
      public Object type(Object object) {
         return object;
      }

      public Object wrap(Object object) {
         return object;
      }
   }

   public static final class Part4 {
      public final DaModule NZ;

      public Part4(DaModule arg) {
         this.NZ = arg;
      }

      public static RegistryComponent4 compute(String string) {
         RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(string);
         if (registryComponent4 == null) {
            throw new IllegalArgumentException("no module called " + string);
         } else {
            return registryComponent4;
         }
      }

      public boolean isEnabled(String string) {
         return compute(string).check_36();
      }

      public void setEnabled(String string, boolean bl) {
         RegistryComponent4 registryComponent42 = compute(string);
         ScriptComponent.apply(() -> registryComponent42.applyExt(bl));
      }

      public void toggle(String string) {
         RegistryComponent4 registryComponent43 = compute(string);
         ScriptComponent.apply(registryComponent43::updateAux);
      }

      public List<String> modules() {
         ArrayList registryComponent4 = new ArrayList();

         for (RegistryComponent4 registryComponent42 : RegistryComponent.REF.getList()) {
            registryComponent4.add(registryComponent42.getTextNext());
         }

         return registryComponent4;
      }

      public Object computeObject(String string, Object object) {
         return this.computeObject(string, object, 0.0, 0.0, null);
      }

      public Object computeObject(String string, double d, double e, double f) {
         return this.computeObject(string, d, e, f, null);
      }

      public Object computeObject(String string, String string2, String... strings) {
         return this.computeObject(string, string2, 0.0, 0.0, strings);
      }

      public Object computeObject(String string, Object object, double d, double e, String[] strings) {
         Object obj = object instanceof ConsString ? object.toString() : object;
         return ScriptComponent.computeObject(() -> {
            ScriptSettingsModule elem = ScriptSettingsModule.get();
            if (elem == null) {
               return obj;
            }

            Object obj2 = elem.compute(this.NZ.Op, string, obj, d, e, strings).getObject();
            return obj2 instanceof Double dObj && dObj == Math.rint(dObj) && Math.abs(dObj) < 1.0E15 ? dObj : obj2;
         });
      }

      public void notify(Object object) {
         NotifyComponent.applyNext(this.NZ.Op, ScriptComponent.formatText(object));
      }

      public void stop() {
         throw new DaModule.Part2();
      }
   }

   public static final class Part5 {
      public static PlayerEntity getPlayerEntity() {
         ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
         if (player2 == null) {
            throw new IllegalStateException("not in a world");
         } else {
            return player2;
         }
      }

      public String getName() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().getName().getString());
      }

      public double getX() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().getX());
      }

      public double getY() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().getY());
      }

      public double getZ() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().getZ());
      }

      public double getYaw() {
         return ScriptComponent.computeObject(() -> (double)getPlayerEntity().getYaw());
      }

      public double getPitch() {
         return ScriptComponent.computeObject(() -> (double)getPlayerEntity().getPitch());
      }

      public double getHealth() {
         return ScriptComponent.computeObject(() -> (double)getPlayerEntity().getHealth());
      }

      public double getMaxHealth() {
         return ScriptComponent.computeObject(() -> (double)getPlayerEntity().getMaxHealth());
      }

      public int getHunger() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().getHungerManager().getFoodLevel());
      }

      public boolean isSneaking() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().isSneaking());
      }

      public boolean isSprinting() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().isSprinting());
      }

      public boolean isOnGround() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().isOnGround());
      }

      public boolean isInWater() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().isTouchingWater());
      }

      public String getMainHandName() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().getMainHandStack().getName().getString());
      }

      public String getMainHand() {
         return ScriptComponent.computeObject(() -> Registries.ITEM.getId(getPlayerEntity().getMainHandStack().getItem()).toString());
      }

      public int getSelectedSlot() {
         return ScriptComponent.computeObject(() -> getPlayerEntity().getInventory().getSelectedSlot());
      }

      public void selectSlot(int i) {
         ScriptComponent.apply(() -> getPlayerEntity().getInventory().setSelectedSlot(Math.max(0, Math.min(8, i))));
      }

      public void lookAt(double d, double e) {
         ScriptComponent.apply(() -> {
            PlayerEntity player3 = getPlayerEntity();
            player3.setYaw((float)d);
            player3.setPitch((float)Math.max(-90.0, Math.min(90.0, e)));
         });
      }

      public void lookAtPos(double d, double e, double f) {
         ScriptComponent.apply(() -> {
            PlayerEntity player4 = getPlayerEntity();
            double dVal = d - player4.getX();
            double dVal2 = e - player4.getEyeY();
            double dVal3 = f - player4.getZ();
            player4.setYaw((float)Math.toDegrees(Math.atan2(-dVal, dVal3)));
            player4.setPitch((float)(-Math.toDegrees(Math.atan2(dVal2, Math.sqrt(dVal * dVal + dVal3 * dVal3)))));
         });
      }
   }

   public static final class Part6 {
      public final DaModule NV;

      public Part6(DaModule arg) {
         this.NV = arg;
      }

      public void update() {
         this.NV.apply(1);
      }

      public void apply(int i) {
         this.NV.apply(i);
      }

      public int fps() {
         return MinecraftClient.getInstance().getCurrentFps();
      }

      public Object waitFor(Function function) {
         return ScriptComponent.computeObject(() -> this.NV.computeObject(function));
      }

      public String version() {
         return ScriptComponent.computeObject(() -> {
            QolConfig.get();
            return QolConfig.getText();
         });
      }

      public boolean isModLoaded(String string) {
         return FabricLoader.getInstance().isModLoaded(string);
      }
   }

   public static final class Part7 {
      public final DaModule Oa;

      public Part7(DaModule arg) {
         this.Oa = arg;
      }

      public long currentTimeMillis() {
         return System.currentTimeMillis();
      }

      public void sleep(double d) {
         this.Oa.apply((long)d);
      }
   }

   public static final class Part8 {
      public final DaModule NT;

      public Part8(DaModule arg) {
         this.NT = arg;
      }

      public void debug(Object object) {
         ScriptComponent2.apply(this.NT.Op, ScriptComponent.formatText(object), false);
      }

      public void warn(Object object) {
         ScriptComponent2.apply(this.NT.Op, ScriptComponent.formatText(object), true);
      }
   }

   public static final class Part9 {
      public boolean isLoaded() {
         return MinecraftClient.getInstance().world != null;
      }

      public long getTime() {
         return ScriptComponent.computeObject(() -> MinecraftClient.getInstance().world == null ? 0L : MinecraftClient.getInstance().world.getTime());
      }

      public String getDimension() {
         return ScriptComponent.computeObject(
            () -> MinecraftClient.getInstance().world == null ? "" : MinecraftClient.getInstance().world.getRegistryKey().getValue().getPath()
         );
      }

      public String getBlock(double d, double e, double f) {
         return ScriptComponent.computeObject(() -> {
            ClientWorld world2 = MinecraftClient.getInstance().world;
            if (world2 == null) {
               return "";
            }

            BlockState state = world2.getBlockState(BlockPos.ofFloored(d, e, f));
            return Registries.BLOCK.getId(state.getBlock()).toString();
         });
      }

      public List<String> getPlayers() {
         return ScriptComponent.computeObject(() -> {
            ArrayList list = new ArrayList();
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            if (minecraftClient.world != null) {
               for (PlayerEntity player2 : minecraftClient.world.getPlayers()) {
                  if (player2 != minecraftClient.player) {
                     list.add(player2.getName().getString());
                  }
               }
            }

            return list;
         });
      }

      public double nearestPlayer() {
         return ScriptComponent.computeObject(() -> {
            MinecraftClient list = MinecraftClient.getInstance();
            double minecraftClient = -1.0;
            if (list.world != null && list.player != null) {
               for (PlayerEntity player3 : list.world.getPlayers()) {
                  if (player3 != list.player) {
                     double dVal = player3.distanceTo(list.player);
                     if (minecraftClient < 0.0 || dVal < minecraftClient) {
                        minecraftClient = dVal;
                     }
                  }
               }
            }

            return minecraftClient;
         });
      }
   }
}
