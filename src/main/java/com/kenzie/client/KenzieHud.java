package com.kenzie.client;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;

public class KenzieHud {
    public static void register() {
        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null) return;

            TextRenderer tr = mc.textRenderer;
            int x = 5;
            int y = 5;
            int scaledW = mc.getWindow().getScaledWidth();

            // FPS Counter
            if (KenzieConfig.fpsCounter) {
                ctx.drawText(tr, "FPS: " + mc.getCurrentFps(), x, y, 0xFFFFFFFF, true);
                y += 10;
            }

            // Coords (Overworld + Nether)
            if (KenzieConfig.coords) {
                int px = (int) mc.player.getX();
                int py = (int) mc.player.getY();
                int pz = (int) mc.player.getZ();
                String dim = mc.player.getWorld().getRegistryKey().getValue().getPath();

                if (dim.contains("the_nether")) {
                    ctx.drawText(tr, "Nether: " + px + ", " + py + ", " + pz, x, y, 0xFFFF6666, true);
                    y += 10;
                    ctx.drawText(tr, "OW: " + (px * 8) + ", " + (pz * 8), x, y, 0xFFFFAA00, true);
                } else if (dim.contains("the_end")) {
                    ctx.drawText(tr, "End: " + px + ", " + py + ", " + pz, x, y, 0xFFCC66FF, true);
                } else {
                    ctx.drawText(tr, "OW: " + px + ", " + py + ", " + pz, x, y, 0xFF66FF66, true);
                    y += 10;
                    ctx.drawText(tr, "Nether: " + (px / 8) + ", " + (pz / 8), x, y, 0xFFFFAA00, true);
                }
                y += 10;
            }

            // Day Counter
            long day = mc.world.getTimeOfDay() / 24000 + 1;
            if (KenzieConfig.dayCounter) {
                ctx.drawText(tr, "Day: " + day, x, y, 0xFFFFFFFF, true);
                y += 10;
            }

            // Biome Counter
            if (KenzieConfig.biomeCounter) {
                String biome = mc.world.getBiome(mc.player.getBlockPos())
                        .getKey().map(k -> k.getValue().getPath()).orElse("unknown");
                biome = capitalize(biome.replace('_', ' '));
                ctx.drawText(tr, "Biome: " + biome, x, y, 0xFF88FF88, true);
                y += 10;
            }

            // Time Counter
            if (KenzieConfig.timeCounter) {
                long dayTime = mc.world.getTimeOfDay() % 24000;
                int hour = (int) ((dayTime / 1000 + 6) % 24);
                int min = (int) ((dayTime % 1000) * 60 / 1000);
                ctx.drawText(tr, String.format("Time: %02d:%02d", hour, min), x, y, 0xFFFFFFFF, true);
                y += 10;
            }

            // DeathInfo HUD (tampil 10 detik di atas tengah layar)
            if (KenzieConfig.deathInfo && KenzieDeathInfo.lastDeathLine != null) {
                long elapsed = System.currentTimeMillis() - KenzieDeathInfo.lastDeathTime;
                if (elapsed < 10000) {
                    String txt = "§c[Death] §f" + KenzieDeathInfo.lastDeathLine;
                    int w = tr.getWidth(txt.replaceAll("§.", ""));
                    ctx.drawText(tr, txt, (scaledW - w) / 2, 30, KenzieDeathInfo.lastDeathColor, true);
                }
            }
        });
    }

    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
