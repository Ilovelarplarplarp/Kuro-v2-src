package kuro.module.world;

import java.util.List;
import kuro.module.render.RenderComponent18;
import kuro.render.fx.FxComponent;
import kuro.render.fx.FxComponent3;
import kuro.render.fx.FxComponent4;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;

public class WorldComponent8 extends FxComponent4 {
   public final kuro.core.world.WorldComponent12 ref = this.compute("Shape", "Frame", "Corners");
   public static final List<String> LIST = List.of("None", "Infinity", "Chrome", "Plasma", "Lava Lamp", "Storm", "Depths", "Rift", "Gem", "Gold", "Embers");
   public final kuro.core.world.WorldComponent12 refAlt = this.compute("Skin", LIST.toArray(String[]::new));
   public final kuro.core.world.WorldComponent10 refNext = this.compute("Show Block", 0.0, 0.0, 90.0);
   public final kuro.core.world.WorldComponent6 refMain = this.compute("Color");
   public final kuro.core.world.WorldComponent8 refSub = this.compute("Rainbow", false);
   public final kuro.core.world.WorldComponent10 refExtra = this.compute("Thickness", 1.0, 0.5, 2.0);
   public final kuro.core.world.WorldComponent10 refCore = this.compute("Fill", 5.0, 0.0, 40.0);
   public final kuro.core.world.WorldComponent8 refAux = this.compute("Breathe", true);
   public final kuro.core.world.WorldComponent8 ref_8 = this.compute("Sheen", true);
   public final kuro.core.world.WorldComponent10 ref_9 = this.compute("Glow", 50.0, 0.0, 100.0);
   public final kuro.core.world.WorldComponent8 ref_10 = this.compute("Logo", false);
   public double value;
   public double valueAlt;
   public double valueNext;
   public double valueMain;
   public double valueSub;
   public double valueExtra;
   public double valueCore;
   public double valueAux;
   public double value_8;
   public double value_9;
   public double value_10;
   public double value_11;
   public float amount;
   public float amountAlt;
   public float amountNext;
   public float amountMain;
   public FxComponent3 ref_11;
   public Box box;
   public BlockPos blockPos;
   public Direction direction;
   public float amountSub;
   public float amountExtra;
   public float amountCore = 1.0F;
   public float amountAux;
   public static WorldComponent8 ref_12;
   public static final float AMOUNT = 0.7987F;
   public static final float[] AMOUNTARRAY = new float[]{
      0.5F,
      -0.6587F,
      -0.3411F,
      0.4678F,
      -0.6642F,
      -0.3421F,
      0.4678F,
      -0.6642F,
      -0.3421F,
      0.4503F,
      -0.665F,
      -0.3468F,
      0.4503F,
      -0.665F,
      -0.3468F,
      0.4269F,
      -0.67F,
      -0.3478F,
      0.4269F,
      -0.67F,
      -0.3478F,
      0.4094F,
      -0.6707F,
      -0.3527F,
      0.4094F,
      -0.6707F,
      -0.3527F,
      0.386F,
      -0.6729F,
      -0.3537F,
      0.386F,
      -0.6729F,
      -0.3537F,
      0.3626F,
      -0.677F,
      -0.3587F,
      0.3626F,
      -0.677F,
      -0.3587F,
      0.345F,
      -0.6788F,
      -0.3595F,
      0.345F,
      -0.6788F,
      -0.3595F,
      0.3275F,
      -0.6824F,
      -0.3643F,
      0.3275F,
      -0.6824F,
      -0.3643F,
      0.3041F,
      -0.6845F,
      -0.3653F,
      0.3041F,
      -0.6845F,
      -0.3653F,
      0.2807F,
      -0.6886F,
      -0.3704F,
      0.2807F,
      -0.6886F,
      -0.3704F,
      0.2222F,
      -0.6961F,
      -0.377F,
      0.2222F,
      -0.6961F,
      -0.377F,
      0.1988F,
      -0.7002F,
      -0.3821F,
      0.1988F,
      -0.7002F,
      -0.3821F,
      0.1404F,
      -0.7078F,
      -0.3944F,
      0.1404F,
      -0.7078F,
      -0.3944F,
      0.1287F,
      -0.711F,
      -0.3996F,
      0.1287F,
      -0.711F,
      -0.3996F,
      0.1199F,
      -0.7112F,
      -0.3985F,
      0.5F,
      -0.1154F,
      0.2328F,
      0.4912F,
      -0.1174F,
      0.2319F,
      0.4912F,
      -0.1174F,
      0.2319F,
      0.4152F,
      -0.168F,
      0.1801F,
      0.4152F,
      -0.168F,
      0.1801F,
      0.3333F,
      -0.2205F,
      0.1267F,
      0.3333F,
      -0.2205F,
      0.1267F,
      0.2398F,
      -0.2798F,
      0.0629F,
      0.2398F,
      -0.2798F,
      0.0629F,
      0.1287F,
      -0.3504F,
      -0.0124F,
      0.1287F,
      -0.3504F,
      -0.0124F,
      0.1199F,
      -0.3562F,
      -0.0142F,
      0.1199F,
      -0.7117F,
      -0.0193F,
      0.0819F,
      -0.7171F,
      -0.0427F,
      0.0819F,
      -0.7171F,
      -0.0427F,
      0.0526F,
      -0.7227F,
      -0.0653F,
      0.0526F,
      -0.7227F,
      -0.0653F,
      0.0234F,
      -0.7243F,
      -0.096F,
      0.0234F,
      -0.7243F,
      -0.096F,
      0.0058F,
      -0.7285F,
      -0.1248F,
      0.0058F,
      -0.7285F,
      -0.1248F,
      0.0F,
      -0.7287F,
      -0.141F,
      0.0F,
      -0.7287F,
      -0.141F,
      -0.0058F,
      -0.7292F,
      -0.1468F,
      -0.0058F,
      -0.7292F,
      -0.1468F,
      -0.0351F,
      -0.7344F,
      -0.1133F,
      -0.0351F,
      -0.7344F,
      -0.1133F,
      -0.0643F,
      -0.7366F,
      -0.0905F,
      -0.0643F,
      -0.7366F,
      -0.0905F,
      -0.0848F,
      -0.7404F,
      -0.0825F,
      0.2836F,
      0.3801F,
      0.5998F,
      0.2573F,
      0.3742F,
      0.5995F,
      0.2573F,
      0.3742F,
      0.5995F,
      0.2398F,
      0.3706F,
      0.5947F,
      0.2398F,
      0.3706F,
      0.5947F,
      0.2164F,
      0.3684F,
      0.5937F,
      0.2164F,
      0.3684F,
      0.5937F,
      0.193F,
      0.3643F,
      0.5886F,
      0.193F,
      0.3643F,
      0.5886F,
      0.1754F,
      0.3625F,
      0.5879F,
      0.1754F,
      0.3625F,
      0.5879F,
      0.152F,
      0.3584F,
      0.5828F,
      0.152F,
      0.3584F,
      0.5828F,
      0.1345F,
      0.3567F,
      0.582F,
      0.1345F,
      0.3567F,
      0.582F,
      0.1111F,
      0.3526F,
      0.5769F,
      0.1111F,
      0.3526F,
      0.5769F,
      0.0936F,
      0.3508F,
      0.5762F,
      0.0936F,
      0.3508F,
      0.5762F,
      0.0702F,
      0.3469F,
      0.5711F,
      0.0702F,
      0.3469F,
      0.5711F,
      0.0585F,
      0.3457F,
      0.5706F,
      0.0585F,
      0.3457F,
      0.5706F,
      0.0526F,
      0.1226F,
      0.794F,
      0.0526F,
      0.1226F,
      0.794F,
      0.0468F,
      0.1136F,
      0.7987F,
      0.0468F,
      0.1136F,
      0.7987F,
      0.0F,
      0.1076F,
      0.7925F,
      0.0F,
      0.1076F,
      0.7925F,
      -0.0175F,
      0.1061F,
      0.7876F,
      -0.0175F,
      0.1061F,
      0.7876F,
      -0.076F,
      0.096F,
      0.7809F,
      -0.076F,
      0.096F,
      0.7809F,
      -0.0994F,
      0.094F,
      0.7758F,
      -0.0994F,
      0.094F,
      0.7758F,
      -0.117F,
      0.09F,
      0.775F,
      -0.117F,
      0.09F,
      0.775F,
      -0.1404F,
      0.0878F,
      0.7699F,
      -0.1404F,
      0.0878F,
      0.7699F,
      -0.1579F,
      0.0842F,
      0.7691F,
      -0.1579F,
      0.0842F,
      0.7691F,
      -0.1696F,
      0.0835F,
      0.7642F,
      -0.1696F,
      0.0835F,
      0.7642F,
      -0.1754F,
      0.3103F,
      0.5371F,
      -0.1754F,
      0.3103F,
      0.5371F,
      -0.2339F,
      0.3042F,
      0.5294F,
      -0.2339F,
      0.3042F,
      0.5294F,
      -0.2573F,
      0.3001F,
      0.5244F,
      -0.2573F,
      0.3001F,
      0.5244F,
      -0.3158F,
      0.2925F,
      0.5178F,
      -0.3158F,
      0.2925F,
      0.5178F,
      -0.3392F,
      0.2884F,
      0.5127F,
      -0.3392F,
      0.2884F,
      0.5127F,
      -0.4006F,
      0.2814F,
      0.5024F,
      -0.0848F,
      -0.7407F,
      -0.4295F,
      -0.152F,
      -0.7487F,
      -0.4298F,
      -0.152F,
      -0.7487F,
      -0.4298F,
      -0.1813F,
      -0.7533F,
      -0.4349F,
      -0.1813F,
      -0.7533F,
      -0.4349F,
      -0.2398F,
      -0.7636F,
      -0.4415F,
      -0.2398F,
      -0.7636F,
      -0.4415F,
      -0.2573F,
      -0.7644F,
      -0.4463F,
      -0.2573F,
      -0.7644F,
      -0.4463F,
      -0.2807F,
      -0.7695F,
      -0.4473F,
      -0.2807F,
      -0.7695F,
      -0.4473F,
      -0.2982F,
      -0.7701F,
      -0.4521F,
      -0.2982F,
      -0.7701F,
      -0.4521F,
      -0.3216F,
      -0.7753F,
      -0.4531F,
      -0.3216F,
      -0.7753F,
      -0.4531F,
      -0.345F,
      -0.7765F,
      -0.4581F,
      -0.345F,
      -0.7765F,
      -0.4581F,
      -0.3626F,
      -0.7782F,
      -0.4589F,
      -0.3626F,
      -0.7782F,
      -0.4589F,
      -0.3801F,
      -0.7818F,
      -0.4637F,
      -0.3801F,
      -0.7818F,
      -0.4637F,
      -0.4035F,
      -0.784F,
      -0.4648F,
      -0.4035F,
      -0.784F,
      -0.4648F,
      -0.4269F,
      -0.788F,
      -0.4698F,
      -0.4269F,
      -0.788F,
      -0.4698F,
      -0.4854F,
      -0.7955F,
      -0.4764F,
      -0.4854F,
      -0.7955F,
      -0.4764F,
      -0.4912F,
      -0.7987F,
      -0.4801F,
      -0.4912F,
      -0.7987F,
      -0.4801F,
      -0.5F,
      -0.7956F,
      -0.481F,
      -0.0848F,
      -0.3899F,
      -0.078F,
      -0.1813F,
      -0.3548F,
      -0.0366F,
      -0.1813F,
      -0.3548F,
      -0.0366F,
      -0.2456F,
      -0.331F,
      -0.0077F,
      -0.2456F,
      -0.331F,
      -0.0077F,
      -0.2982F,
      -0.3098F,
      0.0157F,
      -0.2982F,
      -0.3098F,
      0.0157F,
      -0.3392F,
      -0.2963F,
      0.0338F,
      -0.3392F,
      -0.2963F,
      0.0338F,
      -0.3626F,
      -0.2861F,
      0.0448F,
      -0.3626F,
      -0.2861F,
      0.0448F,
      -0.4678F,
      -0.2491F,
      0.0916F,
      -0.4678F,
      -0.2491F,
      0.0916F,
      -0.4912F,
      -0.2388F,
      0.1028F,
      -0.4912F,
      -0.2388F,
      0.1028F,
      -0.5F,
      -0.2378F,
      0.1031F
   };

   public WorldComponent8() {
      super("BlockOverlay", "Corners or a frame on the block you are looking at, with animated skins and the Kuro mark");
      ref_12 = this;
   }

   public static boolean check() {
      return ref_12 != null && ref_12.check_36();
   }

   @Override
   public void apply(FxComponent3 arg) {
      if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult && blockHitResult.getType() == Type.BLOCK) {
         BlockPos blockPos2 = blockHitResult.getBlockPos();
         Direction dir = blockHitResult.getSide();
         if (!blockPos2.equals(this.blockPos)) {
            double dVal = this.blockPos == null ? 0.0 : blockPos2.getX() - this.blockPos.getX();
            double dVal2 = this.blockPos == null ? 1.0 : blockPos2.getY() - this.blockPos.getY();
            double dVal3 = this.blockPos == null ? 0.0 : blockPos2.getZ() - this.blockPos.getZ();
            double dVal4 = Math.sqrt(dVal * dVal + dVal2 * dVal2 + dVal3 * dVal3);
            this.amountExtra = (float)(dVal / dVal4);
            this.amountCore = (float)(dVal2 / dVal4);
            this.amountAux = (float)(dVal3 / dVal4);
            this.blockPos = blockPos2.toImmutable();
            this.amountSub = 0.0F;
         }

         this.amountSub = this.amountSub + this.getFloat();
         this.amountNext = FxComponent.computeFloatAlt(this.amountSub / 0.28F);
         VoxelShape voxelShape = this.mc.world.getBlockState(blockPos2).getOutlineShape(this.mc.world, blockPos2);
         Box box2 = (voxelShape.isEmpty() ? new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0) : voxelShape.getBoundingBox()).offset(blockPos2);
         this.apply(box2, dir);
         this.ref_11 = arg;
         this.box = box2;
         if (this.ref_10.getBoolean()) {
            float fVal = Math.min(this.amount, this.amountAlt);
            double dVal5 = this.mc.player.getEyePos().distanceTo(new Vec3d(this.value, this.valueAlt, this.valueNext));
            this.amountMain = (float)Math.min(
               0.02 * fVal,
               1.25
                  * dVal5
                  * 2.0
                  * Math.tan(Math.toRadians(((Integer)this.mc.options.getFov().getValue()).intValue()) / 2.0)
                  / Math.max(1, this.mc.getWindow().getFramebufferHeight())
            );
            this.apply(0.26F * fVal, this.amountNext);
         }
      } else {
         this.blockPos = null;
         this.box = null;
      }
   }

   public Box getBox() {
      return this.check_36() ? this.box : null;
   }

   public float[] get() {
      int num = this.refSub.getBoolean() ? FxComponent.computeInt(this.getFloatAlt() * 0.08F) : this.refMain.getInteger();
      float fVal = (float)Math.min(this.box.getLengthX(), Math.min(this.box.getLengthY(), this.box.getLengthZ()));
      return new float[]{
         (num >> 16 & 0xFF) / 255.0F,
         (num >> 8 & 0xFF) / 255.0F,
         (num & 0xFF) / 255.0F,
         LIST.indexOf(this.refAlt.getTextMain()),
         1.0F - this.refNext.getDoubleMain().floatValue() / 100.0F,
         this.refCore.getDoubleMain().floatValue() / 100.0F,
         0.045F * Math.max(0.2F, fVal) * this.refExtra.getDoubleMain().floatValue(),
         this.ref.getTextMain().equals("Frame") ? 0.0F : 1.0F,
         this.refAux.getBoolean() ? 0.7F + 0.3F * FxComponent.computeFloat(this.getFloatAlt(), 0.5F) : 1.0F,
         this.ref_8.getBoolean() ? 1.0F : 0.0F,
         this.amountNext,
         this.ref_9.getDoubleMain().floatValue() / 100.0F,
         this.amountExtra,
         this.amountCore,
         this.amountAux,
         this.amountNext
      };
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.box = null;
      RenderComponent18.update();
   }

   public void apply(Box box, Direction direction) {
      this.value_9 = direction.getOffsetX();
      this.value_10 = direction.getOffsetY();
      this.value_11 = direction.getOffsetZ();
      double dVal = 0.004;
      this.value = (box.minX + box.maxX) / 2.0;
      this.valueAlt = (box.minY + box.maxY) / 2.0;
      this.valueNext = (box.minZ + box.maxZ) / 2.0;
      this.valueMain = this.valueSub = this.valueExtra = this.valueCore = this.valueAux = this.value_8 = 0.0;
      if (direction.getAxis() == Axis.Y) {
         Direction dir = this.mc.player.getHorizontalFacing();
         this.valueMain = -dir.getOffsetZ();
         this.valueExtra = dir.getOffsetX();
         double dVal2 = direction == Direction.UP ? 1.0 : -1.0;
         this.valueCore = dir.getOffsetX() * dVal2;
         this.value_8 = dir.getOffsetZ() * dVal2;
         this.valueAlt = (direction == Direction.UP ? box.maxY : box.minY) + this.value_10 * dVal;
         this.amount = (float)(this.valueMain != 0.0 ? box.getLengthX() : box.getLengthZ());
         this.amountAlt = (float)(this.valueCore != 0.0 ? box.getLengthX() : box.getLengthZ());
      } else {
         this.valueAux = 1.0;
         this.valueMain = this.value_11;
         this.valueExtra = -this.value_9;
         if (direction.getAxis() == Axis.X) {
            this.value = (this.value_9 > 0.0 ? box.maxX : box.minX) + this.value_9 * dVal;
         } else {
            this.valueNext = (this.value_11 > 0.0 ? box.maxZ : box.minZ) + this.value_11 * dVal;
         }

         this.amount = (float)(this.valueMain != 0.0 ? box.getLengthX() : box.getLengthZ());
         this.amountAlt = (float)box.getLengthY();
      }
   }

   public void apply(float f, float g, float h, float i, float j, float k, float l, float m, int n) {
      this.apply(f, g, h, i, j, k, l, m, n, n, n, n);
   }

   public void apply(float f, float g, float h, float i, float j, float k, float l, float m, int n, int o, int p, int q) {
      double dVal = f - this.amount / 2.0F;
      double dVal2 = g - this.amountAlt / 2.0F;
      double dVal3 = h - this.amount / 2.0F;
      double dVal4 = i - this.amountAlt / 2.0F;
      double dVal5 = j - this.amount / 2.0F;
      double dVal6 = k - this.amountAlt / 2.0F;
      double dVal7 = l - this.amount / 2.0F;
      double dVal8 = m - this.amountAlt / 2.0F;
      this.ref_11
         .apply(
            this.value + this.valueMain * dVal + this.valueCore * dVal2,
            this.valueAlt + this.valueSub * dVal + this.valueAux * dVal2,
            this.valueNext + this.valueExtra * dVal + this.value_8 * dVal2,
            this.value + this.valueMain * dVal3 + this.valueCore * dVal4,
            this.valueAlt + this.valueSub * dVal3 + this.valueAux * dVal4,
            this.valueNext + this.valueExtra * dVal3 + this.value_8 * dVal4,
            this.value + this.valueMain * dVal5 + this.valueCore * dVal6,
            this.valueAlt + this.valueSub * dVal5 + this.valueAux * dVal6,
            this.valueNext + this.valueExtra * dVal5 + this.value_8 * dVal6,
            this.value + this.valueMain * dVal7 + this.valueCore * dVal8,
            this.valueAlt + this.valueSub * dVal7 + this.valueAux * dVal8,
            this.valueNext + this.valueExtra * dVal7 + this.value_8 * dVal8,
            n,
            o,
            p,
            q
         );
   }

   public void apply(float f, float g) {
      float fVal = this.amount / 2.0F;
      float fVal2 = this.amountAlt / 2.0F;
      float fVal3 = this.amountMain / 2.0F;

      for (byte byteVal = 0; byteVal < AMOUNTARRAY.length; byteVal += 6) {
         float fVal4 = fVal2 + AMOUNTARRAY[byteVal] * f;
         float fVal5 = fVal + AMOUNTARRAY[byteVal + 1] * f;
         float fVal6 = fVal + AMOUNTARRAY[byteVal + 2] * f;
         float fVal7 = fVal2 + AMOUNTARRAY[byteVal + 3] * f;
         float fVal8 = fVal + AMOUNTARRAY[byteVal + 4] * f;
         float fVal9 = fVal + AMOUNTARRAY[byteVal + 5] * f;
         int num = computeInt(AMOUNTARRAY[byteVal + 1], g);
         int num2 = computeInt(AMOUNTARRAY[byteVal + 2], g);
         int num3 = computeInt(AMOUNTARRAY[byteVal + 4], g);
         int num4 = computeInt(AMOUNTARRAY[byteVal + 5], g);
         float fVal10 = Math.min(fVal3, (fVal6 - fVal5) / 2.0F);
         float fVal11 = Math.min(fVal3, (fVal9 - fVal8) / 2.0F);
         this.apply(fVal5 + fVal10, fVal4, fVal6 - fVal10, fVal4, fVal9 - fVal11, fVal7, fVal8 + fVal11, fVal7, num, num2, num4, num3);
         this.apply(fVal5 - fVal10, fVal4, fVal5 + fVal10, fVal4, fVal8 + fVal11, fVal7, fVal8 - fVal11, fVal7, num & 16777215, num, num3, num3 & 16777215);
         this.apply(fVal6 - fVal10, fVal4, fVal6 + fVal10, fVal4, fVal9 + fVal11, fVal7, fVal9 - fVal11, fVal7, num2, num2 & 16777215, num4 & 16777215, num4);
      }
   }

   public static int computeInt(float f, float g) {
      return FxComponent.computeIntNext(FxComponent.computeInt(-11559429, -8853761, f / 1.5974F + 0.5F), g);
   }
}
