package com.fovistudios.grimbral.command;

import com.fovistudios.grimbral.config.GrimbralSpawnConfig;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig.MobSpawnKey;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class GrimbralMobCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var root = Commands.literal("grimbralmob").requires(source -> source.hasPermission(2));

        for (MobSpawnKey mob : MobSpawnKey.values()) {
            root.then(Commands.literal(mob.argName)
                    .then(Commands.literal("on").executes(ctx -> {
                        GrimbralSpawnConfig.setEnabled(mob, true);
                        ctx.getSource().sendSuccess(() -> Component.literal(mob.argName + ": ON"), true);
                        return 1;
                    }))
                    .then(Commands.literal("off").executes(ctx -> {
                        GrimbralSpawnConfig.setEnabled(mob, false);
                        ctx.getSource().sendSuccess(() -> Component.literal(mob.argName + ": OFF"), true);
                        return 1;
                    }))
                    .then(Commands.literal("status").executes(ctx -> {
                        boolean enabled = GrimbralSpawnConfig.isEnabled(mob);
                        ctx.getSource().sendSuccess(() -> Component.literal(mob.argName + ": " + (enabled ? "ON" : "OFF")), false);
                        return 1;
                    })));
        }

        root.then(Commands.literal("all")
                .then(Commands.literal("on").executes(ctx -> {
                    GrimbralSpawnConfig.setAll(true);
                    return 1;
                }))
                .then(Commands.literal("off").executes(ctx -> {
                    GrimbralSpawnConfig.setAll(false);
                    return 1;
                })));

        root.then(Commands.literal("horror")
                .then(Commands.literal("on").executes(ctx -> {
                    GrimbralSpawnConfig.setHorrorCuesEnabled(true);
                    return 1;
                }))
                .then(Commands.literal("off").executes(ctx -> {
                    GrimbralSpawnConfig.setHorrorCuesEnabled(false);
                    return 1;
                })));

        dispatcher.register(root);
    }
}
