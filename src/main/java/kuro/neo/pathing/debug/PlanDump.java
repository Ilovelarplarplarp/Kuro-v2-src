package kuro.neo.pathing.debug;

import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UncheckedIOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kuro.neo.lambda.interaction.managers.rotating.MouseHand;
import kuro.neo.lambda.interaction.managers.rotating.MouseLook;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.BlockUse;
import kuro.neo.pathing.physics.FallLimits;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.physics.UnsupportedPhysics;
import kuro.neo.pathing.physics.UnsupportedPhysicsKind;
import kuro.neo.pathing.physics.WaterPhysics;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.search.TrajectoryPlan2;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection;
import kuro.neo.pathing.world.snapshot.SimulationSnapshotBounds;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import kuro.neo.pathing.world.store.StoredTerrain;
import kuro.neo.pathing.world.store.TerrainStore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlanDump {
   @NotNull
   public static final PlanDump REF = new PlanDump();
   public static final int COUNT = 6;
   public static final int COUNTAlt = 5;
   @NotNull
   public static final String TEXT = ".dump";
   @NotNull
   public static final String TEXTAlt = ".dump.gz";
   public static final int COUNTNext = 15;
   public static final int COUNTMain = 3;
   public static final int COUNTSub = 9;
   public static final int COUNTExtra = 15;
   public static final int COUNTCore = 8;
   public static final int COUNTAux = 22;

   public final boolean matches(@Nullable String string) {
      return Intrinsics.areEqual(string, "version 6") || Intrinsics.areEqual(string, "version 5");
   }

   @NotNull
   public final Path computePath(
      @NotNull Path path,
      @NotNull TerrainStore arg,
      @NotNull long[] ls,
      @NotNull SimulationSnapshotBounds arg2,
      @NotNull Stance arg3,
      @NotNull Stance arg4,
      @NotNull MovementSimulationState arg5,
      @NotNull PlayerPhysicsProfile arg6,
      @NotNull SimpleMoveOptions arg7,
      @NotNull MotionConstraints arg8,
      @NotNull String string,
      @Nullable PlanDump.ExecutionTrace arg9,
      @NotNull long[] ms
   ) {
      Intrinsics.checkNotNullParameter(path, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(ls, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      Intrinsics.checkNotNullParameter(arg6, "");
      Intrinsics.checkNotNullParameter(arg7, "");
      Intrinsics.checkNotNullParameter(arg8, "");
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(ms, "");
      long longVal;
      Path filePath;
      OutputStream outStream;
      try {
         Files.createDirectories(path);
         longVal = System.currentTimeMillis();
         arg.apply(longVal);
         filePath = path.resolve("plan-" + longVal + ".dump.gz");
         outStream = new GZIPOutputStream(Files.newOutputStream(filePath));
      } catch (java.io.IOException ioe) {
         throw new UncheckedIOException(ioe);
      }
      Charset charset2 = Charsets.UTF_8;
      BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outStream, charset2));
      short shortVal = 8192;
      BufferedWriter writer2 = writer instanceof BufferedWriter ? writer : new BufferedWriter(writer, shortVal);
      Throwable err = null;

      try {
         writer = writer2;
         boolean flag2 = false;
         computeWriter(writer, "version 6");
         computeWriter(writer, "note " + string.replace('\n', ' '));
         SimulationSnapshotBounds simulationSnapshotBounds = arg2;
         boolean flag3 = false;
         computeWriter(
            writer,
            "bounds "
               + simulationSnapshotBounds.getIntAux()
               + " "
               + simulationSnapshotBounds.getIntExt()
               + " "
               + simulationSnapshotBounds.getIntMain()
               + " "
               + simulationSnapshotBounds.getInt_11()
               + " "
               + simulationSnapshotBounds.getIntAlt()
               + " "
               + simulationSnapshotBounds.getIntSub()
         );
         computeWriter(writer, "start " + arg3.getIntExtra() + " " + arg3.getIntSub() + " " + arg3.getInt());
         computeWriter(writer, "goal " + arg4.getIntExtra() + " " + arg4.getIntSub() + " " + arg4.getInt());
         computeWriter(writer, REF.formatText(arg6));
         computeWriter(writer, REF.formatText(arg7));
         computeWriter(writer, REF.formatText(arg8));
         computeWriter(writer, formatText(REF, arg5, null, 1, null));
         if (arg9 != null) {
            PlanDump.ExecutionTrace executionTrace = arg9;
            boolean flag4 = false;
            computeWriter(writer, "executed " + executionTrace.getInt() + " " + executionTrace.check() + " " + executionTrace.getListAlt().size());
            computeWriter(writer, REF.formatText(executionTrace.get(), "executed-state"));
            MovementSimulationState movementSimulationState = executionTrace.getAlt();
            if (movementSimulationState != null) {
               MovementSimulationState movementSimulationState2 = movementSimulationState;
               boolean flag5 = false;
               computeWriter(writer, REF.formatText(movementSimulationState2, "observed"));
            }

            Iterable items = executionTrace.getList();
            boolean flag6 = false;

            for (Object obj : items) {
               Pair pair = (Pair)obj;
               boolean flag7 = false;
               int num = ((Number)pair.component1()).intValue();
               MovementSimulationState movementSimulationState3 = (MovementSimulationState)pair.component2();
               computeWriter(writer, REF.formatText(movementSimulationState3, "predicted " + num));
            }

            items = executionTrace.getListNext();
            flag6 = false;

            for (Object obj2 : items) {
               Pair pair2 = (Pair)obj2;
               boolean flag8 = false;
               int num2 = ((Number)pair2.component1()).intValue();
               MovementSimulationState movementSimulationState4 = (MovementSimulationState)pair2.component2();
               computeWriter(writer, REF.formatText(movementSimulationState4, "observed-at " + num2));
            }

            items = executionTrace.getListAlt();
            flag6 = false;

            for (Object obj3 : items) {
               MovementSimulationInput movementSimulationInput = (MovementSimulationInput)obj3;
               boolean flag9 = false;
               computeWriter(writer, REF.formatText(movementSimulationInput));
            }
         }

         computeWriter(writer, "terrain " + path.toAbsolutePath().relativize(arg.getPath().toAbsolutePath()) + " " + longVal);
         computeWriter(writer, "sections " + ls.length);
         Iterable items2 = ArraysKt.sorted(ls);
         flag3 = false;

         for (Object obj4 : items2) {
            long longVal2 = ((Number)obj4).longValue();
            boolean flag10 = false;
            computeWriter(writer, "s " + ChunkSectionPos.unpackX(longVal2) + " " + ChunkSectionPos.unpackY(longVal2) + " " + ChunkSectionPos.unpackZ(longVal2));
         }

         long[] longValArr = ms;
         flag3 = false;
         int num3 = 0;

         for (int num4 = longValArr.length; num3 < num4; num3++) {
            long longVal3 = longValArr[num3];
            long longVal4 = longVal3;
            boolean flag11 = false;
            computeWriter(writer, "e " + BlockPos.unpackLongX(longVal4) + " " + BlockPos.unpackLongY(longVal4) + " " + BlockPos.unpackLongZ(longVal4));
         }

         Unit unit = Unit.INSTANCE;
      } catch (Throwable err2) {
         err = err2;
         throw err2;
      } finally {
         CloseableKt.closeFinally(writer2, err);
      }

      Intrinsics.checkNotNull(filePath);
      return filePath;
   }

   public static Path computePath(
      PlanDump arg,
      Path path,
      TerrainStore arg2,
      long[] ls,
      SimulationSnapshotBounds arg3,
      Stance arg4,
      Stance arg5,
      MovementSimulationState arg6,
      PlayerPhysicsProfile arg7,
      SimpleMoveOptions arg8,
      MotionConstraints arg9,
      String string,
      PlanDump.ExecutionTrace arg10,
      long[] ms,
      int i,
      Object object
   ) {
      if ((i & 2048) != 0) {
         arg10 = null;
      }

      if ((i & 4096) != 0) {
         ms = new long[0];
      }

      return arg.computePath(path, arg2, ls, arg3, arg4, arg5, arg6, arg7, arg8, arg9, string, arg10, ms);
   }

   public final boolean matches(@NotNull Path path) {
      Intrinsics.checkNotNullParameter(path, "");
      String str = path.getFileName().toString();
      boolean flag2 = false;
      return str.endsWith(".dump.gz") || str.endsWith(".dump");
   }

   public final <T> T computeObject(@NotNull Path path, @NotNull Function1<? super Sequence<String>, ? extends T> function1) {
      Intrinsics.checkNotNullParameter(path, "");
      Intrinsics.checkNotNullParameter(function1, "");
      InputStream inStream;
      InputStream inStream2;
      try {
         inStream = Files.newInputStream(path);
         inStream2 = path.getFileName().toString().endsWith(".gz") ? new GZIPInputStream(inStream) : inStream;
      } catch (java.io.IOException ioe) {
         throw new UncheckedIOException(ioe);
      }
      Intrinsics.checkNotNull(inStream2);
      InputStream inStream3 = inStream2;
      Charset charset2 = Charsets.UTF_8;
      Reader reader = new InputStreamReader(inStream3, charset2);
      short shortVal = 8192;
      Reader reader2 = reader instanceof BufferedReader ? (BufferedReader)reader : new BufferedReader(reader, shortVal);
      boolean flag2 = false;
      Reader reader3 = reader2;
      shortVal = 8192;
      BufferedReader reader4 = reader3 instanceof BufferedReader ? (BufferedReader)reader3 : new BufferedReader(reader3, shortVal);
      Throwable err = null;

      Object obj;
      try {
         obj = function1.invoke(TextStreamsKt.lineSequence(reader4));
      } catch (Throwable err2) {
         err = err2;
         throw err2;
      } finally {
         CloseableKt.closeFinally(reader4, err);
      }

      return (T)obj;
   }

   @NotNull
   public final PlanDump.Loaded compute(@NotNull Path path) {
      Intrinsics.checkNotNullParameter(path, "");
      return this.computeObject(path, seq -> computeAlt(path, seq));
   }

   public final PlanDump.Loaded compute(Path path, Sequence<String> sequence) {
      SimulationSnapshotBounds simulationSnapshotBounds = null;
      Stance stance = null;
      Stance stance2 = null;
      PlayerPhysicsProfile playerPhysicsProfile = null;
      SimpleMoveOptions simpleMoveOptions = null;
      simpleMoveOptions = new SimpleMoveOptions(
         false, false, 0, 0, false, false, false, false, 0, 0, false, false, false, 0, false, false, null, null, false, 0, 0.0, 0.0, 4194303, null
      );
      boolean flag2 = false;
      MotionConstraints motionConstraints = new MotionConstraints(0, 0.0, 0.0, 0, null, null, false, 0.0, null, 0.0, false, 0, null, null, false, false, 65535, null);
      MovementSimulationState movementSimulationState = null;
      String str = "";
      Path filePath = null;
      long longVal = 0L;
      List list4 = null;
      MovementSimulationState movementSimulationState2 = null;
      MovementSimulationState movementSimulationState3 = null;
      ArrayList list5 = new ArrayList();
      ArrayList list6 = new ArrayList();
      LongArrayList longArrayList = new LongArrayList();
      ArrayList list7 = new ArrayList();
      HashMap map2 = new HashMap();
      LongArrayList longArrayList2 = new LongArrayList();

      for (Object var23Obj : (Iterable)kotlin.sequences.SequencesKt.asIterable(sequence)) { String str2 = (String)var23Obj;
         CharSequence chars = str2;
         char[] chArr = new char[]{' '};
         List list8 = StringsKt.split(chars, chArr, false, 0);
         String str3 = (String)list8.get(0);
         switch (str3.hashCode()) {
            case -1423437003:
               if (str3.equals("terrain")) {
                  filePath = path.toAbsolutePath().getParent().resolve((String)list8.get(1)).normalize();
                  longVal = Long.parseLong((String)list8.get(2));
               }
               break;
            case -1383205195:
               if (str3.equals("bounds")) {
                  simulationSnapshotBounds = new SimulationSnapshotBounds(
                     Integer.parseInt((String)list8.get(1)),
                     Integer.parseInt((String)list8.get(2)),
                     Integer.parseInt((String)list8.get(3)),
                     Integer.parseInt((String)list8.get(4)),
                     Integer.parseInt((String)list8.get(5)),
                     Integer.parseInt((String)list8.get(6))
                  );
               }
               break;
            case -1348014280:
               if (str3.equals("predicted")) {
                  Collection coll = list5;
                  Integer numObj = Integer.parseInt((String)list8.get(1));
                  List list9 = CollectionsKt.drop(list8, 1);
                  if (playerPhysicsProfile == null) {
                     boolean flag3 = false;
                     String str4 = "profile must precede predicted states";
                     String str5 = str4;
                     throw new IllegalStateException(str5.toString());
                  }

                  coll.add(TuplesKt.to(numObj, this.compute(list9, playerPhysicsProfile)));
               }
               break;
            case -1249474914:
               if (str3.equals("options")) {
                  simpleMoveOptions = this.computeSub(list8);
                  flag2 = list8.size() > 15;
               }
               break;
            case -906336856:
               if (str3.equals("search")) {
                  motionConstraints = this.computeAlt(list8);
               }
               break;
            case -309425751:
               if (str3.equals("profile")) {
                  playerPhysicsProfile = this.computeNext(list8);
               }
               break;
            case 99:
               if (str3.equals("c")) {
                  Map map3 = map2;
                  BlockPos blockPos = new BlockPos(
                     Integer.parseInt((String)list8.get(1)), Integer.parseInt((String)list8.get(2)), Integer.parseInt((String)list8.get(3))
                  );
                  Object obj = list7.get(Integer.parseInt((String)list8.get(4)));
                  map3.put(blockPos, obj);
               }
               break;
            case 101:
               if (str3.equals("e")) {
                  longArrayList2.add(
                     BlockPos.asLong(Integer.parseInt((String)list8.get(1)), Integer.parseInt((String)list8.get(2)), Integer.parseInt((String)list8.get(3)))
                  );
               }
               break;
            case 105:
               if (str3.equals("i")) {
                  Collection coll2 = list6;
                  coll2.add(this.compute(list8));
               }
               break;
            case 112:
               if (str3.equals("p")) {
                  Collection coll3 = list7;
                  coll3.add(this.computeMain(list8));
               }
               break;
            case 115:
               if (str3.equals("s")) {
                  longArrayList.add(
                     ChunkSectionPos.asLong(
                        Integer.parseInt((String)list8.get(1)), Integer.parseInt((String)list8.get(2)), Integer.parseInt((String)list8.get(3))
                     )
                  );
               }
               break;
            case 3178259:
               if (str3.equals("goal")) {
                  stance2 = new Stance(Integer.parseInt((String)list8.get(1)), Integer.parseInt((String)list8.get(2)), Integer.parseInt((String)list8.get(3)));
               }
               break;
            case 3387378:
               if (str3.equals("note")) {
                  str = StringsKt.removePrefix(str2, "note ");
               }
               break;
            case 109757538:
               if (str3.equals("start")) {
                  stance = new Stance(Integer.parseInt((String)list8.get(1)), Integer.parseInt((String)list8.get(2)), Integer.parseInt((String)list8.get(3)));
               }
               break;
            case 109757585:
               if (str3.equals("state")) {
                  if (playerPhysicsProfile == null) {
                     boolean flag4 = false;
                     String str6 = "profile must precede state";
                     String str7 = str6;
                     throw new IllegalStateException(str7.toString());
                  }

                  movementSimulationState = this.compute(list8, playerPhysicsProfile);
               }
               break;
            case 348607176:
               if (str3.equals("observed")) {
                  if (playerPhysicsProfile == null) {
                     boolean flag5 = false;
                     String str8 = "profile must precede the observed state";
                     String str9 = str8;
                     throw new IllegalStateException(str9.toString());
                  }

                  movementSimulationState3 = this.compute(list8, playerPhysicsProfile);
               }
               break;
            case 351608024:
               if (str3.equals("version") && !this.matches(str2)) {
                  boolean flag6 = false;
                  String str10 = "Unsupported plan dump version " + list8.get(1);
                  throw new IllegalArgumentException(str10.toString());
               }
               break;
            case 1428203731:
               if (str3.equals("executed-state")) {
                  if (playerPhysicsProfile == null) {
                     boolean flag7 = false;
                     String str11 = "profile must precede the executed state";
                     String str12 = str11;
                     throw new IllegalStateException(str12.toString());
                  }

                  movementSimulationState2 = this.compute(list8, playerPhysicsProfile);
               }
               break;
            case 2043017103:
               if (str3.equals("executed")) {
                  list4 = list8;
               }
         }
      }

      if (simulationSnapshotBounds == null) {
         boolean flag8 = false;
         String str13 = "dump has no bounds";
         throw new IllegalStateException(str13.toString());
      }

      SimulationSnapshotBounds simulationSnapshotBounds2;
      Map map4;
      label149: {
         SimulationSnapshotBounds simulationSnapshotBounds3 = simulationSnapshotBounds;
         simulationSnapshotBounds2 = simulationSnapshotBounds3;
         if (filePath != null) {
            Path filePath2 = filePath;
            SimulationSnapshotBounds simulationSnapshotBounds4 = simulationSnapshotBounds3;
            boolean flag9 = false;
            StoredTerrain.Companion companion = StoredTerrain.yl;
            long[] longValArr = longArrayList.toLongArray();
            Intrinsics.checkNotNullExpressionValue(longValArr, "");
            map4 = companion.compute(filePath2, longValArr, longVal, simulationSnapshotBounds3.getIntExt(), simulationSnapshotBounds3.getIntAlt()).computeMap(simpleMoveOptions.getAlt());
            simulationSnapshotBounds2 = simulationSnapshotBounds4;
            if (map4 != null) {
               break label149;
            }
         }

         map4 = ImmutableSnapshotSection.vs.computeMap(map2);
      }

      Stance stance3 = stance;
      if (stance == null) {
         boolean flag10 = false;
         String str14 = "dump has no start";
         String str15 = str14;
         throw new IllegalStateException(str15.toString());
      }

      Stance stance4 = stance2;
      if (stance2 == null) {
         boolean flag11 = false;
         String str16 = "dump has no goal";
         String str17 = str16;
         throw new IllegalStateException(str17.toString());
      }

      MovementSimulationState movementSimulationState4 = movementSimulationState;
      if (movementSimulationState == null) {
         boolean flag12 = false;
         String str18 = "dump has no entry state";
         String str19 = str18;
         throw new IllegalStateException(str19.toString());
      }

      PlayerPhysicsProfile playerPhysicsProfile2 = playerPhysicsProfile;
      if (playerPhysicsProfile == null) {
         boolean flag13 = false;
         String str20 = "dump has no physics profile";
         String str21 = str20;
         throw new IllegalStateException(str21.toString());
      }

      SimpleMoveOptions simpleMoveOptions2 = flag2
         ? simpleMoveOptions
         : SimpleMoveOptions.compute(
            simpleMoveOptions,
            false,
            false,
            0,
            0,
            false,
            false,
            false,
            false,
            0,
            0,
            false,
            false,
            false,
            0,
            false,
            false,
            motionConstraints.getAlt(),
            null,
            false,
            0,
            0.0,
            0.0,
            4128767,
            null
         );
      MotionConstraints motionConstraints2 = motionConstraints;
      String str22 = str;
      PlanDump.ExecutionTrace executionTrace;
      if (list4 != null) {
         List list10 = list4;
         String str23 = str;
         MotionConstraints motionConstraints3 = motionConstraints;
         SimpleMoveOptions simpleMoveOptions3 = simpleMoveOptions2;
         PlayerPhysicsProfile playerPhysicsProfile3 = playerPhysicsProfile;
         MovementSimulationState movementSimulationState5 = movementSimulationState;
         Stance stance5 = stance2;
         Stance stance6 = stance;
         Map map5 = map4;
         SimulationSnapshotBounds simulationSnapshotBounds5 = simulationSnapshotBounds2;
         boolean flag14 = false;
         int num = Integer.parseInt((String)list10.get(1));
         boolean flag15 = Boolean.parseBoolean((String)list10.get(2));
         if (movementSimulationState2 == null) {
            boolean flag16 = false;
            String str24 = "an executed trace needs its start state";
            String str25 = str24;
            throw new IllegalStateException(str25.toString());
         }

         List list11 = list6;
         List list12 = list5;
         Object obj2 = null;
         byte byteVal = 64;
         Object obj3 = null;
         MovementSimulationState movementSimulationState6 = movementSimulationState3;
         List list13 = list12;
         List list14 = list11;
         MovementSimulationState movementSimulationState7 = movementSimulationState2;
         boolean flag17 = flag15;
         int num2 = num;
         PlanDump.ExecutionTrace executionTrace2 = new PlanDump.ExecutionTrace(
            num2, flag17, movementSimulationState7, list14, list13, movementSimulationState6, (List)obj3, byteVal, (DefaultConstructorMarker)obj2
         );
         simulationSnapshotBounds2 = simulationSnapshotBounds5;
         map4 = map5;
         stance3 = stance6;
         stance4 = stance5;
         movementSimulationState4 = movementSimulationState5;
         playerPhysicsProfile2 = playerPhysicsProfile3;
         simpleMoveOptions2 = simpleMoveOptions3;
         motionConstraints2 = motionConstraints3;
         str22 = str23;
         executionTrace = executionTrace2;
      } else {
         executionTrace = null;
      }

      long[] longValArr2 = longArrayList2.toLongArray();
      Intrinsics.checkNotNullExpressionValue(longValArr2, "");
      long[] longValArr3 = longValArr2;
      PlanDump.ExecutionTrace executionTrace3 = executionTrace;
      String str26 = str22;
      MotionConstraints motionConstraints4 = motionConstraints2;
      SimpleMoveOptions simpleMoveOptions4 = simpleMoveOptions2;
      PlayerPhysicsProfile playerPhysicsProfile4 = playerPhysicsProfile2;
      MovementSimulationState movementSimulationState8 = movementSimulationState4;
      Stance stance7 = stance4;
      Stance stance8 = stance3;
      Map map6 = map4;
      SimulationSnapshotBounds simulationSnapshotBounds6 = simulationSnapshotBounds2;
      return new PlanDump.Loaded(simulationSnapshotBounds6, map6, stance8, stance7, movementSimulationState8, playerPhysicsProfile4, simpleMoveOptions4, motionConstraints4, str26, executionTrace3, longValArr3);
   }

   public final String formatText(MovementSimulationInput arg) {
      Object[] objArr = new Object[]{"i", arg.getDoubleAlt(), arg.getDoubleNext(), arg.checkCore(), arg.checkMain(), arg.checkSub(), arg.checkAlt(), null, null};
      Rotation rot = arg.get();
      objArr[7] = rot != null ? rot.getDoubleNext() : "-";
      rot = arg.get();
      objArr[8] = rot != null ? rot.getDouble() : "-";
      Collection coll = CollectionsKt.listOf(objArr);
      BlockUse blockUse = arg.getExtra();
      List list4;
      if (blockUse != null) {
         BlockUse blockUse2 = blockUse;
         Collection coll2 = coll;
         boolean flag2 = false;
         Object[] objArr2 = new Object[]{
            blockUse2.getBlockPos().getX(),
            blockUse2.getBlockPos().getY(),
            blockUse2.getBlockPos().getZ(),
            blockUse2.getDirectionAlt().name(),
            blockUse2.getVec3d().x,
            blockUse2.getVec3d().y,
            blockUse2.getVec3d().z,
            blockUse2.checkAlt()
         };
         list4 = CollectionsKt.listOf(objArr2);
         coll = coll2;
      } else {
         list4 = null;
      }

      if (list4 == null) {
         list4 = CollectionsKt.emptyList();
      }

      return CollectionsKt.joinToString(CollectionsKt.plus(coll, list4), " ", "", "", -1, "...", null);
   }

   public final MovementSimulationInput compute(List<String> list) {
      return new MovementSimulationInput(
         Double.parseDouble((String)list.get(1)),
         Double.parseDouble((String)list.get(2)),
         Boolean.parseBoolean((String)list.get(3)),
         Boolean.parseBoolean((String)list.get(4)),
         Boolean.parseBoolean((String)list.get(5)),
         Boolean.parseBoolean((String)list.get(6)),
         Intrinsics.areEqual(list.get(7), "-") ? null : new Rotation(Double.parseDouble((String)list.get(7)), Double.parseDouble((String)list.get(8))),
         list.size() <= 9
            ? null
            : new BlockUse(
               new BlockPos(Integer.parseInt((String)list.get(9)), Integer.parseInt((String)list.get(10)), Integer.parseInt((String)list.get(11))),
               Direction.valueOf((String)list.get(12)),
               new Vec3d(Double.parseDouble((String)list.get(13)), Double.parseDouble((String)list.get(14)), Double.parseDouble((String)list.get(15))),
               Boolean.parseBoolean((String)list.get(16))
            ),
         null,
         256,
         null
      );
   }

   public final String formatText(PlayerPhysicsProfile arg) {
      Object[] objArr = new Object[]{
         "profile",
         arg.getDouble_10(),
         arg.getDouble_13(),
         arg.getDouble_17(),
         arg.getDoubleExtra(),
         arg.getDouble_16(),
         arg.getDouble_14(),
         arg.checkAux(),
         arg.getDoubleCore(),
         arg.getDouble_21(),
         arg.getDoubleNext(),
         arg.checkAlt(),
         arg.checkExtra(),
         arg.check(),
         arg.getFloat(),
         null
      };
      MouseLook mouseLook = arg.getAlt();
      objArr[15] = mouseLook != null ? mouseLook.getDoubleAlt() : "-";
      return CollectionsKt.joinToString(CollectionsKt.listOf(objArr), " ", "", "", -1, "...", null);
   }

   public final PlayerPhysicsProfile computeNext(List<String> list) {
      double dVal;
      boolean flag2;
      boolean flag3;
      boolean flag4;
      float fVal;
      MouseLook mouseLook;
      double dVal2;
      double dVal3;
      double dVal4;
      double dVal5;
      double dVal6;
      double dVal7;
      boolean flag5;
      double dVal8;
      double dVal9;
      double dVal10;
      byte byteVal;
      double dVal11;
      double dVal12;
      double dVal13;
      double dVal14;
      label36: {
         dVal2 = Double.parseDouble((String)list.get(1));
         dVal3 = Double.parseDouble((String)list.get(2));
         dVal4 = Double.parseDouble((String)list.get(3));
         dVal5 = Double.parseDouble((String)list.get(4));
         dVal6 = Double.parseDouble((String)list.get(5));
         dVal7 = Double.parseDouble((String)list.get(6));
         flag5 = Boolean.parseBoolean((String)list.get(7));
         dVal8 = Double.parseDouble((String)list.get(8));
         dVal9 = Double.parseDouble((String)list.get(9));
         dVal10 = 0.0;
         byteVal = 0;
         dVal11 = 0.0;
         dVal12 = 0.0;
         dVal13 = 0.0;
         dVal14 = 0.0;
         String str = (String)CollectionsKt.getOrNull(list, 10);
         dVal = str != null ? Double.parseDouble(str) : 0.0;
         String str2 = (String)CollectionsKt.getOrNull(list, 11);
         flag2 = str2 != null ? Boolean.parseBoolean(str2) : false;
         String str3 = (String)CollectionsKt.getOrNull(list, 12);
         flag3 = str3 != null ? Boolean.parseBoolean(str3) : true;
         String str4 = (String)CollectionsKt.getOrNull(list, 13);
         flag4 = str4 != null ? Boolean.parseBoolean(str4) : true;
         String str5 = (String)CollectionsKt.getOrNull(list, 14);
         fVal = str5 != null ? Float.parseFloat(str5) : 0.2F;
         String str6 = (String)CollectionsKt.getOrNull(list, 15);
         if (str6 != null) {
            Double dObj = StringsKt.toDoubleOrNull(str6);
            if (dObj != null) {
               double dVal15 = dObj.doubleValue();
               float fVal2 = fVal;
               boolean flag6 = flag4;
               boolean flag7 = flag3;
               boolean flag8 = flag2;
               double dVal16 = dVal;
               double dVal17 = 0.0;
               double dVal18 = 0.0;
               double dVal19 = 0.0;
               double dVal20 = 0.0;
               byte byteVal2 = 0;
               double dVal21 = 0.0;
               double dVal22 = dVal9;
               double dVal23 = dVal8;
               boolean flag9 = flag5;
               double dVal24 = dVal7;
               double dVal25 = dVal6;
               double dVal26 = dVal5;
               double dVal27 = dVal4;
               double dVal28 = dVal3;
               double dVal29 = dVal2;
               boolean flag10 = false;
               MouseLook mouseLook2 = new MouseLook(dVal15, false, false, 6, null);
               dVal2 = dVal29;
               dVal3 = dVal28;
               dVal4 = dVal27;
               dVal5 = dVal26;
               dVal6 = dVal25;
               dVal7 = dVal24;
               flag5 = flag9;
               dVal8 = dVal23;
               dVal9 = dVal22;
               dVal10 = dVal21;
               byteVal = byteVal2;
               dVal11 = dVal20;
               dVal12 = dVal19;
               dVal13 = dVal18;
               dVal14 = dVal17;
               dVal = dVal16;
               flag2 = flag8;
               flag3 = flag7;
               flag4 = flag6;
               fVal = fVal2;
               mouseLook = mouseLook2;
               break label36;
            }
         }

         mouseLook = null;
      }

      Object obj = null;
      int num = 6323712;
      double dVal30 = 0.0;
      double dVal31 = 0.0;
      MouseLook mouseLook3 = mouseLook;
      float fVal3 = fVal;
      boolean flag11 = flag4;
      boolean flag12 = flag3;
      boolean flag13 = flag2;
      double dVal32 = dVal;
      double dVal33 = dVal14;
      double dVal34 = dVal13;
      double dVal35 = dVal12;
      double dVal36 = dVal11;
      byte byteVal3 = byteVal;
      double dVal37 = dVal10;
      double dVal38 = dVal9;
      double dVal39 = dVal8;
      boolean flag14 = flag5;
      double dVal40 = dVal7;
      double dVal41 = dVal6;
      double dVal42 = dVal5;
      double dVal43 = dVal4;
      double dVal44 = dVal3;
      double dVal45 = dVal2;
      return new PlayerPhysicsProfile(
         dVal45,
         dVal44,
         dVal43,
         dVal42,
         dVal41,
         dVal40,
         flag14,
         dVal39,
         dVal38,
         dVal37,
         byteVal3,
         dVal36,
         dVal35,
         dVal34,
         dVal33,
         dVal32,
         flag13,
         flag12,
         flag11,
         fVal3,
         mouseLook3,
         dVal31,
         dVal30,
         num,
         (DefaultConstructorMarker)obj
      );
   }

   public final String formatText(SimpleMoveOptions arg) {
      Object[] objArr = new Object[]{
         "options",
         arg.check_20(),
         arg.checkExtra(),
         arg.getIntAux(),
         arg.checkMain(),
         arg.getIntNext(),
         arg.getIntCore(),
         arg.checkExt(),
         arg.check_16(),
         arg.check_22(),
         arg.getIntAlt(),
         arg.getIntExt(),
         arg.check_18(),
         arg.checkNext(),
         arg.check(),
         arg.getMain().getIntAlt(),
         arg.getMain().getDoubleAlt(),
         arg.getMain().getDouble(),
         Intrinsics.areEqual(arg.getAlt(), HazardRules.vl.getAlt()),
         arg.checkEx(),
         arg.checkAux(),
         arg.checkCore(),
         arg.getAlt().checkAlt(),
         arg.getAlt().checkAux(),
         arg.getAlt().checkCore(),
         arg.getInt_10(),
         arg.getAlt().checkSub()
      };
      return CollectionsKt.joinToString(CollectionsKt.listOf(objArr), " ", "", "", -1, "...", null);
   }

   public final SimpleMoveOptions computeSub(List<String> list) {
      boolean flag2 = Boolean.parseBoolean((String)list.get(1));
      boolean flag3 = Boolean.parseBoolean((String)list.get(2));
      int num = Integer.parseInt((String)list.get(3));
      boolean flag4 = Boolean.parseBoolean((String)list.get(4));
      int num2 = Integer.parseInt((String)list.get(5));
      int num3 = Integer.parseInt((String)list.get(6));
      boolean flag5 = Boolean.parseBoolean((String)list.get(7));
      String str = (String)CollectionsKt.getOrNull(list, 8);
      boolean flag6 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list, 9);
      boolean flag7 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list, 10);
      int num4 = str != null ? Integer.parseInt(str) : 8;
      str = (String)CollectionsKt.getOrNull(list, 11);
      int num5 = str != null ? Integer.parseInt(str) : 2;
      str = (String)CollectionsKt.getOrNull(list, 12);
      boolean flag8 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list, 13);
      boolean flag9 = str != null ? Boolean.parseBoolean(str) : true;
      str = (String)CollectionsKt.getOrNull(list, 14);
      boolean flag10 = str != null ? Boolean.parseBoolean(str) : true;
      str = (String)CollectionsKt.getOrNull(list, 15);
      FallLimits fallLimits;
      if (str != null) {
         String str2 = str;
         boolean flag11 = false;
         Integer numObj = StringsKt.toIntOrNull(str2);
         int num6 = numObj != null ? numObj : FallLimits.REF.compute(Double.parseDouble(str2)).getIntAlt();
         fallLimits = new FallLimits(num6, Double.parseDouble((String)list.get(16)), Double.parseDouble((String)list.get(17)));
      } else {
         fallLimits = new FallLimits(0, 0.0, 0.0, 7, null);
      }

      FallLimits fallLimits2 = fallLimits;
      HazardRules hazardRules;
      if (list.size() > 24) {
         boolean flag12 = Boolean.parseBoolean((String)list.get(22));
         boolean flag13 = Boolean.parseBoolean((String)list.get(23));
         boolean flag14 = Boolean.parseBoolean((String)list.get(24));
         String str3 = (String)CollectionsKt.getOrNull(list, 26);
         hazardRules = new HazardRules(flag12, flag13, flag14, str3 != null ? Boolean.parseBoolean(str3) : false);
      } else {
         str = (String)CollectionsKt.getOrNull(list, 18);
         hazardRules = (str != null ? Boolean.parseBoolean(str) : false) ? HazardRules.vl.getAlt() : HazardRules.vl.get();
      }

      HazardRules hazardRules2 = hazardRules;
      str = (String)CollectionsKt.getOrNull(list, 19);
      boolean flag15 = str != null ? Boolean.parseBoolean(str) : true;
      str = (String)CollectionsKt.getOrNull(list, 20);
      boolean flag16 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list, 21);
      boolean flag17 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list, 25);
      int num7 = str != null ? Integer.parseInt(str) : 60;
      return new SimpleMoveOptions(
         flag2,
         flag3,
         num,
         num5,
         flag6,
         flag9,
         flag15,
         flag4,
         num2,
         num3,
         flag5,
         flag8,
         flag7,
         num4,
         flag10,
         flag17,
         fallLimits2,
         hazardRules2,
         flag16,
         num7,
         0.0,
         0.0,
         3145728,
         null
      );
   }

   public final String formatText(MotionConstraints arg) {
      Object[] objArr = new Object[19];
      objArr[0] = "search";
      objArr[1] = arg.getIntNext();
      objArr[2] = arg.getDoubleExtra();
      objArr[3] = arg.getDoubleCore();
      Object[] objArr2 = objArr;
      byte byteVal = 4;
      CharSequence chars = CollectionsKt.joinToString(arg.getList(), ",", "", "", -1, "...", null);
      CharSequence chars2;
      if (chars.length() == 0) {
         byte byteVal2 = 4;
         Object[] objArr3 = objArr;
         boolean flag2 = false;
         String str = "-";
         objArr2 = objArr3;
         byteVal = byteVal2;
         chars2 = str;
      } else {
         chars2 = chars;
      }

      objArr2[byteVal] = chars2;
      objArr[5] = arg.checkAlt();
      objArr[6] = arg.getDoubleAux();
      objArr[7] = arg.getDouble();
      objArr[8] = arg.getAlt().getIntAlt();
      objArr[9] = arg.getAlt().getDoubleAlt();
      objArr[10] = arg.getAlt().getDouble();
      objArr[11] = arg.checkExtra();
      objArr[12] = arg.getIntAlt();
      MouseLook mouseLook = arg.getMain();
      objArr[13] = mouseLook != null ? mouseLook.getDoubleAlt() : "-";
      MouseHand.Limits limits = arg.getNext();
      objArr[14] = limits != null ? limits.getDoubleAlt() : "-";
      MouseHand.Limits limits2 = arg.getNext();
      objArr[15] = limits2 != null ? limits2.getDoubleNext() : "-";
      MouseHand.Limits limits3 = arg.getNext();
      objArr[16] = limits3 != null ? limits3.getDoubleSub() : "-";
      objArr[17] = arg.checkMain();
      objArr[18] = arg.checkCore();
      return CollectionsKt.joinToString(CollectionsKt.listOf(objArr), " ", "", "", -1, "...", null);
   }

   public final MotionConstraints computeAlt(List<String> list) {
      int num = Integer.parseInt((String)list.get(1));
      double dVal = Double.parseDouble((String)list.get(2));
      double dVal2 = Double.parseDouble((String)list.get(3));
      byte byteVal = 0;
      Object obj = null;
      List list4;
      if (Intrinsics.areEqual(list.get(4), "-")) {
         list4 = CollectionsKt.emptyList();
      } else {
         CharSequence chars = (CharSequence)list.get(4);
         char[] chArr = new char[]{','};
         Iterable items = StringsKt.split(chars, chArr, false, 0);
         Object obj2 = null;
         byte byteVal2 = 0;
         double dVal3 = dVal2;
         double dVal4 = dVal;
         int num2 = num;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag3 = false;

         for (Object obj3 : items2) {
            String str = (String)obj3;
            ArrayList list6 = list5;
            boolean flag4 = false;
            list6.add(Boolean.parseBoolean(str));
         }

         List list7 = list5;
         num = num2;
         dVal = dVal4;
         dVal2 = dVal3;
         byteVal = byteVal2;
         obj = obj2;
         list4 = list7;
      }

      String str2 = (String)CollectionsKt.getOrNull(list, 5);
      boolean flag5 = str2 != null ? Boolean.parseBoolean(str2) : false;
      String str3 = (String)CollectionsKt.getOrNull(list, 6);
      double dVal5 = str3 != null ? Double.parseDouble(str3) : 1.6;
      FallLimits fallLimits;
      if (list.size() > 10) {
         fallLimits = new FallLimits(Integer.parseInt((String)list.get(8)), Double.parseDouble((String)list.get(9)), Double.parseDouble((String)list.get(10)));
      } else {
         FallLimits.Companion companion = FallLimits.REF;
         String str4 = (String)CollectionsKt.getOrNull(list, 7);
         fallLimits = companion.compute(str4 != null ? Double.parseDouble(str4) : 3.0);
      }

      double dVal6 = 0.0;
      String str5 = (String)CollectionsKt.getOrNull(list, 11);
      boolean flag6;
      if (str5 != null) {
         boolean flag7;
         double dVal7;
         FallLimits fallLimits2;
         double dVal8;
         int num3;
         double dVal9;
         double dVal10;
         byte byteVal3;
         Object obj4;
         List list8;
         boolean flag8 = false;
         label78: {
            String str6 = str5;
            dVal8 = 0.0;
            fallLimits2 = fallLimits;
            dVal7 = dVal5;
            flag7 = flag5;
            list8 = list4;
            obj4 = obj;
            byteVal3 = byteVal;
            dVal10 = dVal2;
            dVal9 = dVal;
            num3 = num;
            boolean flag9 = false;
            if (!Intrinsics.areEqual(str6, "true")) {
               Double dObj = StringsKt.toDoubleOrNull(str6);
               if (!((dObj != null ? dObj : 0.0) > 0.0)) {
                  flag8 = false;
                  break label78;
               }
            }

            flag8 = true;
         }

         boolean flag10 = flag8;
         num = num3;
         dVal = dVal9;
         dVal2 = dVal10;
         byteVal = byteVal3;
         obj = obj4;
         list4 = list8;
         flag5 = flag7;
         dVal5 = dVal7;
         fallLimits = fallLimits2;
         dVal6 = dVal8;
         flag6 = flag10;
      } else {
         flag6 = false;
      }

      int num4;
      MouseLook mouseLook;
      label71: {
         String str7 = (String)CollectionsKt.getOrNull(list, 12);
         num4 = str7 != null ? Integer.parseInt(str7) : 60;
         String str8 = (String)CollectionsKt.getOrNull(list, 13);
         if (str8 != null) {
            Double dObj2 = StringsKt.toDoubleOrNull(str8);
            if (dObj2 != null) {
               double dVal11 = dObj2.doubleValue();
               int num5 = num4;
               boolean flag11 = flag6;
               double dVal12 = dVal6;
               FallLimits fallLimits3 = fallLimits;
               double dVal13 = dVal5;
               boolean flag12 = flag5;
               List list9 = list4;
               Object obj5 = obj;
               byte byteVal4 = byteVal;
               double dVal14 = dVal2;
               double dVal15 = dVal;
               int num6 = num;
               boolean flag13 = false;
               MouseLook mouseLook2 = new MouseLook(dVal11, false, false, 6, null);
               num = num6;
               dVal = dVal15;
               dVal2 = dVal14;
               byteVal = byteVal4;
               obj = obj5;
               list4 = list9;
               flag5 = flag12;
               dVal5 = dVal13;
               fallLimits = fallLimits3;
               dVal6 = dVal12;
               flag6 = flag11;
               num4 = num5;
               mouseLook = mouseLook2;
               break label71;
            }
         }

         mouseLook = null;
      }

      MouseHand.Limits limits;
      label66: {
         String str9 = (String)CollectionsKt.getOrNull(list, 14);
         if (str9 != null) {
            Double dObj3 = StringsKt.toDoubleOrNull(str9);
            if (dObj3 != null) {
               double dVal16 = dObj3.doubleValue();
               MouseLook mouseLook3 = mouseLook;
               int num7 = num4;
               boolean flag14 = flag6;
               double dVal17 = dVal6;
               FallLimits fallLimits4 = fallLimits;
               double dVal18 = dVal5;
               boolean flag15 = flag5;
               List list10 = list4;
               Object obj6 = obj;
               byte byteVal5 = byteVal;
               double dVal19 = dVal2;
               double dVal20 = dVal;
               int num8 = num;
               boolean flag16 = false;
               MouseHand.Limits limits2 = new MouseHand.Limits(dVal16, Double.parseDouble((String)list.get(15)), Double.parseDouble((String)list.get(16)));
               num = num8;
               dVal = dVal20;
               dVal2 = dVal19;
               byteVal = byteVal5;
               obj = obj6;
               list4 = list10;
               flag5 = flag15;
               dVal5 = dVal18;
               fallLimits = fallLimits4;
               dVal6 = dVal17;
               flag6 = flag14;
               num4 = num7;
               mouseLook = mouseLook3;
               limits = limits2;
               break label66;
            }
         }

         limits = null;
      }

      String str10 = (String)CollectionsKt.getOrNull(list, 17);
      boolean flag17 = str10 != null ? Boolean.parseBoolean(str10) : false;
      String str11 = (String)CollectionsKt.getOrNull(list, 18);
      boolean flag18 = str11 != null ? Boolean.parseBoolean(str11) : false;
      Object obj7 = null;
      short shortVal = 536;
      boolean flag19 = flag18;
      boolean flag20 = flag17;
      MouseHand.Limits limits3 = limits;
      MouseLook mouseLook4 = mouseLook;
      int num9 = num4;
      boolean flag21 = flag6;
      double dVal21 = dVal6;
      FallLimits fallLimits5 = fallLimits;
      double dVal22 = dVal5;
      boolean flag22 = flag5;
      List list11 = list4;
      Object obj8 = obj;
      byte byteVal6 = byteVal;
      double dVal23 = dVal2;
      double dVal24 = dVal;
      int num10 = num;
      return new MotionConstraints(
         num10,
         dVal24,
         dVal23,
         byteVal6,
         (List)obj8,
         list11,
         flag22,
         dVal22,
         fallLimits5,
         dVal21,
         flag21,
         num9,
         mouseLook4,
         limits3,
         flag20,
         flag19,
         shortVal,
         (DefaultConstructorMarker)obj7
      );
   }

   public final String formatText(MovementSimulationState arg, String string) {
      Object[] objArr;
      String str;
      Object[] objArr2;
      byte byteVal;
      label11: {
         objArr = new Object[29];
         objArr[0] = string;
         objArr[1] = arg.getVec3d().x;
         objArr[2] = arg.getVec3d().y;
         objArr[3] = arg.getVec3d().z;
         objArr[4] = arg.getVec3dNext().x;
         objArr[5] = arg.getVec3dNext().y;
         objArr[6] = arg.getVec3dNext().z;
         objArr[7] = arg.getNext().getDoubleNext();
         objArr[8] = arg.getNext().getDouble();
         objArr[9] = arg.checkNext();
         objArr[10] = arg.checkCore();
         objArr[11] = arg.check();
         objArr[12] = arg.checkExt();
         objArr[13] = arg.getIntAlt();
         objArr[14] = arg.check_13();
         objArr[15] = arg.check_15();
         objArr[16] = arg.check_10();
         objArr[17] = arg.getBlockPosNext().getX();
         objArr[18] = arg.getBlockPosNext().getY();
         objArr[19] = arg.getBlockPosNext().getZ();
         objArr2 = objArr;
         byteVal = 20;
         BlockPos blockPos = arg.getBlockPosAlt();
         if (blockPos != null) {
            BlockPos blockPos2 = blockPos;
            byte byteVal2 = 20;
            Object[] objArr3 = objArr;
            boolean flag2 = false;
            String str2 = blockPos2.getX() + " " + blockPos2.getY() + " " + blockPos2.getZ();
            objArr2 = objArr3;
            byteVal = byteVal2;
            str = str2;
            if (str2 != null) {
               break label11;
            }
         }

         str = "none";
      }

      objArr2[byteVal] = str;
      objArr[21] = arg.checkExtra();
      objArr[22] = arg.getDoubleAlt();
      objArr[23] = arg.check_14();
      objArr[24] = arg.check_16();
      objArr[25] = arg.check_12();
      objArr[26] = arg.getIntNext();
      objArr[27] = arg.getMain().getDoubleNext();
      objArr[28] = arg.getMain().getDouble();
      return CollectionsKt.joinToString(CollectionsKt.listOf(objArr), " ", "", "", -1, "...", null);
   }

   public static String formatText(PlanDump arg, MovementSimulationState arg2, String string, int i, Object object) {
      if ((i & 1) != 0) {
         string = "state";
      }

      return arg.formatText(arg2, string);
   }

   public final MovementSimulationState compute(List<String> list, PlayerPhysicsProfile arg) {
      Vec3d vec = new Vec3d(Double.parseDouble((String)list.get(1)), Double.parseDouble((String)list.get(2)), Double.parseDouble((String)list.get(3)));
      List list4 = CollectionsKt.drop(list, Intrinsics.areEqual(list.get(20), "none") ? 21 : 23);
      MovementSimulationState movementSimulationState = MovementSimulationState.Companion.compute(
         MovementSimulationState.REF,
         arg,
         vec,
         new Rotation(Double.parseDouble((String)list.get(7)), Double.parseDouble((String)list.get(8))),
         new Vec3d(Double.parseDouble((String)list.get(4)), Double.parseDouble((String)list.get(5)), Double.parseDouble((String)list.get(6))),
         Boolean.parseBoolean((String)list.get(9)),
         false,
         false,
         96,
         null
      );
      boolean flag2 = Boolean.parseBoolean((String)list.get(10));
      boolean flag3 = Boolean.parseBoolean((String)list.get(11));
      boolean flag4 = Boolean.parseBoolean((String)list.get(12));
      int num = Integer.parseInt((String)list.get(13));
      boolean flag5 = Boolean.parseBoolean((String)list.get(14));
      boolean flag6 = Boolean.parseBoolean((String)list.get(15));
      boolean flag7 = Boolean.parseBoolean((String)list.get(16));
      BlockPos blockPos = new BlockPos(Integer.parseInt((String)list.get(17)), Integer.parseInt((String)list.get(18)), Integer.parseInt((String)list.get(19)));
      BlockPos blockPos2 = Intrinsics.areEqual(list.get(20), "none")
         ? null
         : new BlockPos(Integer.parseInt((String)list.get(20)), Integer.parseInt((String)list.get(21)), Integer.parseInt((String)list.get(22)));
      String str = (String)CollectionsKt.getOrNull(list4, 0);
      boolean flag8 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list4, 1);
      double dVal = str != null ? Double.parseDouble(str) : 0.0;
      str = (String)CollectionsKt.getOrNull(list4, 2);
      boolean flag9 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list4, 3);
      boolean flag10 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list4, 4);
      boolean flag11 = str != null ? Boolean.parseBoolean(str) : false;
      str = (String)CollectionsKt.getOrNull(list4, 5);
      int num2 = str != null ? Integer.parseInt(str) : 300;
      String str2 = (String)CollectionsKt.getOrNull(list4, 6);
      double dVal2 = str2 != null ? Double.parseDouble(str2) : 0.0;
      String str3 = (String)CollectionsKt.getOrNull(list4, 7);
      Rotation rot = new Rotation(dVal2, str3 != null ? Double.parseDouble(str3) : 0.0);
      return MovementSimulationState.compute(
         movementSimulationState,
         null,
         null,
         null,
         null,
         false,
         flag2,
         flag3,
         flag4,
         num,
         blockPos,
         flag5,
         flag6,
         flag7,
         blockPos2,
         0,
         false,
         flag8,
         dVal,
         flag9,
         flag10,
         flag11,
         num2,
         rot,
         49183,
         null
      );
   }

   public final SnapshotBlockPhysics computeMain(List<String> list) {
      int num = Integer.parseInt((String)list.get(15));
      VoxelShape voxelShape = VoxelShapes.empty();
      Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      VoxelShape voxelShape2 = voxelShape;

      for (int num2 = 0; num2 < num; num2++) {
         int num3 = 16 + num2 * 6;
         voxelShape = VoxelShapes.union(
            voxelShape2,
            VoxelShapes.cuboid(
               new Box(
                  Double.parseDouble((String)list.get(num3)),
                  Double.parseDouble((String)list.get(num3 + 1)),
                  Double.parseDouble((String)list.get(num3 + 2)),
                  Double.parseDouble((String)list.get(num3 + 3)),
                  Double.parseDouble((String)list.get(num3 + 4)),
                  Double.parseDouble((String)list.get(num3 + 5))
               )
            )
         );
         Intrinsics.checkNotNullExpressionValue(voxelShape, "");
         voxelShape2 = voxelShape;
      }

      WaterPhysics waterPhysics = null;
      Boolean flagObj = null;
      int num4 = 16 + num * 6;

      while (num4 < list.size()) {
         String str = (String)list.get(num4);
         if (Intrinsics.areEqual(str, "water")) {
            waterPhysics = new WaterPhysics(
               Float.parseFloat((String)list.get(num4 + 1)),
               new Vec3d(
                  Double.parseDouble((String)list.get(num4 + 2)),
                  Double.parseDouble((String)list.get(num4 + 3)),
                  Double.parseDouble((String)list.get(num4 + 4))
               ),
               null,
               4,
               null
            );
            num4 += 5;
         } else if (Intrinsics.areEqual(str, "exceeds")) {
            flagObj = Boolean.parseBoolean((String)list.get(num4 + 1));
            num4 += 2;
         } else {
            num4++;
         }
      }

      Medium medium = Medium.valueOf((String)list.get(10));
      Object obj = list.get(11);
      String str2 = (String)obj;
      boolean flag2 = false;
      String str3 = (String)(!Intrinsics.areEqual(str2, "-") ? obj : null);
      UnsupportedPhysicsKind unsupportedPhysicsKind;
      if (str3 != null) {
         str2 = str3;
         flag2 = false;
         unsupportedPhysicsKind = UnsupportedPhysicsKind.valueOf(str2);
      } else {
         unsupportedPhysicsKind = null;
      }

      UnsupportedPhysicsKind unsupportedPhysicsKind2 = unsupportedPhysicsKind;
      voxelShape = voxelShape2;
      double dVal = Double.parseDouble((String)list.get(1));
      double dVal2 = Double.parseDouble((String)list.get(2));
      double dVal3 = Double.parseDouble((String)list.get(3));
      UnsupportedPhysics unsupportedPhysics;
      if (unsupportedPhysicsKind2 != null) {
         UnsupportedPhysicsKind unsupportedPhysicsKind3 = unsupportedPhysicsKind2;
         double dVal4 = dVal3;
         double dVal5 = dVal2;
         double dVal6 = dVal;
         VoxelShape voxelShape3 = voxelShape2;
         boolean flag3 = false;
         Object obj2 = list.get(12);
         String str4 = (String)obj2;
         UnsupportedPhysicsKind unsupportedPhysicsKind4 = unsupportedPhysicsKind3;
         boolean flag4 = false;
         boolean flag5 = !Intrinsics.areEqual(str4, "-");
         String str5 = (String)(flag5 ? obj2 : null);
         UnsupportedPhysicsKind unsupportedPhysicsKind5 = unsupportedPhysicsKind4;
         UnsupportedPhysics unsupportedPhysics2 = new UnsupportedPhysics(unsupportedPhysicsKind5, str5);
         voxelShape = voxelShape3;
         dVal = dVal6;
         dVal2 = dVal5;
         dVal3 = dVal4;
         unsupportedPhysics = unsupportedPhysics2;
      } else {
         unsupportedPhysics = null;
      }

      boolean flag6 = Boolean.parseBoolean((String)list.get(5));
      boolean flag7 = Boolean.parseBoolean((String)list.get(6));
      Double dObj = Double.parseDouble((String)list.get(7));
      double dVal7 = dObj.doubleValue();
      boolean flag8 = flag7;
      boolean flag9 = flag6;
      UnsupportedPhysics unsupportedPhysics3 = unsupportedPhysics;
      double dVal8 = dVal3;
      double dVal9 = dVal2;
      double dVal10 = dVal;
      VoxelShape voxelShape4 = voxelShape;
      flag2 = false;
      boolean flag10 = dVal7 >= 0.0;
      Double dObj2 = flag10 ? dObj : null;
      double dVal11 = Double.parseDouble((String)list.get(8));
      boolean flag11 = Boolean.parseBoolean((String)list.get(9));
      Object obj3 = null;
      short shortVal = 448;
      double dVal12 = 0.0;
      boolean flag12 = false;
      byte byteVal = 0;
      Medium medium2 = medium;
      boolean flag13 = flag11;
      double dVal13 = dVal11;
      Double dObj3 = dObj2;
      boolean flag14 = flag8;
      boolean flag15 = flag9;
      CoarseVoxel coarseVoxel = new CoarseVoxel(flag15, flag14, dObj3, dVal13, flag13, medium2, byteVal, flag12, dVal12, shortVal, (DefaultConstructorMarker)obj3);
      flag7 = Boolean.parseBoolean((String)list.get(4));
      double dVal14 = Double.parseDouble((String)list.get(13));
      boolean flag16 = Boolean.parseBoolean((String)list.get(14));
      Object obj4 = null;
      char ch = 'ﰀ';
      Object obj5 = null;
      Object obj6 = null;
      boolean flag17 = false;
      boolean flag18 = false;
      Object obj7 = null;
      boolean flag19 = false;
      WaterPhysics waterPhysics2 = waterPhysics;
      boolean flag20 = flag16;
      double dVal15 = dVal14;
      boolean flag21 = flag7;
      CoarseVoxel coarseVoxel2 = coarseVoxel;
      UnsupportedPhysics unsupportedPhysics4 = unsupportedPhysics3;
      double dVal16 = dVal8;
      double dVal17 = dVal9;
      double dVal18 = dVal10;
      VoxelShape voxelShape5 = voxelShape4;
      SnapshotBlockPhysics snapshotBlockPhysics = new SnapshotBlockPhysics(
         voxelShape5,
         dVal18,
         dVal17,
         dVal16,
         unsupportedPhysics4,
         coarseVoxel2,
         flag21,
         dVal15,
         flag20,
         waterPhysics2,
         flag19,
         (FallRule)obj7,
         flag18,
         flag17,
         (VoxelShape)obj6,
         (DoorToggle)obj5,
         ch,
         (DefaultConstructorMarker)obj4
      );
      boolean flag22 = false;
      if (flagObj != null) {
         flag2 = flagObj;
         boolean flag23 = false;
         SnapshotBlockPhysics snapshotBlockPhysics2 = SnapshotBlockPhysics.compute(
            snapshotBlockPhysics, null, 0.0, 0.0, 0.0, null, null, false, 0.0, false, null, false, null, false, flag2, null, null, 57343, null
         );
         if (snapshotBlockPhysics2 != null) {
            return snapshotBlockPhysics2;
         }
      }

      return snapshotBlockPhysics;
   }

   public static final Writer computeWriter(BufferedWriter bufferedWriter, String string) {
      try {
         return bufferedWriter.append(string).append('\n');
      } catch (java.io.IOException ioe) {
         throw new UncheckedIOException(ioe);
      }
   }

   public static final boolean matchesAlt(String string) {
      Intrinsics.checkNotNullParameter(string, "");
      return !StringsKt.isBlank(string);
   }

   public static final PlanDump.Loaded computeAlt(Path path, Sequence sequence) {
      Intrinsics.checkNotNullParameter(sequence, "");
      return REF.compute(path, SequencesKt.filter(sequence, PlanDump::matchesAlt));
   }

   public static final class ExecutionTrace {
      @NotNull
      public static final PlanDump.ExecutionTrace.Companion REF = new PlanDump.ExecutionTrace.Companion();
      public final int count;
      public final boolean flag;
      @NotNull
      public final MovementSimulationState ref;
      @NotNull
      public final List<MovementSimulationInput> list;
      @NotNull
      public final List<Pair<Integer, MovementSimulationState>> listAlt;
      @Nullable
      public final MovementSimulationState refAlt;
      @NotNull
      public final List<Pair<Integer, MovementSimulationState>> listNext;

      public ExecutionTrace(
         int i,
         boolean bl,
         @NotNull MovementSimulationState arg,
         @NotNull List<MovementSimulationInput> list,
         @NotNull List<Pair<Integer, MovementSimulationState>> list2,
         @Nullable MovementSimulationState arg2,
         @NotNull List<Pair<Integer, MovementSimulationState>> list3
      ) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(list2, "");
         Intrinsics.checkNotNullParameter(list3, "");
         this.count = i;
         this.flag = bl;
         this.ref = arg;
         this.list = list;
         this.listAlt = list2;
         this.refAlt = arg2;
         this.listNext = list3;
      }

      public ExecutionTrace(
         int i,
         boolean bl,
         MovementSimulationState arg,
         List list,
         List list2,
         MovementSimulationState arg2,
         List list3,
         int j,
         DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(i, bl, arg, list, list2, arg2, ((j & 64) != 0 ? CollectionsKt.emptyList() : list3));
      }

      public final int getInt() {
         return this.count;
      }

      public final boolean check() {
         return this.flag;
      }

      @NotNull
      public final MovementSimulationState get() {
         return this.ref;
      }

      @NotNull
      public final List<MovementSimulationInput> getListAlt() {
         return this.list;
      }

      @NotNull
      public final List<Pair<Integer, MovementSimulationState>> getList() {
         return this.listAlt;
      }

      @Nullable
      public final MovementSimulationState getAlt() {
         return this.refAlt;
      }

      @NotNull
      public final List<Pair<Integer, MovementSimulationState>> getListNext() {
         return this.listNext;
      }

      public static final class Companion {
         public Companion() {
         }

         @NotNull
         public final PlanDump.ExecutionTrace compute(
            @NotNull TrajectoryPlan2 arg, int i, boolean bl, @Nullable MovementSimulationState arg2, @NotNull List<Pair<Integer, MovementSimulationState>> list
         ) {
            Intrinsics.checkNotNullParameter(arg, "");
            Intrinsics.checkNotNullParameter(list, "");
            List list4 = arg.getListMain();
            int num = Math.min(list4.size() - 1, i + 1);
            MovementSimulationState movementSimulationState = arg.getNext();
            Iterable items = list4.subList(0, Math.min(list4.size(), i + 1));
            MovementSimulationState movementSimulationState2 = movementSimulationState;
            boolean flag2 = bl;
            int num2 = i;
            boolean flag3 = false;
            Iterable items2 = items;
            ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            boolean flag4 = false;

            for (Object obj : items2) {
               SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj;
               ArrayList list6 = list5;
               boolean flag5 = false;
               list6.add(simulatedTrajectoryFrame.get());
            }

            List list7 = list5;
            items = (Iterable)(new IntRange(Math.max(0, i - 3), num));
            list7 = list7;
            movementSimulationState2 = movementSimulationState2;
            flag2 = flag2;
            num2 = num2;
            flag3 = false;
            items2 = items;
            list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            flag4 = false;
            Iterator iter = items2.iterator();

            while (iter.hasNext()) {
               int num3 = ((IntIterator)iter).nextInt();
               int num4 = num3;
               ArrayList list8 = list5;
               boolean flag6 = false;
               list8.add(TuplesKt.to(num4, ((SimulatedTrajectoryFrame)list4.get(num4)).getAlt()));
            }

            List list9 = list5;
            List list10 = list;
            MovementSimulationState movementSimulationState3 = arg2;
            List list11 = list9;
            List list12 = list7;
            MovementSimulationState movementSimulationState4 = movementSimulationState2;
            boolean flag7 = flag2;
            int num5 = num2;
            return new PlanDump.ExecutionTrace(num5, flag7, movementSimulationState4, list12, list11, movementSimulationState3, list10);
         }

         public static PlanDump.ExecutionTrace compute(
            PlanDump.ExecutionTrace.Companion arg, TrajectoryPlan2 arg2, int i, boolean bl, MovementSimulationState arg3, List list, int j, Object object
         ) {
            if ((j & 16) != 0) {
               list = CollectionsKt.emptyList();
            }

            return arg.compute(arg2, i, bl, arg3, list);
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }

   public static final class Loaded {
      @NotNull
      public final SimulationSnapshotBounds ref;
      @NotNull
      public final Map<Long, ImmutableSnapshotSection> map;
      @NotNull
      public final Stance refAlt;
      @NotNull
      public final Stance refNext;
      @NotNull
      public final MovementSimulationState refMain;
      @NotNull
      public final PlayerPhysicsProfile refSub;
      @NotNull
      public final SimpleMoveOptions refExtra;
      @NotNull
      public final MotionConstraints refCore;
      @NotNull
      public final String text;
      @Nullable
      public final PlanDump.ExecutionTrace refAux;
      @NotNull
      public final long[] longValArray;

      public Loaded(
         @NotNull SimulationSnapshotBounds arg,
         @NotNull Map<Long, ImmutableSnapshotSection> map,
         @NotNull Stance arg2,
         @NotNull Stance arg3,
         @NotNull MovementSimulationState arg4,
         @NotNull PlayerPhysicsProfile arg5,
         @NotNull SimpleMoveOptions arg6,
         @NotNull MotionConstraints arg7,
         @NotNull String string,
         @Nullable PlanDump.ExecutionTrace arg8,
         @NotNull long[] ls
      ) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(map, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(arg4, "");
         Intrinsics.checkNotNullParameter(arg5, "");
         Intrinsics.checkNotNullParameter(arg6, "");
         Intrinsics.checkNotNullParameter(arg7, "");
         Intrinsics.checkNotNullParameter(string, "");
         Intrinsics.checkNotNullParameter(ls, "");
         this.ref = arg;
         this.map = map;
         this.refAlt = arg2;
         this.refNext = arg3;
         this.refMain = arg4;
         this.refSub = arg5;
         this.refExtra = arg6;
         this.refCore = arg7;
         this.text = string;
         this.refAux = arg8;
         this.longValArray = ls;
      }

      public Loaded(
         SimulationSnapshotBounds arg,
         Map map,
         Stance arg2,
         Stance arg3,
         MovementSimulationState arg4,
         PlayerPhysicsProfile arg5,
         SimpleMoveOptions arg6,
         MotionConstraints arg7,
         String string,
         PlanDump.ExecutionTrace arg8,
         long[] ls,
         int i,
         DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(arg, map, arg2, arg3, arg4, arg5, arg6, arg7, string, ((i & 512) != 0 ? null : arg8), ((i & 1024) != 0 ? new long[0] : ls));
      }

      @NotNull
      public final SimulationSnapshotBounds get_16() {
         return this.ref;
      }

      @NotNull
      public final Map<Long, ImmutableSnapshotSection> getMapAlt() {
         return this.map;
      }

      @NotNull
      public final Stance getCore() {
         return this.refAlt;
      }

      @NotNull
      public final Stance getAux() {
         return this.refNext;
      }

      @NotNull
      public final MovementSimulationState get_18() {
         return this.refMain;
      }

      @NotNull
      public final PlayerPhysicsProfile getEx() {
         return this.refSub;
      }

      @NotNull
      public final SimpleMoveOptions get_10() {
         return this.refExtra;
      }

      @NotNull
      public final MotionConstraints get_17() {
         return this.refCore;
      }

      @NotNull
      public final String getTextAlt() {
         return this.text;
      }

      @Nullable
      public final PlanDump.ExecutionTrace get() {
         return this.refAux;
      }

      @NotNull
      public final long[] get_14() {
         return this.longValArray;
      }

      @NotNull
      public final SnapshotSimulationEnvironment getMain() {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = new SnapshotSimulationEnvironment(this.ref, this.map, SnapshotBlockPhysics.wo.get());
         SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
         boolean flag2 = false;
         snapshotSimulationEnvironment2.apply(this.longValArray);
         return snapshotSimulationEnvironment;
      }

      @NotNull
      public final SimulationSnapshotBounds get_15() {
         return this.ref;
      }

      @NotNull
      public final Map<Long, ImmutableSnapshotSection> getMap() {
         return this.map;
      }

      @NotNull
      public final Stance getSub() {
         return this.refAlt;
      }

      @NotNull
      public final Stance get_11() {
         return this.refNext;
      }

      @NotNull
      public final MovementSimulationState get_13() {
         return this.refMain;
      }

      @NotNull
      public final PlayerPhysicsProfile get_12() {
         return this.refSub;
      }

      @NotNull
      public final SimpleMoveOptions getExt() {
         return this.refExtra;
      }

      @NotNull
      public final MotionConstraints getNext() {
         return this.refCore;
      }

      @NotNull
      public final String getText() {
         return this.text;
      }

      @Nullable
      public final PlanDump.ExecutionTrace getExtra() {
         return this.refAux;
      }

      @NotNull
      public final long[] getAlt() {
         return this.longValArray;
      }

      @NotNull
      public final PlanDump.Loaded compute(
         @NotNull SimulationSnapshotBounds arg,
         @NotNull Map<Long, ImmutableSnapshotSection> map,
         @NotNull Stance arg2,
         @NotNull Stance arg3,
         @NotNull MovementSimulationState arg4,
         @NotNull PlayerPhysicsProfile arg5,
         @NotNull SimpleMoveOptions arg6,
         @NotNull MotionConstraints arg7,
         @NotNull String string,
         @Nullable PlanDump.ExecutionTrace arg8,
         @NotNull long[] ls
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(map, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(arg4, "");
         Intrinsics.checkNotNullParameter(arg5, "");
         Intrinsics.checkNotNullParameter(arg6, "");
         Intrinsics.checkNotNullParameter(arg7, "");
         Intrinsics.checkNotNullParameter(string, "");
         Intrinsics.checkNotNullParameter(ls, "");
         return new PlanDump.Loaded(arg, map, arg2, arg3, arg4, arg5, arg6, arg7, string, arg8, ls);
      }

      public static PlanDump.Loaded compute(
         PlanDump.Loaded arg,
         SimulationSnapshotBounds arg2,
         Map map,
         Stance arg3,
         Stance arg4,
         MovementSimulationState arg5,
         PlayerPhysicsProfile arg6,
         SimpleMoveOptions arg7,
         MotionConstraints arg8,
         String string,
         PlanDump.ExecutionTrace arg9,
         long[] ls,
         int i,
         Object object
      ) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 2) != 0) {
            map = arg.map;
         }

         if ((i & 4) != 0) {
            arg3 = arg.refAlt;
         }

         if ((i & 8) != 0) {
            arg4 = arg.refNext;
         }

         if ((i & 16) != 0) {
            arg5 = arg.refMain;
         }

         if ((i & 32) != 0) {
            arg6 = arg.refSub;
         }

         if ((i & 64) != 0) {
            arg7 = arg.refExtra;
         }

         if ((i & 128) != 0) {
            arg8 = arg.refCore;
         }

         if ((i & 256) != 0) {
            string = arg.text;
         }

         if ((i & 512) != 0) {
            arg9 = arg.refAux;
         }

         if ((i & 1024) != 0) {
            ls = arg.longValArray;
         }

         return arg.compute(arg2, map, arg3, arg4, arg5, arg6, arg7, arg8, string, arg9, ls);
      }

      @NotNull
      @Override
      public String toString() {
         return "Loaded(bounds="
            + this.ref
            + ", sections="
            + this.map
            + ", start="
            + this.refAlt
            + ", goal="
            + this.refNext
            + ", initialState="
            + this.refMain
            + ", profile="
            + this.refSub
            + ", moveOptions="
            + this.refExtra
            + ", searchConfig="
            + this.refCore
            + ", note="
            + this.text
            + ", execution="
            + this.refAux
            + ", obstacles="
            + Arrays.toString(this.longValArray)
            + ")";
      }

      @Override
      public int hashCode() {
         int snapshotSimulationEnvironment = this.ref.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + this.map.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + this.refAlt.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + this.refNext.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + this.refMain.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + this.refSub.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + this.refExtra.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + this.refCore.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + this.text.hashCode();
         snapshotSimulationEnvironment = snapshotSimulationEnvironment * 31 + (this.refAux == null ? 0 : this.refAux.hashCode());
         return snapshotSimulationEnvironment * 31 + Arrays.hashCode(this.longValArray);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof PlanDump.Loaded snapshotSimulationEnvironment2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, snapshotSimulationEnvironment2.ref)) {
            return false;
         } else if (!Intrinsics.areEqual(this.map, snapshotSimulationEnvironment2.map)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refAlt, snapshotSimulationEnvironment2.refAlt)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refNext, snapshotSimulationEnvironment2.refNext)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refMain, snapshotSimulationEnvironment2.refMain)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refSub, snapshotSimulationEnvironment2.refSub)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refExtra, snapshotSimulationEnvironment2.refExtra)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refCore, snapshotSimulationEnvironment2.refCore)) {
            return false;
         } else if (!Intrinsics.areEqual(this.text, snapshotSimulationEnvironment2.text)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.refAux, snapshotSimulationEnvironment2.refAux) ? false : Intrinsics.areEqual(this.longValArray, snapshotSimulationEnvironment2.longValArray);
         }
      }
   }
}
