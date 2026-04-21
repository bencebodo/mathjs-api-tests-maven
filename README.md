# MathJS API Test Automation Framework

A robust, enterprise-grade Java test automation framework designed to validate the **MathJS REST API**. This project demonstrates modern automation practices, including multi-module Maven architecture, design patterns, and advanced JUnit 5 features.

## Key Features

* **Multi-Module Architecture:** Separated concerns into `mathjs-core`, `mathjs-infrastructure`, and `mathjs-tests` modules for maximum maintainability and clean dependency management.
* **Design Patterns:** Implements the **Strategy Pattern** for handling various math operations (Addition, Subtraction, Square Root, etc.) and a **Factory Pattern** for dependency injection.
* **Data-Driven Testing:** Extensive use of JUnit 5 `@ParameterizedTest` with `@CsvSource` to achieve high test coverage with minimal, readable code.
* **Fluent API Client:** Built with **RestAssured**, featuring a fluent interface, global request specifications, and automatic JSON serialization.
* **Advanced Logging:** Custom **JUnit 5 Extension** (`TestWatcher` & `AfterEachCallback`) providing structured, Serilog-style logging (Pass/Fail/Debug status) directly to the console.
* **Robust Error Handling:** Custom logic to handle both valid JSON responses and raw text error messages (e.g., 400 Bad Request) from the API.

## Tech Stack

* **Language:** Java 21
* **Build Tool:** Maven
* **Testing Framework:** JUnit 5 (Jupiter)
* **API Client:** RestAssured
* **JSON Processing:** Jackson (ObjectMapper)
* **Logging:** SLF4J with Logback
* **Boilerplate Reduction:** Project Lombok

## Project Structure

```text
mathjs-api-tests/
├── mathjs-core/             # Shared interfaces, models (Records), and enums
├── mathjs-infrastructure/   # API Client implementation and Operation Strategies
└── mathjs-tests/            # Test suites, BaseTest, and Test Extensions (Watchers)
```
## Setup & Installation

1. Prerequisites:
   - JDK 21 or higher installed.
   - Maven installed and added to your system PATH.

2. Clone the repository:
    ```bash
   git clone https://github.com/your-username/mathjs-api-tests.git
   
   cd mathjs-api-tests
   ```

3. Install dependencies:
    ```bash
   mvn clean install -DskipTests
   ```