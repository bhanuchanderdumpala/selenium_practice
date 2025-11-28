package com.orangehrm.utils;

public class WaitUtil {
    public static void sleepMillis(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void shortPause() {
        sleepMillis(2000);
    }
}

