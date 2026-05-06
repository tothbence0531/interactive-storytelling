# Technical Design: Scalable StoryNode System

## 1. Overview
The goal is to create a node-based system for game storytelling that remains performant as the story graph grows.

This aligns with the existing prototype loop in `story/StoryEngine.java` (render node → list choices → pick → go next), but shifts the content to data so the story can scale without code changes.

## 2. Proposed Data Structure
To ensure scalability, I propose a decoupled architecture:

- **Node class**: a base class containing:
  - a unique **ID**
  - a **text** string (or a localization key)
  - an array/list of **connection** objects

- **Connection object**: stores:
  - the **Trigger** (player choice label)
  - the **TargetNodeID** (nullable; `null` means end)

- **State machine (StoryEngine manager)**:
  - tracks `currentNodeId`
  - resolves the current node by ID using a lookup table (e.g. `Map<String, Node>`)
  - can optionally load only the **current node and its immediate neighbors** (the nodes reachable by current choices) if story data becomes very large

Notes:
- Using IDs instead of direct object references avoids circular dependencies and makes validation easy.
- Immediate neighbors means: `for each choice in current.choices -> load node(choice.TargetNodeID)`.

## 3. Prototype Logic (Implemented)
I have developed a minimal proof-of-concept consisting of 3 nodes to demonstrate the flow:

- **Start node**: triggers the initial dialogue.
- **Choice node**: branching logic based on player input.
- **End node**: resolution of the mini-sequence.

## 4. Scalability Strategy

- **JSON serialization**: story data is stored in external JSON files rather than hardcoded in the engine to allow for easy expansion.
  - At runtime the engine loads the story into a `Map<Id, Node>` (or loads on-demand by ID).
  - A quick validation pass can check that all `TargetNodeID`s exist and that the start node exists.

- **Event-driven**: nodes communicate via events to prevent circular dependencies in the code.
  - The engine can emit events like `onEnterNode(nodeId)` and `onChoicePicked(nodeId, choiceIndex)` for UI, logging, and future features.


