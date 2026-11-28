package com.cheburek;

/** Цветовые темы: переход между двумя цветами */
public enum Theme {
    TOXIC("Токсик", 0x39FF14, 0xD4FF00),
    ORANGE("Апельсин", 0xFF9A1F, 0xFFE259),
    PURPLE("Фиолет", 0x8A5CFF, 0xFF6BD6),
    OCEAN("Океан", 0x2BC0FF, 0x4DFFB8),
    FIRE("Огонь", 0xFF3B3B, 0xFFB02E),
    ICE("Лёд", 0x9AD8FF, 0xFFFFFF);

    public final String title;
    private final int first;
    private final int second;

    Theme(String title, int first, int second) {
        this.title = title;
        this.first = first;
        this.second = second;
    }

    /** Цвет, плавно меняющийся со временем. offset сдвигает волну */
    public int color(int offset) {
        double phase = (System.currentTimeMillis() % 3000) / 3000.0 + offset * 0.06;
        double t = (Math.sin(phase * Math.PI * 2) + 1) / 2;
        return 0xFF000000 | (mix(16, t) << 16) | (mix(8, t) << 8) | mix(0, t);
    }

    private int mix(int shift, double t) {
        int a = (first >> shift) & 0xFF;
        int b = (second >> shift) & 0xFF;
        return (int) (a + (b - a) * t);
    }

    public Theme next() {
        return values()[(ordinal() + 1) % values().length];
    }
}
