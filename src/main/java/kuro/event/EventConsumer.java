package kuro.event;

@FunctionalInterface
public interface EventConsumer {
   void accept(Event event);
}
