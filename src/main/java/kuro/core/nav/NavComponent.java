package kuro.core.nav;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import kuro.core.cache.CacheComponent2;
import kuro.neo.lambda.config.blocks.DefaultPathingConfig;
import kuro.neo.lambda.config.blocks.RotationConfig;
import kuro.neo.pathing.api.PathingService;
import kuro.neo.pathing.search.PublishedPath2;
import kuro.neo.pathing.session.PathingSession;
import kuro.neo.pathing.session.Telemetry;
import kuro.util.rotation.RotationComponent8;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class NavComponent {
   public static final ArgumentType<String> ARGUMENTTYPE = new NavComponent.Part();

   public static void apply(CommandDispatcher<FabricClientCommandSource> commandDispatcher) {
      LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal(
                                                "path"
                                             )
                                             .executes(
                                                commandContext -> {
                                                   BlockPos elem = CacheComponent2.getBlockPos();
                                                   RotationComponent8.apply_10(
                                                      "[Path] "
                                                         + formatText(CacheComponent2.getNext())
                                                         + ", queued="
                                                         + CacheComponent2.getList().size()
                                                         + (elem == null ? "" : ", target=" + formatText(elem))
                                                   );
                                                   String str = CacheComponent2.getText();
                                                   if (str != null && !str.isEmpty()) {
                                                      RotationComponent8.apply_10("[Path] find: " + str);
                                                   }

                                                   return 1;
                                                }
                                             ))
                                          .then(computeArgumentBuilder("goto", NavComponent::computeInt)))
                                       .then(computeArgumentBuilder("add", NavComponent::computeIntAlt)))
                                    .then(ClientCommandManager.literal("start").executes(commandContext -> {
                                       int elem = CacheComponent2.getList().size();
                                       if (elem == 0) {
                                          RotationComponent8.apply_12("[Path] Queue is empty. Add points with /path add x y z.");
                                          return 0;
                                       } else {
                                          CacheComponent2.updateNext();
                                          RotationComponent8.apply_10("[Path] Walking through " + elem + " queued point(s).");
                                          return 1;
                                       }
                                    })))
                                 .then(ClientCommandManager.literal("stop").executes(commandContext -> {
                                    CacheComponent2.applyMain("Stopped by command");
                                    return 1;
                                 })))
                              .then(ClientCommandManager.literal("cancel").executes(commandContext -> {
                                 CacheComponent2.applyMain("Cancelled by command");
                                 return 1;
                              })))
                           .then(ClientCommandManager.literal("clear").executes(commandContext -> {
                              CacheComponent2.updateMain();
                              RotationComponent8.apply_10("[Path] Waypoint queue cleared.");
                              return 1;
                           })))
                        .then(ClientCommandManager.literal("list").executes(commandContext -> {
                           List elem = CacheComponent2.getList();
                           if (elem.isEmpty()) {
                              RotationComponent8.apply_10("[Path] Queue is empty.");
                              return 1;
                           }

                           StringBuilder str = new StringBuilder("[Path] " + elem.size() + " waypoint(s):");

                           for (int num = 0; num < elem.size(); num++) {
                              str.append(' ').append(num + 1).append(')').append(formatText((BlockPos)elem.get(num)));
                           }

                           RotationComponent8.apply_10(str.toString());
                           return 1;
                        })))
                     .then(ClientCommandManager.literal("stats").executes(commandContext -> {
                        update();
                        return 1;
                     })))
                  .then(
                     ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal(
                                                      "config"
                                                   )
                                                   .executes(commandContext -> {
                                                      updateAlt();
                                                      return 1;
                                                   }))
                                                .then(ClientCommandManager.literal("reset").executes(commandContext -> getInt())))
                                             .then(
                                                ((LiteralArgumentBuilder)ClientCommandManager.literal("sprint")
                                                      .executes(commandContext -> computeIntAlt(!CacheComponent2.check_21())))
                                                   .then(
                                                      ClientCommandManager.argument("state", StringArgumentType.word())
                                                         .executes(commandContext -> computeIntAlt(StringArgumentType.getString(commandContext, "state")))
                                                   )
                                             ))
                                          .then(
                                             ((LiteralArgumentBuilder)ClientCommandManager.literal("food")
                                                   .executes(commandContext -> computeIntMain(!CacheComponent2.check_22())))
                                                .then(
                                                   ClientCommandManager.argument("state", StringArgumentType.word())
                                                      .executes(commandContext -> computeInt(StringArgumentType.getString(commandContext, "state")))
                                                )
                                          ))
                                       .then(
                                          ((LiteralArgumentBuilder)ClientCommandManager.literal("threads").executes(commandContext -> {
                                                updateAlt();
                                                return 1;
                                             }))
                                             .then(
                                                ClientCommandManager.argument("count", IntegerArgumentType.integer(1, 64))
                                                   .executes(commandContext -> computeIntAlt(IntegerArgumentType.getInteger(commandContext, "count")))
                                             )
                                       ))
                                    .then(
                                       ((LiteralArgumentBuilder)ClientCommandManager.literal("improverthreads").executes(commandContext -> {
                                             updateAlt();
                                             return 1;
                                          }))
                                          .then(
                                             ClientCommandManager.argument("count", IntegerArgumentType.integer(1, 64))
                                                .executes(commandContext -> computeInt(IntegerArgumentType.getInteger(commandContext, "count")))
                                          )
                                    ))
                                 .then(
                                    ((LiteralArgumentBuilder)ClientCommandManager.literal("cache")
                                          .executes(commandContext -> computeInt(!CacheComponent2.checkAux())))
                                       .then(
                                          ClientCommandManager.argument("state", StringArgumentType.word())
                                             .executes(commandContext -> computeIntMain(StringArgumentType.getString(commandContext, "state")))
                                       )
                                 ))
                              .then(
                                 ClientCommandManager.literal("distance")
                                    .then(
                                       ClientCommandManager.argument("chunks", IntegerArgumentType.integer(1, 64))
                                          .executes(commandContext -> computeIntNext(IntegerArgumentType.getInteger(commandContext, "chunks")))
                                    )
                              ))
                           .then(
                              ((LiteralArgumentBuilder)ClientCommandManager.literal("improver")
                                    .executes(commandContext -> computeIntNext(!CacheComponent2.check_19())))
                                 .then(
                                    ClientCommandManager.argument("state", StringArgumentType.word())
                                       .executes(commandContext -> computeIntNext(StringArgumentType.getString(commandContext, "state")))
                                 )
                           ))
                        .then(
                           ClientCommandManager.argument("turnSpeed", DoubleArgumentType.doubleArg(0.0))
                              .then(
                                 ClientCommandManager.argument("turnAcceleration", DoubleArgumentType.doubleArg(0.0))
                                    .then(
                                       ((RequiredArgumentBuilder)ClientCommandManager.argument("turnNoise", DoubleArgumentType.doubleArg(0.0))
                                             .executes(commandContext -> computeInt(commandContext, "Sync")))
                                          .then(
                                             ClientCommandManager.argument("mode", StringArgumentType.word())
                                                .executes(commandContext -> computeInt(commandContext, StringArgumentType.getString(commandContext, "mode")))
                                          )
                                    )
                              )
                        )
                  ))
               .then(
                  ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal(
                                       "preset"
                                    )
                                    .executes(commandContext -> {
                                       updateAlt();
                                       RotationComponent8.apply_10(
                                          "[Path] Presets: smooth|human (40/80/2.5), fast|steady (70/140/1.0), instant (180/360/0, old behaviour)."
                                       );
                                       return 1;
                                    }))
                                 .then(ClientCommandManager.literal("smooth").executes(commandContext -> computeInt(RotationConfig.Human.REF))))
                              .then(ClientCommandManager.literal("human").executes(commandContext -> computeInt(RotationConfig.Human.REF))))
                           .then(ClientCommandManager.literal("fast").executes(commandContext -> computeInt(RotationConfig.Steady.REF))))
                        .then(ClientCommandManager.literal("steady").executes(commandContext -> computeInt(RotationConfig.Steady.REF))))
                     .then(ClientCommandManager.literal("instant").executes(commandContext -> computeInt(RotationConfig.Instant.REF)))
               ))
            .then(
               ClientCommandManager.literal("find")
                  .then(ClientCommandManager.argument("block", StringArgumentType.greedyString()).executes(NavComponent::computeInt_26))
            ))
         .then(computeArgumentBuilder(null, NavComponent::computeInt));
      commandDispatcher.register(literalArgumentBuilder);
   }

   public static ArgumentBuilder<FabricClientCommandSource, ?> computeArgumentBuilder(String string, NavComponent.Contract arg) {
      ArgumentBuilder argumentBuilder = ClientCommandManager.argument("z", ARGUMENTTYPE).executes(commandContext -> {
         BlockPos elem = computeBlockPos(commandContext);
         return elem == null ? 0 : arg.run(commandContext, elem);
      });
      ArgumentBuilder argumentBuilder2 = ClientCommandManager.argument("y", ARGUMENTTYPE).then(argumentBuilder);
      ArgumentBuilder argumentBuilder3 = ClientCommandManager.argument("x", ARGUMENTTYPE).then(argumentBuilder2);
      return string == null ? argumentBuilder3 : ClientCommandManager.literal(string).then(argumentBuilder3);
   }

   public static BlockPos computeBlockPos(CommandContext<FabricClientCommandSource> commandContext) {
      Vec3d vec = ((FabricClientCommandSource)commandContext.getSource()).getPlayer().getEntityPos();

      try {
         int num = computeInt(StringArgumentType.getString(commandContext, "x"), vec.x);
         int num2 = computeInt(StringArgumentType.getString(commandContext, "y"), vec.y);
         int num3 = computeInt(StringArgumentType.getString(commandContext, "z"), vec.z);
         return new BlockPos(num, num2, num3);
      } catch (NumberFormatException numberFormatException) {
         RotationComponent8.applyAlt("[Path] Bad coordinates. Use integers or relatives like ~ ~1 ~-3.");
         return null;
      }
   }

   public static int computeInt(String string, double d) {
      if (string.equals("~")) {
         return MathHelper.floor(d);
      } else {
         return string.startsWith("~") ? MathHelper.floor(d + Double.parseDouble(string.substring(1))) : MathHelper.floor(Double.parseDouble(string));
      }
   }

   public static int computeInt(CommandContext<FabricClientCommandSource> commandContext, BlockPos blockPos) {
      CacheComponent2.applyNext(blockPos);
      RotationComponent8.apply_10("[Path] Going to " + formatText(blockPos) + ".");
      return 1;
   }

   public static int computeIntAlt(CommandContext<FabricClientCommandSource> commandContext, BlockPos blockPos) {
      CacheComponent2.apply(blockPos);
      RotationComponent8.apply_10("[Path] Queued " + formatText(blockPos) + " (" + CacheComponent2.getList().size() + " total). Use /path start.");
      return 1;
   }

   public static int computeInt_26(CommandContext<FabricClientCommandSource> commandContext) {
      String str = StringArgumentType.getString(commandContext, "block").trim();
      Identifier id = Identifier.tryParse(str);
      if (id == null) {
         RotationComponent8.applyAlt("[Path] Invalid block id: " + str);
         return 0;
      } else {
         Optional opt = Registries.BLOCK.getOptionalValue(id);
         if (opt.isEmpty()) {
            RotationComponent8.applyAlt("[Path] Unknown block: " + id);
            return 0;
         } else {
            Block block2 = (Block)opt.get();
            PathingService.REF.apply(id.toString(), cachedBlockPosition -> cachedBlockPosition.getBlockState().isOf(block2), false);
            RotationComponent8.apply_10("[Path] Searching for " + id + ". /path stop cancels; /path shows progress.");
            return 1;
         }
      }
   }

   public static void updateAlt() {
      RotationConfig rotationConfig = CacheComponent2.get();
      RotationComponent8.apply_10(
         String.format(
            Locale.ROOT,
            "[Path] turn: speed=%.1f°/tick accel=%.1f°/tick² noise=%.1f° mode=%s",
            rotationConfig.getDoubleAlt(),
            rotationConfig.getDoubleNext(),
            rotationConfig.getDouble(),
            rotationConfig.get().getText()
         )
      );
      RotationComponent8.apply_10("[Path] sprint=" + (CacheComponent2.check_21() ? "on" : "off") + ", saveFood=" + (CacheComponent2.check_22() ? "on" : "off"));
      RotationComponent8.apply_10(
         "[Path] threads="
            + CacheComponent2.getInt_12()
            + ", improverThreads="
            + CacheComponent2.getIntSub()
            + ", cache="
            + (CacheComponent2.checkAux() ? "on" : "off")
            + ", distance="
            + CacheComponent2.getIntExt()
            + ", improver="
            + (CacheComponent2.check_19() ? "on" : "off")
      );
   }

   public static int getInt() {
      CacheComponent2.apply(RotationConfig.Human.REF);
      CacheComponent2.apply_14(true);
      CacheComponent2.applyCore(true);
      CacheComponent2.applyExt(DefaultPathingConfig.REF.getIntSub());
      CacheComponent2.applyNext(DefaultPathingConfig.REF.getIntExtra());
      CacheComponent2.applySub(DefaultPathingConfig.REF.check_19());
      CacheComponent2.apply(DefaultPathingConfig.REF.getIntAux());
      CacheComponent2.applyAux(DefaultPathingConfig.REF.check_17());
      RotationComponent8.apply_10("[Path] Config reset to defaults; applies to the next path.");
      return 1;
   }

   public static int computeIntAlt(boolean bl) {
      CacheComponent2.apply_14(bl);
      updateAlt();
      RotationComponent8.apply_10("[Path] Sprint " + (bl ? "enabled" : "disabled") + "; applies to the next path.");
      return 1;
   }

   public static int computeIntAlt(String string) {
      Boolean flagObj = computeBoolean(string);
      return flagObj == null ? 0 : computeIntAlt(flagObj);
   }

   public static int computeIntMain(boolean bl) {
      CacheComponent2.applyCore(bl);
      updateAlt();
      RotationComponent8.apply_10("[Path] Save food " + (bl ? "enabled (no sprinting, jump penalty)" : "disabled") + "; applies to the next path.");
      return 1;
   }

   public static int computeInt(String string) {
      Boolean flagObj = computeBoolean(string);
      return flagObj == null ? 0 : computeIntMain(flagObj);
   }

   public static int computeIntAlt(int i) {
      CacheComponent2.applyExt(i);
      updateAlt();
      RotationComponent8.apply_10("[Path] Planner threads " + i + "; applies to the next path.");
      return 1;
   }

   public static int computeInt(int i) {
      CacheComponent2.applyNext(i);
      updateAlt();
      RotationComponent8.apply_10("[Path] Improver threads " + i + "; applies to the next path.");
      return 1;
   }

   public static int computeInt(boolean bl) {
      CacheComponent2.applySub(bl);
      updateAlt();
      RotationComponent8.apply_10("[Path] Baritone cache " + (bl ? "enabled" : "disabled") + "; applies to the next path.");
      return 1;
   }

   public static int computeIntMain(String string) {
      Boolean flagObj = computeBoolean(string);
      return flagObj == null ? 0 : computeInt(flagObj);
   }

   public static int computeIntNext(int i) {
      CacheComponent2.apply(i);
      updateAlt();
      RotationComponent8.apply_10("[Path] Search distance " + i + " chunks; applies to the next path.");
      return 1;
   }

   public static int computeIntNext(boolean bl) {
      CacheComponent2.applyAux(bl);
      updateAlt();
      RotationComponent8.apply_10("[Path] Live improver " + (bl ? "enabled" : "disabled") + "; applies to the next path.");
      return 1;
   }

   public static int computeIntNext(String string) {
      Boolean flagObj = computeBoolean(string);
      return flagObj == null ? 0 : computeIntNext(flagObj);
   }

   public static Boolean computeBoolean(String string) {
      return switch (string.toLowerCase(Locale.ROOT)) {
         case "on", "true", "yes", "1" -> Boolean.TRUE;
         case "off", "false", "no", "0" -> Boolean.FALSE;
         default -> {
            RotationComponent8.applyAlt("[Path] Expected on or off, got: " + string);
            yield null;
         }
      };
   }

   public static int computeInt(CommandContext<FabricClientCommandSource> commandContext, String string) {
      try {
         CacheComponent2.apply(
            DoubleArgumentType.getDouble(commandContext, "turnSpeed"),
            DoubleArgumentType.getDouble(commandContext, "turnAcceleration"),
            DoubleArgumentType.getDouble(commandContext, "turnNoise"),
            string
         );
      } catch (IllegalArgumentException illegalArgumentException) {
         RotationComponent8.applyAlt("[Path] " + illegalArgumentException.getMessage());
         return 0;
      }

      updateAlt();
      RotationComponent8.apply_10("[Path] Applies to the next path; /path config reset restores the smooth default.");
      return 1;
   }

   public static int computeInt(RotationConfig arg) {
      CacheComponent2.apply(arg);
      updateAlt();
      RotationComponent8.apply_10("[Path] Applies to the next path.");
      return 1;
   }

   public static void update() {
      Telemetry telemetry = CacheComponent2.getSub();
      RotationComponent8.apply_10(
         "[Path] "
            + formatText(CacheComponent2.getNext())
            + String.format(
               Locale.ROOT,
               " | leg=%d queued=%d dev=%.3f adopted=%d recoveries=%d rejected=%d",
               telemetry.getIntCore(),
               telemetry.getInt(),
               telemetry.getDouble(),
               telemetry.getIntExt(),
               telemetry.getInt_10(),
               telemetry.getIntMain()
            )
      );
      RotationComponent8.apply_10(
         String.format(
            Locale.ROOT,
            "[Path] holds=%d repairs=%d pushes=%d restarts=%d trail=%d cadence=%s",
            telemetry.getInt_13(),
            telemetry.getIntNext(),
            telemetry.getInt_11(),
            telemetry.getIntAlt(),
            telemetry.getList().size(),
            telemetry.getText()
         )
      );
      PublishedPath2 publishedPath2 = telemetry.getSub();
      if (publishedPath2 != null) {
         RotationComponent8.apply_10(
            String.format(
               Locale.ROOT,
               "[Path] plan: frames=%d partial=%s goal=%s attempts=%d planMillis=%d lowerBound=%.1f excess=%.2f",
               publishedPath2.getAlt().get().getInt(),
               publishedPath2.check(),
               formatText(new BlockPos(publishedPath2.getCore().getIntExtra(), publishedPath2.getCore().getIntSub(), publishedPath2.getCore().getInt())),
               publishedPath2.getIntAux(),
               publishedPath2.getLong(),
               publishedPath2.getExtra().getDouble(),
               publishedPath2.getDouble()
            )
         );
      }
   }

   public static String formatText(PathingSession.State arg) {
      if (arg instanceof PathingSession.State.Idle) {
         return "idle";
      } else if (arg instanceof PathingSession.State.Settling settling) {
         return "settling " + settling.getTextAlt();
      } else if (arg instanceof PathingSession.State.Planning planning) {
         return "planning " + planning.getText();
      } else if (arg instanceof PathingSession.State.Rehearsing rehearsing) {
         return "rehearsing " + rehearsing.getTextAlt() + " (improvements=" + rehearsing.getIntAlt() + (rehearsing.checkAlt() ? ", finished" : "") + ")";
      } else if (arg instanceof PathingSession.State.Aligning aligning) {
         return String.format(Locale.ROOT, "aligning leg=%d yawError=%.1f", aligning.getIntAlt(), aligning.getDoubleAlt());
      } else if (arg instanceof PathingSession.State.Executing executing) {
         return "executing frame " + executing.getIntSub() + "/" + executing.getIntAlt() + " leg=" + executing.getInt();
      } else if (arg instanceof PathingSession.State.Complete complete) {
         return "complete (" + complete.getIntAlt() + " frames, " + complete.getInt() + " legs)";
      } else {
         return arg instanceof PathingSession.State.Failed failed ? "failed: " + failed.getTextAlt() : arg.toString();
      }
   }

   public static String formatText(BlockPos blockPos) {
      return blockPos.getX() + " " + blockPos.getY() + " " + blockPos.getZ();
   }

   public interface Contract {
      int run(CommandContext<FabricClientCommandSource> commandContext, BlockPos blockPos);
   }

   public static class Part implements ArgumentType<String> {
      @Override
      public String parse(StringReader stringReader) {
         return this.formatText(stringReader);
      }

      public String formatText(StringReader stringReader) {
         int num = stringReader.getCursor();

         while (stringReader.canRead() && stringReader.peek() != ' ') {
            stringReader.skip();
         }

         return stringReader.getString().substring(num, stringReader.getCursor());
      }
   }
}
