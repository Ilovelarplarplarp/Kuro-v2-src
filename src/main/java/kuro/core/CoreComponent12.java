package kuro.core;

import kuro.neo.lambda.Lambda;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

public final class CoreComponent12 {
   @NotNull
   public static final Logger mJ = Lambda.REF.getLogger();

   @NotNull
   public static final Logger getLogger() {
      return mJ;
   }
}
