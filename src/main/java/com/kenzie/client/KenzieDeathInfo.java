package com.kenzie.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public class KenzieDeathInfo {
    private static boolean wasDead = false;

    public static String lastDeathLine = null;
    public static long lastDeathTime = 0;
    public static int lastDeathColor = 0xFFFF6666;

    public static void tick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;

        boolean dead = mc.player.isDead() || mc.player.getHealth() <= 0;

        if (dead && !wasDead && KenzieConfig.deathInfo) {
            int x = (int) mc.player.getX();
            int y = (int) mc.player.getY();
            int z = (int) mc.player.getZ();
            String dim = mc.player.getWorld().getRegistryKey().getValue().getPath();

            String dimName;
            String extra = "";

            if (dim.contains("the_nether")) {
                dimName = "§cNether";
                lastDeathColor = 0xFFFF6666;
                extra = " §7(OW: §e" + (x * 8) + ", " + (z * 8) + "§7)";
            } else if (dim.contains("the_end")) {
                dimName = "§5The End";
                lastDeathColor = 0xFFCC66FF;
            } else {
                dimName = "§aOverworld";
                lastDeathColor = 0xFF66FF66;
                extra = " §7(Nether: §e" + (x / 8) + ", " + (z / 8) + "§7)";
            }

            mc.player.sendMessage(
                Text.literal("§c[Death] §fKamu mati di " + dimName +
                    " §fkoordinat §e" + x + ", " + y + ", " + z + extra),
                false
            );

            lastDeathLine = dimName + " §f" + x + ", " + y + ", " + z;
            lastDeathTime = System.currentTimeMillis();
        }

        wasDead = dead;
    }
}
