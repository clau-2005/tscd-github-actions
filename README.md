# tscd-github-actions

Repositorio de las prácticas de GitHub Actions de TSCD (ULPGC), sobre el proyecto `pathfinder` (rutas mínimas con Dijkstra y JGraphT).

| Workflow | Práctica | Contenido |
|---|---|---|
| `.github/workflows/ci.yml` | Integración continua | Jobs `archetype` → `build` → `coverage-check` con outputs y artefactos, umbral de cobertura del 80 %, matriz de compatibilidad y pasos condicionados a la rama principal o a pull request. |
| `.github/workflows/contexts.yml` | Variables de contexto | Inspección segura de los contextos `github`, `env`, `vars`, `job`, `steps`, `runner`, `secrets` e `inputs`, ejecución manual con inputs y condiciones por evento y sistema operativo. |

Construcción local: `mvn clean verify` (informe en `target/site/jacoco/index.html`).
