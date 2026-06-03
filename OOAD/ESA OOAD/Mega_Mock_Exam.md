# OOAD Units 3 & 4: Mega Mock Exam

## Section A: Multi-Choice Questions (1 Mark Each)

**Q1. In a Video Streaming App, the QualityManager class handles video bitrate, user network detection, and server selection. To improve the design, you split it into three separate classes. Which GRASP/SOLID concept are you primarily following?**
A) Low Coupling
B) Single Responsibility Principle
C) Open-Closed Principle
D) Creator Pattern
**Answer: B (SRP).** Splitting based on "reasons to change" is the definition of SRP.

**Q2. Which pattern is used to provide a unified interface to a set of interfaces in a subsystem, effectively acting as an "Entry Point" for a complex library?**
A) Adapter
B) Proxy
C) Facade
D) Bridge
**Answer: C (Facade).** It provides a "Simplified Entrance" to a complex subsystem.

**Q3. A developer uses `if (obj instanceof SpecificType)` checks throughout their code to handle different behaviors. Which GRASP pattern should be used to replace these checks?**
A) Information Expert
B) Polymorphism
C) Pure Fabrication
D) Indirection
**Answer: B (Polymorphism).** It replaces conditional logic with type-based behavior.

**Q4. You are building a Text Editor. Every time a user types a character, a Character object is created. To save memory, you ensure all 'A' characters share the same font and size data. This is an example of:**
A) Singleton
B) Prototype
C) Flyweight
D) Proxy
**Answer: C (Flyweight).** Shared "Intrinsic" data (Font) saves memory for thousands of objects.

---

## Section B: Scenario-Based Questions (3 Marks Each)

**Q5. [The Secure ATM]**
An ATM system requires a module to check if a user is authenticated before allowing them to access the BankDatabase. The developer creates a DatabaseAccessAgent that wraps the database and performs the security check.
*   **i. Identify the design pattern:** Protection Proxy.
*   **ii. Advantage:** It maintains High Cohesion for the Database class and allows security rules to change without touching data code.

**Q6. [The Universal Remote]**
A SmartHomeHub needs to control devices from 10 different manufacturers. Each manufacturer uses different method names (e.g., powerOn(), activate(), start()).
*   **i. Identify the pattern:** Adapter Pattern.
*   **ii. Logic:** Hub -> [DeviceAdapter Interface] -> [Manufacturer Specific Class].

**Q7. [The Game Save System]**
In a RPG game, the Player object is very complex. The developer wants to create "Clones" of the player for a "Shadow Duel" mode without manually copying every attribute.
*   **i. Identify the pattern:** Prototype Pattern.
*   **ii. Advantage:** Allows copying objects without knowing their concrete class and avoids complex manual constructor calls.

---

## Section D: Strategic Design (4 Marks Each)

**Q8. [The "God Object" Anti-Pattern]**
*   **i. Definition:** A class that knows too much or does too much.
*   **ii. Consequences:** High maintenance cost and high risk of regressions (fragility).
*   **iii. Solution:** Use Pure Fabrication to extract responsibilities into specialized classes (DAO, UIHandler, etc).

**Q9. [The Dependency Nightmare]**
A high-level ReportGenerator class directly creates a MySQLDatabase instance inside its constructor.
*   **i. DIP Violation:** High-level module depends on a concrete low-level module.
*   **ii. Testability:** Impossible to unit test without a live database.
*   **iii. Refactor:** Use Constructor Injection with an Interface (`IDatabase`).
