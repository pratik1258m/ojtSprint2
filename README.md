# E-Commerce Website — Sprint-2 QA & Automation Project

A minimal, clean **Java + Maven + TestNG + Manual Testing** project covering core E-Commerce workflows (**Registration**, **Login**, **Products**, **Payment**, and **Logout**), built for Eclipse IDE and Maven CLI.

| Field | Details |
|---|---|
| **Student Name** | Pratik Mishra |
| **AF Code** | `AF05376490` |
| **Tech Stack** | Java 21, Maven, TestNG `7.12.0`, Excel QA |
| **IDE** | Eclipse IDE (`JavaSE-21`) |

## Project Structure

```text
ecommerce/
├── src/main/java/ecommerce/
│   ├── Ecommerce.java                               # Core E-Commerce logic using OOP POJOs
│   ├── Payment.java                                 # Payment POJO
│   ├── Product.java                                 # Product POJO
│   └── User.java                                    # User POJO
├── src/main/resources/
├── src/test/java/ecommerce/
│   └── EcommerceTest.java                           # TestNG suite (@BeforeMethod, @Test, @AfterMethod)
├── src/test/resources/
├── Ecommerce_Sprint2_TestCases_And_BugReport.xlsx   # 15 Manual Test Cases (Sheet1) & 5 Defects (Bug Reports)
├── Ecommerce_Sprint2_Documentation.pdf              # 5-Page Professional Project Documentation
└── pom.xml                                          # Maven configuration (Java 21 + TestNG)
```

## Modules & Test Coverage

- **Automated (TestNG)**: `testRegistration`, `testLogin`, `testProducts`, `testLogout` (**4/4 passing**)
- **Manual Testing (`Sheet1`)**: 15 test cases across Registration, Login, Products, Payment, and Logout (`10 PASS`, `5 FAIL`, `66.7%` pass rate)
- **Bug Reports (`Bug Reports`)**: 5 defects (`BUG_001`–`BUG_005`) linked directly to failed test cases

## Run Tests

```bash
mvn clean test
```

## Import & Export in Eclipse

1. **Import**: `File -> Import -> Maven -> Existing Maven Projects` -> select the repository folder -> `Finish`.
2. **Run**: Right-click `pom.xml` -> `Run As -> Maven test`.
3. **Export**: Right-click project `ecommerce` -> `Export -> General -> Archive File` (`.zip`) -> `Finish`.
