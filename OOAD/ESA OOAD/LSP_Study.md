# OOAD Study Material: Liskov Substitution Principle (LSP)

## Scenario: The Bird Flight Simulator
A developer is creating a Nature Simulation App where all birds are expected to fly.

```java
public class Bird {
    public void fly() { System.out.println("Flying..."); }
}

public class Eagle extends Bird {
    @Override
    public void fly() { System.out.println("Eagle soaring."); }
}

public class Ostrich extends Bird {
    @Override
    public void fly() {
        throw new UnsupportedOperationException("Ostriches can't fly!");
    }
}
```

---

## Question:
**i. Explain how the `Ostrich` class violates the Liskov Substitution Principle (LSP).**

**ii. What "runtime" danger does this design pose to a client who handles a list of `Bird` objects?**

**iii. Propose a refactored design that uses interface segregation or a better hierarchy to resolve this violation.**

---

## Answer:

### i. Violation Identification
*   **Answer:** Violation of **LSP**.
*   **Reasoning:** Subtypes must be substitutable for their base types. Since `Bird` promises that all birds can fly, and `Ostrich` breaks this promise by throwing an exception, it is not a valid substitute. This breaks the "Contract" of the parent class.

### ii. Runtime Danger
*   **Unexpected Crashes:** A client loop like `for (Bird b : birds) { b.fly(); }` will compile but crash at runtime when it hits an Ostrich.
*   **Code Pollution:** Clients are forced to use `if (b instanceof Ostrich)` checks, which violates the Open-Closed Principle and makes code messy.

### iii. Proposed Design Solution (Refactored)

**1. Create a clean Base Class:**
```java
public class Bird {
    public void eat() { System.out.println("Bird is eating"); }
}
```

**2. Segregate the Flight Behavior into an Interface:**
```java
public interface Flyable {
    void fly();
}
```

**3. Implement specifically for each Bird type:**
```java
public class Eagle extends Bird implements Flyable {
    public void fly() { System.out.println("Eagle soaring high"); }
}

public class Ostrich extends Bird {
    // Ostrich eats, but does not implement Flyable
}
```

**Reasoning:** Now, the system differentiates between birds that can fly and those that cannot. The `fly()` method is only called on objects that explicitly promise they are `Flyable`.
