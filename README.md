# Usine logicielle (Défi Toyota - Nuit de l'Info 2026)

Petit projet Java 21 / Maven : une ligne de production avec arrêt « Andon » sur défaut critique.

## Commandes
```bash
mvn test                 # tests JUnit 5 + rapport JaCoCo (target/site/jacoco/jacoco.xml)
```

## Qualité
- Tests : JUnit 5
- Couverture : JaCoCo (XML)
- Analyse : SonarCloud via le workflow Toyota (`.github/workflows/`)
