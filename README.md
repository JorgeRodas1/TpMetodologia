# Feria de Emprendedores — Metodología de Sistemas II

Proyecto Java 17 con Maven desarrollado a lo largo de cuatro semanas aplicando refactorización iterativa, principios SOLID, patrón Strategy, pruebas unitarias con JUnit 5 y Mockito, TDD con cobertura JaCoCo y automatización con GitHub Actions.

## Estructura del repositorio

- `feria-emprendedores/src/main`: código fuente principal (`modelos`, `estrategias`, `servicios`, `utils` y `Main.java`).
- `feria-emprendedores/src/test`: pruebas unitarias con JUnit 5 y Mockito.
- `feria-emprendedores/pom.xml`: configuración de Java 17, dependencias de testing, Surefire y JaCoCo.
- `.github/workflows/ci.yml`: pipeline de integración continua en GitHub Actions.
- `.gitignore`: exclusión de `target/`, archivos de IDE y artefactos temporales.

## Resumen por semanas

- **Semanas 1–2**: refactorización de código duplicado, separación de responsabilidades (SRP), extensibilidad (OCP) e implementación del patrón `Strategy` para descuentos en ventas.
- **Semana 3**: pruebas unitarias con JUnit 5 y Mockito, ciclo TDD (**Rojo → Verde → Refactor**) en `contarProductosSinStock()` y reporte de cobertura con JaCoCo.
- **Semana 4**: configuración de CI/CD con GitHub Actions, limpieza del control de versiones con `.gitignore` y documentación de entrega.

## Comandos principales

Desde `feria-emprendedores/`:

- Ejecutar pruebas unitarias: `mvn test`
- Generar reporte de cobertura JaCoCo: `mvn test jacoco:report` (reporte en `target/site/jacoco/index.html`)
- Empaquetar proyecto: `mvn package -DskipTests`
