# Hangman Game - Java OOP Mini-Project

## Project Overview
A classic Hangman game developed entirely in **Java**, functioning as a standalone desktop application. This project was built to practice and demonstrate core **Object-Oriented Programming (OOP)** principles, clean code practices, and basic GUI implementation.

## Features & Technologies
* **Language:** Java
* **User Interface:** `javax.swing.JOptionPane` (Dialog boxes for input, messages, and menus)
* **Architecture:** * Strict separation of concerns across multiple classes (`Main`, `HangmanGame`, `Dictionary`).
  * Encapsulation of game state and logic.
* **Game Mechanics:**
  * Dynamic word selection from a custom-built dictionary.
  * Real-time UI updates showing remaining lives and discovered letters.
  * Input validation (prevents numbers, symbols, and empty submissions).
  * Session statistics tracking (Wins, Losses, Total Games Played).

## Repository Structure
* `src/Main.java`: The entry point of the application.
* `src/HangmanGame.java`: Contains the core game loop, input validation, and UI management.
* `src/Dictionary.java`: Manages the vocabulary and random word generation.

## How to Run
Simply compile the `.java` files in the `src` directory and run the `Main` class. The game will launch via interactive popup windows.