# ChessDesign

ChessDesign is a two-player chess application implemented in Java.  
The project focuses on clean object-oriented design, modular architecture, and accurate move generation. It also includes a PERFT (performance test) implementation for validating correctness of the move engine.

The application is built entirely using standard Java without any external libraries or frameworks.

---

## Overview

This project demonstrates structured software design using core object-oriented principles. Responsibilities are separated into well-defined components such as board representation, piece logic, move handling, game control, and performance testing.

The architecture promotes maintainability and extensibility, making it easier to enhance with features such as AI, networking, or advanced rule enforcement.

---

## Design Principles and Patterns

    ### Object-Oriented Design
    The system is structured around encapsulation, abstraction, and separation of concerns.

    ### Model-View-Controller (MVC)
    - Model: Board state, pieces, moves, and game rules  
    - View: Basic user interface rendering  
    - Controller: Game flow and player interaction handling  

    ### Factory-like Initialization
    Piece creation is centralized to ensure consistent instantiation and maintainable expansion.

    ### Recursive Backtracking
    Used in the PERFT implementation to explore and validate move trees.

---

## Features

- Two-player local chess gameplay
- Complete board representation and move handling
- Turn management
- Player timer support
- PERFT implementation for move validation
- No third-party dependencies

---

## PERFT (Performance Testing)

PERFT is used to validate the correctness of move generation by counting all possible legal positions at a given depth.

Example:

Depth 1: 20  
Depth 2: 400  
Depth 3: 8902  

This ensures the move engine adheres to standard chess rules.

---

=
## Project Structure

    src/
        board/      Board representation and squares
        pieces/     Individual chess piece implementations
        perft/      Move validation and performance testing
        timer/      Player time management
        ui/         Basic interface rendering
        main/       Application entry point

---

## Future Improvements

- AI opponent integration
- Network multiplayer support
- Improved UI

---

