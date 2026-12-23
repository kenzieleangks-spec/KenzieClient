package com.kenzie.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvents;

public class KenzieDurability {
    private static int cooldown = 0;
    public static String warningText = null;

    public static void tick(MinecraftClient mc) {
        if (mc.player == null) return;

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        boolean low = false;
        String itemName = null;

        for (ItemStack stack : mc.player.getInventory().main) {
            if (stack.isEmpty() || !stack.isDamageable()) continue;
            float ratio = (float)(stack.getMaxDamage() - stack.getDamage()) / stack.getMaxDamage();
            if (ratio <= 0.15f) {
                low = true;
                itemName = stack.getName().getString();
                break;
            }
        }

        if (!low) {
            for (ItemStack stack : mc.player.getInventory().armor) {
                if (stack.isEmpty() || !stack.isDamageable()) continue;
                float ratio = (float)(stack.getMaxDamage() - stack.getDamage()) / stack.getMaxDamage();
                if (ratio <= 0.15f) {
                    low = true;
                    itemName = stack.getName().getString();
                    break;
                }
            }
        }

        if (low) {
            warningText = "§c⚠ Low Durability: §f" + itemName;
            mc.player.playSound(SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), 1.0f, 2.0f);
            cooldown = 200; // warning tiap 10 detik
        } else {
            warningText = null;
        }
    }
}
