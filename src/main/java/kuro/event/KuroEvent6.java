package kuro.event;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface KuroEvent6 {
   KuroEvent3 get() default KuroEvent3.REFNext;

   boolean check() default false;
}
