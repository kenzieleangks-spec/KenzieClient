package com.kenzie.client.gui;

import com.kenzie.client.KenzieConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class KenzieGui extends Screen {
    private static final String[] TABS = {"HUD", "Visual", "General"};
    private int selectedTab = 0;

    private final int PANEL_X = 112;
    private final int PANEL_Y = 40;
    private final int CARD_H = 32;
    private final int CARD_GAP = 4;

    public KenzieGui() {
        super(Text.literal("KenzieClient"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0xEE1A1424);

        // Header
        ctx.fill(0, 0, width, 32, 0xFF120E1A);
        ctx.drawText(textRenderer, "✦ KenzieClient 1.0.0", 12, 11, 0xFFFF8C42, true);
        ctx.drawText(textRenderer, "Right Shift = Tutup", width - 135, 11, 0xFF888888, true);

        // Sidebar kiri
        ctx.fill(0, 32, 108, height, 0xCC120E1A);
        int ty = 44;
        for (int i = 0; i < TABS.length; i++) {
            boolean active = i == selectedTab;
            int bg = active ? 0xFF4B2E5E : 0xFF1E1729;
            ctx.fill(6, ty, 102, ty + 18, bg);
            ctx.drawText(textRenderer, TABS[i], 12, ty + 5,
                    active ? 0xFFFFB366 : 0xFFAAAAAA, false);
            ty += 22;
        }

        // Tombol Done
        int doneY = height - 34;
        ctx.fill(6, doneY, 102, doneY + 22, 0xFFE0762C);
        ctx.drawText(textRenderer, "✔ Done", 30, doneY + 7, 0xFFFFFFFF, true);

        // Panel kanan
        int pw = width - PANEL_X - 10;
        int ph = height - PANEL_Y - 14;
        ctx.fill(PANEL_X, PANEL_Y, PANEL_X + pw, PANEL_Y + ph, 0xCC171221);
        ctx.fill(PANEL_X, PANEL_Y, PANEL_X + pw, PANEL_Y + 1, 0xFF6B3D82);
        ctx.fill(PANEL_X, PANEL_Y + ph - 1, PANEL_X + pw, PANEL_Y + ph, 0xFF6B3D82);

        ctx.drawText(textRenderer, TABS[selectedTab], PANEL_X + 10, PANEL_Y + 6, 0xFFFFB366, true);

        drawTabContent(ctx, mouseX, mouseY);

        super.render(ctx, mouseX, mouseY, delta);
    }

    private void drawTabContent(DrawContext ctx, int mouseX, int mouseY) {
        int cardY = PANEL_Y + 22;

        if (selectedTab == 0) { // HUD
            cardY = drawCard(ctx, cardY, "FPS Counter", "Tampilkan FPS di layar", KenzieConfig.fpsCounter, mouseX, mouseY);
            cardY = drawCard(ctx, cardY, "Coords OW/Nether", "Koordinat + konversi 1:8", KenzieConfig.coords, mouseX, mouseY);
            cardY = drawCard(ctx, cardY, "Day Counter", "Hari in-game", KenzieConfig.dayCounter, mouseX, mouseY);
            cardY = drawCard(ctx, cardY, "Biome Counter", "Nama biome sekitar", KenzieConfig.biomeCounter, mouseX, mouseY);
            drawCard(ctx, cardY, "Time Counter", "Jam in-game HH:MM", KenzieConfig.timeCounter, mouseX, mouseY);
        } else if (selectedTab == 1) { // Visual
            cardY = drawCard(ctx, cardY, "FullBright", "Gamma maksimal", KenzieConfig.fullbright, mouseX, mouseY);
            drawCard(ctx, cardY, "Potato Mode", "Auto FPS Boost saat drop", KenzieConfig.potatoMode, mouseX, mouseY);
        } else { // General
            cardY = drawCard(ctx, cardY, "Auto Sprint", "Sprint otomatis", KenzieConfig.autoSprint, mouseX, mouseY);
            cardY = drawCard(ctx, cardY, "DeathInfo", "Info koordinat kematian", KenzieConfig.deathInfo, mouseX, mouseY);
            drawCard(ctx, cardY, "Durability Warning", "Suara & info durability", KenzieConfig.durabilityWarning, mouseX, mouseY);
        }
    }

    private int drawCard(DrawContext ctx, int y, String title, String desc, boolean value,
                         int mouseX, int mouseY) {
        int x = PANEL_X + 8;
        int w = width - x - 18;
        int h = CARD_H;
        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;

        ctx.fill(x, y, x + w, y + h, hovered ? 0xCC2A1F3A : 0xCC20182E);
        ctx.fill(x, y, x + 1, y + h, 0xFF6B3D82);

        ctx.drawText(textRenderer, title, x + 8, y + 5, 0xFFFFFFFF, true);
        ctx.drawText(textRenderer, desc, x + 8, y + 17, 0xFF9988AA, false);

        int sw = 30, sh = 14;
        int sx = x + w - sw - 8;
        int sy = y + (h - sh) / 2;
        ctx.fill(sx, sy, sx + sw, sy + sh, value ? 0xFFE0762C : 0xFF3A2E50);
        int knobX = value ? sx + sw - 12 : sx + 2;
        ctx.fill(knobX, sy + 2, knobX + 10, sy + sh - 2, 0xFFFFFFFF);

        return y + h + CARD_GAP;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        // Klik Done
        int doneY = height - 34;
        if (mouseX >= 6 && mouseX <= 108 && mouseY >= doneY && mouseY <= doneY + 22) {
            close();
            return true;
        }

        // Klik Tab
        int ty = 44;
        for (int i = 0; i < TABS.length; i++) {
            if (mouseX >= 6 && mouseX <= 108 && mouseY >= ty && mouseY <= ty + 18) {
                selectedTab = i;
                return true;
            }
            ty += 22;
        }

        // Klik Kartu
        int x = PANEL_X + 8;
        int w = width - x - 18;
        int y = PANEL_Y + 22;
        for (int i = 0; i < 8; i++) {
            if (mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + CARD_H) {
                toggleCard(i);
                return true;
            }
            y += CARD_H + CARD_GAP;
            if (y > height - 30) break;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void toggleCard(int idx) {
        if (selectedTab == 0) {
            switch (idx) {
                case 0 -> KenzieConfig.fpsCounter = !KenzieConfig.fpsCounter;
                case 1 -> KenzieConfig.coords = !KenzieConfig.coords;
                case 2 -> KenzieConfig.dayCounter = !KenzieConfig.dayCounter;
                case 3 -> KenzieConfig.biomeCounter = !KenzieConfig.biomeCounter;
                case 4 -> KenzieConfig.timeCounter = !KenzieConfig.timeCounter;
            }
        } else if (selectedTab == 1) {
            switch (idx) {
                case 0 -> KenzieConfig.fullbright = !KenzieConfig.fullbright;
                case 1 -> KenzieConfig.potatoMode = !KenzieConfig.potatoMode;
            }
        } else {
            switch (idx) {
                case 0 -> KenzieConfig.autoSprint = !KenzieConfig.autoSprint;
                case 1 -> KenzieConfig.deathInfo = !KenzieConfig.deathInfo;
                case 2 -> KenzieConfig.durabilityWarning = !KenzieConfig.durabilityWarning;
            }
        }
        KenzieConfig.save(); // auto-save biar relog tetap ON
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
