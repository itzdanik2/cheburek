package com.cheburek;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.function.BooleanSupplier;

/** Меню с разделами слева */
public class MenuScreen extends Screen {
    private static final String[] PAGES = {"Экран", "Игрок", "Цвета"};
    private int page;
    private int slot;

    public MenuScreen() {
        super(Text.literal("cheburek"));
    }

    @Override
    protected void init() {
        int left = width / 2 - 160;
        int top = height / 2 - 110;
        slot = 0;

        for (int i = 0; i < PAGES.length; i++) {
            int number = i;
            Text name = Text.literal(PAGES[i]).formatted(i == page ? Formatting.WHITE : Formatting.GRAY);
            ButtonWidget tab = ButtonWidget.builder(name, button -> {
                page = number;
                clearAndInit();
            }).dimensions(left + 8, top + 32 + i * 24, 80, 20).build();
            tab.active = i != page;
            addDrawableChild(tab);
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Готово"), button -> close())
                .dimensions(left + 8, top + 188, 80, 20).build());

        if (page == 0) {
            addToggle("Название", () -> Settings.title, () -> Settings.title = !Settings.title);
            addToggle("FPS", () -> Settings.fps, () -> Settings.fps = !Settings.fps);
            addToggle("Пинг", () -> Settings.ping, () -> Settings.ping = !Settings.ping);
            addToggle("Время", () -> Settings.time, () -> Settings.time = !Settings.time);
            addToggle("Координаты", () -> Settings.coords, () -> Settings.coords = !Settings.coords);
            addToggle("Направление", () -> Settings.direction, () -> Settings.direction = !Settings.direction);
            addToggle("Клавиши", () -> Settings.keys, () -> Settings.keys = !Settings.keys);
            addToggle("Мышь и CPS", () -> Settings.mouse, () -> Settings.mouse = !Settings.mouse);
            addToggle("Скорость", () -> Settings.speed, () -> Settings.speed = !Settings.speed);
            addToggle("Память", () -> Settings.memory, () -> Settings.memory = !Settings.memory);
            addToggle("Время игры", () -> Settings.session, () -> Settings.session = !Settings.session);
        } else if (page == 1) {
            addToggle("Броня", () -> Settings.armor, () -> Settings.armor = !Settings.armor);
            addToggle("Эффекты", () -> Settings.effects, () -> Settings.effects = !Settings.effects);
            addToggle("Перезарядка", () -> Settings.cooldowns, () -> Settings.cooldowns = !Settings.cooldowns);
            addToggle("Тотемы", () -> Settings.totems, () -> Settings.totems = !Settings.totems);
        } else {
            for (Theme theme : Theme.values()) {
                Text name = Text.literal((theme == Settings.theme ? "● " : "") + theme.title);
                addCell(name, button -> {
                    Settings.theme = theme;
                    clearAndInit();
                });
            }
        }
    }

    /** Ставит кнопку в следующую свободную клетку (два столбца) */
    private void addCell(Text name, ButtonWidget.PressAction action) {
        int x = width / 2 - 160 + 100 + (slot % 2) * 108;
        int y = height / 2 - 110 + 32 + (slot / 2) * 22;
        addDrawableChild(ButtonWidget.builder(name, action).dimensions(x, y, 104, 20).build());
        slot++;
    }

    private void addToggle(String name, BooleanSupplier state, Runnable toggle) {
        addCell(label(name, state), button -> {
            toggle.run();
            button.setMessage(label(name, state));
        });
    }

    private static Text label(String name, BooleanSupplier state) {
        boolean on = state.getAsBoolean();
        return Text.literal((on ? "● " : "○ ") + name).formatted(on ? Formatting.GREEN : Formatting.GRAY);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // сначала окно, потом кнопки поверх него
        int left = width / 2 - 160;
        int top = height / 2 - 110;
        Hud.panel(context, left, top, 320, 218);
        context.fill(left + 93, top + 8, left + 94, top + 208, Settings.theme.color(0));
        Hud.drawGradient(context, client, "cheburek", left + 24, top + 12);
        context.drawTextWithShadow(textRenderer, PAGES[page], left + 100, top + 12, Settings.theme.color(0));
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
