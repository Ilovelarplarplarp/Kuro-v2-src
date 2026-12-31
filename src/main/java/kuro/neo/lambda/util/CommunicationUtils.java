package kuro.neo.lambda.util;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.compat.NeoCompat;
import kuro.neo.lambda.Lambda;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;

public final class CommunicationUtils {
   @NotNull
   public static final CommunicationUtils REF = new CommunicationUtils();

   public final void applyNext(@NotNull Object object, @NotNull String string, @NotNull String string2) {
      Intrinsics.checkNotNullParameter(object, "");
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(string2, "");
      Lambda.REF.getLogger().info(string2.length() == 0 ? string : "[" + string2 + "] " + string);
   }

   public static void applyNext(CommunicationUtils arg, Object object, String string, String string2, int i, Object object2) {
      if ((i & 2) != 0) {
         string2 = "";
      }

      arg.applyNext(object, string, string2);
   }

   public final void applyAlt(@NotNull Object object, @NotNull String string, @NotNull String string2) {
      Intrinsics.checkNotNullParameter(object, "");
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(string2, "");
      Lambda.REF.getLogger().warn(string2.length() == 0 ? string : "[" + string2 + "] " + string);
   }

   public static void apply(CommunicationUtils arg, Object object, String string, String string2, int i, Object object2) {
      if ((i & 2) != 0) {
         string2 = "";
      }

      arg.applyAlt(object, string, string2);
   }

   public final void apply(@NotNull Object object, @NotNull String string, @NotNull String string2) {
      Intrinsics.checkNotNullParameter(object, "");
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(string2, "");
      Lambda.REF.getLogger().error(string2.length() == 0 ? string : "[" + string2 + "] " + string);
   }

   public static void applyAlt(CommunicationUtils arg, Object object, String string, String string2, int i, Object object2) {
      if ((i & 2) != 0) {
         string2 = "";
      }

      arg.apply(object, string, string2);
   }

   public final void apply(@NotNull String string) {
      Intrinsics.checkNotNullParameter(string, "");
      MutableText mutableText = Text.literal(string);
      Intrinsics.checkNotNullExpressionValue(mutableText, "");
      NeoCompat.apply((Text)mutableText);
   }
}
