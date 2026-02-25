## IDEA Plugin Specification

- Minimum compatible IntelliJ IDEA version: `2025.1`
- Build system: `Gradle` (preferably `9.x`) using `Groovy DSL` syntax
- Implementation language: plain `Java`
- Feature: add context-menu action `Copy / Paste Special -> Copy Simple Reference` for Java entities (class, field, method)
- Behavior: same as `Copy Reference`, but remove the package prefix from the outermost top-level class