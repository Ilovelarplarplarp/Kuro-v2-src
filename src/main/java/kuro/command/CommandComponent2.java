package kuro.command;

import java.util.List;
import kuro.hud.widget.WidgetComponent4;
import kuro.render.gui.GuiComponent27;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.widget.WidgetComponent5;
import kuro.util.text.TextComponent2;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.CopyToClipboard;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.util.Formatting;

public final class CommandComponent2 extends TextComponent2 {
   public CommandComponent2() {
      super(
         "config",
         "Manage and share client configurations",
         ".config <save|load|list|delete|rename|create|export|import|reload|copy|reset|dir> [args]",
         "cfg",
         "c"
      );
   }

   @Override
   public void apply(String[] strings) {
      if (strings.length < 2) {
         this.update();
      } else {
         WidgetComponent4 widgetComponent4 = WidgetComponent4.get();
         String str = strings[1].toLowerCase();
         switch (str) {
            case "save":
               String str2 = strings.length >= 3 ? strings[2] : widgetComponent4.getTextMain();
               if (widgetComponent4.matches(str2)) {
                  widgetComponent4.updateEx();
                  NotifyComponent.apply("Config", "Saved: " + str2, NotifyComponent.Mode.BU);
               } else {
                  NotifyComponent.apply("Config", "Could not save " + str2, NotifyComponent.Mode.BW);
               }
               break;
            case "load":
               if (strings.length < 3) {
                  GuiComponent27.apply("Usage: .config load <name>");
                  return;
               }

               String str3 = strings[2];
               if (widgetComponent4.matchesSub(str3)) {
                  NotifyComponent.apply("Config", "Loaded: " + str3, NotifyComponent.Mode.BU);
               } else {
                  NotifyComponent.apply("Config", "Not found: " + str3, NotifyComponent.Mode.BW);
               }
               break;
            case "list":
               List list = widgetComponent4.getList();
               if (list.isEmpty()) {
                  GuiComponent27.applyNext("No saved profiles yet. Use .config save <name> or .config create <name>.");
                  return;
               }

               GuiComponent27.applyNext("Profiles (" + list.size() + "):");

               for (String str4 : (Iterable<String>)list) {
                  boolean flag = str4.equals(widgetComponent4.getTextMain());
                  GuiComponent27.applyAlt(Text.literal(" §7- " + str4 + (flag ? " §a(active)" : "")));
               }
               break;
            case "delete":
            case "del":
            case "remove":
               if (strings.length < 3) {
                  GuiComponent27.apply("Usage: .config delete <name>");
                  return;
               }

               String str5 = strings[2];
               if (widgetComponent4.matchesMain(str5)) {
                  NotifyComponent.apply("Config", "Deleted: " + str5, NotifyComponent.Mode.BT);
               } else {
                  NotifyComponent.apply("Config", "Not found: " + str5, NotifyComponent.Mode.BW);
               }
               break;
            case "rename":
               if (strings.length < 4) {
                  GuiComponent27.apply("Usage: .config rename <oldName> <newName>");
                  return;
               }

               String str6 = strings[2];
               String str7 = strings[3];
               if (widgetComponent4.matches(str6, str7)) {
                  NotifyComponent.apply("Config", "Renamed: " + str6 + " -> " + str7, NotifyComponent.Mode.BU);
               } else {
                  NotifyComponent.apply("Config", "Rename failed for: " + str6, NotifyComponent.Mode.BW);
               }
               break;
            case "create":
               if (strings.length < 3) {
                  GuiComponent27.apply("Usage: .config create <name>");
                  return;
               }

               String str8 = strings[2];
               if (widgetComponent4.matches(str8)) {
                  widgetComponent4.updateEx();
                  NotifyComponent.apply("Config", "Created profile: " + str8, NotifyComponent.Mode.BU);
               } else {
                  NotifyComponent.apply("Config", "Could not create " + str8, NotifyComponent.Mode.BW);
               }
               break;
            case "share":
            case "export":
               String str9 = strings.length >= 3 ? strings[2] : widgetComponent4.getTextMain();
               String str10 = widgetComponent4.formatTextAlt(str9);
               if (str10 == null) {
                  str10 = widgetComponent4.formatText(str9);
               }

               if (str10 == null) {
                  NotifyComponent.apply("Config", "Not found: " + str9, NotifyComponent.Mode.BW);
                  return;
               }

               GuiComponent27.applyAlt(
                  Text.literal("Export for '" + str9 + "': ")
                     .append(this.computeMutableText("[click to copy share code]", str10, "Click to copy code to clipboard"))
               );
               break;
            case "copy":
               String str11 = strings.length >= 3 ? strings[2] : widgetComponent4.getTextMain();
               String str12 = widgetComponent4.formatTextAlt(str11);
               if (str12 == null) {
                  str12 = widgetComponent4.formatText(str11);
               }

               if (str12 == null) {
                  NotifyComponent.apply("Config", "Not found: " + str11, NotifyComponent.Mode.BW);
                  return;
               }

               WidgetComponent5.apply(str12);
               NotifyComponent.apply("Config", "Copied to clipboard (" + str12.length() + " chars)", NotifyComponent.Mode.BU);
               break;
            case "import":
            case "get":
               if (strings.length < 3) {
                  GuiComponent27.apply("Usage: .config import <code> [name]");
                  return;
               }

               String str13 = strings[2];
               String str14 = strings.length >= 4 ? strings[3] : null;
               String str15 = widgetComponent4.formatText(str13, str14);
               if (str15 == null) {
                  NotifyComponent.apply("Config", "Invalid profile or code", NotifyComponent.Mode.BW);
                  return;
               }

               String str16 = str15;
               MutableText mutableText = Text.literal("[click to load]")
                  .styled(
                     style -> style.withColor(Formatting.GREEN)
                        .withClickEvent(new RunCommand(".config load " + str16))
                        .withHoverEvent(new ShowText(Text.literal("Runs .config load " + str16)))
                  );
               GuiComponent27.applyAlt(Text.literal("Imported as '" + str16 + "' ").append(mutableText));
               break;
            case "reload":
               widgetComponent4.check();
               widgetComponent4.updateCore();
               widgetComponent4.updateAlt();
               if (widgetComponent4.matchesSub(widgetComponent4.getTextMain())) {
                  NotifyComponent.apply("Config", "Reloaded active profile: " + widgetComponent4.getTextMain(), NotifyComponent.Mode.BU);
               } else {
                  NotifyComponent.apply("Config", "Reload failed for active profile", NotifyComponent.Mode.BW);
               }
               break;
            case "reset":
               widgetComponent4.update();
               NotifyComponent.apply("Config", "All modules reset to defaults", NotifyComponent.Mode.BT);
               break;
            case "dir":
            case "folder":
            case "path":
               String str17 = widgetComponent4.getPath().toAbsolutePath().toString();
               GuiComponent27.applyAlt(
                  Text.literal("Config folder: §7" + str17 + " ").append(this.computeMutableText("[copy path]", str17, "Click to copy folder path"))
               );
               break;
            case "help":
            case "?":
               this.update();
               break;
            default:
               this.update();
         }
      }
   }

   public void update() {
      GuiComponent27.applyNext("Config commands:");
      GuiComponent27.applyNext(" §7.config save [name] §f- save current profile");
      GuiComponent27.applyNext(" §7.config load <name> §f- load a profile");
      GuiComponent27.applyNext(" §7.config list §f- list all profiles");
      GuiComponent27.applyNext(" §7.config delete <name> §f- delete a profile");
      GuiComponent27.applyNext(" §7.config rename <old> <new> §f- rename a profile");
      GuiComponent27.applyNext(" §7.config create <name> §f- create a new profile");
      GuiComponent27.applyNext(" §7.config export [name] §f- show export / share code");
      GuiComponent27.applyNext(" §7.config copy [name] §f- copy export code to clipboard");
      GuiComponent27.applyNext(" §7.config import <code> [name] §f- import a profile code");
      GuiComponent27.applyNext(" §7.config reload §f- reload configs from disk");
      GuiComponent27.applyNext(" §7.config reset §f- reset all modules to defaults");
      GuiComponent27.applyNext(" §7.config dir §f- show config folder path");
   }

   public MutableText computeMutableText(String string, String string2, String string3) {
      return Text.literal(string)
         .styled(style -> style.withColor(Formatting.AQUA).withClickEvent(new CopyToClipboard(string2)).withHoverEvent(new ShowText(Text.literal(string3))));
   }
}
