# code-coverage-quality

![Java 21](https://img.shields.io/badge/Java-21-blue)
![Gradle](https://img.shields.io/badge/Gradle-8-green)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen)
![JaCoCo](https://img.shields.io/badge/JaCoCo-Coverage-yellow)
![SpotBugs](https://img.shields.io/badge/SpotBugs-Analysis-orange)
![Checkstyle](https://img.shields.io/badge/Checkstyle-Lint-blueviolet)
![JPA / JDBC / Hibernate](https://img.shields.io/badge/JPA%20%2F%20JDBC%20%2F%20Hibernate-DB-blue)
![License: MIT](https://img.shields.io/badge/License-MIT-yellow)
![Status: Completed](https://img.shields.io/badge/Status-Completed-brightgreen)

---

## Overview

This project contains exercises and examples from a module in the **Kodilla "Automated Tester" Java course** focused on **Code Coverage & Code Quality**.

The module introduces:

### JaCoCo
- Generating coverage reports (HTML)
- Enforcing minimum coverage rules
- Testing domain classes and logic

### Checkstyle
- Static code formatting validation
- Custom rules using a `checkstyle.xml` configuration file
- Generated HTML reports

### SpotBugs
- Static code analysis
- Detecting bad practices
- HTML reports for findings

### Spring Boot + JPA
- Simple Spring Boot application
- Repositories (Task, TaskList, Many-to-Many)
- CRUD operations validated by tests

### JDBC
- Basic database manager (`DbManager`)
- SQL connection testing

### Hibernate
- Entities, relationships
- Repository tests (TaskRepository, TaskListRepository, ManyToMany repositories)

The module shows how automated quality tooling works in real Java projects and how to validate correctness with coverage and static analysis.

---

## Project Structure

```text
kodilla-code-coverage/
│ build.gradle
│ checkstyle.xml
│ gradlew / gradlew.bat
│ settings.gradle
│ structure.txt
│
├── src/main/java/com/kodilla
│   ├── CodeCoverageApplication.java
│   ├── Main.java
│   │
│   ├── jacoco/Year.java
│   │
│   ├── jdbc/DbManager.java
│   │
│   ├── spotbugs/BadCodeExample.java
│   │
│   └── hibernate
│       ├── task / tasklist / manytomany entities
│       └── repositories
│
├── src/test/java/com/kodilla
│   ├── CodeCoverageApplicationTest.java
│   ├── jdbc/DbManagerTestSuite.java
│   ├── jacoco/YearTestSuite.java
│   └── hibernate repository tests
│
└── build/
    ├── reports/
    │   ├── jacoco/
    │   ├── checkstyle/
    │   └── spotbugs/
    └── libs/
```
## Getting Started

### Requirements
- Java 21
- Gradle (wrapper included)
- IntelliJ IDEA
- MySQL (for JDBC + JPA tests)

### Run Tests
```bash
./gradlew clean test
```
### Generate JaCoCo Reports
```bash
./gradlew jacocoTestReport
```
### Dependencies

This project uses **Gradle** for build automation.

Main dependencies from `build.gradle`:

```gradle
plugins {
    id 'java'
}

group = 'com.kodilla'
version = '1.0-SNAPSHOT'

repositories {
    mavenCentral()
}

dependencies {
    testImplementation platform('org.junit:junit-bom:5.10.0')
    testImplementation 'org.junit.jupiter:junit-jupiter'
}

test {
    useJUnitPlatform()
}
```

### Explanation:

- JUnit 5 (Jupiter) – used for unit testing
- Java plugin – enables Java compilation
- Maven Central – dependency repository
- No additional external libraries are required

## Technologies Used

### JaCoCo
- Generates coverage metrics
- Configured with minimum coverage validation (`minimum = 1.0`) for methods under `com.kodilla.jacoco.*`

### SpotBugs
- Enabled with HTML reports:  
  `build/reports/spotbugs/main.html`  
  `build/reports/spotbugs/test.html`

### Checkstyle
- Configured with `checkstyle.xml`
- Reports: `build/reports/checkstyle/main.html`

### Spring Boot (Data JPA)
- Entities: Task, TaskList, TaskFinancialDetails, Employee & Company (Many-To-Many)
- Repositories: TaskRepository, TaskListRepository, CompanyRepository, EmployeeRepository

### JDBC
- `DbManager` connects to MySQL, tested in `DbManagerTestSuite`

---

## Example Features

- **Code Coverage – Year class**: Fully covered in `/jacoco`
- **Hibernate repositories**: CRUD operations tested using in-memory DB
- **JDBC manager**: Opening connections, executing SQL queries
- **Static analysis**: Checkstyle ensures consistent formatting; SpotBugs warns about bad code patterns (e.g., null dereference)

---

## Tests Overview

### Unit Tests
- Year logic verification
- DbManager connection test
- Spring Boot repository tests
- Hibernate Many-To-Many operations
- TaskList repository queries

### Integration Tests
- Spring Boot context load
- Database initialization

---

## Build & Commands

| Action                     | Command                           |
|-----------------------------|----------------------------------|
| Clean                       | `./gradlew clean`                |
| Run tests                   | `./gradlew test`                 |
| Generate JaCoCo report      | `./gradlew jacocoTestReport`     |
| Run Checkstyle              | `./gradlew checkstyleMain`       |
| Run SpotBugs                | `./gradlew spotbugsMain`         |

---

## Author

Created by: **Joanna Kamińska**  
GitHub: [https://github.com/joanna-kaminska-qa](https://github.com/joanna-kaminska-qa)

---

## Version History

- **0.2** – README added, improvements, structure cleanup
- **0.1** – Initial upload

---

## License

This project is licensed under the **MIT License**.  
See the LICENSE file for details.

---

## Acknowledgments

- Kodilla "Automated Tester" Java course materials
- JaCoCo documentation
- SpotBugs developers
- Checkstyle project
- Spring Boot community
- Hibernate ORM documentation
- MySQL Connector/J
- IntelliJ IDEA
- Stack Overflow community
