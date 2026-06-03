# OOAD Study Material: Dependency Inversion Principle (DIP)

## Scenario: The Smart Home Control System
A developer is building a Smart Home Automation System with an `ElectricPowerSwitch` that directly controls a `LightBulb`.

```java
// Low-level class
public class LightBulb {
    public void turnOn() { System.out.println("LightBulb: Bulb on..."); }
    public void turnOff() { System.out.println("LightBulb: Bulb off..."); }
}

// High-level class
public class ElectricPowerSwitch {
    private LightBulb bulb; // Direct dependency

    public ElectricPowerSwitch(LightBulb bulb) {
        this.bulb = bulb;
    }

    public void press() {
        bulb.turnOn(); 
    }
}
```

---

## Question:
**i. Identify the primary SOLID principle violated in the code above and explain why.**

**ii. If the developer tries to create a `Fan` class and use it with the `ElectricPowerSwitch`, what technical challenges will they face?**

**iii. Propose a refactored design using the relevant SOLID principle to make the switch "universal" (able to control bulbs, fans, or any future device).**

---

## Answer:

### i. Violation Identification
*   **Answer:** **Dependency Inversion Principle (DIP)**.
*   **Reasoning:** DIP states that high-level modules (the Switch) should not depend on low-level modules (the Bulb). Both should depend on abstractions. Here, the Switch is hard-coded to work only with a Bulb.

### ii. Technical Challenges
*   **Modification Required:** The Switch code must be manually changed to support a Fan (Violating Open-Closed Principle).
*   **Tight Coupling:** The Switch is useless without the Bulb class being present in the project.
*   **Naming Inconsistency:** If the Fan uses methods like `spin()` instead of `turnOn()`, the Switch logic will fail.

### iii. Proposed Design Solution (Refactored)

**1. Create an Abstraction (Interface):**
```java
public interface Switchable {
    void turnOn();
    void turnOff();
}
```

**2. Implement the Interface in Low-Level Classes:**
```java
public class LightBulb implements Switchable {
    public void turnOn() { System.out.println("Bulb On"); }
    public void turnOff() { System.out.println("Bulb Off"); }
}

public class Fan implements Switchable {
    public void turnOn() { System.out.println("Fan Spinning"); }
    public void turnOff() { System.out.println("Fan Stopped"); }
}
```

**3. Inject the Abstraction into the High-Level Class:**
```java
public class ElectricPowerSwitch {
    private Switchable device; // Depends on Interface, not Class

    public ElectricPowerSwitch(Switchable device) {
        this.device = device;
    }

    public void press() {
        device.turnOn();
    }
}
```

**Reasoning:** This design decouples the Switch from the Device. The Switch can now control any object that implements the `Switchable` interface without needing any code changes.
