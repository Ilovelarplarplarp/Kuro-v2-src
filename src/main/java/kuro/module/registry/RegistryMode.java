package kuro.module.registry;

public enum RegistryMode {
   REF("Combat"),
   REFAlt("Donut"),
   REFNext("Movement"),
   REFMain("Render"),
   REFSub("World"),
   REFExtra("Misc"),
   REFCore("HUD"),
   REFAux("Exploit"),
   REF_8("Player"),
   REF_9("Client"),
   REF_10("AI SLOP"),
   REF_11("Minemen");

   public final String text;
   public static final RegistryMode[] REFARRAY = new RegistryMode[]{REF, REFAlt, REFNext, REFMain, REFSub, REFExtra, REFCore};

   RegistryMode(String string2) {
      this.text = string2;
   }

   public String getText() {
      return this.text;
   }
}
