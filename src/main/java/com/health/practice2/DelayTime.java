package com.health.practice2;

public enum DelayTime {
    LIGHT(100, 500),      // 0.1 ~ 0.5초
    THERMOSTAT(200, 700), // 0.2 ~ 0.7초
    DOOR(300, 800);       // 0.3 ~ 0.8초

    private final int minMs;
    private final int maxMs;

    DelayTime(int minMs, int maxMs) {
        this.minMs = minMs;
        this.maxMs = maxMs;
    }

    public int getMinMs() {
        return minMs;
    }

    public int getMaxMs() {
        return maxMs;
    }

    public int getRandomDelay() {
        return minMs + (int)(Math.random() * (maxMs - minMs));
    }
}
