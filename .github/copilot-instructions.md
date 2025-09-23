# Copilot Instructions for `architecture-select-java-service`

## Project Overview
- **Purpose:** Java library template for publishing to GitHub registry. Provides core service and entity abstractions for selection logic.
- **Main Packages:**
  - `fr.tiogars.architecture.select.services`: Core service abstractions and response types.
  - `fr.tiogars.architecture.select.entities`: (Entities for selection logic; see directory for details.)

## Architecture & Patterns
- **Service Abstractions:**
  - `AbstractSelectService` defines the main service contract for selection operations.
  - `AbstractSelectOption` and `SelectServiceResponse` are key types for option/result modeling.
- **Extensibility:**
  - Extend `AbstractSelectService` to implement new selection strategies.
  - Place new service implementations in `fr.tiogars.architecture.select.services`.
- **Testing:**
  - Tests are located under `src/test/java/fr/tiogars/myentity/` (see `AppTest.java`).

## Build & Release Workflow
- **Build:**
  - Use Maven: `mvn -B package --file pom.xml`
  - GitHub Actions: `.github/workflows/build.yml` runs CI on push/PR to `main` (JDK 21, Temurin).
- **Release:**
  - Triggered manually via GitHub Actions (`release.yml`).
  - Bumps version, tags, deploys to GitHub Packages, and bumps to next snapshot.
  - To release: use GitHub UI → Actions → "Release Maven Version Package" and provide `new_version`.

## Conventions & Notes
- **Java Version:** 21 (Temurin)
- **Maven:** Standard layout; dependencies managed in `pom.xml`.
- **No project-specific code style or linting rules defined.**
- **No custom scripts or Makefiles; all automation via Maven and GitHub Actions.**

## Integration Points
- **GitHub Packages:** Artifacts are published to GitHub Packages via Maven deploy.
- **No external APIs or databases integrated by default.**

## Examples
- To add a new selection service:
  1. Create a class extending `AbstractSelectService` in `fr.tiogars.architecture.select.services`.
  2. Implement required methods and use `SelectServiceResponse` for results.

---
For more details, see `README.md` and `.github/workflows/`.
