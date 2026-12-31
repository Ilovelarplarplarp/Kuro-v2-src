package kuro.module.world;

import java.util.List;

public final class WorldComponent40 {
   public static final int COUNT = 3;
   public static final String TEXT = "assets/kuroplus/textures/hit_sprites.png";
   public static final List<String> LIST = List.of("Decay", "Dissolve", "Explosion", "Soul", "Ash", "Shards");

   public static int computeInt(String string) {
      return LIST.indexOf(string);
   }
}
