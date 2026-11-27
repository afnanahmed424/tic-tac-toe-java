# Java OOP Tic-Tac-Toe

A small two-player console Tic-Tac-Toe game written in Java to practise basic object-oriented programming.

## Classes

- `Player` stores a player's name and mark.
- `Board` manages the 3x3 grid, printing, moves, draw checking and winner checking.
- `Game` controls the turns and the main game loop.
- `Main` creates the players and starts the game.

## How to run

```bash
javac Main.java Player.java Board.java Game.java
java Main
```

Positions are entered from 1 to 9:

```text
1 | 2 | 3
---+---+---
4 | 5 | 6
---+---+---
7 | 8 | 9
```

Built as a practice project to revise core OOP concepts in Java.
