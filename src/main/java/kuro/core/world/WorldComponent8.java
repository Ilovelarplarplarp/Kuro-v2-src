package kuro.core.world;

public class WorldComponent8 extends WorldComponent9<Boolean> {
   public boolean flag;
   public boolean flagAlt;

   public WorldComponent8(String string, boolean bl) {
      this(string, "", bl);
   }

   public WorldComponent8(String string, String string2, boolean bl) {
      super(string, string2);
      this.flag = bl;
   }

   public Boolean getBoolean() {
      return this.flag;
   }

   public void apply(Boolean boolean_) {
      this.flag = this.flagAlt || boolean_;
      this.applyAlt(this.flag);
   }

   public WorldComponent8 get() {
      this.flagAlt = true;
      this.flag = true;
      return this;
   }

   public boolean check() {
      return this.flagAlt;
   }

   @Override
   public boolean checkNext() {
      return !this.flagAlt && super.checkNext();
   }

   public void update() {
      this.apply(!this.flag);
   }

   @Override
   public Boolean getObject() {
      return this.getBoolean();
   }
}
