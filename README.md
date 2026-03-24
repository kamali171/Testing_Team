# 🧪 TestNG Annotation & Execution Flow Demonstrator

> **Team 1 | TestNG Fundamentals Project**

A complete Maven project demonstrating every TestNG annotation, grouping, prioritisation, and enable/disable feature — with a custom listener that auto-generates an Extent HTML report.

---

## 📁 Project Structure

```
testng-annotation-demo/
├── pom.xml
└── src/
    └── test/
        ├── java/
        │   └── com/testng/demo/
        │       ├── listeners/
        │       │   └── TestNGListener.java       ← ITestListener (console + report hooks)
        │       ├── utils/
        │       │   ├── ExecutionLogger.java      ← Coloured console logging
        │       │   └── ExtentReportManager.java  ← HTML report singleton
        │       └── tests/
        │           ├── SuiteSetupTest.java       ← @BeforeSuite / @AfterSuite
        │           ├── UserModuleTest.java       ← Full annotation lifecycle demo
        │           ├── ProductModuleTest.java    ← dependsOnMethods, disabled tests
        │           ├── OrderModuleTest.java      ← timeOut, invocationCount, expectedExceptions
        │           └── DataProviderTest.java     ← @DataProvider (data-driven)
        └── resources/
            └── testng.xml                        ← Suite XML (groups, ordering)
```

---

## 🔖 Annotations Demonstrated

| Annotation | Class | Purpose |
|---|---|---|
| `@BeforeSuite` | `SuiteSetupTest` | Runs once before all tests |
| `@AfterSuite` | `SuiteSetupTest` | Runs once after all tests |
| `@BeforeTest` | `UserModuleTest` | Runs before each `<test>` block |
| `@AfterTest` | `UserModuleTest` | Runs after each `<test>` block |
| `@BeforeClass` | All test classes | Runs once before first method in class |
| `@AfterClass` | All test classes | Runs once after last method in class |
| `@BeforeMethod` | All test classes | Runs before every `@Test` method |
| `@AfterMethod` | All test classes | Runs after every `@Test` method |
| `@Test` | All test classes | Marks a test method |
| `@DataProvider` | `DataProviderTest` | Supplies data for data-driven tests |

---

## 🏷️ Groups

| Group | Description |
|---|---|
| `smoke` | Critical path — must pass before anything else |
| `sanity` | Quick health check tests |
| `regression` | Full functional regression suite |

Run a specific group from CLI:
```bash
mvn test -Dgroups=smoke
mvn test -Dgroups=regression
mvn test -Dgroups=sanity
```

---

## ⚡ Priority Execution Order

Within `UserModuleTest`:

```
P1 → testUserRegistration
P2 → testUserLogin
P3 → testGetUserProfile
P4 → testUpdatePassword
P5 → testDeleteUserAccount
P6 → testOAuthLogin  ← SKIPPED (enabled=false)
```

---

## 🚫 Disabled Tests

| Method | Class | Reason |
|---|---|---|
| `testOAuthLogin` | `UserModuleTest` | OAuth not yet implemented |
| `testBulkProductImport` | `ProductModuleTest` | CSV parser WIP |
| `testReturnAndRefund` | `OrderModuleTest` | Payment gateway mock pending |

---

## 🔄 Execution Flow Diagram

```
@BeforeSuite
    └── @BeforeTest
            └── @BeforeClass
                    └── @BeforeMethod → @Test → @AfterMethod  (repeats per test)
            └── @AfterClass
    └── @AfterTest
@AfterSuite
```

---

## 🚀 How to Run

### Prerequisites
- Java 11+
- Maven 3.6+

### Run full suite
```bash
mvn clean test
```

### Run specific group
```bash
mvn test -Dgroups=smoke
```

### Run specific class
```bash
mvn test -Dtest=UserModuleTest
```

---

## 📊 Reports

After execution, find the HTML report at:
```
test-output/ExtentReport_<timestamp>.html
```

Open in any browser for a full visual breakdown of:
- Pass / Fail / Skip counts
- Group tags per test
- Exception stack traces
- System info (OS, Java version, TestNG version)

---

## 👥 Team 1

TestNG Fundamentals Project — Automation Testing Training
