package kuro.core;

import kuro.neo.lambda.Lambda;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

public final class CoreComponent15 {
   @NotNull
   public static final Logger zi = Lambda.REF.getLogger();

   @NotNull
   public static final Logger getLogger() {
      return zi;
   }
}
