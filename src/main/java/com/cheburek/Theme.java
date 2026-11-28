package com.cheburek;

/** Цветовые темы: переход между двумя цветами */
public enum Theme {
    TOXIC("Токсик", 0x39FF14, 0xD4FF00),
    ORANGE("Апельсин", 0xFF9A1F, 0xFFE259),
    PURPLE("Фиолет", 0x8A5CFF, 0xFF6BD6),
    OCEAN("Океан", 0x2BC0FF, 0x4DFFB8),
    FIRE("Огонь", 0xFF3B3B, 0xFFB02E),
    ICE("Лёд", 0x9AD8FF, 0xFFFFFF),
    LAVENDER("Лаванда", 0xB45CFF, 0xE4C6FF),
    NEON("Неон", 0xFF2BD6, 0x2BFFF2),
    SAKURA("Сакура", 0xFF8FB8, 0xFFE3EE),
    BLOOD("Рубин", 0xB00020, 0xFF5C6C),
    GOLD("Золото", 0xFFB300, 0xFFF1A8),
    EMERALD("Изумруд", 0x00A86B, 0x8CFFCB),
    SAPPHIRE("Сапфир", 0x2447FF, 0x7FC8FF),
    SUNSET("Закат", 0xFF5E3A, 0x9B4DFF),
    MINT("Мята", 0x7DFFD4, 0xE8FFF7),
    MONO("Монохром", 0x808080, 0xFFFFFF);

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
