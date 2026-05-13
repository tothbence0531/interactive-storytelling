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
1. [Interactive Interface](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/boards?show=eyJpaWQiOiIxNiIsImZ1bGxfcGF0aCI6Im1lbnlldGVrL2ludGVyYWN0aXZlLXN0b3J5dGVsbGluZyIsImlkIjo1OTc4OH0%3D)
    - The most important feature of the project, the base of the game, without this feature the game would not be playable at all.
    - Must have.
    - Time cost estimate: 84 hours. -> Developed by 2 people, the estimation came from previous projects made by them.
    - Value: 30
2. [Node-Based Story Engine](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/boards?show=eyJpaWQiOiIxNyIsImZ1bGxfcGF0aCI6Im1lbnlldGVrL2ludGVyYWN0aXZlLXN0b3J5dGVsbGluZyIsImlkIjo1OTc4OX0%3D)
    - This is the motor of the game, without this the core mechanics of the game would not be implemented (the interactivity, the moral system, etc.) 
    - Must have.
    - Time cost estimate: 124 hours. -> Developed by 2-3 people, the estimated time is more because of the complexity of the feature and we have not worked on such a feature in the past, so it is new to us. 
    - Value: 30
3. [Narrative Bookends (Intro & Ending)](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/boards?show=eyJpaWQiOiIyMCIsImZ1bGxfcGF0aCI6Im1lbnlldGVrL2ludGVyYWN0aXZlLXN0b3J5dGVsbGluZyIsImlkIjo1OTc5Nn0%3D)
    - This feature makes the gameplay branched into several posibilities. The game can run without it, but it is important to be implemented. 
    - Must have.
    - Time cost estimate: 72 hours. -> Developed by 2 people, the estimated time is more because creativity takes more time to be perfect for the role.
    - Value: 30
4. [Moral-Driven CLI Manipulation](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/boards?show=eyJpaWQiOiIxOSIsImZ1bGxfcGF0aCI6Im1lbnlldGVrL2ludGVyYWN0aXZlLXN0b3J5dGVsbGluZyIsImlkIjo1OTc5NX0%3D)
    - The game is already playable, this feature extends the gameplay experience by adding more depth to the interactivity of the game.
    - Should have.
    - Time cost estimate: 72 person hours. -> Developed by 2 people, this feature's scope is smaller than the second feature, yet it is a new concept for us aswell. 
    - Value: 30
5. [Node-Specific ASCII Art Gallery](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/boards?show=eyJpaWQiOiIxOCIsImZ1bGxfcGF0aCI6Im1lbnlldGVrL2ludGVyYWN0aXZlLXN0b3J5dGVsbGluZyIsImlkIjo1OTc5NH0%3D)
    - This feature adds visuality to the game, which makes it more enjoyable.
    - Could have.
    - Time cost estimate: 48 person hours. -> Developed by 1 person, the estimation is based on the simplicity of the feature(designing work).
    - Value: 25
6. [Secret Terminal Commands (Hidden Cues)](https://git-okt.sed.inf.szte.hu/menyetek/interactive-storytelling/-/boards?show=eyJpaWQiOiIyMSIsImZ1bGxfcGF0aCI6Im1lbnlldGVrL2ludGVyYWN0aXZlLXN0b3J5dGVsbGluZyIsImlkIjo1OTc5OH0%3D)
    - Adding "easter eggs" makes the game more enjoyable.
    - Won't have.
    - Time cost estimate: 48 person hours. -> Developed by 2 people, the cost estimation came from that it is not that important to do, yet it will take more effort to make.
    - Value: 20

## The priority list:
We sorted the features based on the dependencies and the playableity of the project. First we have to implement the interface and the engine of the game (1.-2.), without these the game cannot even run. Next we are going to implement the soul of the game (3.), which gives the possibility to have a fully pledged game, we have the branching feature with several possibilities of story outcomes. After this the next in lines are the visual representations, which makes the game more enjoyable (5.-6.) 

## Contingency rules:
 - If a Must have feature is blocked by several issues for at least 10 hours, one of the developer swtiches to the next feature in line.
 - After every milestone demo, we reevaulate the priority list, depending on the current state.

## Project management rules
 - Issue states: To Do → In Progress → Review → Done
 - The assignee moves issues to ‘In Progress’ and the reviewer closes them after merge
 - Issue titles are short and understandable, mostly differentiated by labels e.g. feature, bug,...
 - Bug and refactor issues have a prefix e.g. Bug#123 or Refactor#234, bugs start at 100, refactor issues start at 200, increments with each new issue

## Project Structure
 - Our team chose this structure since we will be developing our project in Java and for that language the recommended structure is the MVC model. 
 - We believe it is a well thought out base to follow that we can use to our advantage to be able to separate the code and navigate in it easily.
 - Our members have used this structure before. 

## Folder description
 - assets - Visual elements e.g.: ASCII art
 - controllers - Response, wrapper of service
 - daos - Database calls functions categorized by use case
 - documentation - Documentation about the project
 - models - Custom interface holder
 - scripts - Utility files containing additional logic
 - services - Business logic
 - views - UI, what the user sees and can interact with
 - wireframes - Screenshots about the UI  

The structure may evolve based on the depth of the logic that will change overtime by extracting certain code parts in directories.

## Definition of Done

### 1. Code Completeness
 - Functionality: The feature or task should be fully implemented and functional according to the specifications outlined in the issue.
 - Code Quality: Code is written according to team guidelines and is clean, maintainable, and readable. Comments and documentation are included where necessary.
 - No Critical Bugs: The feature must be free of major bugs that affect gameplay. Minor bugs or improvements may be deferred to future sprints or as part of refactoring.

### 2. Testing
 - Unit Tests: Unit tests are written and pass successfully for all relevant components. The code is tested in isolation to ensure expected behavior.
 - Integration Tests: The feature works as expected when integrated with the entire system. There is no unexpected interference with other features or components.
 - Manual Testing: The feature is manually tested by the development or testing team to ensure it works in a real gameplay scenario.
 - Edge Cases: Edge cases and unusual conditions are tested to ensure stability under unexpected situations.
 - Moral Choices Testing: For branching decisions, the impact of choices should be tracked and the system correctly adapts to the player's decisions.

### 3. Documentation
 - Technical Documentation: Detailed technical documentation, including explanations for complex parts of the code, is updated to reflect the changes.
 - User Documentation: If necessary, basic instructions on how to use the feature are provided to the user in a simple and clear manner.
 - Readme/Release Notes: Changes and features are updated in the README file or release notes, including versioning, new additions, and important changes.

### 4. Feature Requirements
 - Complete Implementation: The feature matches all defined requirements as specified in the issue or task description, including any potential edge cases.
 - No Unfinished Work: No incomplete features or code should be merged. If a feature cannot be fully completed in the current sprint or cycle, it is clearly marked with a reason and carried over to the next iteration.
 - Interface & Usability: The interface is intuitive, and the user experience is smooth. This includes both the UI and the interactive flow of the game.

### 5. Approval & Code Review
 - Peer Review: The code has been reviewed by at least one other developer and feedback has been incorporated.
 - Merge Ready: The feature is ready to be merged into the main branch without conflicts. Any merge conflicts are resolved before completion.
 - Approval: The feature is approved by the relevant stakeholders and is confirmed to meet the desired quality standards.

## Demo

### Working System
 - https://www.youtube.com/watch?v=hCATCZ8gI7k

### Additional Features
 - https://www.youtube.com/playlist?list=PLcajtT3iiCyDXmJ7lQ__id60mGBUaW2F4