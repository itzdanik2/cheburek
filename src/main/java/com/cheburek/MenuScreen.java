package com.cheburek;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.function.BooleanSupplier;

/** Меню: включает и выключает элементы HUD */
public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Text.literal("cheburek"));
    }

    @Override
    protected void init() {
        int left = width / 2 - 154;
        int right = width / 2 + 4;
        int y = height / 2 - 70;
        addToggle(left, y, "Название", () -> Settings.title, () -> Settings.title = !Settings.title);
        addToggle(right, y, "FPS", () -> Settings.fps, () -> Settings.fps = !Settings.fps);
        addToggle(left, y + 24, "Пинг", () -> Settings.ping, () -> Settings.ping = !Settings.ping);
        addToggle(right, y + 24, "Время", () -> Settings.time, () -> Settings.time = !Settings.time);
        addToggle(left, y + 48, "Координаты", () -> Settings.coords, () -> Settings.coords = !Settings.coords);
        addToggle(right, y + 48, "Направление", () -> Settings.direction, () -> Settings.direction = !Settings.direction);
        addToggle(left, y + 72, "Броня", () -> Settings.armor, () -> Settings.armor = !Settings.armor);
        addToggle(right, y + 72, "Клавиши", () -> Settings.keys, () -> Settings.keys = !Settings.keys);
        addToggle(left, y + 96, "Мышь и CPS", () -> Settings.mouse, () -> Settings.mouse = !Settings.mouse);
        addToggle(right, y + 96, "Эффекты", () -> Settings.effects, () -> Settings.effects = !Settings.effects);
        addToggle(left, y + 120, "Перезарядка", () -> Settings.cooldowns, () -> Settings.cooldowns = !Settings.cooldowns);
        addToggle(right, y + 120, "Тотемы", () -> Settings.totems, () -> Settings.totems = !Settings.totems);
        addDrawableChild(ButtonWidget.builder(themeLabel(), button -> {
            Settings.theme = Settings.theme.next();
            button.setMessage(themeLabel());
        }).dimensions(left, y + 152, 150, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Готово"), button -> close())
                .dimensions(right, y + 152, 150, 20).build());
    }

    private void addToggle(int x, int y, String name, BooleanSupplier state, Runnable toggle) {
        addDrawableChild(ButtonWidget.builder(label(name, state), button -> {
            toggle.run();
            button.setMessage(label(name, state));
        }).dimensions(x, y, 150, 20).build());
    }

    private static Text label(String name, BooleanSupplier state) {
        boolean on = state.getAsBoolean();
        return Text.literal((on ? "● " : "○ ") + name).formatted(on ? Formatting.GREEN : Formatting.GRAY);
    }

    private static Text themeLabel() {
        return Text.literal("Цвет: " + Settings.theme.title);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // сначала окно, потом кнопки поверх него
        int y = height / 2 - 100;
        Hud.panel(context, width / 2 - 164, y, 328, 212);
        int x = width / 2 - textRenderer.getWidth("cheburek") / 2;
        Hud.drawGradient(context, client, "cheburek", x, y + 11);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        Settings.save();
        super.close();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
