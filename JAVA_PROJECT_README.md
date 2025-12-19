# Petit projet Java — Calculator

Ce dépôt contient un petit projet Java Maven qui expose une classe `Calculator` avec des opérations de base et des tests JUnit.

Usage local:

```bash
mvn -B test
```

Fichiers ajoutés:
- `pom.xml` — configuration Maven
- `src/main/java/com/example/calculator/Calculator.java` — code source
- `src/test/java/com/example/calculator/CalculatorTest.java` — tests JUnit 5
- `Jenkinsfile` — pipeline minimal pour exécuter `mvn test`
