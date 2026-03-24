package com.testng.demo.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.testng.ITestContext;
import com.testng.ITestListener;
import com.testng.ITestResult;
import com.testng.demo.utils.ExtentReportManager;
import com.testng.demo.utils.ExecutionLogger;

/**
 * Custom TestNG Listener that:
 * 1. Hooks into the test lifecycle via ITestListener
 * 2. Logs each event to the console
 * 3. Creates Extent Report entries automatically
 */
public class TestNGListener implements ITestListener {

    // ─── Suite-level (via ITestContext) ──────────────────────────────────────

    @Override
    public void onStart(ITestContext context) {
        ExecutionLogger.printDivider("TEST CONTEXT STARTED: " + context.getName());
        ExtentReportManager.getInstance(); // initialise report
    }

    @Override
    public void onFinish(ITestContext context) {
        ExecutionLogger.printDivider("TEST CONTEXT FINISHED: " + context.getName());
        ExecutionLogger.logInfo("Passed : " + context.getPassedTests().size());
        ExecutionLogger.logInfo("Failed : " + context.getFailedTests().size());
        ExecutionLogger.logInfo("Skipped: " + context.getSkippedTests().size());
        ExtentReportManager.flush();
    }

    // ─── Test-method level ────────────────────────────────────────────────────

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String className = result.getTestClass().getName();

        ExecutionLogger.logTest("▶ Starting: " + testName
                + "  (class: " + simpleClass(className) + ")");

        ExtentTest test = ExtentReportManager.getInstance()
                .createTest(testName, result.getMethod().getDescription());

        // Tag groups in the report
        String[] groups = result.getMethod().getGroups();
        for (String g : groups) {
            test.assignCategory(g);
        }

        ExtentReportManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExecutionLogger.logTest("✅ PASSED : " + result.getMethod().getMethodName());
        ExtentReportManager.getTest().log(Status.PASS, "Test PASSED");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExecutionLogger.logTest("❌ FAILED : " + result.getMethod().getMethodName());
        ExtentReportManager.getTest().log(Status.FAIL,
                "Test FAILED — " + result.getThrowable().getMessage());
        ExtentReportManager.getTest().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExecutionLogger.logSkipped("⏭  SKIPPED: " + result.getMethod().getMethodName());
        ExtentReportManager.getTest()
                .log(Status.SKIP, "Test SKIPPED — marked enabled=false or dependency failed");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ExecutionLogger.logTest("⚠️  WITHIN SUCCESS % : " + result.getMethod().getMethodName());
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private String simpleClass(String fullClassName) {
        String[] parts = fullClassName.split("\\.");
        return parts[parts.length - 1];
    }
}
