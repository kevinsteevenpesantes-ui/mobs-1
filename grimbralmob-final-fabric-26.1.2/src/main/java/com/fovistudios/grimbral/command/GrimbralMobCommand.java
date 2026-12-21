package com.fovistudios.grimbral.command;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig;
import com.fovistudios.grimbral.config.GrimbralSpawnConfig.MobSpawnKey;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
public final class GrimbralMobCommand {
  public static void register(){
    CommandRegistrationCallback.EVENT.register((d,r,e)->{
      var root=CommandManager.literal("grimbralmob").requires(s->s.hasPermissionLevel(2));
      for(MobSpawnKey m:MobSpawnKey.values()){
        root.then(CommandManager.literal(m.argName)
          .then(CommandManager.literal("on").executes(c->{GrimbralSpawnConfig.setEnabled(m,true);c.getSource().sendFeedback(()->Text.literal(m.argName+": ON"),true);return 1;}))
          .then(CommandManager.literal("off").executes(c->{GrimbralSpawnConfig.setEnabled(m,false);c.getSource().sendFeedback(()->Text.literal(m.argName+": OFF"),true);return 1;}))
          .then(CommandManager.literal("status").executes(c->{c.getSource().sendFeedback(()->Text.literal(m.argName+": "+(GrimbralSpawnConfig.isEnabled(m)?"ON":"OFF")),false);return 1;})));
      }
      root.then(CommandManager.literal("all")
        .then(CommandManager.literal("on").executes(c->{GrimbralSpawnConfig.setAll(true);return 1;}))
        .then(CommandManager.literal("off").executes(c->{GrimbralSpawnConfig.setAll(false);return 1;})));
      root.then(CommandManager.literal("horror")
        .then(CommandManager.literal("on").executes(c->{GrimbralSpawnConfig.setHorrorCuesEnabled(true);return 1;}))
        .then(CommandManager.literal("off").executes(c->{GrimbralSpawnConfig.setHorrorCuesEnabled(false);return 1;})));
      d.register(root);
    });
  }
}
