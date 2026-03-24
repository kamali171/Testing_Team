package com.testng.demo.utils;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class to log execution flow with timestamps and visual formatting.
 * This makes it easy to trace the order of TestNG annotations during a demo.
 */
public class ExecutionLogger {

    private static final String RESET  = "\u001B[0m";
    private static final String GREEN  = "\u001B[32m";
    private static final String CYAN   = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED    = "\u001B[31m";
    private static final String BLUE   = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    public static void logSuite(String message) {
        log("🟣 [SUITE    ]", message, PURPLE);
    }

    public static void logBeforeTest(String message) {
        log("🔵 [B-TEST   ]", message, BLUE);
    }

    public static void logAfterTest(String message) {
        log("🔵 [A-TEST   ]", message, BLUE);
    }

    public static void logBeforeClass(String message) {
        log("🟢 [B-CLASS  ]", message, GREEN);
    }

    public static void logAfterClass(String message) {
        log("🟢 [A-CLASS  ]", message, GREEN);
    }

    public static void logBeforeMethod(String message) {
        log("🟡 [B-METHOD ]", message, YELLOW);
    }

    public static void logAfterMethod(String message) {
        log("🟡 [A-METHOD ]", message, YELLOW);
    }

    public static void logTest(String message) {
        log("✅ [TEST     ]", message, CYAN);
    }

    public static void logSkipped(String message) {
        log("⏭️  [SKIPPED  ]", message, RED);
    }

    public static void logInfo(String message) {
        log("ℹ️  [INFO     ]", message, RESET);
    }

    private static void log(String prefix, String message, String color) {
        String time = LocalTime.now().format(FORMATTER);
        System.out.printf("%s[%s] %s %s%s%n", color, time, prefix, message, RESET);
    }

    public static void printDivider(String label) {
        System.out.println(CYAN);
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("  " + label);
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.print(RESET);
    }
}
