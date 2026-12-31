package kuro.core.err;

public final class ErrComponent {
   public int count = 1;
   public ErrComponent3 ref = new ErrComponent3();
   public ErrComponent2 refAlt = new ErrComponent2();
   public int countAlt = 14688302;
   public int countNext = 8;
   public int countMain = 8;

   public void update() {
      if (this.ref == null) {
         this.ref = new ErrComponent3();
      }

      if (this.refAlt == null) {
         this.refAlt = new ErrComponent2();
      }

      this.ref.update();
      this.refAlt.update();
      this.countAlt &= 16777215;
      this.countNext = Math.max(0, Math.min(8192, this.countNext));
      this.countMain = Math.max(0, Math.min(8192, this.countMain));
      this.count = Math.max(this.count, 1);
   }
}
