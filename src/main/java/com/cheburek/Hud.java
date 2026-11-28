package com.cheburek;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** Рисует информацию в левом верхнем углу */
public final class Hud {
    // Цвет: AA (непрозрачность) + RRGGBB
    private static final int BACKGROUND = 0x90101018;
    private static final int WHITE = 0xFFFFFFFF;
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
    private static final EquipmentSlot[] ARMOR = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    /** Каждая буква своего оттенка, получается перелив */
    public static void drawGradient(DrawContext context, MinecraftClient client, String text, int x, int y) {
        for (int i = 0; i < text.length(); i++) {
            String letter = String.valueOf(text.charAt(i));
            context.drawTextWithShadow(client.textRenderer, letter, x, y, Settings.theme.color(i));
            x += client.textRenderer.getWidth(letter);
        }
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        List<String> lines = new ArrayList<>();
        if (Settings.fps) lines.add("FPS: " + client.getCurrentFps());
        if (Settings.coords) {
            lines.add("XYZ: " + client.player.getBlockX() + " " + client.player.getBlockY()
                    + " " + client.player.getBlockZ());
        }
        if (Settings.direction) {
            String side = switch (client.player.getHorizontalFacing()) {
                case NORTH -> "Север (-Z)";
                case SOUTH -> "Юг (+Z)";
                case WEST -> "Запад (-X)";
                case EAST -> "Восток (+X)";
                default -> "";
            };
            lines.add("Взгляд: " + side);
        }
        if (Settings.time) lines.add("Время: " + LocalTime.now().format(CLOCK));

        int y = 8;
        int rows = lines.size() + (Settings.title ? 1 : 0);
        if (rows > 0) {
            int width = Settings.title ? client.textRenderer.getWidth("cheburek") : 0;
            for (String line : lines) width = Math.max(width, client.textRenderer.getWidth(line));
            int bottom = y + rows * 11 + 2;
            context.fill(4, 4, width + 14, bottom, BACKGROUND);
            // цветная полоска слева, по пикселю на строку
            for (int i = 4; i < bottom; i++) {
                context.fill(4, i, 6, i + 1, Settings.theme.color(i / 4));
            }
        }
        if (Settings.title) {
            drawGradient(context, client, "cheburek", 10, y);
            y += 11;
        }
        for (String line : lines) {
            context.drawTextWithShadow(client.textRenderer, line, 10, y, WHITE);
            y += 11;
        }
        y += 6;

        if (!Settings.armor) return;
        for (EquipmentSlot slot : ARMOR) {
            ItemStack stack = client.player.getEquippedStack(slot);
            if (stack.isEmpty()) continue;
            context.drawItem(stack, 6, y);
            if (stack.isDamageable()) {
                String left = String.valueOf(stack.getMaxDamage() - stack.getDamage());
                context.drawTextWithShadow(client.textRenderer, left, 26, y + 4, WHITE);
            }
            y += 18;
        }
    }
}
