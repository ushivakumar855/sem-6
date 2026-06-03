# OOAD Study Material: Structural Patterns (Adapter & Facade)

## 1. Concepts
*   **Adapter Pattern:** Bridges the gap between incompatible interfaces. Acts as a translator.
*   **Facade Pattern:** Simplifies access to a complex system by providing a single, easy-to-use interface.

---

## 2. Question: Legacy System Integration

### Scenario:
An E-commerce app uses a `ModernPayment` interface. It needs to integrate a `LegacyPaymentSystem` which has a different method name and parameter type.

```java
// Client Interface
interface ModernPayment {
    void makePayment(double amount);
}

// Legacy System (Incompatible)
class LegacyPaymentSystem {
    public void oldExecutePayment(String amtInString) { 
        System.out.println("Legacy processing: " + amtInString);
    }
}
```

### Tasks:
**i. Identify the best pattern (Adapter or Facade) and justify why.**
**ii. Provide the Java implementation.**
**iii. Explain how it relates to the Open-Closed Principle (OCP).**

---

## 3. Answer:

### i. Pattern Identification
*   **Answer:** **Adapter Pattern**.
*   **Reasoning:** The core issue is **Interface Incompatibility**. The Adapter pattern is specifically designed to make two existing, incompatible interfaces work together without changing their source code.

### ii. Java Implementation
```java
public class PaymentAdapter implements ModernPayment {
    private LegacyPaymentSystem legacySystem;

    public PaymentAdapter(LegacyPaymentSystem system) {
        this.legacySystem = system;
    }

    @Override
    public void makePayment(double amount) {
        // Conversion logic: double -> String
        String strAmt = String.valueOf(amount);
        legacySystem.oldExecutePayment(strAmt);
    }
}
```

### iii. Relationship to OCP
*   **Answer:** It perfectly demonstrates **OCP**.
*   **Reasoning:** We extended the system's capabilities (added a new payment source) without modifying the existing client code or the third-party legacy code. We only added a new class (the Adapter).
