# FollowMe — Swarm of Robots Simulator

A modular, extensible 2D **swarm robotics simulator** written in **Java** with a **JavaFX** graphical interface. Robots execute a custom domain-specific language (DSL) inside a 2D environment populated with labeled geometric regions, moving, signaling, following peers, and running nested control-flow loops.

Developed as a course project for **Programming Methodologies (*Metodologie di Programmazione*)** — Academic Year **2022/2023**, **University of Camerino (UNICAM)**.

---

## Key Highlights

- **Multi-Module Gradle Architecture:** Clean separation across `:utilities` (parsing), `:api` (core domain model, execution engine, I/O, controller), and `:app` (JavaFX desktop UI), managed with `buildSrc` convention plugins.
- **SOLID & Extensible Design:** Built around interfaces and bounded Java generics (`<E extends Entity, C extends Coordinates>`) so new entities, coordinate spaces, shapes, environments, and execution strategies can be added without modifying core logic.
- **Design Patterns in Practice:** Combines **Visitor**, **Command**, **Prototype**, **Strategy**, **Event-Driven Parser (Callback Handler)**, **Dependency Injection / Static Factory**, and **MVC**.
- **Interactive JavaFX Visualization:** Load custom environment shape files and robot programs at runtime, pan across the 2D plane, and step through the swarm simulation interactively.

---

## Architecture & Design Patterns

### Multi-Module Structure

| Module | Responsibility |
| :--- | :--- |
| **`:utilities`** | Lexing and parsing of robot program files and environment shape files (`FollowMeParser`, `FollowMeParserHandler`, `FollowMeShapeChecker`, `RobotCommand`, `ShapeData`). |
| **`:api`** | Core domain abstractions and implementations: entities (`Robot`), 2D geometry (`Coordinates`, `Direction`, `Shape`, `CircleShape`, `RectangleShape`), `Environment` / `Plane`, instruction AST (`Command`), execution engine (`Programm`, `ExecutorVisitor`, `Executor`), `EnvironmentLoader` / `PlaneLoader`, and `Controller`. |
| **`:app`** | JavaFX desktop application (`App`, `RobotsAppController`, `Robots.fxml`) providing toolbar controls, file pickers, keyboard shortcuts, and 2D rendering. |

### Generics & Extensibility

Core API components are parameterized with bounded type parameters:
- `Controller<E extends Entity, C extends Coordinates>`
- `Environment<E extends Entity, C extends Coordinates>`
- `EnvironmentLoader<E extends Entity, C extends Coordinates>`
- `Command<E extends Entity, C extends Coordinates>`
- `ExecutorVisitor<E extends Entity, C extends Coordinates>`
- `ProgramInterface<E extends Entity, C extends Coordinates>`
- `ShapeInterface<C extends Coordinates>` and `Shape<C extends Coordinates>`

This decouples simulation orchestration, loading, and command execution from the concrete `Robot` and `Coordinates` classes.

### Design Patterns Used

- **Visitor Pattern (Double Dispatch):** Each instruction implements `Command.execute(ExecutorVisitor<E, C>, Environment<E, C>, E)` and dispatches to the matching overloaded method on `ExecutorVisitor<E, C>`. `Executor` encapsulates the program counter (`index`), nested loop stack (`loopIndex`), and execution semantics, cleanly separating instruction data from execution behavior.
- **Command Pattern:** Every DSL instruction (`MoveCommand`, `MoveRandomCommand`, `SignalCommand`, `UnsignalCommand`, `FollowCommand`, `StopCommand`, `ContinueCommand`, `RepeatCommand`, `UntilCommand`, `DoForeverCommand`, `DoneCommand`) is reified as a `Command` object inside `Programm`.
- **Prototype Pattern:** `Programm.clone()` and `Command.clone()` create deep, independent copies of the program and stateful counters (`RepeatCommand`, `ContinueCommand`) for each robot in the swarm, preventing shared mutable state across robots.
- **Event-Driven Parser (Callback Handler):** `FollowMeParser` decouples file syntax parsing from AST construction via the `FollowMeParserHandler` interface, implemented by `Handler` to assemble a `Programm`.
- **Strategy Pattern:** `FollowMeShapeChecker` (`@FunctionalInterface`) allows injecting custom validation rules for shape definitions (with `DEFAULT_CHECKER` supporting circles and rectangles).
- **Dependency Injection & Static Factory:** `Controller` receives its `EnvironmentLoader<E, C>` and `Supplier<Environment<E, C>>` via constructor injection, with `Controller.getRobotsController()` providing the default `PlaneLoader` + `Plane::new` wiring.
- **MVC (Model–View–Controller):** `Robots.fxml` (View), `RobotsAppController` + `Controller` (Controller), and `it.unicam.cs.followme.model.*` (Model).

### SOLID Principles

- **Single Responsibility (SRP):** Parsing (`:utilities`), file-to-model loading (`io`), geometric shapes (`model.shape`), instruction data (`model.instruction`), program execution (`model.program`), and UI rendering (`:app`) live in dedicated packages and classes.
- **Open/Closed (OCP):** New shapes can extend `Shape<C>` with a custom `FollowMeShapeChecker`; new execution behaviors (e.g., logging or alternative entity types) can implement `ExecutorVisitor<E, C>`.
- **Liskov Substitution (LSP):** Concrete implementations (`Plane`, `Robot`, `CircleShape`, `RectangleShape`, concrete `Command`s) are interchangeable through their supertype contracts.
- **Interface Segregation (ISP):** Small, focused interfaces (`Entity`, `ShapeInterface`, `ProgramInterface`, `EnvironmentLoader`, `FollowMeShapeChecker`, `ExecutorVisitor`).
- **Dependency Inversion (DIP):** High-level modules (`Controller`, `Programm`) depend on abstractions (`Environment`, `EnvironmentLoader`, `Command`, `ExecutorVisitor`) rather than concrete implementations.

---

## Supported DSL Syntax

### Robot Program Commands

Programs are plain-text files (case-insensitive, blank lines ignored) supporting the following instructions:

| Command | Description |
| :--- | :--- |
| `MOVE <dirX> <dirY> <speed>` | Moves in direction `(dirX, dirY)` at the given `speed`. |
| `MOVE RANDOM <x1> <x2> <y1> <y2> <speed>` | Picks a random target coordinate in `[x1, x2] × [y1, y2]`, normalizes the direction, and moves at `speed`. |
| `SIGNAL <label>` | Sets the robot's active broadcast label. |
| `UNSIGNAL <label>` | Clears the robot's label if it currently matches `<label>`. |
| `FOLLOW <label> <dist> <speed>` | Moves toward the average position of robots signaling `<label>` within distance `≤ dist` (or picks a random direction in `[-dist, dist]²` if none are in range). |
| `STOP` | Stops the robot (`speed = 0`). |
| `CONTINUE <s>` | Keeps the current direction and speed for `s` consecutive steps. |
| `REPEAT <n>` ... `DONE` | Repeats the enclosed block `n` times (supports nesting). |
| `UNTIL <label>` ... `DONE` | Repeats the enclosed block until the robot is inside a shape labeled `<label>`. |
| `DO FOREVER` ... `DONE` | Loops the enclosed block indefinitely. |

### Environment Shapes

Shape files define labeled regions on the 2D plane:

```text
<label> CIRCLE <centerX> <centerY> <radius>
<label> RECTANGLE <centerX> <centerY> <width> <height>
```

Sample files are included in `app/src/main/resources/file/shapes.txt` and `app/src/main/resources/file/program.txt`.

---

## JavaFX GUI Controls

When launching the desktop application, a swarm of **30 robots** is spawned at random coordinates upon loading a program file.

- **Upload Shapes / Upload Program:** Open `.txt` files via the toolbar file pickers (invalid syntax triggers an error dialog via `FollowMeParserException`).
- **Clear:** Resets the environment and clears all robots and shapes.
- **Next Step (`N` key or Next button):** Advances the entire swarm by one simulation step.
- **Pan Viewport (`Arrow` keys or directional toolbar buttons):** Scrolls the 2D plane by `±10 px`.

---

## Getting Started

### Prerequisites

- **JDK 17 or 18** (project uses Java `record`s, switch expressions, and JavaFX 18)
- No manual Gradle installation required (the repository includes the **Gradle Wrapper `7.6`**)

### Build & Run

```bash
# Clone the repository
git clone https://github.com/AntoMars14/followme-swarmOfRobots.git
cd followme-swarmOfRobots

# Build all modules and run unit tests
./gradlew build

# Launch the JavaFX application
./gradlew :app:run
```

### Run Tests Only

```bash
./gradlew test
```

---

## Testing

The `:api` module includes a **JUnit 5 (Jupiter 5.9.1)** unit test suite (`api/src/test/java/it/unicam/cs/followme/`) covering:

- **`ExecutorTest`** — Verifies all 11 command execution methods (`Move`, `MoveRandom`, `Signal`, `Unsignal`, `Follow`, `Stop`, `Continue`, `Repeat`, `Until`, `DoForever`, `Done`).
- **`ProgrammTest`** — Verifies program stepping (`nextStep`), completion (`hasNext`), and independent deep cloning (`clone`).
- **`PlaneTest` & `PlaneLoaderTest`** — Verifies swarm generation (30 robots), shape loading, coordinate updates, and region queries.
- **`HandlerTest`** — End-to-end parsing of a program file and simulation stepping.
- **`CircleShapeTest` & `RectangleShapeTest`** — Boundary and containment checks (`inShape`).
- **`DirectionTest` & `RobotTest`** — Vector normalization and robot state mutations.

---

## Project Structure

```text
.
├── buildSrc/                          # Shared Gradle convention plugins
├── utilities/                         # Parser, shape checker, and DSL enums/records
│   └── src/main/java/it/unicam/cs/followme/utilities/
├── api/                               # Core domain model, commands, visitor executor, I/O & tests
│   ├── src/main/java/it/unicam/cs/followme/
│   │   ├── controller/                # Generic Controller<E, C>
│   │   ├── io/                        # EnvironmentLoader<E, C>, PlaneLoader
│   │   └── model/                     # Entity, Robot, Environment, Plane, Handler
│   │       ├── instruction/           # Command<E, C> + 11 concrete commands
│   │       ├── program/               # ProgramInterface, Programm, ExecutorVisitor, Executor
│   │       └── shape/                 # ShapeInterface, Shape, CircleShape, RectangleShape
│   └── src/test/                      # JUnit 5 unit tests and test resource files
├── app/                               # JavaFX GUI application
│   └── src/main/
│       ├── java/it/unicam/cs/followme/app/
│       └── resources/                 # FXML layout, toolbar icons, sample program & shapes
├── settings.gradle
├── gradlew / gradlew.bat
└── LICENSE
```

---

## License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.  
Base parser utilities provided by Prof. Michele Loreti (University of Camerino).
