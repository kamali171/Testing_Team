package com.testng.demo.tests;

import org.testng.Assert;
import org.testng.annotations.*;
import com.testng.demo.utils.ExecutionLogger;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║                   USER MODULE TEST CLASS                         ║
 * ╠══════════════════════════════════════════════════════════════════╣
 * ║  Demonstrates:                                                   ║
 * ║   • @BeforeTest / @AfterTest                                     ║
 * ║   • @BeforeClass / @AfterClass                                   ║
 * ║   • @BeforeMethod / @AfterMethod                                 ║
 * ║   • @Test with groups, priority, description, enabled flag       ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
public class UserModuleTest {

    // ═══════════════════════════════════════════════════════════════
    // @BeforeTest / @AfterTest
    // Runs before/after each <test> block in testng.xml
    // ═══════════════════════════════════════════════════════════════

    @BeforeTest(alwaysRun = true)
    public void beforeTest() {
        ExecutionLogger.printDivider("@BeforeTest — UserModuleTest");
        ExecutionLogger.logBeforeTest("Setting up environment for the <test> block");
        ExecutionLogger.logBeforeTest("Loading user test fixtures from JSON...");
    }

    @AfterTest(alwaysRun = true)
    public void afterTest() {
        ExecutionLogger.printDivider("@AfterTest — UserModuleTest");
        ExecutionLogger.logAfterTest("Tearing down <test> block resources");
        ExecutionLogger.logAfterTest("Clearing session cache...");
    }

    // ═══════════════════════════════════════════════════════════════
    // @BeforeClass / @AfterClass
    // Runs once per class instantiation
    // ═══════════════════════════════════════════════════════════════

    @BeforeClass(alwaysRun = true)
    public void classSetup() {
        ExecutionLogger.printDivider("@BeforeClass — UserModuleTest");
        ExecutionLogger.logBeforeClass("Instantiating UserService...");
        ExecutionLogger.logBeforeClass("Opening DB connection for User module...");
    }

    @AfterClass(alwaysRun = true)
    public void classTeardown() {
        ExecutionLogger.printDivider("@AfterClass — UserModuleTest");
        ExecutionLogger.logAfterClass("Closing DB connection for User module...");
        ExecutionLogger.logAfterClass("Releasing UserService resources...");
    }

    // ═══════════════════════════════════════════════════════════════
    // @BeforeMethod / @AfterMethod
    // Runs before & after EACH @Test method in this class
    // ═══════════════════════════════════════════════════════════════

    @BeforeMethod(alwaysRun = true)
    public void methodSetup() {
        ExecutionLogger.logBeforeMethod("--- @BeforeMethod: resetting test state ---");
    }

    @AfterMethod(alwaysRun = true)
    public void methodTeardown() {
        ExecutionLogger.logAfterMethod("--- @AfterMethod: cleaning up after test ---");
    }

    // ═══════════════════════════════════════════════════════════════
    // @Test methods — SMOKE group  (priority 1 → 2 → 3)
    // ═══════════════════════════════════════════════════════════════

    @Test(
        groups       = {"smoke", "regression"},
        priority     = 1,
        description  = "Verify the user registration endpoint returns HTTP 201"
    )
    public void testUserRegistration() {
        ExecutionLogger.logTest("[P1] testUserRegistration — groups: smoke, regression");
        // Simulated assertion
        String responseStatus = "CREATED";
        Assert.assertEquals(responseStatus, "CREATED",
                "Registration should return CREATED status");
        ExecutionLogger.logInfo("User registered successfully with status: " + responseStatus);
    }

    @Test(
        groups       = {"smoke", "regression"},
        priority     = 2,
        description  = "Verify login returns a valid JWT token"
    )
    public void testUserLogin() {
        ExecutionLogger.logTest("[P2] testUserLogin — groups: smoke, regression");
        String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.demo";
        Assert.assertNotNull(token, "JWT token must not be null");
        Assert.assertTrue(token.startsWith("ey"), "Token should start with 'ey' (JWT)");
        ExecutionLogger.logInfo("Login successful. Token: " + token.substring(0, 20) + "...");
    }

    @Test(
        groups       = {"smoke"},
        priority     = 3,
        description  = "Verify user profile is returned correctly after login"
    )
    public void testGetUserProfile() {
        ExecutionLogger.logTest("[P3] testGetUserProfile — groups: smoke");
        String username = "john_doe";
        String email    = "john@example.com";
        Assert.assertNotNull(username, "Username must not be null");
        Assert.assertTrue(email.contains("@"), "Email must contain @");
        ExecutionLogger.logInfo("Profile fetched — user: " + username + ", email: " + email);
    }

    // ═══════════════════════════════════════════════════════════════
    // @Test methods — REGRESSION group  (priority 4 → 5)
    // ═══════════════════════════════════════════════════════════════

    @Test(
        groups       = {"regression"},
        priority     = 4,
        description  = "Verify password update flow"
    )
    public void testUpdatePassword() {
        ExecutionLogger.logTest("[P4] testUpdatePassword — groups: regression");
        boolean updateSuccess = true;
        Assert.assertTrue(updateSuccess, "Password update must succeed");
        ExecutionLogger.logInfo("Password updated successfully");
    }

    @Test(
        groups       = {"regression"},
        priority     = 5,
        description  = "Verify account deletion and logout"
    )
    public void testDeleteUserAccount() {
        ExecutionLogger.logTest("[P5] testDeleteUserAccount — groups: regression");
        String httpStatus = "204 No Content";
        Assert.assertTrue(httpStatus.contains("204"), "Deletion should return 204");
        ExecutionLogger.logInfo("Account deleted. HTTP Status: " + httpStatus);
    }

    // ═══════════════════════════════════════════════════════════════
    // @Test — DISABLED test  (enabled = false)
    // This test is intentionally skipped to demonstrate the feature.
    // ═══════════════════════════════════════════════════════════════

    @Test(
        enabled      = false,
        groups       = {"regression"},
        priority     = 6,
        description  = "DISABLED: OAuth2 integration test (pending implementation)"
    )
    public void testOAuthLogin() {
        // This method will NEVER run because enabled = false
        ExecutionLogger.logSkipped("testOAuthLogin — This line should never print!");
        Assert.fail("This test should have been skipped!");
    }
}
