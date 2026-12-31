package kuro.core.id;

import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.util.Identifier;

public final class IdComponent2 {
   public static Category category;

   public static synchronized Category getCategory() {
      if (category == null) {
         category = Category.create(Identifier.of("kuroplus", "kuroplus"));
      }

      return category;
   }
}
