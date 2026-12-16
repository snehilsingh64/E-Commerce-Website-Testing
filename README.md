# E-Commerce Website Testing

## Project Overview

This project is developed as part of the Sprint-2 On-the-Job Training (OJT) program. It focuses on testing the core functionalities of an e-commerce website using Manual Testing, Java and TestNG.

The project includes positive and negative test scenarios, input validation, authentication, product searching, checkout validation and session management.

The Java implementation demonstrates Object-Oriented Programming (OOP) concepts, particularly Abstraction and Encapsulation.

## Student Details

- **Name:** Snehil Singh
- **AF Code:** AF05376513
- **Project:** E-Commerce Website Testing
- **Sprint:** Sprint 2 – OJT

## Website Under Test

[Automation Exercise](https://www.automationexercise.com/)

## Project Objectives

- Verify the core functionalities of an e-commerce website.
- Perform positive and negative testing.
- Validate user inputs and authentication.
- Verify product listing, searching, details and prices.
- Test checkout and payment form validation.
- Verify logout and session management.
- Implement test methods using Java and TestNG.
- Demonstrate Abstraction and Encapsulation.

## Technologies and Tools Used

| Technology / Tool | Purpose |
|---|---|
| Java 25 | Programming Language |
| TestNG | Testing Framework |
| Apache Maven | Build and Dependency Management |
| Google Antigravity | Integrated Development Environment |
| Google Chrome | Manual Website Testing |
| PowerShell | Command-Line Execution |
| Git | Version Control |
| GitHub | Repository Management |

## Modules Covered

| Module | Manual Testing | Java & TestNG |
|---|---|---|
| Login | Yes | Yes |
| Registration | Yes | Yes |
| Products | Yes | Yes |
| Payment | Yes | Not Required |
| Logout | Yes | Yes |

### 1. Login Module

- Valid email format
- Invalid email format
- Empty email
- Empty password
- Both fields empty
- Unregistered email
- Successful login
- Incorrect password

### 2. Registration Module

- Valid registration
- Empty name
- Empty email
- Invalid email format
- Empty password
- Duplicate email registration
- Login after successful registration

### 3. Products Module

- Display available products
- Search existing products
- Search nonexistent products
- Verify product details
- Verify product price
- Empty product search

### 4. Payment Module

- Checkout after successful login
- Checkout without login
- Verify payment form fields
- Validate empty payment fields

The Payment module is tested manually only, according to
the project requirements. Actual payment transactions are
not performed.

### 5. Logout Module

- Successful logout
- Logout without login
- Repeated logout
- Login after logout
- Failed login does not create an active session

## OOP Concepts Implemented

### Abstraction

Abstraction is implemented using interfaces that define
operations without exposing their internal implementation.

Interfaces used:

- Authentication.java
- Registration.java
- ProductService.java

Their implementations are provided through separate service
classes.

### Encapsulation

Encapsulation is implemented using private fields and
controlled access through public methods.

Examples:

- Private user account information in UserAccount.java
- Private account storage in AccountStore.java
- Private product information in Product.java
- Private session state in AuthenticationService.java

## Project Structure

```text
ecommerce-testing/
├── .gitignore
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/ecommerce/
    │           ├── model/
    │           │   ├── AccountStore.java
    │           │   ├── Product.java
    │           │   └── UserAccount.java
    │           └── service/
    │               ├── Authentication.java
    │               ├── AuthenticationService.java
    │               ├── ProductService.java
    │               ├── ProductServiceImpl.java
    │               ├── Registration.java
    │               └── RegistrationService.java
    └── test/
        └── java/
            └── com/ecommerce/
                ├── login/
                │   └── LoginTest.java
                ├── registration/
                │   └── RegistrationTest.java
                ├── products/
                │   └── ProductsTest.java
                └── logout/
                    └── LogoutTest.java
```

## Types of Testing Performed

- Manual Functional Testing
- Positive Testing
- Negative Testing
- Unit Testing
- Integration Testing
- Regression Testing
- Session Testing

## Test Execution Results

| Module | Manual Tests Passed | TestNG Tests Passed |
|---|---:|---:|
| Login | 8 | 8 |
| Registration | 6 | 7 |
| Products | 6 | 6 |
| Payment | 4 | N/A |
| Logout | 3 | 5 |
| **Total** | **27** | **26** |

### Maven Execution Result

```text
Tests run: 26
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

All 26 TestNG tests successfully passed during the final
Maven test execution on 16 December 2026.

## Prerequisites

Before running the project, ensure that the following
software is installed:

- Java Development Kit (JDK 25)
- Apache Maven
- Git
- A Java-compatible IDE

## How to Run the Project

### Step 1: Clone the Repository

```bash
git clone https://github.com/snehilsingh64/E-Commerce-Website-Testing.git
```

### Step 2: Navigate to the Maven Project

Open the project directory containing the `pom.xml` file.

### Step 3: Verify Java and Maven Installation

```bash
java -version
mvn -version
```

### Step 4: Execute All Tests

```bash
mvn clean test
```

### Step 5: Execute an Individual Module

```bash
mvn "-Dtest=LoginTest" test
mvn "-Dtest=RegistrationTest" test
mvn "-Dtest=ProductsTest" test
mvn "-Dtest=LogoutTest" test
```

### Step 6: View Test Reports

The generated TestNG and Maven Surefire reports can be
found in:

```text
target/surefire-reports/
```

## Testing Observations

- Searching for a nonexistent product displays an empty
  results area without an explicit no-results message.
- Submitting an empty search reloads the All Products
  page on the website.

These are recorded as testing observations rather than
confirmed functional defects.

## Project Scope and Limitations

- Manual testing is performed on the Automation Exercise
  website.
- Java and TestNG tests verify local simulated
  functionalities.
- The Java tests do not directly interact with the live
  website.
- User accounts and product data are stored locally in memory.
- Selenium, API testing and database integration are not
  included in the current project scope.
- Actual payment transaction processing is not tested.

## Future Enhancements

- Expand positive and negative test scenarios.
- Improve input validation coverage.
- Improve test reporting and documentation.
- Maintain consistency between manual and simulated
  application behaviour.

## Conclusion

The E-Commerce Website Testing project successfully
demonstrates fundamental software testing techniques
using Manual Testing, Java and TestNG.

The project incorporates Abstraction and Encapsulation
to maintain reusable and organised Java code.

A total of 27 manual test cases and 26 local TestNG
test methods passed their defined expectations.

## Author

**Snehil Singh**

Sprint-2 OJT – Software Testing Project

[GitHub Profile](https://github.com/snehilsingh64)
