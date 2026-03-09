# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Maven-based Java application targeting Java 21. The project uses JUnit 5 for testing and is configured with standard Maven plugins for compilation, testing, and packaging.

## Build and Development Commands

### Build the project
```bash
mvn clean compile
```

### Run tests
```bash
mvn test
```

### Run a single test class
```bash
mvn test -Dtest=AppTest
```

### Run a specific test method
```bash
mvn test -Dtest=AppTest#testAppRuns
```

### Build a JAR file
```bash
mvn clean package
```

### Build a fat JAR (with all dependencies included)
```bash
mvn clean package assembly:single
```

### Run the application
```bash
java -cp target/practice-app-1.0.0.jar com.practice.App
```

### Clean build artifacts
```bash
mvn clean
```

## Project Structure

```
src/
├── main/
│   ├── java/com/practice/        # Main application source code
│   └── resources/                # Main resources (config files, etc.)
└── test/
    ├── java/com/practice/        # Test source code
    └── resources/                # Test resources
```

## Key Configuration

- **Java Version**: 21
- **Group ID**: com.practice
- **Artifact ID**: practice-app
- **Version**: 1.0.0
- **Package Structure**: com.practice
- **Test Framework**: JUnit 5

## Main Application Class

The entry point is `com.practice.App` with a `main` method. The JAR manifest is configured to point to this class.

## Adding Dependencies

Dependencies should be added to the `<dependencies>` section in `pom.xml`. Test-scoped dependencies use `<scope>test</scope>`.

Example:
```xml
<dependency>
    <groupId>org.example</groupId>
    <artifactId>library</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Common Issues

- **Repository Access**: The Maven settings mirror to Zalando's repository for releases. Maven Central is available as a fallback for downloading JUnit and other dependencies.
