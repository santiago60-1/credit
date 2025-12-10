# Estructura actual del proyecto CoopCredit

Este documento muestra la estructura actual del proyecto tal como está en el repositorio (lista de archivos y carpetas).

> Generado automáticamente el 2025-12-09

## Resumen

- Raíz del proyecto: `coopcredit/`
- Código fuente: `src/main/java/com/coopcredit/`
- Recursos: `src/main/resources/`
- Tests: `src/test/java/`
- Build output: `target/`

## Árbol (nivel hasta 6)

```
.
.gitattributes
.gitignore
HELP.md
.idea
.idea/compiler.xml
.idea/encodings.xml
.idea/.gitignore
.idea/jarRepositories.xml
.idea/misc.xml
.idea/workspace.xml
.mvn
mvnw
mvnw.cmd
.mvn/wrapper
.mvn/wrapper/maven-wrapper.properties
pom.xml
README_ESTRUCTURA.md
src
src/main
src/main/java
src/main/java/com
src/main/java/com/coopcredit
src/main/java/com/coopcredit/application
src/main/java/com/coopcredit/CoopcreditApplication.java
src/main/java/com/coopcredit/domain
src/main/java/com/coopcredit/infrastructure
src/main/resources
src/main/resources/application.yaml
src/main/resources/db
src/main/resources/db/migration
src/main/resources/static
src/main/resources/templates
src/test
src/test/java
src/test/java/com
src/test/java/com/coopcredit
src/test/java/com/coopcredit/CoopcreditApplicationTests.java
target
target/classes
target/classes/application.yaml
target/classes/com
target/classes/com/coopcredit
target/classes/com/coopcredit/application
target/classes/com/coopcredit/application/port
target/classes/com/coopcredit/application/service
target/classes/com/coopcredit/CoopcreditApplication.class
target/classes/com/coopcredit/domain
target/classes/com/coopcredit/domain/model
target/classes/com/coopcredit/domain/service
target/classes/com/coopcredit/infrastructure
target/classes/com/coopcredit/infrastructure/adapters
target/classes/com/coopcredit/infrastructure/persistence
target/generated-sources
target/generated-sources/annotations
target/generated-test-sources
target/generated-test-sources/test-annotations
target/maven-status
target/maven-status/maven-compiler-plugin
target/maven-status/maven-compiler-plugin/compile
target/maven-status/maven-compiler-plugin/compile/default-compile
target/maven-status/maven-compiler-plugin/compile/default-compile/createdFiles.lst
target/maven-status/maven-compiler-plugin/compile/default-compile/inputFiles.lst
target/test-classes
```

## Carpetas relevantes y propósito

- `src/main/java/com/coopcredit/` — Código fuente Java organizado por paquetes:
	- `domain` — modelos y servicios de dominio
	- `application` — puertos (in/out) y casos de uso (implementaciones)
	- `infrastructure` — adaptadores y persistencia (JPA entities y repositorios)

- `src/main/resources/` — configuración (`application.yaml`), recursos estáticos y migraciones (Flyway)

- `src/test/java/` — pruebas unitarias / integración

## Siguientes pasos sugeridos

1. Revisar y limpiar archivos generados en `target/` (no versionar).
2. Si quieres, puedo generar un `PROJECT_STRUCTURE.txt` con el árbol completo y un `proposed-structure/` con una propuesta de reorganización.
3. Puedo también convertir este árbol en una sección más detallada del README con descripciones por archivo.

---

Si quieres que inserte más detalle (por ejemplo, lista de archivos Java por paquete), dime qué nivel de detalle prefieres y lo añado.

