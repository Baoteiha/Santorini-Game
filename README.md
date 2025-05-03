# Project Name

A Java-based implementation of a board game with god abilities, players, and a configurable game board. This project features clear separation of game logic, entities, abilities, and user interface, ensuring modularity and maintainability.

## Table of Contents

* [Project Overview](#project-overview)
* [Repository Structure](#repository-structure)
* [Executable Build Instructions](#executable-build-instructions)
* [Run Instruction](#run-instruction)
* [Contributing](#contributing)

## Project Overview

This game simulates a strategic board game where players control workers and can use god abilities to influence gameplay. The project is structured for clarity, making it easier to understand, extend, and maintain.

## Repository Structure

```
abilities/        # God ability card classes (ArtemisCard, DemeterCard, GodCard)
entities/         # Core game entities (Player, Worker)
game/            # Main game controller and phase management (Game, Phase)
grounds/         # Board configuration and components (BoardConfiguration, GameBoard, Square, etc.)
screens/         # UI screens (WelcomePage, SetUpPage, EndScreen)
Application      # Main entry point for the application
```

## Executable Build Instructions (using IntelliJ)

1. Compile Java code.
2. Create a JAR file from the compiled code.
3. Use Launch4j to convert the JAR file to an EXE file:

    * Input the JRE path.
    * Input the JAR file.
    * Specify the output location for the executable file.

## Run Instruction

1. Locate the executable file in the `executable` folder.
2. Double-click the executable file to run the application.

## Contributing
Pham Ngoc Bao
Lu-Hsuan Lu

