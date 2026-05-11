# Ending evaluation overview

## When it runs
After the player picks a choice whose **next node is an ending** (empty choices list), `NodeEngineService` applies that node’s stat deltas, then calls **`EndingEvaluator.evaluate(hintedNodeId, playerState)`**. The returned **node id** becomes the **current** ending shown—ids **must exist** in `StoryNodeRepository` (same strings as `nodes.put(...)`, e.g. `frag_eg.txt`).

## Configuration (`src/main/resources/endings.properties`)
- **`ending.<id>.…`** — one section per candidate ending id. Property names after the **last** dot are attributes (`minHumanity`, `maxViolence`, `hintBonus`, …). Ids can contain dots (`frag_ev.txt`).
- **`endings.fallback`** — used if evaluation cannot pick anything sensible (default should be a real node id, e.g. `frag_eb.txt`).
- **`endings.downgradeFromMoralityBranch`** — when the story hinted **`frag_eg.txt`** or **`frag_ev.txt`** but that ending **fails its hard rules**, the engine uses this id instead (same idea as “moderate” in older designs).

## Decision flow 
1. Load criteria from `endings.properties`.
2. **Hinted ending**: if there is a matching section and **all hard constraints** pass → return that **hinted id**.
3. Else if hinted was **`frag_eg.txt`** or **`frag_ev.txt`** and failed → return **`endings.downgradeFromMoralityBranch`** (if configured and known).
4. Else among all endings that **pass hard rules**, pick the **highest soft score** (weights + optional **`hintBonus`** when candidate id equals the hinted id).
5. If nothing qualifies → **`endings.fallback`**.

Hard rules = min/max on humanity, violence, truth, totals, corruption (`violence − humanity`), imbalance. Soft weights tune tie-breaking.

## Faster local runs (typewriter only)
Story text uses a typewriter delay per character. To speed **Main** without changing code:

- **IntelliJ:** Run/Debug configuration for `com.recmode.Main` → **VM options:**  
  `-Dstory.fast=true`  
  (instant print for story body / CLI messages using `TypeWriterEffect`.)

Optional fixed delay for everyone on the team:

- `-Dstory.typewriterDelayMs=5`

