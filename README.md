# Copy Simple Reference IDEA Plugin

IntelliJ IDEA plugin that adds a Java-only action:

- `Copy / Paste Special` -> `Copy Simple Reference`

It behaves like `Copy Reference`, but removes the package prefix from the outermost top-level class.

Example:

- `com.foo.Bar.Nested.Baz.x` -> `Bar.Nested.Baz.x`

## Requirements

- IntelliJ IDEA: `2025.1+`
- Java: `21`

## Development

```bash
./gradlew build
./gradlew test
./gradlew runIde
```

## License

Licensed under the Apache License 2.0. See [`LICENSE`](./LICENSE).
