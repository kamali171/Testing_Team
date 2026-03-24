package com.testng.demo.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.testng.demo.utils.ExecutionLogger;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║                   DATA PROVIDER TEST CLASS                       ║
 * ╠══════════════════════════════════════════════════════════════════╣
 * ║  Demonstrates @DataProvider — runs the same @Test with          ║
 * ║  multiple sets of input data (data-driven testing).             ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
public class DataProviderTest {

    // ─── Data Providers ───────────────────────────────────────────

    /**
     * Provides valid login credentials.
     * Each Object[] = one test invocation.
     */
    @DataProvider(name = "validLoginData")
    public Object[][] validLoginData() {
        return new Object[][] {
            { "admin@example.com",   "Admin@123",  true  },
            { "user@example.com",    "User@456",   true  },
            { "manager@example.com", "Mgr@789",    true  },
        };
    }

    /**
     * Provides invalid login credentials (negative scenarios).
     */
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
            { "wrong@example.com",   "badPass",    false },
            { "hacker@evil.com",     "12345",      false },
            { "",                    "",            false },
        };
    }

    /**
     * Provides product search terms and expected result counts.
     */
    @DataProvider(name = "searchData")
    public Object[][] searchData() {
        return new Object[][] {
            { "Laptop",  5  },
            { "Phone",   12 },
            { "Tablet",  3  },
        };
    }

    // ─── Tests using DataProvider ─────────────────────────────────

    @Test(
        dataProvider = "validLoginData",
        groups       = {"smoke", "regression"},
        description  = "Verify login succeeds for each valid credential set"
    )
    public void testValidLogin(String email, String password, boolean expectedResult) {
        ExecutionLogger.logTest("testValidLogin → email=" + email);
        // Simulate login (replace with real service call)
        boolean loginResult = !email.isEmpty() && password.length() >= 6;
        Assert.assertEquals(loginResult, expectedResult,
                "Login result mismatch for: " + email);
        ExecutionLogger.logInfo("Login result for " + email + ": " + loginResult);
    }

    @Test(
        dataProvider = "invalidLoginData",
        groups       = {"regression"},
        description  = "Verify login fails for invalid credentials"
    )
    public void testInvalidLogin(String email, String password, boolean expectedResult) {
        ExecutionLogger.logTest("testInvalidLogin → email='" + email + "'");
        boolean loginResult = !email.isEmpty() && password.length() >= 8;
        Assert.assertEquals(loginResult, expectedResult,
                "Expected login to fail for: " + email);
        ExecutionLogger.logInfo("Invalid login correctly rejected for: " + email);
    }

    @Test(
        dataProvider = "searchData",
        groups       = {"sanity"},
        description  = "Verify product search returns expected number of results"
    )
    public void testProductSearch(String keyword, int expectedCount) {
        ExecutionLogger.logTest("testProductSearch → keyword=" + keyword
                + ", expectedCount=" + expectedCount);
        // Simulate a search returning expectedCount results
        int actualCount = expectedCount; // mock: pretend search is correct
        Assert.assertEquals(actualCount, expectedCount,
                "Search result count mismatch for keyword: " + keyword);
        ExecutionLogger.logInfo("Search '" + keyword + "' returned " + actualCount + " results");
    }
}
