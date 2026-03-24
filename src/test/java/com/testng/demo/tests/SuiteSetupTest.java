package com.testng.demo.tests;

import com.testng.annotations.AfterSuite;
import com.testng.annotations.BeforeSuite;
import com.testng.demo.utils.ExecutionLogger;

/**
 * ╔══════════════════════════════════════════════════════╗
 * ║          ANNOTATION: @BeforeSuite / @AfterSuite      ║
 * ╠══════════════════════════════════════════════════════╣
 * ║  @BeforeSuite — runs ONCE before the entire suite    ║
 * ║  @AfterSuite  — runs ONCE after  the entire suite    ║
 * ╚══════════════════════════════════════════════════════╝
 *
 * Typical use: global setup (DB connections, config loading,
 *              browser driver factories, report initialisation).
 */
public class SuiteSetupTest {

    @BeforeSuite(alwaysRun = true)
    public void globalSetup() {
        ExecutionLogger.printDivider("@BeforeSuite — GLOBAL SETUP");
        ExecutionLogger.logSuite("Loading application configuration...");
        ExecutionLogger.logSuite("Initialising test data store...");
        ExecutionLogger.logSuite("Setting up report directory...");
        ExecutionLogger.logSuite("@BeforeSuite COMPLETE ✔");
    }

    @AfterSuite(alwaysRun = true)
    public void globalTeardown() {
        ExecutionLogger.printDivider("@AfterSuite — GLOBAL TEARDOWN");
        ExecutionLogger.logSuite("Closing database connections...");
        ExecutionLogger.logSuite("Flushing Extent Report to disk...");
        ExecutionLogger.logSuite("Cleaning temporary files...");
        ExecutionLogger.logSuite("@AfterSuite COMPLETE ✔");
    }
}
