# OOAD Ultimate Master Reference: Units 3 & 4

This document serves as the comprehensive guide for Object-Oriented Analysis and Design (OOAD) Units 3 and 4. It covers Design Principles, Design Patterns, and Anti-patterns with detailed logic, examples, and exam-oriented scenarios.

---

## Table of Contents
1. [Introduction to Design Patterns](#introduction-to-design-patterns)
2. [Unit 3: GRASP Patterns](#unit-3-grasp-patterns)
3. [Unit 3: SOLID Principles](#unit-3-solid-principles)
4. [Unit 3: Creational Design Patterns](#unit-3-creational-design-patterns)
5. [Unit 4: Structural Design Patterns](#unit-4-structural-design-patterns)
6. [Unit 4: Behavioral Design Patterns](#unit-4-behavioral-design-patterns)
7. [Unit 4: Anti-Patterns](#unit-4-anti-patterns)
8. [Comprehensive Case Studies & Exam Questions](#comprehensive-case-studies--exam-questions)

---

## Introduction to Design Patterns
**Definition:** A general, reusable solution to a commonly occurring problem within a given context in software design.

**Two Main Usages:**
1. **Common Vocabulary:** Shared language for developers (e.g., "Use a Singleton").
2. **Proven Best Practices:** Solutions tested by experts to ensure maintainability and scalability.

---

## Unit 3: GRASP Patterns
*General Responsibility Assignment Software Patterns*

| Pattern | Definition | Mnemonic/Analogy | Violation | Solution |
| :--- | :--- | :--- | :--- | :--- |
| **Information Expert** | Assign responsibility to the class with the data. | **"Ask the Expert"** | UI class calculating total price. | Move logic to the class holding the data. |
| **Creator** | Class B creates A if it "owns" or aggregates A. | **"C.R.A.B."** | Database class creating Sale items. | Parent container creates the child. |
| **Low Coupling** | Minimize dependencies between classes. | **"Social Distancing"** | Class A knows every internal of Class B. | Use Interfaces to reduce links. |
| **High Cohesion** | Class focused on one task. | **"Focus on the Mission"** | One class handles User, DB, and Email. | Split into specialized classes. |
| **Controller** | UI -> Controller -> Logic. | **"The Traffic Cop"** | Button logic directly changes DB. | UI event goes to a Controller first. |
| **Polymorphism** | Variations handled by type. | **"Many Shapes"** | Massive `if-else` for types. | Use Interface with many implementations. |
| **Pure Fabrication** | Technical helper class. | **"The Helpful Ghost"** | Domain class handles its own Persistence. | Create a `DAO` or `Logger` class. |
| **Indirection** | Use a middleman. | **"The Middleman"** | Direct link between unstable parts. | Add an intermediate object/interface. |
| **Protected Variation** | Shield stable from unstable. | **"The Shield"** | Changing DB breaks the UI. | Wrap the "varying" part in an interface. |

---

## Unit 3: SOLID Principles

### 1. Single Responsibility (SRP)
*   **Definition:** A class should have one, and only one, reason to change.
*   **Analogy:** The Scalpel (One job) vs the Swiss Army Knife (Too many jobs).

### 2. Open-Closed (OCP)
*   **Definition:** Open for extension, Closed for modification.
*   **Analogy:** Plug-Points. You add a lamp without rewiring the house.

### 3. Liskov Substitution (LSP)
*   **Definition:** Subtypes must be substitutable for base types.
*   **Scenario:** An `Ostrich` inheriting from `Bird` and throwing an error for `fly()`.
*   **Solution:** Move `fly()` to a separate `Flyable` interface.

### 4. Interface Segregation (ISP)
*   **Definition:** Don't force clients to depend on methods they don't use.
*   **Scenario:** Online customers forced to implement `payInPerson()`.
*   **Solution:** Split "Fat Interfaces" into smaller, specialized ones.

### 5. Dependency Inversion (DIP)
*   **Definition:** Depend on Abstractions, not Concretions.
*   **Scenario:** `Switch` class directly creating a `Bulb` object.
*   **Solution:** Both depend on a `Switchable` interface.

---

## Unit 3: Creational Design Patterns

1. **Singleton:** Ensures only one instance exists. (Usage: Loggers, Thread Pools).
2. **Factory Method:** Creates objects without exposing creation logic.
3. **Builder:** Separates construction of complex objects from representation. (Usage: Building Wood vs Stone Houses).
4. **Prototype:** Creates new objects by cloning existing ones. (Usage: Character cloning in games).

---

## Unit 4: Structural Design Patterns

1. **Adapter:** Bridges incompatible interfaces. (Analogy: Travel Plug).
2. **Facade:** Simplified entry to a complex system. (Analogy: Front Desk).
3. **Proxy:** Placeholder to control access. (Types: Virtual, Protection, Remote).
4. **Flyweight:** Shares data to save memory. (Analogy: Library).

---

## Unit 4: Behavioral Design Patterns

1. **Chain of Responsibility:** Passes request along a chain. (Scenario: ATM Dispenser $50 -> $20 -> $10).
2. **Command:** Encapsulates action as an object. (Usage: Undo/Redo systems).
3. **Iterator:** Traverse without knowing the internal shape. (Usage: Navigating a Tree/List).
4. **Interpreter:** Defines a grammar and handles evaluations. (Usage: Calculators).

---

## Unit 4: Anti-Patterns

1. **Analysis Paralysis:** Stuck in planning. (Solution: Time-boxing).
2. **The God Object:** One class does everything. (Solution: Pure Fabrication).
3. **Spaghetti Code:** Tangled dependencies. (Solution: Follow GRASP).

---

## Comprehensive Case Studies & Exam Questions

### Scenario 1: The ATM Dispenser (Chain of Responsibility)
**Issue:** Using `if-else` for dispensing bills makes code rigid and violates OCP.
**Solution:** Create a chain of dispensers where each handles its denomination and passes the remainder down.

### Scenario 2: The Smart Home (DIP)
**Issue:** `ElectricSwitch` depends on `LightBulb`. Adding a `Fan` requires changing the switch code.
**Solution:** Inject a `Switchable` interface into the switch.

### Scenario 3: The Restaurant (ISP)
**Issue:** `RestaurantInterface` forces `OnlineCustomer` to implement `payInPerson()`.
**Solution:** Split into `OnlineOrdering` and `PhysicalOrdering` interfaces.

---

## Final Revision Mock Questions

**Q1: Why is 'Pure Fabrication' used?**
*   **Answer:** To assign responsibilities that don't belong to domain objects to maintain High Cohesion and Low Coupling.

**Q2: Which pattern is a placeholder for an expensive object?**
*   **Answer:** Virtual Proxy.

**Q3: Explain the difference between Adapter and Facade.**
*   **Answer:** Adapter is for **Incompatibility** (translation); Facade is for **Complexity** (simplification).
