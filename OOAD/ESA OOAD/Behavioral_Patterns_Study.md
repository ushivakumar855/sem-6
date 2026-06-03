# OOAD Study Material: Behavioral Patterns (Command, Iterator, Interpreter)

## 1. Core Concepts

### **Command Pattern**
*   **Mental Model:** The "Order Slip." It turns an action into an object.
*   **Key Benefit:** Supports **Undo/Redo** and decoupling the sender (Invoker) from the doer (Receiver).

### **Iterator Pattern**
*   **Mental Model:** The "Channel Surfer." It lets you loop through any collection without knowing its internal "shape" (List, Tree, etc.).
*   **Key Benefit:** Uniform way to traverse different data structures.

### **Interpreter Pattern**
*   **Mental Model:** The "Translator." It follows a set of rules (grammar) to evaluate an expression.
*   **Key Benefit:** Useful for building simple scripting languages or mathematical evaluators.

---

## 2. Question: Graphics Editor Architecture

### Scenario:
A Graphics Editor needs to:
1. Support "Undo" for various user actions.
2. Add new features (like Rotate) easily.
3. Allow users to scroll through shapes stored in a complex tree structure.

### Tasks:
**i. Which pattern implements "Undo" and why?**
**ii. How does this pattern support OCP?**
**iii. Which pattern provides simple navigation over a complex tree?**

---

## 3. Answer:

### i. Undo Functionality
*   **Answer:** **Command Pattern**.
*   **Reasoning:** By storing actions as objects with an `undo()` method, we can simply keep a history (Stack) of actions and reverse them in order.

### ii. OCP Support
*   **Answer:** Through **Class Extension**.
*   **Reasoning:** Adding a new action (like 'Rotate') only requires writing one new class that implements the `Command` interface. The existing `UndoManager` or `UI Buttons` do not need to be changed.

### iii. Navigation
*   **Answer:** **Iterator Pattern**.
*   **Reasoning:** It decouples the traversal logic from the collection logic. The client uses a standard interface (next, hasNext) to visit elements, regardless of whether they are in a simple List or a complex Quad-Tree.
