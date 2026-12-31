package kuro.script;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ScriptComponent3 {
   public static final List<String> Nh = List.of("Events", "Actions", "Movement", "Control", "Variables");
   public static final List<ScriptComponent3.Entry> Ni = List.of(
      new ScriptComponent3.Entry("health below", "__p().getHealth() < {v}", "10"),
      new ScriptComponent3.Entry("health above", "__p().getHealth() > {v}", "10"),
      new ScriptComponent3.Entry("hunger below", "__p().getHunger() < {v}", "6"),
      new ScriptComponent3.Entry("on ground", "__p().isOnGround()", null),
      new ScriptComponent3.Entry("sneaking", "__p().isSneaking()", null),
      new ScriptComponent3.Entry("sprinting", "__p().isSprinting()", null),
      new ScriptComponent3.Entry("in water", "__p().isInWater()", null),
      new ScriptComponent3.Entry("holding", "__p().getMainHand().toLowerCase().indexOf(String({v}).toLowerCase()) >= 0", "sword"),
      new ScriptComponent3.Entry("module is on", "Kuro.isEnabled({v})", "Sprint"),
      new ScriptComponent3.Entry("key is held", "KeyBind.isPressed({v})", "jump"),
      new ScriptComponent3.Entry("player within", "(World.nearestPlayer() >= 0 && World.nearestPlayer() < {v})", "8"),
      new ScriptComponent3.Entry("variable", "__varIs({v})", "count > 3"),
      new ScriptComponent3.Entry("chance %", "Math.random() * 100 < {v}", "50")
   );
   public static final List<ScriptComponent3.Entry2> Nj = new ArrayList<>();
   public static final Map<String, ScriptComponent3.Entry2> Nk = new LinkedHashMap<>();
   public static final ScriptComponent3.Entry3 Nl = ScriptComponent3.Entry3.compute("state", "on", "off");

   public static ScriptComponent3.Entry compute(String string) {
      for (ScriptComponent3.Entry mapEntry : Ni) {
         if (mapEntry.No.equals(string)) {
            return mapEntry;
         }
      }

      return Ni.get(0);
   }

   public static void apply(
      String string, String string2, ScriptComponent3.Mode2 arg, String string3, String string4, String string5, ScriptComponent3.Entry3... args
   ) {
      apply(string, string2, arg, string3, null, string4, string5, args);
   }

   public static void apply(
      String string,
      String string2,
      ScriptComponent3.Mode2 arg,
      String string3,
      String string4,
      String string5,
      String string6,
      ScriptComponent3.Entry3... args
   ) {
      ScriptComponent3.Entry2 entry2 = new ScriptComponent3.Entry2(string, string2, arg, string3, string5, List.of(args), string6, string4);
      Nj.add(entry2);
      Nk.put(string, entry2);
   }

   public static ScriptComponent3.Entry2 computeAlt(String string) {
      return Nk.get(string);
   }

   public static String formatText(String string) {
      StringBuilder sb = new StringBuilder("\"");

      for (char ch : string.toCharArray()) {
         switch (ch) {
            case '\n':
               sb.append("\\n");
            case '\r':
               break;
            case '"':
               sb.append("\\\"");
               break;
            case '\\':
               sb.append("\\\\");
               break;
            default:
               if (ch >= ' ' && ch != 8232 && ch != 8233) {
                  sb.append(ch);
               } else {
                  sb.append(String.format("\\u%04x", Integer.valueOf(ch)));
               }
         }
      }

      return sb.append('"').toString();
   }

   static {
      apply("start", "Events", ScriptComponent3.Mode2.NN, "When the script starts", "{body}", "Runs once, when you join a world (or turn the script on)");
      apply("tick", "Events", ScriptComponent3.Mode2.NN, "Every tick", "JsMacros.on(\"Tick\", function (event) {\n{body}});", "20 times a second");
      apply(
         "every",
         "Events",
         ScriptComponent3.Mode2.NN,
         "Every {n} seconds",
         "var __t{uid} = 0;\nJsMacros.on(\"Tick\", function (event) {\nif (++__t{uid} % Math.max(1, Math.round({n} * 20)) != 0) return;\n{body}});",
         "Repeats on a timer",
         ScriptComponent3.Entry3.compute("n", "5")
      );
      apply(
         "key",
         "Events",
         ScriptComponent3.Mode2.NN,
         "When {key} is pressed",
         "JsMacros.on(\"Key\", function (event) {\nif (event.action != 1 || event.key != {key}) return;\n{body}});",
         "A key on your keyboard, while no menu is open",
         ScriptComponent3.Entry3.compute("key", ScriptComponent3.Mode.NH, "key.keyboard.r")
      );
      apply(
         "chat",
         "Events",
         ScriptComponent3.Mode2.NN,
         "When chat contains {text}",
         "JsMacros.on(\"RecvMessage\", function (event) {\nif (event.text.toLowerCase().indexOf(String({text}).toLowerCase()) < 0) return;\nvars.message = event.text;\n{body}});",
         "Any chat line with this text (case ignored). The line is in {message}",
         ScriptComponent3.Entry3.computeAlt("text", "hello")
      );
      apply(
         "hurt",
         "Events",
         ScriptComponent3.Mode2.NN,
         "When I take damage",
         "JsMacros.on(\"Damage\", function (event) {\nvars.damage = event.damage;\n{body}});",
         "The amount is in {damage}"
      );
      apply("death", "Events", ScriptComponent3.Mode2.NN, "When I die", "JsMacros.on(\"Death\", function (event) {\n{body}});", "");
      apply(
         "modtoggle",
         "Events",
         ScriptComponent3.Mode2.NN,
         "When {module} turns {state}",
         "JsMacros.on(\"ModuleToggle\", function (event) {\nif (event.module != {module} || event.enabled != ({state} == \"on\")) return;\n{body}});",
         "A Kuro+ module is switched",
         ScriptComponent3.Entry3.compute("module", ScriptComponent3.Mode.NF, "Sprint"),
         Nl
      );
      apply(
         "say",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Say {text}",
         "Chat.say(__fmt({text}));",
         "Sends a chat message, or a command when it starts with /. {name} puts in a variable",
         ScriptComponent3.Entry3.computeAlt("text", "gg")
      );
      apply(
         "log",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Show {text} in chat",
         "Chat.log(__fmt({text}));",
         "Only you see it",
         ScriptComponent3.Entry3.computeAlt("text", "Hello!")
      );
      apply(
         "notify",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Pop up {text}",
         "Kuro.notify(__fmt({text}));",
         "A Kuro+ notification",
         ScriptComponent3.Entry3.computeAlt("text", "Done")
      );
      apply(
         "toggle",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Toggle {module}",
         "Kuro.toggle({module});",
         "",
         ScriptComponent3.Entry3.compute("module", ScriptComponent3.Mode.NF, "Sprint")
      );
      apply(
         "setmod",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Turn {module} {state}",
         "Kuro.setEnabled({module}, {state} == \"on\");",
         "",
         ScriptComponent3.Entry3.compute("module", ScriptComponent3.Mode.NF, "Sprint"),
         Nl
      );
      apply(
         "slot",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Select hotbar slot {n}",
         "__p().selectSlot({n} - 1);",
         "1 to 9",
         ScriptComponent3.Entry3.compute("n", "1")
      );
      apply(
         "tap",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Press {bind}",
         "KeyBind.keyBind({bind}, true);\nClient.waitTick(1);\nKeyBind.keyBind({bind}, false);",
         "One quick press",
         ScriptComponent3.Entry3.compute("bind", ScriptComponent3.Mode.NG, "attack")
      );
      apply(
         "hold",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Hold {bind} for {n} ticks",
         "KeyBind.keyBind({bind}, true);\nClient.waitTick({n});\nKeyBind.keyBind({bind}, false);",
         "20 ticks = 1 second",
         ScriptComponent3.Entry3.compute("bind", ScriptComponent3.Mode.NG, "use"),
         ScriptComponent3.Entry3.compute("n", "20")
      );
      apply(
         "setkey",
         "Actions",
         ScriptComponent3.Mode2.NO,
         "Set {bind} {state}",
         "KeyBind.keyBind({bind}, {state} == \"down\");",
         "Keeps it held until you set it up",
         ScriptComponent3.Entry3.compute("bind", ScriptComponent3.Mode.NG, "forward"),
         ScriptComponent3.Entry3.compute("state", "down", "up")
      );
      apply(
         "look",
         "Movement",
         ScriptComponent3.Mode2.NO,
         "Look at yaw {yaw} pitch {pitch}",
         "__p().lookAt({yaw}, {pitch});",
         "Yaw 0 = south, 90 = west; pitch -90 up, 90 down",
         ScriptComponent3.Entry3.compute("yaw", "0"),
         ScriptComponent3.Entry3.compute("pitch", "0")
      );
      apply(
         "turn",
         "Movement",
         ScriptComponent3.Mode2.NO,
         "Turn {n} degrees",
         "__p().lookAt(__p().getYaw() + {n}, __p().getPitch());",
         "Negative turns left",
         ScriptComponent3.Entry3.compute("n", "90")
      );
      apply(
         "lookpos",
         "Movement",
         ScriptComponent3.Mode2.NO,
         "Look at block {x} {y} {z}",
         "__p().lookAtPos({x} + 0.5, {y} + 0.5, {z} + 0.5);",
         "",
         ScriptComponent3.Entry3.compute("x", "0"),
         ScriptComponent3.Entry3.compute("y", "64"),
         ScriptComponent3.Entry3.compute("z", "0")
      );
      apply(
         "walk",
         "Movement",
         ScriptComponent3.Mode2.NO,
         "Walk {dir} for {n} ticks",
         "KeyBind.keyBind({dir}, true);\nClient.waitTick({n});\nKeyBind.keyBind({dir}, false);",
         "",
         ScriptComponent3.Entry3.compute("dir", "forward", "back", "left", "right"),
         ScriptComponent3.Entry3.compute("n", "20")
      );
      apply(
         "jump", "Movement", ScriptComponent3.Mode2.NO, "Jump", "KeyBind.keyBind(\"jump\", true);\nClient.waitTick(1);\nKeyBind.keyBind(\"jump\", false);", ""
      );
      apply(
         "wait",
         "Control",
         ScriptComponent3.Mode2.NO,
         "Wait {n} ticks",
         "Client.waitTick({n});",
         "20 ticks = 1 second",
         ScriptComponent3.Entry3.compute("n", "20")
      );
      apply("waitsec", "Control", ScriptComponent3.Mode2.NO, "Wait {n} seconds", "Time.sleep({n} * 1000);", "", ScriptComponent3.Entry3.compute("n", "1"));
      apply(
         "waituntil",
         "Control",
         ScriptComponent3.Mode2.NO,
         "Wait until {cond}",
         "while (!({cond})) Client.waitTick(1);",
         "Checks every tick",
         ScriptComponent3.Entry3.compute("cond", ScriptComponent3.Mode.NJ, "on ground")
      );
      apply(
         "if",
         "Control",
         ScriptComponent3.Mode2.NP,
         "If {cond}",
         "if ({cond}) {\n{body}}",
         "",
         ScriptComponent3.Entry3.compute("cond", ScriptComponent3.Mode.NJ, "health below")
      );
      apply(
         "ifelse",
         "Control",
         ScriptComponent3.Mode2.NP,
         "If {cond}",
         "Otherwise",
         "if ({cond}) {\n{body}} else {\n{body2}}",
         "",
         ScriptComponent3.Entry3.compute("cond", ScriptComponent3.Mode.NJ, "health below")
      );
      apply(
         "repeat",
         "Control",
         ScriptComponent3.Mode2.NP,
         "Repeat {n} times",
         "for (var __i{uid} = 0; __i{uid} < {n}; __i{uid}++) {\n{body}}",
         "",
         ScriptComponent3.Entry3.compute("n", "3")
      );
      apply(
         "forever",
         "Control",
         ScriptComponent3.Mode2.NP,
         "Forever",
         "while (true) {\n{body}Client.waitTick(1);\n}",
         "Waits a tick between rounds so the game never freezes"
      );
      apply(
         "while",
         "Control",
         ScriptComponent3.Mode2.NP,
         "Repeat while {cond}",
         "while ({cond}) {\n{body}Client.waitTick(1);\n}",
         "",
         ScriptComponent3.Entry3.compute("cond", ScriptComponent3.Mode.NJ, "sneaking")
      );
      apply("stop", "Control", ScriptComponent3.Mode2.NO, "Stop the script", "Kuro.stop();", "");
      apply(
         "set",
         "Variables",
         ScriptComponent3.Mode2.NO,
         "Set {var} to {value}",
         "vars[{var}] = __num(__fmt({value}));",
         "Use it in text as {name}",
         ScriptComponent3.Entry3.computeAlt("var", "count"),
         ScriptComponent3.Entry3.computeAlt("value", "0")
      );
      apply(
         "change",
         "Variables",
         ScriptComponent3.Mode2.NO,
         "Change {var} by {n}",
         "vars[{var}] = (Number(vars[{var}]) || 0) + {n};",
         "",
         ScriptComponent3.Entry3.computeAlt("var", "count"),
         ScriptComponent3.Entry3.compute("n", "1")
      );
      apply(
         "code",
         "Variables",
         ScriptComponent3.Mode2.NO,
         "Run code {code}",
         "{rawcode}",
         "Any JavaScript line, for anything the blocks can't do",
         ScriptComponent3.Entry3.computeAlt("code", "console.log(\"hi\")")
      );
   }

   public record Entry(String No, String Np, String Nq) {

      public boolean check() {
         return this.Np.contains("{v}");
      }

      public String NqAlt() {
         return this.No;
      }

      public String getText() {
         return this.Np;
      }

      public String getTextAlt() {
         return this.Nq;
      }
   }

   public record Entry2(String Nr, String Ns, ScriptComponent3.Mode2 Nt, String Nu, String Nv, List<ScriptComponent3.Entry3> Nw, String Nx, String Ny) {

      public ScriptComponent3.Entry3 compute(String string) {
         for (ScriptComponent3.Entry3 entry3 : this.Nw) {
            if (entry3.Nz.equals(string)) {
               return entry3;
            }
         }

         return null;
      }

      public int getInt() {
         return this.Nt != ScriptComponent3.Mode2.NP ? 0 : (this.Ny != null ? 2 : 1);
      }

      public String NyAlt() {
         return this.Nr;
      }

      public String getTextMain() {
         return this.Ns;
      }

      public ScriptComponent3.Mode2 NtAlt() {
         return this.Nt;
      }

      public String getTextAlt() {
         return this.Nu;
      }

      public String getTextNext() {
         return this.Nv;
      }

      public List<ScriptComponent3.Entry3> NwAlt() {
         return this.Nw;
      }

      public String getText() {
         return this.Nx;
      }

      public String getTextSub() {
         return this.Ny;
      }
   }

   public record Entry3(String Nz, ScriptComponent3.Mode NA, String NB, List<String> NC) {

      public static ScriptComponent3.Entry3 computeAlt(String string, String string2) {
         return new ScriptComponent3.Entry3(string, ScriptComponent3.Mode.ND, string2, List.of());
      }

      public static ScriptComponent3.Entry3 compute(String string, String string2) {
         return new ScriptComponent3.Entry3(string, ScriptComponent3.Mode.NE, string2, List.of());
      }

      public static ScriptComponent3.Entry3 compute(String string, String... strings) {
         return new ScriptComponent3.Entry3(string, ScriptComponent3.Mode.NI, strings[0], List.of(strings));
      }

      public static ScriptComponent3.Entry3 compute(String string, ScriptComponent3.Mode arg, String string2) {
         return new ScriptComponent3.Entry3(string, arg, string2, List.of());
      }

      public String NBAlt() {
         return this.Nz;
      }

      public ScriptComponent3.Mode NAAlt() {
         return this.NA;
      }

      public String getText() {
         return this.NB;
      }

      public List<String> NCAlt() {
         return this.NC;
      }
   }

   public enum Mode {
      ND,
      NE,
      NF,
      NG,
      NH,
      NI,
      NJ;
   }

   public enum Mode2 {
      NN,
      NO,
      NP;
   }

   public static final class Part {
      public List<ScriptComponent3.Part2> NL = new ArrayList<>();
      public static final Gson NM = new GsonBuilder().setPrettyPrinting().create();

      public static ScriptComponent3.Part get() {
         ScriptComponent3.Part part = new ScriptComponent3.Part();
         ScriptComponent3.Part2 part2 = new ScriptComponent3.Part2();
         part2.value = 40.0;
         part2.valueAlt = 40.0;
         part2.NR.add(new ScriptComponent3.Part3(ScriptComponent3.computeAlt("start")));
         ScriptComponent3.Part3 part3 = new ScriptComponent3.Part3(ScriptComponent3.computeAlt("log"));
         part3.Nm.put("text", "Script is running!");
         part2.NR.add(part3);
         part.NL.add(part2);
         return part;
      }

      public String getText() {
         return NM.toJson(this);
      }

      public static ScriptComponent3.Part compute(String string) {
         try {
            ScriptComponent3.Part part2 = (ScriptComponent3.Part)NM.fromJson(string, ScriptComponent3.Part.class);
            if (part2 != null && part2.NL != null) {
               part2.NL.removeIf(arg -> arg.NR == null || arg.NR.isEmpty());

               for (ScriptComponent3.Part2 part22 : part2.NL) {
                  apply(part22.NR);
               }

               return part2;
            } else {
               return get();
            }
         } catch (Exception err) {
            return get();
         }
      }

      public static void apply(List<ScriptComponent3.Part3> list) {
         list.removeIf(arg -> arg == null || ScriptComponent3.computeAlt(arg.text) == null);

         for (ScriptComponent3.Part3 part3 : list) {
            ScriptComponent3.Entry2 part22 = part3.get();
            if (part3.Nm == null) {
               part3.Nm = new LinkedHashMap<>();
            }

            for (ScriptComponent3.Entry3 entry3 : part22.Nw) {
               part3.Nm.putIfAbsent(entry3.Nz, entry3.NB);
            }

            if (part3.Nn == null) {
               part3.Nn = new ArrayList<>();
            }

            while (part3.Nn.size() < part22.getInt()) {
               part3.Nn.add(new ArrayList<>());
            }

            for (List list2 : part3.Nn) {
               apply(list2);
            }
         }
      }

      public String getTextAlt() {
         StringBuilder part2 = new StringBuilder();
         part2.append("// Made with the Kuro+ block editor. Saving the blocks rewrites this file.\n");
         part2.append("var vars = {};\n");
         part2.append("function __p() { var p = Player.getPlayer(); if (p == null) Kuro.stop(); return p; }\n");
         part2.append("function __num(s) { var n = Number(s); return (s === \"\" || isNaN(n)) ? s : n; }\n");
         part2.append("function __fmt(s) { return String(s).replace(/\\{(\\w+)\\}/g, function (m, k) { return k in vars ? vars[k] : m; }); }\n");
         part2.append(
               "function __varIs(s) {\n  var m = /^\\s*(\\w+)\\s*(==|!=|>=|<=|=|>|<)\\s*(.*)$/.exec(String(s));\n  if (!m) return !!vars[String(s).trim()];\n"
            )
            .append("  var a = vars[m[1]], b = __num(m[3].trim());\n")
            .append(
               "  switch (m[2]) { case \"=\": case \"==\": return a == b; case \"!=\": return a != b; case \">\": return a > b; case \"<\": return a < b; case \">=\": return a >= b; default: return a <= b; }\n}\n"
            );
         int[] part3 = new int[]{0};

         for (ScriptComponent3.Part2 err : this.NL) {
            if (!err.NR.isEmpty() && err.NR.get(0).get().Nt == ScriptComponent3.Mode2.NN) {
               part2.append('\n').append(formatText(err.NR.get(0), err.NR.subList(1, err.NR.size()), part3, 0));
            }
         }

         return part2.toString();
      }

      public static String formatText(List<ScriptComponent3.Part3> list, int[] is, int i) {
         StringBuilder part22 = new StringBuilder();

         for (ScriptComponent3.Part3 entry3 : list) {
            part22.append(formatText(entry3, null, is, i));
         }

         return part22.toString();
      }

      public static String formatText(ScriptComponent3.Part3 arg, List<ScriptComponent3.Part3> list, int[] is, int i) {
         ScriptComponent3.Entry2 err = arg.get();
         LinkedHashMap entry3 = new LinkedHashMap();
         entry3.put("uid", String.valueOf((int)(is[0]++)));

         for (ScriptComponent3.Entry3 list2 : err.Nw) {
            entry3.put(list2.Nz, formatText(list2, arg));
         }

         if (err.Nr.equals("code")) {
            entry3.put("rawcode", arg.Nm.getOrDefault("code", ""));
         }

         boolean flag = err.Nt == ScriptComponent3.Mode2.NN;
         int num = flag && err.Nr.equals("start") ? i : i + 1;
         entry3.put("body", formatText(flag ? list : (arg.Nn.isEmpty() ? List.of() : arg.Nn.get(0)), is, num));
         entry3.put("body2", arg.Nn.size() > 1 ? formatText(arg.Nn.get(1), is, num) : "");
         Matcher matcher2 = Pattern.compile("\\{(\\w+)\\}").matcher(err.Nv);
         StringBuilder sb = new StringBuilder();

         while (matcher2.find()) {
            matcher2.appendReplacement(sb, Matcher.quoteReplacement((String)entry3.getOrDefault(matcher2.group(1), matcher2.group())));
         }

         matcher2.appendTail(sb);
         return formatText(sb.toString(), i);
      }

      public static String formatText(String string, int i) {
         if (string.isEmpty()) {
            return "";
         }

         String part3 = "  ".repeat(i);
         StringBuilder part22 = new StringBuilder();

         for (String list2 : string.split("\n", -1)) {
            if (!list2.isEmpty()) {
               part22.append(list2.startsWith(" ") ? list2 : part3 + list2).append('\n');
            }
         }

         return part22.toString();
      }

      public static String formatText(ScriptComponent3.Entry3 arg, ScriptComponent3.Part3 arg2) {
         String part3 = arg2.Nm.getOrDefault(arg.Nz, arg.NB);

         return switch (arg.NA) {
            case NE -> formatText(part3);
            case NJ -> {
               ScriptComponent3.Entry part22 = ScriptComponent3.compute(part3);
               String err = arg2.Nm.getOrDefault("value", "");
               String entry3 = !part22.No.equals("variable") && !part22.No.equals("holding") && !part22.No.equals("module is on") && !part22.No.equals("key is held")
                  ? formatText(err)
                  : ScriptComponent3.formatText(err);
               yield part22.Np.replace("{v}", entry3);
            }
            default -> ScriptComponent3.formatText(part3);
         };
      }

      public static String formatText(String string) {
         try {
            double part2 = Double.parseDouble(string.trim());
            if (Double.isFinite(part2)) {
               return part2 == Math.rint(part2) && Math.abs(part2) < 1.0E15 ? String.valueOf((long)part2) : String.valueOf(part2);
            }
         } catch (NumberFormatException part22) {
         }

         String err = string.trim().replaceAll("^\\{|\\}$", "");
         return err.matches("\\w+") ? "(Number(vars[" + ScriptComponent3.formatText(err) + "]) || 0)" : "0";
      }
   }

   public static final class Part2 {
      public double value;
      public double valueAlt;
      public List<ScriptComponent3.Part3> NR = new ArrayList<>();
   }

   public static final class Part3 {
      public String text;
      public Map<String, String> Nm = new LinkedHashMap<>();
      public List<List<ScriptComponent3.Part3>> Nn = new ArrayList<>();

      public Part3() {
      }

      public Part3(ScriptComponent3.Entry2 arg) {
         this.text = arg.Nr;

         for (ScriptComponent3.Entry3 entry3 : arg.Nw) {
            this.Nm.put(entry3.Nz, entry3.NB);
         }

         for (ScriptComponent3.Entry3 entry32 : arg.Nw) {
            if (entry32.NA == ScriptComponent3.Mode.NJ) {
               this.Nm.put("value", ScriptComponent3.compute(entry32.NB).Nq == null ? "" : ScriptComponent3.compute(entry32.NB).Nq);
            }
         }

         for (int num = 0; num < arg.getInt(); num++) {
            this.Nn.add(new ArrayList<>());
         }
      }

      public ScriptComponent3.Entry2 get() {
         return ScriptComponent3.computeAlt(this.text);
      }

      public ScriptComponent3.Part3 getAlt() {
         ScriptComponent3.Part3 part3 = new ScriptComponent3.Part3();
         part3.text = this.text;
         part3.Nm = new LinkedHashMap<>(this.Nm);

         for (List entry3 : this.Nn) {
            ArrayList list2 = new ArrayList();

            for (ScriptComponent3.Part3 entry32 : (Iterable<ScriptComponent3.Part3>)entry3) {
               list2.add(entry32.getAlt());
            }

            part3.Nn.add(list2);
         }

         return part3;
      }
   }
}
