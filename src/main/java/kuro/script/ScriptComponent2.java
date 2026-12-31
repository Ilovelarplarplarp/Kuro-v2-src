package kuro.script;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import kuro.config.QolConfig;
import kuro.core.cfg.CfgComponent14;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent5;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent6;
import kuro.hud.widget.WidgetComponent3;
import kuro.hud.widget.WidgetComponent4;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;

public final class ScriptComponent2 {
   public static final ScriptComponent2 Ob = new ScriptComponent2();
   public static final Gson Oc = new Gson();
   public final Map<String, DaModule> Od = new ConcurrentHashMap<>();
   public final Map<String, Deque<ScriptComponent2.Entry>> Oe = new ConcurrentHashMap<>();
   public final Set<String> Of = new LinkedHashSet<>();
   public boolean flag;
   public boolean Og;
   public float amount = -1.0F;
   public Path Oh;
   public static final String Oi = "// Kuro+ script. Turn it on in the list and it runs whenever you're in a world.\n// Libraries (same names as JsMacros): Chat, Player, KeyBind, Client, World, Time,\n// GlobalVars, JsMacros (events) and Kuro (modules). Click an entry on the right to insert it.\n\nChat.log(\"Hello from \" + Player.getPlayer().getName());\n\n// Runs every time a chat message arrives\nJsMacros.on(\"RecvMessage\", (event) => {\n  if (event.text.indexOf(\"hello\") >= 0) {\n    console.log(\"Someone said hello\");\n  }\n});\n";

   public static ScriptComponent2 get() {
      return Ob;
   }

   public static void update() {
      KuroEvent2.REF.applyAlt(Ob);
   }

   public Path getPath() {
      if (this.Oh == null) {
         Path filePath = WidgetComponent4.get().getAlt().getPathAux().resolve("scripts");

         try {
            Files.createDirectories(filePath);
         } catch (IOException ioErr) {
         }

         this.Oh = filePath;
      }

      return this.Oh;
   }

   public Path computePath(String string) {
      return this.getPath().resolve(string + ".js");
   }

   public Path computePathAlt(String string) {
      return this.getPath().resolve(string + ".blocks.json");
   }

   public boolean matchesMain(String string) {
      return Files.exists(this.computePathAlt(string));
   }

   public List<String> getList() {
      ArrayList list2 = new ArrayList();

      try (Stream<Path> stream2 = Files.list(this.getPath())) {
         stream2.<String>map(path -> path.getFileName().toString())
            .filter(string -> string.endsWith(".js"))
            .map(string -> string.substring(0, string.length() - 3))
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .forEach(list2::add);
      } catch (IOException ioErr) {
      }

      return list2;
   }

   public String formatText(Path path) {
      try {
         return Files.readString(path, StandardCharsets.UTF_8);
      } catch (IOException ioErr) {
         return "";
      }
   }

   public void apply(Path path, String string) {
      try {
         Files.writeString(path, string, StandardCharsets.UTF_8);
      } catch (IOException ioErr) {
         System.out.println("[Kuro+] could not save " + path + ": " + ioErr);
      }
   }

   public String formatText(String string) {
      HashSet set = new HashSet();

      for (String str : this.getList()) {
         set.add(str.toLowerCase(Locale.ROOT));
      }

      int num = 1;

      while (true) {
         String str2 = string + " " + num;
         if (!set.contains(str2.toLowerCase(Locale.ROOT))) {
            return str2;
         }

         num++;
      }
   }

   public String formatText(boolean bl) {
      String str = this.formatText(bl ? "Blocks" : "Script");
      if (bl) {
         ScriptComponent3.Part part = ScriptComponent3.Part.get();
         this.apply(this.computePathAlt(str), part.getText());
         this.apply(this.computePath(str), part.getTextAlt());
      } else {
         this.apply(
            this.computePath(str),
            "// Kuro+ script. Turn it on in the list and it runs whenever you're in a world.\n// Libraries (same names as JsMacros): Chat, Player, KeyBind, Client, World, Time,\n// GlobalVars, JsMacros (events) and Kuro (modules). Click an entry on the right to insert it.\n\nChat.log(\"Hello from \" + Player.getPlayer().getName());\n\n// Runs every time a chat message arrives\nJsMacros.on(\"RecvMessage\", (event) => {\n  if (event.text.indexOf(\"hello\") >= 0) {\n    console.log(\"Someone said hello\");\n  }\n});\n"
         );
      }

      return str;
   }

   public String formatText(String string, String string2) {
      string2 = WidgetComponent3.formatText(string2.trim());
      if (!string2.isEmpty()
         && (!string2.equalsIgnoreCase(string) || !string2.equals(string))
         && (!Files.exists(this.computePath(string2)) || string2.equalsIgnoreCase(string))) {
         boolean flag2 = this.Of.contains(string);
         this.apply(string);

         try {
            Files.move(this.computePath(string), this.computePath(string2), StandardCopyOption.REPLACE_EXISTING);
            if (Files.exists(this.computePathAlt(string))) {
               Files.move(this.computePathAlt(string), this.computePathAlt(string2), StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (IOException ioErr) {
            return string;
         }

         this.Of.remove(string);
         if (flag2) {
            this.Of.add(string2);
         }

         this.updateAlt();
         Deque deque = this.Oe.remove(string);
         if (deque != null) {
            this.Oe.put(string2, deque);
         }

         if (flag2) {
            this.applyMain(string2);
         }

         return string2;
      } else {
         return string;
      }
   }

   public void applyNext(String string) {
      this.apply(string);
      this.Of.remove(string);
      this.updateAlt();
      this.Oe.remove(string);

      try {
         Files.deleteIfExists(this.computePath(string));
         Files.deleteIfExists(this.computePathAlt(string));
      } catch (IOException ioErr) {
      }
   }

   public Path getPathAlt() {
      return this.getPath().resolve("enabled.json");
   }

   public void updateNext() {
      if (!this.flag) {
         this.flag = true;

         try {
            List list2 = (List)Oc.fromJson(this.formatText(this.getPathAlt()), new ScriptComponent2.Part(this).getType());
            if (list2 != null) {
               this.Of.addAll(list2);
            }
         } catch (Exception err) {
         }
      }
   }

   public void updateAlt() {
      this.apply(this.getPathAlt(), Oc.toJson(new ArrayList<>(this.Of)));
   }

   public boolean matchesNext(String string) {
      this.updateNext();
      return this.Of.contains(string);
   }

   public void apply(String string, boolean bl) {
      this.updateNext();
      if (bl) {
         this.Of.add(string);
      } else {
         this.Of.remove(string);
      }

      this.updateAlt();
      if (bl && MinecraftClient.getInstance().world != null) {
         this.applyMain(string);
      }

      if (!bl) {
         this.apply(string);
      }
   }

   public boolean matches(String string) {
      DaModule daModule = this.Od.get(string);
      return daModule != null && daModule.check();
   }

   public int computeInt(String string) {
      DaModule daModule = this.Od.get(string);
      return daModule == null ? -1 : daModule.Oy;
   }

   public void applyMain(String string) {
      this.apply(string);
      String str = this.formatText(this.computePath(string));
      DaModule daModule = new DaModule(string, str);
      this.Od.put(string, daModule);
      apply(string, "Started", false);
      daModule.update();
   }

   public void apply(String string) {
      DaModule daModule = this.Od.remove(string);
      if (daModule != null && daModule.check()) {
         daModule.updateAlt();
         apply(string, "Stopped", false);
      }
   }

   public static void apply(DaModule arg) {
      if (!arg.Ou && arg.Ov == null) {
         apply(arg.Op, "Finished", false);
      }
   }

   public void updateMain() {
      for (String str : new ArrayList<>(this.Od.keySet())) {
         this.apply(str);
      }
   }

   public void apply(String string, Map<String, Object> map) {
      for (DaModule daModule : this.Od.values()) {
         daModule.apply(string, map);
      }
   }

   public static void apply(String string, String string2, boolean bl) {
      Deque deque = Ob.Oe.computeIfAbsent(string, stringx -> new ArrayDeque<>());
      synchronized (deque) {
         for (String str : string2.split("\n")) {
            deque.addLast(new ScriptComponent2.Entry(str, bl, System.currentTimeMillis()));
         }

         while (deque.size() > 300) {
            deque.removeFirst();
         }
      }
   }

   public List<ScriptComponent2.Entry> computeList(String string) {
      Deque deque = this.Oe.get(string);
      if (deque == null) {
         return List.of();
      }

      synchronized (deque) {
         return new ArrayList<>(deque);
      }
   }

   public void applyAlt(String string) {
      this.Oe.remove(string);
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkAlt()) {
         this.updateNext();
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient.world != null && minecraftClient.player != null && !this.Og) {
            this.Og = true;
            this.amount = -1.0F;

            for (String str : new ArrayList<>(this.Of)) {
               if (Files.exists(this.computePath(str))) {
                  this.applyMain(str);
               }
            }

            this.apply("JoinServer", Collections.singletonMap("address", QolConfig.getText()));
         } else if (minecraftClient.world == null && this.Og) {
            this.Og = false;
            this.updateMain();
         }

         if (!this.Od.isEmpty()) {
            for (DaModule daModule : this.Od.values()) {
               daModule.updateNext();
            }

            this.apply("Tick", Map.of());
            if (minecraftClient.player != null) {
               float fVal = minecraftClient.player.getHealth();
               if (this.amount >= 0.0F && fVal < this.amount) {
                  this.apply("Damage", Map.of("damage", (double)(this.amount - fVal), "health", (double)fVal));
                  if (fVal <= 0.0F) {
                     this.apply("Death", Map.of());
                  }
               }

               this.amount = fVal;
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      if (this.Og) {
         this.Og = false;
         this.updateMain();
      }
   }

   @KuroEvent6
   public void apply(CfgComponent5 arg) {
      if (!this.Od.isEmpty() && GuiComponent18.computeScreen(MinecraftClient.getInstance()) == null && arg.getIntAlt() != 2) {
         String str = GlComponent3.getType().createFromCode(GlComponent3.computeIntSub(arg.getInt())).getTranslationKey();
         this.apply("Key", Map.of("key", str, "action", arg.checkAlt() ? 1 : 0));
      }
   }

   @KuroEvent6
   public void apply(CfgComponent14 arg) {
      if (!this.Od.isEmpty()) {
         this.apply("ModuleToggle", Map.of("module", arg.get().getTextNext(), "enabled", arg.checkAlt()));
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (!this.Od.isEmpty() && arg.checkAlt()) {
         String str = null;
         if (arg.getPacket() instanceof GameMessageS2CPacket gameMessageS2CPacket && !gameMessageS2CPacket.overlay()) {
            str = gameMessageS2CPacket.content().getString();
         } else if (arg.getPacket() instanceof ChatMessageS2CPacket chatMessageS2CPacket) {
            String str2 = chatMessageS2CPacket.body().content();
            str = "<" + chatMessageS2CPacket.serializedParameters().name().getString() + "> " + str2;
         } else if (arg.getPacket() instanceof ProfilelessChatMessageS2CPacket profilelessChatMessageS2CPacket) {
            str = profilelessChatMessageS2CPacket.message().getString();
         }

         if (str != null) {
            this.apply("RecvMessage", Map.of("text", str));
         }
      }
   }

   public record Entry(String Oj, boolean Ok, long Ol) {

      public String OjAlt() {
         return this.Oj;
      }

      public boolean OkAlt() {
         return this.Ok;
      }

      public long OlAlt() {
         return this.Ol;
      }
   }

   public class Part extends TypeToken<List<String>> {
      public Part(ScriptComponent2 arg) {
      }
   }
}
