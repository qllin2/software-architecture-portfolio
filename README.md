# Java Architecture & Design Patterns Portfolio

![Language](https://img.shields.io/badge/language-Java-orange.svg)
![Focus](https://img.shields.io/badge/focus-Design%20Patterns-red.svg)
![Principles](https://img.shields.io/badge/principles-GRASP-green.svg)

This repository serves as a **code showcase** demonstrating advanced Object-Oriented Design (OOD) and architectural refactoring skills. It contains key architectural modules extracted from two university capstone projects: a **Legacy Card Game Refactoring** and a **Drone Delivery Simulation**.

> **Note:** This is a portfolio of architectural snippets, not executable applications. It highlights the application of **GoF Design Patterns** and **GRASP Principles** to solve complex software design problems.

---

## Table of Contents

- [1. Legacy System Refactoring (Pinochle Game)](#1-legacy-system-refactoring-pinochle-game)
- [2. Drone Delivery Simulation](#2-drone-delivery-simulation)
- [Technical Skills Demonstrated](#-technical-skills-demonstrated)
- [Academic Disclaimer](#-academic-disclaimer)

---

## 1. Legacy System Refactoring (Pinochle Game)

**Focus:** Decoupling "God Classes" using Strategy and Factory patterns.

In this project, I refactored a monolithic legacy system (2000+ lines of spaghetti code) into a modular, extensible architecture.

### System Architecture

![Pinochle Architecture](uml-pinochle.png)

### Key Modules & Patterns

#### **Strategy Pattern (Pluggable AI)**
Replaced hardcoded `if-else` logic with a polymorphic interface to support dynamic AI difficulty switching.

- **Interface:** [`pinochle-refactoring/bidding/BiddingStrategy.java`](pinochle-refactoring/bidding/BiddingStrategy.java)
- **Smart Implementation:** [`pinochle-refactoring/bidding/SmartBiddingStrategy.java`](pinochle-refactoring/bidding/SmartBiddingStrategy.java)
- **Factory:** [`pinochle-refactoring/bidding/BiddingStrategyFactory.java`](pinochle-refactoring/bidding/BiddingStrategyFactory.java)

**Key Benefits:**
- Easy to add new AI difficulty levels without modifying existing code
- Testable in isolation
- Follows Open/Closed Principle

#### **Factory Method (Creation Logic)**
Centralized object creation to decouple the client from specific implementations.

- **Factory:** [`pinochle-refactoring/PinochleGameFactory.java`](pinochle-refactoring/PinochleGameFactory.java)

**Key Benefits:**
- Single Responsibility: All object creation logic in one place
- Dependency Injection: Components are created and wired together systematically
- Testability: Easy to mock dependencies for unit testing

#### **Open/Closed Principle (Extensible Rules)**
Designed the melding system so new rules can be added without modifying the calculator logic.

- **Rule Interface:** [`pinochle-refactoring/meld/IMeldRule.java`](pinochle-refactoring/meld/IMeldRule.java)
- **Calculator:** [`pinochle-refactoring/meld/MeldCalculator.java`](pinochle-refactoring/meld/MeldCalculator.java)
- **Example Rule:** [`pinochle-refactoring/meld/RoyalMarriageMeld.java`](pinochle-refactoring/meld/RoyalMarriageMeld.java)
- **Rule Factory:** [`pinochle-refactoring/meld/MeldRuleFactory.java`](pinochle-refactoring/meld/MeldRuleFactory.java)

**Key Benefits:**
- New meld rules can be added by implementing `IMeldRule` interface
- No need to modify `MeldCalculator` when adding rules
- Each rule encapsulates its own logic (High Cohesion)

---

## 2. Drone Delivery Simulation

**Focus:** Concurrency, Resource Contention, and GRASP Principles.

Designed a logistic simulation system handling resource contention and prioritized scheduling for drone delivery fleets.

### System Architecture

![Drone Architecture](uml-drone.drawio.png)

### Key Modules & Patterns

#### **Pure Fabrication (Resource Management)**
Created `LocationAccessManager` to handle synchronized access to locations. This fabricated class removes high coupling from domain entities and prevents deadlock.

- **Code:** [`drone-simulation/core/LocationAccessManager.java`](drone-simulation/core/LocationAccessManager.java)

**Key Benefits:**
- Prevents deadlock by managing access requests in a controlled order
- Decouples `Drone` and `Location` domain entities from synchronization logic
- Centralized resource contention management

#### **Strategy Pattern (Movement Logic)**
Encapsulated movement behaviors (e.g., standard vs. fragile cargo) into separate strategy classes, removing conditional logic from the main loop.

- **Interface:** [`drone-simulation/strategies/MovementStrategy.java`](drone-simulation/strategies/MovementStrategy.java)
- **Standard Implementation:** [`drone-simulation/strategies/NormalMovementStrategy.java`](drone-simulation/strategies/NormalMovementStrategy.java)
- **Fragile Implementation:** [`drone-simulation/strategies/FragileMovementStrategy.java`](drone-simulation/strategies/FragileMovementStrategy.java)

**Key Benefits:**
- Different cargo types can have different movement behaviors
- Easy to add new movement strategies (e.g., express delivery)
- Removes conditional logic from the main simulation loop

#### **Interface Segregation**
Defined focused interfaces (`DroneComparator`, `Tickable`) to ensure high cohesion and testability.

- **Comparator Interface:** [`drone-simulation/strategies/DroneComparator.java`](drone-simulation/strategies/DroneComparator.java)
- **Tickable Interface:** [`drone-simulation/interface/Tickable.java`](drone-simulation/interface/Tickable.java)

**Key Benefits:**
- Clients only depend on methods they actually use
- Easy to swap different comparison strategies for drone prioritization
- Testable components with clear contracts

---

## Technical Skills Demonstrated

### Languages & Technologies
- **Languages:** Java (SE)
- **Concepts:** Object-Oriented Programming, Concurrency, Resource Management

### Design Patterns (GoF)
- **Strategy Pattern:** Pluggable algorithms for bidding and movement behaviors
- **Factory Method:** Centralized object creation and dependency injection
- **Singleton:** (Used in logging and resource management)
- **Composite:** (Used in game structure)
- **Iterator:** (Used in collection traversal)

### GRASP Principles
- **Information Expert:** Domain objects contain their own behavior
- **Creator:** Objects responsible for creating related objects
- **Controller:** `DispatchCentre` coordinates system operations
- **Low Coupling:** Minimal dependencies between modules
- **High Cohesion:** Each class has a single, well-defined responsibility
- **Polymorphism:** Strategy pattern implementations
- **Pure Fabrication:** `LocationAccessManager` for resource management
- **Indirection:** Interfaces provide abstraction layers
- **Protected Variations:** Strategy pattern protects against algorithm changes

### Modeling & Documentation
- UML Class Diagrams
- Sequence Diagrams
- Design pattern documentation

---

## Academic Disclaimer

This repository contains selected code snippets for educational and portfolio purposes only. Full source code is not provided to prevent plagiarism and comply with university academic integrity policies.

---

## Project Structure

```
software-architecture-portfolio/
├── pinochle-refactoring/          # Legacy system refactoring project
│   ├── bidding/                   # Strategy pattern for AI bidding
│   ├── meld/                      # Extensible rule system
│   ├── utils/                     # Utility classes
│   └── PinochleGameFactory.java   # Factory for game components
├── drone-simulation/              # Concurrent simulation system
│   ├── core/                      # Core system components
│   ├── domain/                    # Domain entities
│   ├── strategies/                # Movement and comparison strategies
│   ├── interface/                 # System interfaces
│   └── view/                      # View components
├── uml-pinochle.png              # Pinochle architecture diagram
└── uml-drone.drawio.png          # Drone simulation architecture diagram
```
