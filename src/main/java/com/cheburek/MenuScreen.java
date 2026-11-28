package com.cheburek;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.function.BooleanSupplier;

/** Меню: включает и выключает элементы HUD */
public class MenuScreen extends Screen {
    public MenuScreen() {
        super(Text.literal("cheburek"));
    }

    @Override
    protected void init() {
        int y = height / 2 - 90;
        addToggle(y, "Название", () -> Settings.title, () -> Settings.title = !Settings.title);
        addToggle(y + 24, "FPS", () -> Settings.fps, () -> Settings.fps = !Settings.fps);
        addToggle(y + 48, "Координаты", () -> Settings.coords, () -> Settings.coords = !Settings.coords);
        addToggle(y + 72, "Направление", () -> Settings.direction, () -> Settings.direction = !Settings.direction);
        addToggle(y + 96, "Время", () -> Settings.time, () -> Settings.time = !Settings.time);
        addToggle(y + 120, "Броня", () -> Settings.armor, () -> Settings.armor = !Settings.armor);
        addDrawableChild(ButtonWidget.builder(themeLabel(), button -> {
            Settings.theme = Settings.theme.next();
            button.setMessage(themeLabel());
        }).dimensions(width / 2 - 100, y + 144, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Готово"), button -> close())
                .dimensions(width / 2 - 100, y + 172, 200, 20).build());
    }

    private void addToggle(int y, String name, BooleanSupplier state, Runnable toggle) {
        addDrawableChild(ButtonWidget.builder(label(name, state), button -> {
            toggle.run();
            button.setMessage(label(name, state));
        }).dimensions(width / 2 - 100, y, 200, 20).build());
    }

    private static Text label(String name, BooleanSupplier state) {
        return Text.literal(name + ": " + (state.getAsBoolean() ? "ВКЛ" : "ВЫКЛ"));
    }

    private static Text themeLabel() {
        return Text.literal("Цвет: " + Settings.theme.title);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        int x = width / 2 - textRenderer.getWidth("cheburek") / 2;
        Hud.drawGradient(context, client, "cheburek", x, height / 2 - 104);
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
