package kuro.core.world;

import java.util.Arrays;
import java.util.List;

public class WorldComponent3<E extends Enum<E>> extends WorldComponent9<E> {
   public final Class<E> typeClass;
   public E enumVal;

   public WorldComponent3(String string, E enum_) {
      this(string, "", (E)enum_);
   }

   public WorldComponent3(String string, String string2, E enum_) {
      super(string, string2);
      this.typeClass = enum_.getDeclaringClass();
      this.enumVal = (E)enum_;
   }

   public E getEnum() {
      return this.enumVal;
   }

   @Override
   public E getObject() {
      return this.getEnum();
   }

   public void apply(E enum_) {
      this.enumVal = (E)enum_;
      this.applyAlt(this.enumVal);
   }

   public void apply(String string) {
      if (string != null) {
         for (Enum localVal : (Enum[])this.typeClass.getEnumConstants()) {
            if (localVal.name().equalsIgnoreCase(string)) {
               this.enumVal = (E)localVal;
               this.applyAlt(this.enumVal);
               break;
            }
         }
      }
   }

   public List<E> getList() {
      return Arrays.asList(this.typeClass.getEnumConstants());
   }

   public void update() {
      Enum[] enumArr = this.typeClass.getEnumConstants();
      this.enumVal = (E)enumArr[(this.enumVal.ordinal() + 1) % enumArr.length];
      this.applyAlt(this.enumVal);
   }

   public boolean matches(E enum_) {
      return this.enumVal == enum_;
   }
}
