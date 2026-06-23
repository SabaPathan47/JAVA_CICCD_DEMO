# Java CI/CD Demo Project

A simple Java Maven project to practice CI/CD pipelines using GitHub Actions.

![Java CI/CD Pipeline](https://github.com/YOUR_USERNAME/java-cicd-demo/actions/workflows/java-cicd.yml/badge.svg)

---

## Project Structure

```
java-cicd-demo/
├── src/
│   ├── main/java/com/demo/
│   │   ├── App.java             ← Main entry point
│   │   └── Calculator.java      ← Calculator logic
│   └── test/java/com/demo/
│       └── CalculatorTest.java  ← Unit tests (JUnit 5)
├── .github/
│   └── workflows/
│       └── java-cicd.yml        ← GitHub Actions pipeline
├── pom.xml                      ← Maven config
└── README.md
```

---

## How to Run Locally

### Build the project
```bash
mvn clean compile
```

### Run tests
```bash
mvn test
```

### Package into JAR
```bash
mvn package
```

### Run the JAR
```bash
java -jar target/java-cicd-demo-1.0.0.jar
```

---

## CI/CD Pipeline

The pipeline has 3 jobs:

| Job | What it does |
|-----|-------------|
| **Build & Test** | Compiles code, runs unit tests, creates JAR |
| **Code Quality** | Verifies the full project |
| **Deploy** | Runs the app (triggers only on push to main) |

### Pipeline triggers:
- Every **push** to `main` branch
- Every **pull request** to `main` branch

---

## Technologies Used
- Java 21
- Maven
- JUnit 5
- GitHub Actions
