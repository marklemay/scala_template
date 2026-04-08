# Scala Sample Project Template

A Scala 3 project template.  Hopeuflly setup for vibe coding.

## Features

* **Mill Build Tool** - Using Scala build script (not YAML)
* **Property-Based Testing** - ScalaCheck for comprehensive test coverage
* **Worksheet Examples** - Interactive Scala worksheets for exploration
* **Scalafix** - Automated linting and refactoring
* **Scalafmt** - Consistent code formatting
* **Metals MCP** - Language server with Model Context Protocol support
* **GitHub Actions** - Ready for CI/CD
* **IDE Support** - Configured for VS Code and IntelliJ

## Project Structure

```
sample_scala_project/
├── build.mill               # Mill build configuration (Scala DSL)
├── mill / mill.bat          # Mill build tool executables
├── .scalafmt.conf           # Code formatting rules
├── .scalafix.conf           # Linting and refactoring rules
├── .mcp.json                # MCP server configuration
├── .vscode/                 # VS Code settings
├── src/
│   ├── Foo.scala            # Sample source code
│   └── FooDemo.worksheet.sc # Interactive worksheet
└── test/
    └── src/
        └── FooTests.scala   # Unit and property-based tests
```

## Quick Start

### Prerequisites

- Java 17+ (recommended: Temurin JDK)
- VS Code with Metals extension (optional)
- IntelliJ IDEA with Scala plugin (optional)

### Common Commands

```bash
# Compile the project
./mill build.compile
# or on Windows (--no-server avoids stdin/stderr noise in non-interactive shells):
mill.bat --no-server build.compile

# Run tests
./mill build.test.testForked
# or on Windows:
mill.bat --no-server build.test.testForked

# Run the application
./mill build.run --text "Hello World"
# or on Windows:
mill.bat --no-server build.run --text "Hello World"

# Clean build artifacts
./mill clean
# or on Windows:
mill.bat --no-server clean

# Interactive Scala REPL
./mill -i build.console

# Watch mode (auto-compile on changes)
./mill -w build.compile

# List all available tasks
./mill resolve build._
# or on Windows:
mill.bat --no-server resolve build._
```

## Build Configuration

The project uses Mill with a Scala-based build definition ([build.mill](build.mill)):

```scala
object build extends ScalaModule {
  def scalaVersion = "3.7.2"

  def ivyDeps = Agg(
    ivy"com.lihaoyi::scalatags:0.13.1",  // HTML generation
    ivy"com.lihaoyi::mainargs:0.7.7"     // CLI parsing
  )

  object test extends ScalaTests with TestModule.Utest {
    def ivyDeps = Agg(
      ivy"com.lihaoyi::utest:0.9.1",           // Testing framework
      ivy"org.scalacheck::scalacheck:1.18.1"   // Property-based testing
    )
  }
}
```

## Dependencies

### Main Dependencies

- **scalatags** (0.13.1) - Type-safe HTML generation
- **mainargs** (0.7.7) - CLI argument parsing with macros

### Test Dependencies

- **utest** (0.9.1) - Lightweight, fast testing framework
- **ScalaCheck** (1.18.1) - Property-based testing for exhaustive validation

## Code Quality Tools

### Scalafmt

Automatic code formatting with the following settings:
- Scala 3 dialect
- Max column width: 100
- Automatic import sorting
- Consistent alignment

Run manually: `./mill mill.scalalib.scalafmt.ScalafmtModule/reformatAll __.sources`

### Scalafix

Linting and refactoring rules:
- No mutable variables (`var`)
- No `null` values
- No `return` statements
- Organized imports
- Functional programming best practices

The following practices are enforced:
- Immutable data structures
- Pure functions
- No side effects in expressions
- Proper error handling

## Testing Strategy

The project includes both traditional and property-based tests:

### Unit Tests (utest)

```scala
test("generateHtml wraps text in h1 tag") {
  val result = Foo.generateHtml("Hello")
  assert(result == "<h1>Hello</h1>")
}
```

### Property-Based Tests (ScalaCheck)

```scala
test("always wraps text in h1 tags") {
  checkProperty("h1 tags present") {
    forAll { (s: String) =>
      val result = Foo.generateHtml(s)
      result.startsWith("<h1>") && result.endsWith("</h1>")
    }
  }
}
```

Each property test runs 100 random test cases automatically.

## IDE Setup

### VS Code with Metals

1. Install the Metals extension
2. Open the project folder
3. Metals will automatically detect the Mill build
4. Import the build when prompted
5. MCP server starts automatically for enhanced Claude integration

### IntelliJ IDEA

1. Install the Scala plugin
2. Open project as a Mill project
3. Set JDK to Java 17+
4. Wait for indexing to complete

## Example Usage

The template includes a simple HTML generation example:

```scala
// Generate HTML
Foo.generateHtml("Hello") // <h1>Hello</h1>

// With command line
./mill build.run --text "Welcome" // Prints: <h1>Welcome</h1>
```

## Worksheets

The project includes interactive Scala worksheets ([src/FooDemo.worksheet.sc](src/FooDemo.worksheet.sc)) for experimentation. Open in VS Code with Metals or IntelliJ to evaluate code interactively.

## GitHub Actions

The project is configured for GitHub Actions CI/CD. Add a `.github/workflows/ci.yml`:

```yaml
name: CI
on: [push, pull_request]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      - uses: actions/setup-java@v3
        with:
          java-version: '17'
          distribution: 'temurin'
      - name: Compile
        run: ./mill build.compile
      - name: Test
        run: ./mill build.test.testForked
```

## MCP Integration

The project includes Metals MCP server configuration for enhanced IDE features and Claude Code integration. The server provides:

- Advanced code navigation
- Type information
- Symbol search
- Workspace-wide refactoring

## Customization

### Adding Dependencies

Edit [build.mill](build.mill) and add to `ivyDeps`:

```scala
def ivyDeps = Agg(
  ivy"com.lihaoyi::scalatags:0.13.1",
  ivy"org.your-group::your-artifact:1.0.0"
)
```

### Changing Scala Version

Update the `scalaVersion` in [build.mill](build.mill):

```scala
def scalaVersion = "3.7.2"
```

### Adding More Modules

Create additional modules in [build.mill](build.mill):

```scala
object mymodule extends ScalaModule {
  def scalaVersion = "3.7.2"
  // ... configuration
}
```

## Mill Commands Reference

| Command | Description |
|---------|-------------|
| `build.compile` | Compile main sources |
| `build.test.testForked` | Run all tests (forked JVM) |
| `build.run` | Run main method |
| `build.console` | Start Scala REPL |
| `build.assembly` | Create fat JAR |
| `build.test.testOnly <test>` | Run specific test |
| `clean` | Remove build artifacts |
| `resolve build._` | List all tasks |
| `show build.compile` | Show compile task output |

## Best Practices

This template enforces:

1. **Immutability** - No `var`, prefer `val`
2. **Type Safety** - Leverage Scala 3's type system
3. **Pure Functions** - Avoid side effects
4. **Comprehensive Testing** - Both unit and property-based tests
5. **Code Quality** - Automatic formatting and linting
6. **Modern Tooling** - Mill, Metals, ScalaCheck

## Troubleshooting

### Mill not found
Ensure `mill` is executable: `chmod +x mill`

### Compilation errors after clean
Run `./mill clean` then `./mill build.compile`

### IDE not recognizing changes
Reload the Mill build in your IDE

### Tests not found
Ensure test classes are in `test/src/` directory

## Resources

- [Mill Documentation](https://mill-build.org/)
- [Scala 3 Book](https://docs.scala-lang.org/scala3/book/introduction.html)
- [utest](https://github.com/com-lihaoyi/utest)
- [ScalaCheck User Guide](https://github.com/typelevel/scalacheck/blob/main/doc/UserGuide.md)
- [Scalafmt](https://scalameta.org/scalafmt/)
- [Scalafix](https://scalacenter.github.io/scalafix/)
- [Metals](https://scalameta.org/metals/)

## License

This template is provided as-is for use in your projects. Customize freely.
