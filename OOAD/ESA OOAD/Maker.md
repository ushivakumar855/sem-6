# OOAD Exam Preparation: Units 3 & 4 (Mastery Guide)

## 1. Design Patterns Overview
**Definition:** A general, reusable solution to a commonly occurring problem in software design.
**Two Main Usages:**
1. **Common Vocabulary:** Shared language for developers (e.g., "Let's use a Singleton").
2. **Proven Best Practices:** Solutions tested by experts to ensure maintainability and scalability.

---

## 2. Unit 3: GRASP Patterns
(General Responsibility Assignment Software Patterns)

| Pattern | Mental Model | Mnemonic |
| :--- | :--- | :--- |
| **Information Expert** | Assign responsibility to the class that has the data. | "I Know Everything" (I.E.) |
| **Creator** | Class B creates A if it owns, contains, or aggregates A. | "C.R.A.B." (Contains/Records/Aggregates/By) |
| **Low Coupling** | Minimize dependencies between classes. | "Social Distancing for Classes" |
| **High Cohesion** | Ensure a class does one thing perfectly. | "Focus on the Mission" |
| **Controller** | UI doesn't talk to logic; the Controller coordinates. | "The Traffic Cop" |
| **Polymorphism** | Handle behavior variations by type. | "Many Shapes, One Command" |
| **Pure Fabrication** | A "made-up" class to keep others clean (e.g., DAO). | "The Helpful Ghost" |
| **Indirection** | Add a middleman to break direct coupling. | "The Agent/Middleman" |
| **Protected Variation** | Wrap unstable parts in an interface/shield. | "The Shield" |

---

## 3. Unit 3: SOLID Principles

### **Interface Segregation Principle (ISP)**
*   **The Issue:** "Fat Interfaces" force classes to implement methods they don't need (e.g., an Online Customer forced to implement `payInPerson`).
*   **The Fix:** Split the large interface into smaller, specialized ones.

### **Open-Closed Principle (OCP)**
*   **Rule:** Open for extension, Closed for modification.
*   **The Fix:** Use Interfaces or Abstract classes to add features without touching existing code.

---

## 4. Creational Patterns Identification
1. **Builder:** Separates construction of complex objects from representation (e.g., Wood House vs. Stone House).
2. **Factory Method:** Creates objects without exposing creation logic to the client.
3. **Singleton:** Restricts instantiation to exactly one instance (used for Loggers, Thread Pools).

---

## 5. Unit 4: Behavioral Patterns

### **Chain of Responsibility (ATM Example)**
*   **Scenario:** ATM dispensing $130 using $50, $20, and $10 bills.
*   **Why not if-else?** Violates OCP, causes tight coupling, and is hard to maintain.
*   **The Fix:** Each dispenser handles its amount and passes the "remainder" to the next link in the chain.

---

## 6. Unit 4: Anti-Patterns

### **Analysis Paralysis**
*   **Symptom:** Constant revision of documents, endless meetings, "Decision Fear."
*   **Consequence:** Missed market windows, budget depletion, team demotivation.
*   **Refactored Solution:** Time-boxing, Iterative Development (Agile), and Prototyping.

---

## 7. Professional MCQ & Reasoning Set

**Question: Why is 'Pure Fabrication' used?**
*   **Answer:** To assign responsibilities that don't belong to domain objects to maintain High Cohesion and Low Coupling.
*   **Reasoning:** Even if a "DatabaseSaver" doesn't exist in a real-world hospital, creating it prevents the "Patient" class from becoming bloated.

**Question: What pattern is used in an International Payment Gateway to avoid if-else?**
*   **Answer:** Polymorphism.
*   **Reasoning:** You tell the object to `pay()`, and the specific class (Stripe/PayPal) handles the logic.
