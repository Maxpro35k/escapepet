package ru.maxpro35.escapepet;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class EscapePetMod implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(CommandManager.literal("escape").executes(ctx -> {
                String nick = null;
                try {
                    nick = ctx.getSource().getPlayerOrThrow().getName().getString();
                } catch (Exception ignored) {
                }

                String dir = System.getProperty("user.dir") + File.separator + "pet";
                String script = dir + File.separator + "pet.py";

                List<String> cmd = new ArrayList<>();
                String os = System.getProperty("os.name", "").toLowerCase();
                if (os.contains("win")) {
                    cmd.add("cmd");
                    cmd.add("/c");
                    cmd.add("start");
                    cmd.add("");
                    cmd.add("pythonw");
                } else {
                    cmd.add("python3");
                }
                cmd.add(script);
                if (nick != null) {
                    cmd.add(nick);
                }

                String finalNick = (nick != null) ? nick : "Steve";
                String finalDir = dir;
                new Thread(() -> {
                    try {
                        ProcessBuilder pb = new ProcessBuilder(cmd);
                        pb.directory(new File(finalDir));
                        pb.start();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }).start();

                String finalNick2 = finalNick;
                ctx.getSource().sendFeedback(() ->
                    Text.literal("\u00a7a" + finalNick2 + " сбежал из окна! Смотри на рабочий стол."), false);
                return 1;
            }))
        );
    }
}
