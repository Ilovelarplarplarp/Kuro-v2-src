package kuro.util.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kuro.command.CommandComponent;
import kuro.command.CommandComponent10;
import kuro.command.CommandComponent2;
import kuro.command.CommandComponent3;
import kuro.command.CommandComponent4;
import kuro.command.CommandComponent5;
import kuro.command.CommandComponent6;
import kuro.command.CommandComponent7;
import kuro.command.CommandComponent8;
import kuro.command.CommandComponent9;
import kuro.render.gui.GuiComponent27;

public final class TextComponent {
   public static final TextComponent REF = new TextComponent();
   public final List<TextComponent2> list = new ArrayList<>();
   public final Map<String, TextComponent2> map = new HashMap<>();
   public String text = ".";
   public boolean flag = false;
   public boolean flagAlt = false;

   public synchronized void update() {
      if (!this.flagAlt) {
         this.apply(new CommandComponent9());
         this.apply(new CommandComponent2());
         this.apply(new CommandComponent5());
         this.apply(new CommandComponent3());
         this.apply(new CommandComponent8());
         this.apply(new CommandComponent4());
         this.apply(new CommandComponent7());
         this.apply(new CommandComponent6());
         this.apply(new CommandComponent());
         this.apply(new CommandComponent10());
         this.flagAlt = true;
      }
   }

   public void apply(TextComponent2 arg) {
      if (arg != null) {
         this.list.add(arg);
         this.map.put(arg.getTextAlt().toLowerCase(), arg);

         for (String str : arg.getList()) {
            this.map.put(str.toLowerCase(), arg);
         }
      }
   }

   public List<TextComponent2> getList() {
      return Collections.unmodifiableList(this.list);
   }

   public TextComponent2 compute(String string) {
      return string == null ? null : this.map.get(string.toLowerCase());
   }

   public String getText() {
      return this.text;
   }

   public void applyAlt(String string) {
      this.text = string;
   }

   public boolean check() {
      return this.flag;
   }

   public void apply(boolean bl) {
      this.flag = bl;
   }

   public boolean matches(String string) {
      if (this.flagAlt && string != null && !this.flag) {
         String str = string.trim();
         return this.text != null && !this.text.isEmpty() && str.startsWith(this.text);
      } else {
         return false;
      }
   }

   public void apply(String string) {
      if (string != null && !string.isEmpty()) {
         String str = string.trim();
         if (this.text != null && !this.text.isEmpty() && str.startsWith(this.text)) {
            str = str.substring(this.text.length()).trim();
         }

         if (!str.isEmpty()) {
            String[] strArr = str.split("\\s+");
            String str2 = strArr[0].toLowerCase();
            TextComponent2 textComponent2 = this.map.get(str2);
            if (textComponent2 != null) {
               try {
                  textComponent2.apply(strArr);
               } catch (Throwable err) {
                  GuiComponent27.applyAlt("Error executing command '" + str2 + "': " + err.getMessage());
               }
            } else {
               GuiComponent27.applyAlt("Unknown command '" + str2 + "'. Type " + this.text + "help for a list of commands.");
            }
         }
      }
   }
}
