# OOAD Study Material: Proxy & Flyweight Patterns

## 1. Core Concepts

### **Proxy Pattern**
*   **Mental Model:** The "Agent." It stands in for the real object.
*   **Types:** 
    *   **Virtual Proxy:** Delaying expensive object creation (Lazy Loading).
    *   **Protection Proxy:** Controlling access based on permissions.
    *   **Remote Proxy:** Representing an object in a different address space.

### **Flyweight Pattern**
*   **Mental Model:** The "Sharer." It avoids creating duplicate data.
*   **Key Distinction:**
    *   **Intrinsic State:** Data that is constant and can be shared (e.g., a font's shape).
    *   **Extrinsic State:** Data that varies and must be provided by the client (e.g., the position of the character on the page).

---

## 2. Question: Resource & Access Management

### Scenario:
A Photo Gallery app handles large 20MB images. It needs to:
1. Show placeholders to avoid memory crashes.
2. Restrict access to premium users.
3. Handle 10,000 icons efficiently.

### Tasks:
**i. Which pattern handles the "Lazy Loading" of images?**
**ii. Which pattern handles "Access Control" for premium users?**
**iii. Which pattern handles the memory optimization for 10,000 similar icons?**

---

## 3. Answer:

### i. Lazy Loading
*   **Answer:** **Virtual Proxy**.
*   **Reasoning:** It allows the application to remain responsive by using a placeholder. The real, memory-heavy object is only loaded when absolutely necessary.

### ii. Access Control
*   **Answer:** **Protection Proxy**.
*   **Reasoning:** The Proxy intercepts the call to the real object, performs a "Security Check," and either allows or blocks the request.

### iii. Memory Optimization
*   **Answer:** **Flyweight Pattern**.
*   **Reasoning:** By sharing the "Icon Image" (Intrinsic) and only storing unique "Positions" or "Names" (Extrinsic), we can represent thousands of objects using the memory of just a few.
