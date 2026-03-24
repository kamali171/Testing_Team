package com.testng.demo.tests;

import org.testng.Assert;
import org.testng.annotations.*;
import com.testng.demo.utils.ExecutionLogger;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║                   ORDER MODULE TEST CLASS                        ║
 * ╠══════════════════════════════════════════════════════════════════╣
 * ║  Demonstrates:                                                   ║
 * ║   • Group = "regression" only tests                              ║
 * ║   • dependsOnGroups — entire group dependency                    ║
 * ║   • expectedExceptions for negative testing                      ║
 * ║   • timeOut parameter on a slow test                             ║
 * ║   • invocationCount for repeated execution                       ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
public class OrderModuleTest {

    @BeforeClass(alwaysRun = true)
    public void classSetup() {
        ExecutionLogger.printDivider("@BeforeClass — OrderModuleTest");
        ExecutionLogger.logBeforeClass("Setting up Order service context...");
    }

    @AfterClass(alwaysRun = true)
    public void classTeardown() {
        ExecutionLogger.printDivider("@AfterClass — OrderModuleTest");
        ExecutionLogger.logAfterClass("Tearing down Order service context...");
    }

    @BeforeMethod(alwaysRun = true)
    public void methodSetup() {
        ExecutionLogger.logBeforeMethod("--- @BeforeMethod: Order test starting ---");
    }

    @AfterMethod(alwaysRun = true)
    public void methodTeardown() {
        ExecutionLogger.logAfterMethod("--- @AfterMethod: Order test finished ---");
    }

    // ─── Core order flow ──────────────────────────────────────────

    @Test(
        groups      = {"regression", "smoke"},
        priority    = 1,
        description = "Place a new order and verify order ID is generated"
    )
    public void testPlaceOrder() {
        ExecutionLogger.logTest("[P1] testPlaceOrder — groups: regression, smoke");
        String orderId = "ORD-" + System.currentTimeMillis();
        Assert.assertNotNull(orderId, "Order ID must not be null");
        Assert.assertTrue(orderId.startsWith("ORD-"), "Order ID must have ORD- prefix");
        ExecutionLogger.logInfo("Order placed: " + orderId);
    }

    @Test(
        groups      = {"regression"},
        priority    = 2,
        description = "Verify order status transitions from PENDING to CONFIRMED"
    )
    public void testOrderStatusUpdate() {
        ExecutionLogger.logTest("[P2] testOrderStatusUpdate — groups: regression");
        String initialStatus  = "PENDING";
        String updatedStatus  = "CONFIRMED";
        Assert.assertNotEquals(initialStatus, updatedStatus,
                "Status must change after confirmation");
        ExecutionLogger.logInfo("Status: " + initialStatus + " → " + updatedStatus);
    }

    @Test(
        groups      = {"regression"},
        priority    = 3,
        description = "Cancel an order and verify CANCELLED status",
        timeOut     = 3000   // test must complete within 3 seconds
    )
    public void testCancelOrder() throws InterruptedException {
        ExecutionLogger.logTest("[P3] testCancelOrder — timeOut=3000ms");
        Thread.sleep(500); // simulate a 500ms API call
        String status = "CANCELLED";
        Assert.assertEquals(status, "CANCELLED", "Status must be CANCELLED");
        ExecutionLogger.logInfo("Order cancelled successfully within timeout");
    }

    /**
     * invocationCount = 3  → TestNG runs this method 3 times.
     * Great for stability / flakiness checks.
     */
    @Test(
        groups          = {"regression"},
        priority        = 4,
        invocationCount = 3,
        description     = "Verify payment gateway returns idempotent response (run 3 times)"
    )
    public void testPaymentIdempotency() {
        ExecutionLogger.logTest("[P4] testPaymentIdempotency — invocationCount=3");
        String transactionId = "TXN-FIXED-001"; // same ID every time → idempotent
        Assert.assertNotNull(transactionId, "Transaction ID must exist");
        Assert.assertTrue(transactionId.startsWith("TXN-"), "Must start with TXN-");
        ExecutionLogger.logInfo("Payment idempotency check passed: " + transactionId);
    }

    /**
     * Negative test: we EXPECT an IllegalArgumentException.
     * If the exception is thrown → test PASSES.
     * If no exception → test FAILS.
     */
    @Test(
        groups             = {"regression"},
        priority           = 5,
        expectedExceptions = {IllegalArgumentException.class},
        description        = "Negative test: placing order with zero quantity should throw exception"
    )
    public void testPlaceOrderWithZeroQuantity() {
        ExecutionLogger.logTest("[P5] testPlaceOrderWithZeroQuantity — expectedExceptions");
        int quantity = 0;
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Order quantity must be greater than 0, received: " + quantity);
        }
        Assert.fail("Exception should have been thrown for quantity = " + quantity);
    }

    @Test(
        enabled     = false,
        groups      = {"regression"},
        priority    = 6,
        description = "DISABLED: Return & Refund flow — depends on payment gateway mock (WIP)"
    )
    public void testReturnAndRefund() {
        Assert.fail("This disabled test should never run");
    }
}
