## Interactive Storytelling

This project is a simple Java-based interactive story game where the player progresses through a branching narrative by making decisions at key points in the story. The program is designed for users who enjoy story-driven games and want to experience multiple possible outcomes based on their choices. The game demonstrates how decision trees and state tracking can be used to create dynamic storytelling.

### Semester Goals

1.  Implement a branching narrative structure using a decision tree model.
2.  Track player choices using state variables that influence future events and endings.
3.  Create four distinct playable outcomes: very good, moderate, villain, and very bad endings.

### Non-Goal (Scope Limitation)

This version of the project will not include multiplayer or cooperative gameplay features.

### Team Responsibilities

- Tóth Bence: [Creative Director/Secondary Tester](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/4) 
- Papp Ádám István: [Docs Maintainer/Secondary Feature Implementer](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/6) 
- Bárczi Dávid: [Coordinator/Secondary Creative Director](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/5) 
- Tar Máté Bence: [Tester/Secondary Developer](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/3) 
- Tassy Zsolt: [Developer/Secondary Coordinator](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/2) 
- Zoltai Zétény Csongor: [Feature Implementer/Secondary Docs Maintainer](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/1) 

### Planned Features

- [Interactive Interface](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/16)
- [Node-Based Story Engine](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/17)
- [Node-Specific ASCII Art Gallery](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/18)
- [Moral-Driven CLI Manipulation](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/19)
- [Narrative Bookends (Intro & Ending)](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/20)
- [Secret Terminal Commands (Hidden Cues)](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/21)

 ## Priority order of features:
1. [Interactive Interface](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/16)
    - The most important feature of the project, the base of the game, without this feature the game would not be playable at all.
    - Must have.
    - 84 hours.
2. [Node-Based Story Engine](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/17)
    - This is the motor of the game, without this the core mechanics of the game would not be implemented (the interactivity, the moral system, etc.) 
    - Must have.
    - 124 hours.
3. [Narrative Bookends (Intro & Ending)](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/20)
    - This feature makes the gameplay branched into several posibilities. The game can run without it, but it is important to be implemented. 
    - Must have.
    - 72 hours.
4. [Moral-Driven CLI Manipulation](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/19)
    - The game is already playable, this feature extends the gameplay experience by adding more depth to the interactivity of the game.
    - Should have.
    - 72 hours.
5. [Node-Specific ASCII Art Gallery](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/18)
    - This feature adds visuality to the game, which makes it more enjoyable.
    - Could have.
    - 48 hours.
6. [Secret Terminal Commands (Hidden Cues)](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/issues/21)
    - Adding "easter eggs" makes the game more enjoyable.
    - Won't have.
    - 48 hours.

## The priority list:
We sorted the features based on the dependencies and the playableity of the project. First we have to implement the interface and the engine of the game (1.-2.), without these the game cannot even run. Next we are going to implement the soul of the game (3.), which gives the possibility to have a fully pledged game, we have the branching feature with several possibilities of story outcomes. After this the next in lines are the visual representations, which makes the game more enjoyable (5.-6.) 


## Contingency rules:
 - If a Must have feature is blocked by several issues for at least 10 hours, one of the developer swtiches to the next feature in line.
 - After every milestone demo, we reevaulate the priority list, depending on the current state.

