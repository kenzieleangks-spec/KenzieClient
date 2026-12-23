package com.kenzie.client;

import com.kenzie.client.gui.KenzieGui;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GraphicsMode;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KenzieClientMod implements ClientModInitializer {
    public static KeyBinding openGuiKey;
    private static int potatoCooldown = 0;

    @Override
    public void onInitializeClient() {
        KenzieConfig.load();
        KenzieHud.register();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.kenzieclient.gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.kenzieclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new KenzieGui());
                }
            }

            if (client.player == null || client.world == null || client.options == null) return;

            // Auto Sprint
            if (KenzieConfig.autoSprint) {
                if (client.options.forwardKey.isPressed() && !client.player.isSneaking()) {
                    client.player.setSprinting(true);
                }
            }

            // DeathInfo
            KenzieDeathInfo.tick(client);

            // Durability Warning
            if (KenzieConfig.durabilityWarning) {
                KenzieDurability.tick(client);
            }

            // Potato Mode (auto FPS boost)
            if (KenzieConfig.potatoMode) {
                if (potatoCooldown <= 0) {
                    potatoCooldown = 40;
                    int fps = client.getCurrentFps();
                    if (fps < 45) {
                        client.options.getParticles().setValue(ParticlesMode.MINIMAL);
                        client.options.getCloudRenderMode().setValue(CloudRenderMode.OFF);
                        client.options.getGraphicsMode().setValue(GraphicsMode.FAST);
                    } else {
                        client.options.getParticles().setValue(ParticlesMode.DECREASED);
                        client.options.getCloudRenderMode().setValue(CloudRenderMode.FAST);
                        client.options.getGraphicsMode().setValue(GraphicsMode.FANCY);
                    }
                } else {
                    potatoCooldown--;
                }
            }
        });

        System.out.println("[KenzieClient] Loaded!");
    }
}
