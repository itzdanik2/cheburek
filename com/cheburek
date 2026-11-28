package com.cheburek;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/** Purple, Elysion-inspired replacement for the original Cheburek menu. */
public class MenuScreen extends Screen {
    private static final int BG = 0xF20D0D14;
    private static final int PANEL = 0xF21A1923;
    private static final int PANEL_2 = 0xF222202D;
    private static final int MUTED = 0xFF9691A8;
    private static final int WHITE = 0xFFF4F0FA;
    private static final int PURPLE = 0xFFB45CFF;
    private static final int GREEN = 0xFF43E879;
    private String tab = "Visuals";
    private int scroll;
    private int panelX, panelY, panelW, panelH;

    public MenuScreen() {
        super(Text.literal("Cheburek"));
        VisualsSettings.load();
    }

    @Override
    protected void init() {
        panelW = Math.min(860, this.width - 36);
        panelH = Math.min(500, this.height - 36);
        panelX = (this.width - panelW) / 2;
        panelY = (this.height - panelH) / 2;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x99000000);
        ctx.fill(panelX, panelY, panelX + panelW, panelY + panelH, BG);
        border(ctx, panelX, panelY, panelW, panelH, 0xFF51306F);

        // Sidebar
        ctx.fill(panelX, panelY, panelX + 172, panelY + panelH, 0xF213121B);
        text(ctx, "CHEBUREK", panelX + 20, panelY + 20, PURPLE, true);
        ctx.fill(panelX + 20, panelY + 48, panelX + 145, panelY + 51, PURPLE);
        String[] tabs = {"Combat", "Visuals", "Movement", "Player", "Misc", "Settings", "Configs"};
        for (int i = 0; i < tabs.length; i++) {
            int y = panelY + 76 + i * 42;
            boolean active = tab.equals(tabs[i]);
            if (active) {
                ctx.fill(panelX + 8, y - 5, panelX + 162, y + 29, 0xFF30203F);
                ctx.fill(panelX + 8, y - 5, panelX + 12, y + 29, PURPLE);
            }
            text(ctx, tabs[i], panelX + 25, y + 5, active ? WHITE : MUTED, active);
        }

        // Header
        int contentX = panelX + 194;
        text(ctx, tab, contentX, panelY + 24, WHITE, true);
        text(ctx, "Customize your visuals and overlay settings", contentX, panelY + 44, MUTED, false);
        text(ctx, "CHEBUREK  /  1.0.0", panelX + panelW - 160, panelY + 26, MUTED, false);

        if (!tab.equals("Visuals")) {
            card(ctx, contentX, panelY + 90, panelW - 218, 110, "Section preview");
            text(ctx, "This patch currently adds the Visuals menu.", contentX + 18, panelY + 132, WHITE, false);
            text(ctx, "Choose Visuals in the left sidebar.", contentX + 18, panelY + 151, MUTED, false);
            super.render(ctx, mouseX, mouseY, delta);
            return;
        }

        int leftX = contentX;
        int rightX = contentX + 278;
        int top = panelY + 88 - scroll;
        card(ctx, leftX, top, 258, 352, "ESP");
        row(ctx, leftX + 14, top + 44, "Players", VisualsSettings.playerEsp);
        row(ctx, leftX + 14, top + 76, "Mobs", VisualsSettings.mobEsp);
        row(ctx, leftX + 14, top + 108, "Nametags", VisualsSettings.nametags);
        row(ctx, leftX + 14, top + 140, "Health bar", VisualsSettings.healthBar);
        row(ctx, leftX + 14, top + 172, "Item ESP", VisualsSettings.itemEsp);
        row(ctx, leftX + 14, top + 204, "Chams", VisualsSettings.chams);
        row(ctx, leftX + 14, top + 236, "Tracers", VisualsSettings.tracers);
        row(ctx, leftX + 14, top + 268, "Outline", VisualsSettings.outline);
        row(ctx, leftX + 14, top + 300, "Fill", VisualsSettings.fill);

        card(ctx, rightX, top, 258, 220, "Extra visuals");
        row(ctx, rightX + 14, top + 44, "Glowing", VisualsSettings.glowing);
        row(ctx, rightX + 14, top + 76, "Armor display", VisualsSettings.armor);
        row(ctx, rightX + 14, top + 108, "Durability", VisualsSettings.durability);
        row(ctx, rightX + 14, top + 140, "Skybox option", VisualsSettings.skybox);
        row(ctx, rightX + 14, top + 172, "Crosshair", VisualsSettings.crosshair);

        card(ctx, rightX, top + 236, 258, 116, "HUD options");
        row(ctx, rightX + 14, top + 280, "Direction", VisualsSettings.direction);
        row(ctx, rightX + 14, top + 312, "Potion effects", VisualsSettings.potionEffects);

        // Preview panel
        int previewX = panelX + panelW - 132;
        int previewY = panelY + 105;
        ctx.fill(previewX - 10, previewY - 12, previewX + 112, previewY + 306, PANEL);
        border(ctx, previewX - 10, previewY - 12, 122, 318, 0xFF40304F);
        text(ctx, "ESP PREVIEW", previewX + 3, previewY + 2, WHITE, true);
        ctx.fill(previewX + 8, previewY + 35, previewX + 94, previewY + 39, GREEN);
        text(ctx, "20 HP", previewX + 38, previewY + 20, WHITE, false);
        // Stylized block-character preview
        ctx.fill(previewX + 39, previewY + 58, previewX + 65, previewY + 84, 0xFFB98261);
        ctx.fill(previewX + 35, previewY + 54, previewX + 69, previewY + 67, 0xFF7B523A);
        ctx.fill(previewX + 30, previewY + 86, previewX + 74, previewY + 156, 0xFF16A9B6);
        ctx.fill(previewX + 16, previewY + 91, previewX + 30, previewY + 151, 0xFFB98261);
        ctx.fill(previewX + 74, previewY + 91, previewX + 88, previewY + 151, 0xFFB98261);
        ctx.fill(previewX + 33, previewY + 156, previewX + 49, previewY + 230, 0xFF5141B8);
        ctx.fill(previewX + 55, previewY + 156, previewX + 71, previewY + 230, 0xFF5141B8);
        border(ctx, previewX + 10, previewY + 49, 84, 188, PURPLE);
        text(ctx, "Steve", previewX + 37, previewY + 246, MUTED, false);

        text(ctx, "Click a switch to toggle it  •  Changes save automatically", contentX, panelY + panelH - 28, MUTED, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    private void card(DrawContext ctx, int x, int y, int w, int h, String title) {
        ctx.fill(x, y, x + w, y + h, PANEL);
        border(ctx, x, y, w, h, 0xFF302A3A);
        ctx.fill(x + 10, y + 12, x + 14, y + 34, PURPLE);
        text(ctx, title, x + 22, y + 14, WHITE, true);
        ctx.fill(x, y + 42, x + w, y + 43, 0xFF302A3A);
    }

    private void row(DrawContext ctx, int x, int y, String label, boolean enabled) {
        text(ctx, label, x, y + 4, WHITE, false);
        int sx = x + 188;
        ctx.fill(sx, y, sx + 42, y + 22, enabled ? 0xFF7735C9 : 0xFF393642);
        ctx.fill(enabled ? sx + 22 : sx + 2, y + 2, enabled ? sx + 40 : sx + 20, y + 20,
                enabled ? 0xFFFFFFFF : 0xFFAAA5B5);
    }

    private void text(DrawContext ctx, String value, int x, int y, int color, boolean bold) {
        ctx.drawTextWithShadow(textRenderer, value, x, y, color);
    }

    private void border(DrawContext ctx, int x, int y, int w, int h, int color) {
        ctx.fill(x, y, x + w, y + 1, color);
        ctx.fill(x, y + h - 1, x + w, y + h, color);
        ctx.fill(x, y, x + 1, y + h, color);
        ctx.fill(x + w - 1, y, x + w, y + h, color);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        String[] tabs = {"Combat", "Visuals", "Movement", "Player", "Misc", "Settings", "Configs"};
        for (int i = 0; i < tabs.length; i++) {
            int y = panelY + 76 + i * 42;
            if (mouseX >= panelX + 8 && mouseX <= panelX + 162 && mouseY >= y - 5 && mouseY <= y + 29) {
                tab = tabs[i];
                return true;
            }
        }
        if (!tab.equals("Visuals")) return true;
        int contentX = panelX + 194;
        int rightX = contentX + 278;
        int top = panelY + 88 - scroll;
        int leftRow = findRow(mouseX, mouseY, contentX + 14, top + 44, new int[]{
                0,1,2,3,4,5,6,7,8
        });
        if (leftRow >= 0) {
            switch (leftRow) {
                case 0 -> VisualsSettings.playerEsp = !VisualsSettings.playerEsp;
                case 1 -> VisualsSettings.mobEsp = !VisualsSettings.mobEsp;
                case 2 -> VisualsSettings.nametags = !VisualsSettings.nametags;
                case 3 -> VisualsSettings.healthBar = !VisualsSettings.healthBar;
                case 4 -> VisualsSettings.itemEsp = !VisualsSettings.itemEsp;
                case 5 -> VisualsSettings.chams = !VisualsSettings.chams;
                case 6 -> VisualsSettings.tracers = !VisualsSettings.tracers;
                case 7 -> VisualsSettings.outline = !VisualsSettings.outline;
                case 8 -> VisualsSettings.fill = !VisualsSettings.fill;
            }
            VisualsSettings.save(); return true;
        }
        int extra = findRow(mouseX, mouseY, rightX + 14, top + 44, new int[]{0,1,2,3,4});
        if (extra >= 0) {
            switch (extra) {
                case 0 -> VisualsSettings.glowing = !VisualsSettings.glowing;
                case 1 -> VisualsSettings.armor = !VisualsSettings.armor;
                case 2 -> VisualsSettings.durability = !VisualsSettings.durability;
                case 3 -> VisualsSettings.skybox = !VisualsSettings.skybox;
                case 4 -> VisualsSettings.crosshair = !VisualsSettings.crosshair;
            }
            VisualsSettings.save(); return true;
        }
        int hud = findRow(mouseX, mouseY, rightX + 14, top + 280, new int[]{0,1});
        if (hud >= 0) {
            if (hud == 0) VisualsSettings.direction = !VisualsSettings.direction;
            else VisualsSettings.potionEffects = !VisualsSettings.potionEffects;
            VisualsSettings.save(); return true;
        }
        return true;
    }

    private int findRow(double mx, double my, int x, int firstY, int[] rows) {
        if (mx < x || mx > x + 230) return -1;
        for (int i = 0; i < rows.length; i++) {
            int y = firstY + i * 32;
            if (my >= y && my <= y + 22) return rows[i];
        }
        return -1;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scroll = Math.max(0, Math.min(90, scroll - (int)(verticalAmount * 18)));
        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void close() {
        VisualsSettings.save();
        if (client != null) client.setScreen(null);
    }

    @Override
    public boolean shouldPause() { return false; }
}
