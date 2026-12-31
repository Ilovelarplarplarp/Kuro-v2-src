package kuro.module.misc.extra;

import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent9;

public interface ExtraApi {
   String getText();

   default void apply(Object object) {
   }

   default void applyAlt(Object object) {
   }

   default void apply(CfgComponent9 arg, Object object) {
   }

   default void apply(CfgComponent16 arg, Object object) {
   }

   default void apply(CfgComponent2 arg, Object object) {
   }
}
