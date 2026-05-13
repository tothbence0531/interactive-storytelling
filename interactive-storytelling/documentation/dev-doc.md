# Interactive Storytelling — Developer Guide

> **Team Menyetek** · package `com.recmode`

---

## Code Structure Overview

The project follows the **MVC pattern** in Java. `Main` bootstraps the app and hands control to `CliController`, which reads raw terminal input and delegates to `CliService`. `CliService` is the central hub: it parses input, routes commands through `ScriptManager` to the appropriate `Script`/`Service`, and handles numeric choice input by calling `NodeEngineService`. Story content lives entirely in `StoryNodeRepository` (a static map of `StoryNode` objects); the engine never hard-codes story logic. The morality system is split across `PlayerState` (runtime counters) and `EndingEvaluator` (config-driven scoring from `endings.properties`).

```
Main
 └─ CliController          (reads stdin in a loop)
     └─ CliService         (parses input, routes commands & choices)
         ├─ ScriptManager  (maps command strings → Script objects)
         │   ├─ Help / Exit / List / Open / WhoAmI
         │   └─ each Script delegates to its Service
         ├─ NodeEngineService   (story state machine)
         │   ├─ StoryNodeRepository  (all nodes, static)
         │   ├─ PlayerState          (humanity / violence / truth)
         │   ├─ EndingEvaluator      (picks ending from endings.properties)
         │   └─ RandomEventService   (morality-gated random events)
         └─ NodeView        (terminal rendering)
```

---

## Entry Points

| Location                          | What it does                                                                          |
| --------------------------------- | ------------------------------------------------------------------------------------- |
| `Main.main()`                     | Starts the intro sequence, creates the controller, enters the input loop              |
| `CliController.start()`           | Infinite loop: prints `>`, reads a line, calls `CliService.handleInput()`             |
| `CliService.handleInput()`        | Dispatches numeric input to `handleChoiceInput()` or text commands to `ScriptManager` |
| `StoryNodeRepository.loadNodes()` | Builds and returns the full `Map<String, StoryNode>` at startup                       |

---

## Key Classes

### `NodeEngineService` — story state machine

Holds the current node ID, visit history, and player state. The two main methods:

- **`makeChoice(int choiceIndex)`** — validates the 1-based index, applies morality deltas from both the current node and the chosen `Choice`, advances `currentNodeId`, resolves the ending via `EndingEvaluator` if the next node is terminal, then fires `RandomEventService`.
- **`openNode(String nodeId)`** — sets `viewingNodeId` for read-only replay; only visited nodes are accessible.

```java
StoryNode next = nodes.get(nextId);
if (next != null && next.isEndingNode()) {
    applyNodeDeltas(next);
    String resolvedEnding = resolveEnding(nextId, playerState);
    ...
}
```

### `EndingEvaluator` — config-driven ending selection

```java
public final class EndingEvaluator {
    public String evaluate(String hintedEndingId, ReadOnlyPlayerState ps) { ... }
}
```

`evaluate()` first checks whether the story-branch hint passes its hard rules (min/max bounds per stat). If not, it falls back to a weighted soft score across all endings. Config lives in `src/main/resources/endings.properties` — no code change needed to rebalance endings.

Derived stats used internally:

| Derived      | Formula                       |
| ------------ | ----------------------------- | --- | --- | --- | --- | --- | --- |
| `total`      | `humanity + violence + truth` |
| `corruption` | `violence - humanity`         |
| `imbalance`  | `                             | h-v | +   | h-t | +   | v-t | `   |

### `StoryNodeRepository` — all story content

```java
public class StoryNodeRepository { ... }
```

To add a new node: add a `nodes.put(...)` entry here. No other file needs to change. `LinkedHashMap` insertion order matters — `ListService` displays nodes in declaration order.

### `PlayerState` — morality counters

Implements both `ReadOnlyPlayerState` (read access for evaluators/views) and `PlayerStateModifier` (write access for the engine). Pass `ReadOnlyPlayerState` to anything that should not mutate state.

### `RandomEventService` — morality-gated events

`trigger()` computes a fire chance from `humanity - violence` and randomly picks an event view. Chance table:

| `morality` | fire chance |
| ---------- | ----------- |
| ≤ −3       | 60%         |
| −2 … 0     | 45%         |
| 1 … 3      | 30%         |
| ≥ 4        | 20%         |

---

## Adding a New Story Node

1. Open `StoryNodeRepository.loadNodes()`.
2. Add a `nodes.put("frag_XX.txt", new StoryNode(...))` entry.
3. Link it from another node's `Choice` by using its ID as `nextNodeId`.
4. If it is an ending node, pass an `EndingView` and an empty `choices` list; add matching criteria to `endings.properties`.

---

## Morality Score Cheat Sheet

Each `Choice` and `StoryNode` carries `(humanityDelta, violenceDelta, truthDelta)` applied when the player picks that option. Ending selection uses all three counters — not a single score — so imbalanced playthroughs produce different outcomes than uniformly good or evil ones.

---

## Running the Project

```bash
# Compile and run (Maven)
mvn compile exec:java

# Skip typewriter delay for testing
mvn compile exec:java -Dstory.fast=true

# Custom delay (milliseconds)
mvn compile exec:java -Dstory.typewriterDelayMs=10
```

---

## Troubleshooting for Developers

**`EndingEvaluator` logs "unknown node id"**
The id returned by `endings.properties` does not match any key in `StoryNodeRepository`. Check spelling — node IDs are case-sensitive filenames like `frag_eg.txt`.

**Random events never fire**
The commented-out debug block in `RandomEventService.pickEvent()` can be uncommented to force all events in sequence. Remember to re-comment before committing.

**Terminal output is garbled**
`TextStyles` uses raw ANSI escape codes. Run with a UTF-8 terminal (`chcp 65001` on Windows CMD, or use Windows Terminal).
