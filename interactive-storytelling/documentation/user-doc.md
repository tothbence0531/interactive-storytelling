# Interactive Storytelling — User Guide

> **Team Menyetek**

Interactive Storytelling is a Java-based CLI game where your choices shape a branching narrative. You play through story scenes, make decisions, and uncover one of four possible endings — all driven by a hidden morality system that quietly judges every move you make.

---

## Quick Start

### Requirements

- **Java 21+** — [adoptium.net](https://adoptium.net) (check with `java -version`)
- **Maven** _(only if building from source)_

### Running the game

**Option A — JAR file**

```bash
java -jar interactive-storytelling.jar
```

**Option B — VS Code**
Open the project folder, then click **Run** (▷) on `Main.java`, or press `F5`.

**Option C — Maven**

```bash
mvn compile exec:java
```

On first launch you will see an ASCII intro banner, the list of available commands, and the opening scene.

---

## How to Play

Each scene (called a **node**) shows you story text followed by numbered choices. Type a number and press `Enter` to continue.

```
The path splits ahead. A village to the left, a dark forest to the right.

1) Head towards the village
2) Enter the dark forest

> 1
Available files:
 - start.txt (choice: something)
 - path.txt <- current file

> open

You walk towards the flickering lanterns...
```

Between nodes, the game may trigger a **random event** — an unexpected scene with its own ASCII artwork. After it resolves, the main story continues.

---

## Commands

| Command            | What it does                    |
| ------------------ | ------------------------------- |
| `whoami`           | Show who you are                |
| `open`             | Opens the current story file    |
| `open [file-name]` | Opens a story file              |
| `list`             | Lists all available story files |
| `help`             | Lists all available commands    |
| `exit`             | Exits the game immediately      |

Commands work at any input prompt and do not affect the story or your morality score.

---

## Morality System

Every choice you make secretly adjusts a **morality score** — never shown on screen. Good, selfless choices raise it; cruel or deceptive choices lower it. The score influences:

- **Which random events appear** — high score brings less punishing events, low score brings creepier events.
- **Which ending you receive** — your final score is one of the factors that determines the outcome.

---

## Endings

There are four possible endings, determined by the story path you took and your morality score at the end.

| Ending       | How to reach it                                                |
| ------------ | -------------------------------------------------------------- |
| **Good**     | Consistently selfless choices, high morality score             |
| **Bad**      | Mixed choices, neither extreme                                 |
| **Very Bad** | Very low morality combined with poor strategic choices         |
| **Villain**  | Cruel/deceptive choices, low morality, but objectives achieved |

To see all endings, simply replay and choose differently.

---

## ASCII Art

ASCII artwork appears at **random events** and **ending nodes**. For the best display:

- Use a terminal in full-screen mode

---

## Troubleshooting

**`java` is not recognized**
Java is not installed or not on your PATH. Install it from [adoptium.net](https://adoptium.net) and restart your terminal.

**JAR does nothing when double-clicked**
JAR files must be launched from a terminal with `java -jar`. Double-clicking will not work.

---

## Glossary

| Term           | Meaning                                                |
| -------------- | ------------------------------------------------------ |
| Node           | A single scene in the story                            |
| Choice         | A numbered option at a node                            |
| Branch         | A story path created by a series of choices            |
| Morality Score | A hidden number tracking good vs. evil decisions       |
| Random Event   | An unscripted scene triggered between nodes            |
| Ending Node    | The final scene of a story branch                      |
| CLI            | Command-Line Interface — the terminal the game runs in |
