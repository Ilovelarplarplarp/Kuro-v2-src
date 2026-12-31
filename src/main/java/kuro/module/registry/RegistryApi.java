package kuro.module.registry;

public interface RegistryApi {
   void updateMain();

   void updateNext();

   default int getIntAlt() {
      return 1;
   }

   default String formatText(int i) {
      return "";
   }

   default void apply(int i) {
      this.updateMain();
   }

   default void applyNext(int i) {
      this.updateNext();
   }

   default String formatTextAlt(int i) {
      return "";
   }

   default String getTextAlt() {
      return "";
   }
}
