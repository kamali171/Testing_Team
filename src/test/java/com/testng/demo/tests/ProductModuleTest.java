package com.testng.demo.tests;

import org.testng.Assert;
import org.testng.annotations.*;
import com.testng.demo.utils.ExecutionLogger;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║                  PRODUCT MODULE TEST CLASS                       ║
 * ╠══════════════════════════════════════════════════════════════════╣
 * ║  Demonstrates:                                                   ║
 * ║   • A second independent class with its own lifecycle hooks      ║
 * ║   • Groups: "smoke", "regression", "sanity"                      ║
 * ║   • Priority ordering within a class                             ║
 * ║   • enabled = false on a broken test                             ║
 * ║   • dependsOnMethods to chain tests                              ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
public class ProductModuleTest {

    private String productId;

    @BeforeClass(alwaysRun = true)
    public void classSetup() {
        ExecutionLogger.printDivider("@BeforeClass — ProductModuleTest");
        ExecutionLogger.logBeforeClass("Initialising ProductService...");
        ExecutionLogger.logBeforeClass("Connecting to Product catalogue DB...");
        productId = null; // will be set during testCreateProduct
    }

    @AfterClass(alwaysRun = true)
    public void classTeardown() {
        ExecutionLogger.printDivider("@AfterClass — ProductModuleTest");
        ExecutionLogger.logAfterClass("Disconnecting from Product catalogue DB...");
    }

    @BeforeMethod(alwaysRun = true)
    public void methodSetup() {
        ExecutionLogger.logBeforeMethod("--- @BeforeMethod: Product test starting ---");
    }

    @AfterMethod(alwaysRun = true)
    public void methodTeardown() {
        ExecutionLogger.logAfterMethod("--- @AfterMethod: Product test finished ---");
    }

    // ─── SANITY ───────────────────────────────────────────────────

    @Test(
        groups      = {"sanity", "smoke"},
        priority    = 1,
        description = "Verify product catalogue service is reachable"
    )
    public void testProductServiceHealth() {
        ExecutionLogger.logTest("[P1] testProductServiceHealth — groups: sanity, smoke");
        boolean serviceUp = true;
        Assert.assertTrue(serviceUp, "Product service must be healthy");
        ExecutionLogger.logInfo("Product service health check: UP");
    }

    // ─── SMOKE ────────────────────────────────────────────────────

    @Test(
        groups      = {"smoke", "regression"},
        priority    = 2,
        description = "Create a new product and capture the generated ID"
    )
    public void testCreateProduct() {
        ExecutionLogger.logTest("[P2] testCreateProduct — groups: smoke, regression");
        productId = "PROD-" + (int)(Math.random() * 10000);
        Assert.assertNotNull(productId, "Product ID must be generated");
        Assert.assertTrue(productId.startsWith("PROD-"), "ID must have PROD- prefix");
        ExecutionLogger.logInfo("Product created with ID: " + productId);
    }

    @Test(
        groups          = {"smoke", "regression"},
        priority        = 3,
        dependsOnMethods = {"testCreateProduct"},
        description     = "Retrieve the product created in the previous step"
    )
    public void testGetProductById() {
        ExecutionLogger.logTest("[P3] testGetProductById — dependsOnMethods: testCreateProduct");
        Assert.assertNotNull(productId,
                "productId must be set by testCreateProduct (dependency check)");
        String fetchedName = "Laptop Pro 15";
        Assert.assertNotNull(fetchedName, "Fetched product name must not be null");
        ExecutionLogger.logInfo("Fetched product: " + fetchedName + " (id=" + productId + ")");
    }

    // ─── REGRESSION ───────────────────────────────────────────────

    @Test(
        groups      = {"regression"},
        priority    = 4,
        description = "Update product price and validate response"
    )
    public void testUpdateProductPrice() {
        ExecutionLogger.logTest("[P4] testUpdateProductPrice — groups: regression");
        double newPrice = 1299.99;
        Assert.assertTrue(newPrice > 0, "Price must be positive");
        ExecutionLogger.logInfo("Price updated to: $" + newPrice);
    }

    @Test(
        groups      = {"regression"},
        priority    = 5,
        description = "Apply a 10% discount and validate resulting price"
    )
    public void testApplyDiscount() {
        ExecutionLogger.logTest("[P5] testApplyDiscount — groups: regression");
        double originalPrice = 1299.99;
        double discounted    = originalPrice * 0.90;
        Assert.assertTrue(discounted < originalPrice, "Discounted price must be lower");
        ExecutionLogger.logInfo(String.format(
                "Discount applied: $%.2f → $%.2f", originalPrice, discounted));
    }

    @Test(
        groups      = {"regression"},
        priority    = 6,
        description = "Delete product and verify 204 response"
    )
    public void testDeleteProduct() {
        ExecutionLogger.logTest("[P6] testDeleteProduct — groups: regression");
        String status = "204 No Content";
        Assert.assertTrue(status.contains("204"), "Delete must return 204");
        ExecutionLogger.logInfo("Product deleted successfully: " + status);
    }

    // ─── DISABLED ─────────────────────────────────────────────────

    @Test(
        enabled     = false,
        groups      = {"regression"},
        priority    = 7,
        description = "DISABLED: Bulk import test — CSV parsing not yet implemented"
    )
    public void testBulkProductImport() {
        // enabled = false → TestNG will skip this entirely
        Assert.fail("Should never execute — test is disabled");
    }
}
