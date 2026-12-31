package kuro.neo.lambda.context;

import kuro.neo.lambda.config.blocks.PathingConfig;
import kuro.neo.lambda.config.blocks.PathingRenderConfig;
import kuro.neo.lambda.config.blocks.RotationConfig;
import org.jetbrains.annotations.NotNull;

public interface Automated {
   @NotNull
   RotationConfig getAlt();

   @NotNull
   PathingConfig get();

   @NotNull
   PathingRenderConfig getSub();
}
