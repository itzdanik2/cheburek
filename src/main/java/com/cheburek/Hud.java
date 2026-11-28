package com.cheburek;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** Рисует всё, что видно поверх игры */
public final class Hud {
    // Цвет: AA (непрозрачность) + RRGGBB
    private static final int BACKGROUND = 0x90101018;
    private static final int WHITE = 0xFFFFFFFF;
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
    private static final EquipmentSlot[] ARMOR = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    private static final List<Long> LEFT_CLICKS = new ArrayList<>();
    private static final List<Long> RIGHT_CLICKS = new ArrayList<>();
    private static final long START = System.currentTimeMillis();
    private static long speedTime;
    private static double speedX;
    private static double speedZ;
    private static double speed;
    private static boolean leftWasDown;
    private static boolean rightWasDown;

    /** Каждая буква своего оттенка, получается перелив */
    public static void drawGradient(DrawContext context, MinecraftClient client, String text, int x, int y) {
        for (int i = 0; i < text.length(); i++) {
            String letter = String.valueOf(text.charAt(i));
            context.drawTextWithShadow(client.textRenderer, letter, x, y, Settings.theme.color(i));
            x += client.textRenderer.getWidth(letter);
        }
    }

    /** Тёмная плашка с цветной полоской снизу */
    public static void panel(DrawContext context, int x, int y, int width, int height) {
        context.fill(x, y, x + width, y + height, BACKGROUND);
        for (int i = 0; i < width; i++) {
            context.fill(x + i, y + height - 1, x + i + 1, y + height, Settings.theme.color(i / 8));
        }
    }

    /** Показывает нажатые клавиши W A S D и пробел */
    private static void drawKeys(DrawContext context, MinecraftClient client) {
        int x = context.getScaledWindowWidth() - 62;
        int y = context.getScaledWindowHeight() / 2;
        drawKey(context, client, "W", client.options.forwardKey.isPressed(), x + 20, y, 18);
        drawKey(context, client, "A", client.options.leftKey.isPressed(), x, y + 20, 18);
        drawKey(context, client, "S", client.options.backKey.isPressed(), x + 20, y + 20, 18);
        drawKey(context, client, "D", client.options.rightKey.isPressed(), x + 40, y + 20, 18);
        drawKey(context, client, "___", client.options.jumpKey.isPressed(), x, y + 40, 58);
    }

    private static void drawKey(DrawContext context, MinecraftClient client, String name,
                                boolean pressed, int x, int y, int width) {
        context.fill(x, y, x + width, y + 18, pressed ? Settings.theme.color(0) : BACKGROUND);
        int textX = x + (width - client.textRenderer.getWidth(name)) / 2;
        context.drawTextWithShadow(client.textRenderer, name, textX, y + 5, WHITE);
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        if (Settings.keys) drawKeys(context, client);
        if (Settings.mouse) drawMouse(context, client);

        // верхняя полоса: название, FPS, пинг, время
        List<String> top = new ArrayList<>();
        if (Settings.fps) top.add(client.getCurrentFps() + " fps");
        if (Settings.ping && client.getNetworkHandler() != null) {
            PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
            if (entry != null) top.add(entry.getLatency() + " ms");
        }
        if (Settings.time) top.add(LocalTime.now().format(CLOCK));
        if (!top.isEmpty()) {
            top.add(client.getCurrentServerEntry() != null
                    ? client.getCurrentServerEntry().address : "одиночная игра");
        }

        int y = 4;
        if (Settings.title || !top.isEmpty()) {
            String info = String.join("  |  ", top);
            int titleWidth = Settings.title ? client.textRenderer.getWidth("cheburek") : 0;
            int gap = Settings.title && !top.isEmpty() ? 12 : 0;
            int width = titleWidth + gap + client.textRenderer.getWidth(info);
            panel(context, 4, y, width + 12, 17);
            if (Settings.title) drawGradient(context, client, "cheburek", 10, y + 5);
            context.drawTextWithShadow(client.textRenderer, info, 10 + titleWidth + gap, y + 5, WHITE);
            y += 22;
        }

        // координаты в правом нижнем углу
        if (Settings.coords) {
            String xyz = "XYZ: " + client.player.getBlockX() + " " + client.player.getBlockY()
                    + " " + client.player.getBlockZ();
            int width = client.textRenderer.getWidth(xyz) + 12;
            int left = context.getScaledWindowWidth() - width - 4;
            int topY = context.getScaledWindowHeight() - 20;
            panel(context, left, topY, width, 16);
            context.drawTextWithShadow(client.textRenderer, xyz, left + 6, topY + 4, Settings.theme.color(0));
        }

        List<String> lines = new ArrayList<>();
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
        if (Settings.speed) {
            lines.add(String.format("Скорость: %.1f б/с", measureSpeed(client)));
        }
        if (Settings.memory) {
            Runtime runtime = Runtime.getRuntime();
            long used = (runtime.totalMemory() - runtime.freeMemory()) / 1048576;
            lines.add("Память: " + used + " / " + runtime.maxMemory() / 1048576 + " МБ");
        }
        if (Settings.session) {
            long seconds = (System.currentTimeMillis() - START) / 1000;
            lines.add(String.format("В игре: %d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60));
        }
        for (String line : lines) {
            panel(context, 4, y, client.textRenderer.getWidth(line) + 12, 14);
            context.drawTextWithShadow(client.textRenderer, line, 10, y + 3, WHITE);
            y += 16;
        }
        y += 4;

        if (Settings.armor) {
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

        // счётчик тотемов: только показывает количество
        if (Settings.totems) {
            int count = 0;
            for (int i = 0; i < client.player.getInventory().size(); i++) {
                ItemStack stack = client.player.getInventory().getStack(i);
                if (stack.isOf(Items.TOTEM_OF_UNDYING)) count += stack.getCount();
            }
            if (count > 0) {
                context.drawItem(new ItemStack(Items.TOTEM_OF_UNDYING), 6, y);
                context.drawTextWithShadow(client.textRenderer, "x" + count, 26, y + 4, WHITE);
                y += 18;
            }
        }

        // перезарядка предметов в руках
        if (Settings.cooldowns) {
            for (ItemStack stack : new ItemStack[]{client.player.getMainHandStack(), client.player.getOffHandStack()}) {
                if (stack.isEmpty()) continue;
                float progress = client.player.getItemCooldownManager().getCooldownProgress(stack, 0f);
                if (progress <= 0f) continue;
                context.drawItem(stack, 6, y);
                context.drawTextWithShadow(client.textRenderer, (int) Math.ceil(progress * 100) + "%", 26, y + 4, WHITE);
                y += 18;
            }
        }

        // эффекты зелий с таймером
        if (Settings.effects) {
            for (StatusEffectInstance effect : client.player.getStatusEffects()) {
                String name = effect.getEffectType().value().getName().getString();
                if (effect.getAmplifier() > 0) name += " " + (effect.getAmplifier() + 1);
                int seconds = effect.getDuration() / 20;
                String left = effect.isInfinite() ? "∞" : String.format("%d:%02d", seconds / 60, seconds % 60);
                String line = name + "  " + left;
                panel(context, 4, y, client.textRenderer.getWidth(line) + 12, 14);
                context.drawTextWithShadow(client.textRenderer, line, 10, y + 3, WHITE);
                y += 16;
            }
        }
    }

    /** Блоков в секунду по горизонтали, пересчитывается 4 раза в секунду */
    private static double measureSpeed(MinecraftClient client) {
        long now = System.currentTimeMillis();
        if (now - speedTime >= 250) {
            double dx = client.player.getX() - speedX;
            double dz = client.player.getZ() - speedZ;
            // после долгой паузы старая точка уже не годится
            speed = now - speedTime < 1000 ? Math.sqrt(dx * dx + dz * dz) * 1000 / (now - speedTime) : 0;
            speedX = client.player.getX();
            speedZ = client.player.getZ();
            speedTime = now;
        }
        return speed;
    }

    /** Кнопки мыши и сколько кликов было за последнюю секунду */
    private static void drawMouse(DrawContext context, MinecraftClient client) {
        long now = System.currentTimeMillis();
        boolean left = client.options.attackKey.isPressed();
        boolean right = client.options.useKey.isPressed();
        if (left && !leftWasDown) LEFT_CLICKS.add(now);
        if (right && !rightWasDown) RIGHT_CLICKS.add(now);
        leftWasDown = left;
        rightWasDown = right;
        LEFT_CLICKS.removeIf(time -> now - time > 1000);
        RIGHT_CLICKS.removeIf(time -> now - time > 1000);

        int x = context.getScaledWindowWidth() - 62;
        int y = context.getScaledWindowHeight() / 2 + 60;
        drawKey(context, client, "L " + LEFT_CLICKS.size(), left, x, y, 28);
        drawKey(context, client, "R " + RIGHT_CLICKS.size(), right, x + 30, y, 28);
    }
}
