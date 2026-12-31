package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.interaction.managers.rotating.IRotationRequest;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import kuro.neo.pathing.debug.ServerCorrections;
import kuro.neo.pathing.execution.ExecutionDeviation;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.world.snapshot.BlockPhysicsCapture;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PublishedPath {
   public static final int COUNT = 12;
   public static final int COUNTAlt = 4;
   public static final double VALUE = 0.5;

   @NotNull
   public static final String formatText(
      @NotNull PublishedPath2 arg,
      int i,
      @NotNull ExecutionDeviation arg2,
      @NotNull MovementSimulationState arg3,
      boolean bl,
      @Nullable SnapshotSimulationEnvironment arg4,
      @NotNull HazardRules arg5
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      String str = arg.getList().contains(i) ? " at predicted splice" : (arg.getList().contains(i + 1) ? " immediately before predicted splice" : "");
      List list2 = arg.getAlt().get().getList();
      MovementSimulationInput movementSimulationInput = (MovementSimulationInput)CollectionsKt.getOrNull(list2, i);
      MovementSimulationState movementSimulationState;
      if (i == 0) {
         movementSimulationState = arg.getAlt().getNext();
      } else {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.getOrNull(arg.getAlt().getListMain(), i - 1);
         movementSimulationState = simulatedTrajectoryFrame != null ? simulatedTrajectoryFrame.getAlt() : null;
      }

      MovementSimulationState movementSimulationState2 = movementSimulationState;
      if (bl) {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame2 = (SimulatedTrajectoryFrame)CollectionsKt.getOrNull(arg.getAlt().getListMain(), i);
         movementSimulationState = simulatedTrajectoryFrame2 != null ? simulatedTrajectoryFrame2.getAlt() : null;
      } else {
         movementSimulationState = movementSimulationState2;
      }

      MovementSimulationState movementSimulationState3 = movementSimulationState;
      String str2 = bl ? "after input" : "before input";
      String str3;
      if (movementSimulationInput != null) {
         String str4;
         Object[] objArr = null;
         Object[] var10000_arr = null;
         String str5;
         byte byteVal;
         label115: {
            MovementSimulationInput movementSimulationInput2 = movementSimulationInput;
            boolean flag = false;
            str4 = "; input f=%.1f s=%.1f jump=%s sprintKey=%s sneakKey=%s yaw=%s";
            objArr = new Object[]{movementSimulationInput2.getDoubleAlt(), movementSimulationInput2.getDoubleNext(), movementSimulationInput2.checkCore(), movementSimulationInput2.checkSub(), movementSimulationInput2.checkMain(), null};
            var10000_arr = objArr;
            byteVal = 5;
            Rotation rot = movementSimulationInput2.get();
            if (rot != null) {
               double dVal = rot.getDoubleNext();
               byte byteVal2 = 5;
               Object[] objArr2 = objArr;
               boolean flag2 = false;
               String str6 = "%.2f";
               Object[] objArr3 = new Object[]{dVal};
               String str7 = String.format(str6, Arrays.copyOf(objArr3, objArr3.length));
               Intrinsics.checkNotNullExpressionValue(str7, "");
               String str8 = str7;
               var10000_arr = objArr2;
               byteVal = byteVal2;
               str5 = str8;
               if (str8 != null) {
                  break label115;
               }
            }

            str5 = "hold";
         }

         var10000_arr[byteVal] = str5;
         objArr = objArr;
         str3 = String.format(str4, Arrays.copyOf(objArr, objArr.length));
         Intrinsics.checkNotNullExpressionValue(str3, "");
      } else {
         str3 = null;
      }

      if (str3 == null) {
         str3 = "";
      }

      String str9 = str3;
      String str10;
      if (movementSimulationState3 != null) {
         MovementSimulationState movementSimulationState4 = movementSimulationState3;
         boolean flag3 = false;
         String str11 = "; expected/live yaw %.3f/%.3f, sprint %s/%s, sneaking %s/%s, ground %s/%s, hCollision %s/%s, soft %s/%s, vCollision %s/%s, jumpCooldown %d/%d, position %s/%s, velocity %s/%s";
         Object[] objArr4 = new Object[]{
            movementSimulationState4.getNext().getDoubleNext(),
            arg3.getNext().getDoubleNext(),
            movementSimulationState4.check(),
            arg3.check(),
            movementSimulationState4.checkExt(),
            arg3.checkExt(),
            movementSimulationState4.checkNext(),
            arg3.checkNext(),
            movementSimulationState4.check_13(),
            arg3.check_13(),
            movementSimulationState4.check_15(),
            arg3.check_15(),
            movementSimulationState4.check_10(),
            arg3.check_10(),
            movementSimulationState4.getIntAlt(),
            arg3.getIntAlt(),
            formatText(movementSimulationState4.getVec3d()),
            formatText(arg3.getVec3d()),
            formatText(movementSimulationState4.getVec3dNext()),
            formatText(arg3.getVec3dNext())
         };
         objArr4 = objArr4;
         str10 = String.format(str11, Arrays.copyOf(objArr4, objArr4.length));
         Intrinsics.checkNotNullExpressionValue(str10, "");
      } else {
         str10 = null;
      }

      if (str10 == null) {
         str10 = "";
      }

      String str12 = str10;
      String str13 = (movementSimulationState3 != null ? movementSimulationState3.check_13() : false) && !arg3.check_13() && movementSimulationState2 != null ? formatText(movementSimulationState2.getBox(), arg3.getVec3dNext()) : "";
      MovementSimulationInput movementSimulationInput3 = (MovementSimulationInput)CollectionsKt.getOrNull(list2, i - 1);
      String str14;
      if (movementSimulationInput3 != null) {
         MovementSimulationInput movementSimulationInput4 = movementSimulationInput3;
         boolean flag4 = false;
         String str15 = "; previous input f=%.1f jump=%s sprintKey=%s sneakKey=%s";
         Object[] objArr5 = new Object[]{movementSimulationInput4.getDoubleAlt(), movementSimulationInput4.checkCore(), movementSimulationInput4.checkSub(), movementSimulationInput4.checkMain()};
         objArr5 = objArr5;
         str14 = String.format(str15, Arrays.copyOf(objArr5, objArr5.length));
         Intrinsics.checkNotNullExpressionValue(str14, "");
      } else {
         str14 = null;
      }

      if (str14 == null) {
         str14 = "";
      }

      String str16 = str14;
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      String str17;
      if (player2 != null && player2.input != null) {
         Input input2 = player2.input;
         boolean flag5 = false;
         String str18 = "; live input f=%.1f jump=%s sprintKey=%s sneakKey=%s";
         Object[] objArr6 = new Object[]{input2.getMovementInput().y, input2.playerInput.jump(), input2.playerInput.sprint(), input2.playerInput.sneak()};
         objArr6 = objArr6;
         str17 = String.format(str18, Arrays.copyOf(objArr6, objArr6.length));
         Intrinsics.checkNotNullExpressionValue(str17, "");
      } else {
         str17 = null;
      }

      if (str17 == null) {
         str17 = "";
      }

      String str19 = str17;
      String str20;
      if (!(arg2 instanceof ExecutionDeviation.WorldChanged) && arg4 != null) {
         Box[] boxArr = new Box[]{movementSimulationState2 != null ? movementSimulationState2.getBox() : null, movementSimulationState3 != null ? movementSimulationState3.getBox() : null, arg3.getBox()};
         str20 = formatText(arg4, CollectionsKt.listOfNotNull(boxArr), arg5);
      } else {
         str20 = "";
      }

      String str21 = str20;
      return "frame "
         + i
         + " "
         + str2
         + str
         + ": "
         + arg2
         + str9
         + str16
         + str19
         + str12
         + ServerCorrections.REF.getText()
         + getText()
         + str13
         + str21
         + getTextAlt();
   }

   public static final String getText() {
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      if (player2 == null) {
         return "";
      } else {
         ClientPlayerEntity player3 = player2;
         IRotationRequest iRotationRequest = RotationManager.REF.getExtra();
         if (iRotationRequest == null) {
            String str = "; no yaw request, movement follows the camera at yaw %.2f pitch %.2f";
            Object[] objArr = new Object[]{player3.getYaw(), player3.getPitch()};
            objArr = objArr;
            String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(str2, "");
            return str2;
         } else {
            IRotationRequest iRotationRequest2 = iRotationRequest;
            String str3 = "; yaw request %s age %d, camera yaw %.2f pitch %.2f";
            Object[] objArr2 = new Object[]{iRotationRequest2.get().get(), iRotationRequest2.getInt(), player3.getYaw(), player3.getPitch()};
            objArr2 = objArr2;
            String str4 = String.format(str3, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(str4, "");
            return str4;
         }
      }
   }

   public static final String getTextAlt() {
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      if (player2 == null) {
         return "";
      }

      ClientPlayerEntity player3 = player2;
      ClientWorld world2 = Lambda.REF.getMinecraftClient().world;
      if (world2 == null) {
         return "";
      }

      ClientWorld world3 = world2;
      List list2 = world3.getOtherEntities((Entity)player3, player3.getBoundingBox().expand(0.5), ent -> matches(player3, (Entity)ent));
      Intrinsics.checkNotNullExpressionValue(list2, "");
      List list3 = list2;
      return list3.isEmpty()
         ? ""
         : "; touching "
            + CollectionsKt.joinToString(CollectionsKt.take(list3, 4), ", ", "", "", -1, "...", PublishedPath::computeCharSequence);
   }

   public static final String formatText(SnapshotSimulationEnvironment arg, List<? extends Box> list, HazardRules arg2) {
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      if (player2 == null) {
         return "";
      }

      ClientPlayerEntity player3 = player2;
      ClientWorld world2 = Lambda.REF.getMinecraftClient().world;
      if (world2 == null) {
         return "";
      }

      ClientWorld world3 = world2;
      List list2 = list;
      boolean flag = false;
      Iterator iter = list2.iterator();
      if (!iter.hasNext()) {
         throw new UnsupportedOperationException("Empty collection can't be reduced.");
      }

      Object obj = iter.next();

      while (iter.hasNext()) {
         Box box2 = (Box)iter.next();
         Box box3 = (Box)obj;
         boolean flag2 = false;
         obj = box3.union(box2);
      }

      Box box4 = ((Box)obj).expand(1.0);
      Intrinsics.checkNotNullExpressionValue(box4, "");
      Box box5 = box4;
      ShapeContext shapeContext = ShapeContext.of((Entity)player3);
      Intrinsics.checkNotNullExpressionValue(shapeContext, "");
      ShapeContext shapeContext2 = shapeContext;
      list2 = new ArrayList();
      Mutable mutPos = new Mutable();
      int num = MathHelper.floor(box5.minX);
      int num2 = MathHelper.floor(box5.maxX);
      if (num <= num2) {
         while (true) {
            int num3 = MathHelper.floor(box5.minY);
            int num4 = MathHelper.floor(box5.maxY);
            if (num3 <= num4) {
               while (true) {
                  int num5 = MathHelper.floor(box5.minZ);
                  int num6 = MathHelper.floor(box5.maxZ);
                  if (num5 <= num6) {
                     while (true) {
                        BlockState state = world3.getBlockState((BlockPos)mutPos.set(num, num3, num5));
                        Intrinsics.checkNotNullExpressionValue(state, "");
                        BlockState state2 = state;
                        SnapshotBlockPhysics snapshotBlockPhysics = BlockPhysicsCapture.uv.computeAlt(state2, (BlockView)world3, (BlockPos)mutPos, shapeContext2, arg2);
                        SnapshotBlockPhysics snapshotBlockPhysics2 = arg.computeEx(num, num3, num5);
                        if (!Intrinsics.areEqual(snapshotBlockPhysics2, snapshotBlockPhysics)) {
                           Collection coll = list2;
                           String str = state2.getBlock().getTranslationKey();
                           Intrinsics.checkNotNullExpressionValue(str, "");
                           str = StringsKt.substringAfterLast(str, '.', str);
                           List list3 = snapshotBlockPhysics.getVoxelShape().getBoundingBoxes();
                           Intrinsics.checkNotNullExpressionValue(list3, "");
                           Iterable items = list3;
                           String str2 = str;
                           int num7 = num5;
                           int num8 = num3;
                           int num9 = num;
                           boolean flag3 = false;
                           Iterable items2 = items;
                           ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                           boolean flag4 = false;

                           for (Object obj2 : items2) {
                              Box box6 = (Box)obj2;
                              ArrayList list5 = list4;
                              boolean flag5 = false;
                              Intrinsics.checkNotNull(box6);
                              list5.add(formatText(box6));
                           }

                           VoxelShape voxelShape;
                           int num10;
                           int num11;
                           Object obj3 = null;
                           Object var77_out = "unknown";
                        label81: {
                              List list6 = list4;
                              obj3 = num9;
                              num10 = num8;
                              num11 = num7;
                              str = str2;
                              list3 = list6;
                              if (snapshotBlockPhysics2 != null) {
                                 voxelShape = snapshotBlockPhysics2.getVoxelShape();
                                 if (voxelShape != null) {
                                    List list7 = voxelShape.getBoundingBoxes();
                                    if (list7 != null) {
                                       Iterable items3 = list7;
                                       list6 = list6;
                                       str2 = str2;
                                       num7 = num7;
                                       num8 = num8;
                                       num9 = num9;
                                       flag4 = false;
                                       Iterable items4 = items3;
                                       ArrayList list8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
                                       boolean flag6 = false;

                                       for (Object obj4 : items4) {
                                          Box box7 = (Box)obj4;
                                          ArrayList list9 = list8;
                                          boolean flag7 = false;
                                          Intrinsics.checkNotNull(box7);
                                          list9.add(formatText(box7));
                                       }

                                       List list10 = list8;
                                       obj3 = num9;
                                       num10 = num8;
                                       num11 = num7;
                                       str = str2;
                                       list3 = list6;
                                       var77_out = list10;
                                       break label81;
                                    }
                                 }
                              }

                              var77_out = "unknown";
                           }

                           String str3 = "(" + obj3 + "," + num10 + "," + num11 + ") live " + str + " " + list3 + " snapshot " + var77_out;
                           coll.add(str3);
                        }

                        if (num5 == num6) {
                           break;
                        }

                        num5++;
                     }
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      List list11 = world3.getOtherEntities((Entity)player3, box5, ent -> matchesAlt(player3, (Entity)ent));
      Intrinsics.checkNotNullExpressionValue(list11, "");
      Iterable items5 = list11;
      boolean flag8 = false;

      for (Object obj5 : items5) {
         Entity entity2 = (Entity)obj5;
         boolean flag9 = false;
         Collection coll2 = list2;
         String str4 = entity2.getType().getTranslationKey();
         Box box8 = entity2.getBoundingBox();
         Intrinsics.checkNotNullExpressionValue(box8, "");
         coll2.add("collidable " + str4 + " " + formatText(box8));
      }

      return list2.isEmpty()
         ? "; snapshot matches the live world around the body"
         : "; snapshot differs from the live world in "
            + list2.size()
            + " cell(s): "
            + CollectionsKt.joinToString(CollectionsKt.take(list2, 12), ", ", "", "", -1, "...", null);
   }

   public static final String formatText(Box box, Vec3d vec3d) {
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      if (player2 == null) {
         return "";
      }

      ClientPlayerEntity player3 = player2;
      ClientWorld world2 = Lambda.REF.getMinecraftClient().world;
      if (world2 == null) {
         return "";
      }

      ClientWorld world3 = world2;
      double dVal = player3.getStepHeight();
      Box box2 = new Box(
         box.minX + 1.0E-7 + vec3d.x, box.minY - dVal - 1.0E-7, box.minZ + 1.0E-7 + vec3d.z, box.maxX - 1.0E-7 + vec3d.x, box.minY, box.maxZ - 1.0E-7 + vec3d.z
      );
      String str = "; live ledge probe %s dx=%.4f dz=%.4f step=%.2f worldEmpty=%s blocksEmpty=%s clipAtLedge=%s";
      Object[] objArr = new Object[]{
         formatText(box2), vec3d.x, vec3d.z, dVal, world3.isSpaceEmpty((Entity)player3, box2), world3.isBlockSpaceEmpty((Entity)player3, box2), player3.isSneaking()
      };
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      return str2;
   }

   public static final String formatText(Box box) {
      String str = "[%.3f,%.3f,%.3f -> %.3f,%.3f,%.3f]";
      Object[] objArr = new Object[]{box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      return str2;
   }

   public static final String formatText(Vec3d vec3d) {
      String str = "(%.4f,%.4f,%.4f)";
      Object[] objArr = new Object[]{vec3d.x, vec3d.y, vec3d.z};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      return str2;
   }

   public static final boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, Entity entity) {
      Intrinsics.checkNotNullParameter(entity, "");
      return entity instanceof LivingEntity && ((LivingEntity)entity).isAlive() || entity.isCollidable((Entity)clientPlayerEntity);
   }

   public static final boolean matches(Function1 function1, Object object) {
      return (Boolean)function1.invoke(object);
   }

   public static final CharSequence computeCharSequence(Entity entity) {
      Intrinsics.checkNotNullParameter(entity, "");
      String str = entity.getType().getTranslationKey();
      Vec3d vec = entity.getEntityPos();
      Intrinsics.checkNotNullExpressionValue(vec, "");
      return str + " at " + formatText(vec);
   }

   public static final boolean matches(ClientPlayerEntity clientPlayerEntity, Entity entity) {
      Intrinsics.checkNotNullParameter(entity, "");
      return entity.isCollidable((Entity)clientPlayerEntity);
   }

   public static final boolean matchesAlt(Function1 function1, Object object) {
      return (Boolean)function1.invoke(object);
   }
}
