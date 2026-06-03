# OOAD Exam Master Revision Guide (Units 3 & 4)

## Unit 3: Design Principles & Creational Patterns

### 1. GRASP Patterns (The "Mental" Tools)
| Name | Definition | Use Case | Violation | Solution (The Fix) | Mnemonic/Analogy |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Information Expert** | Give responsibility to the class with the data. | Calculating Total Price in a Shopping Cart. | Putting calculation logic in a UI class. | Move logic to the class holding the data. | "Ask the Expert" |
| **Creator** | Class B creates A if it "owns" or aggregates A. | A Sale object creating SalesLineItems. | Creating line items inside a Database class. | Let the parent container handle creation. | "C.R.A.B." (Contains/Records/Aggregates) |
| **Low Coupling** | Minimize dependencies between classes. | Using an Interface instead of a concrete class. | Class A depends on every internal detail of Class B. | Use Interfaces to reduce direct links. | "Social Distancing" |
| **High Cohesion** | Keep a class focused on one task. | A User class only handling user data. | A User class that also saves to DB and sends emails. | Split unrelated tasks into new classes. | "Focus on the Mission" |
| **Controller** | UI doesn't talk to logic; Controller coordinates. | Managing a "Submit" button click in an app. | Button logic directly modifying database values. | Send the event to a Controller first. | "The Traffic Cop" |
| **Polymorphism** | Handle variations by type, not if-else. | Handling different payment methods (PayPal/Visa). | Massive if-else blocks for every new type. | Use a common interface with different implementations. | "Many Shapes, One Command" |
| **Pure Fabrication** | A "made-up" class to keep others clean. | Creating a DAO or Logger class. | Forcing the Patient class to handle its own DB saving. | Create a convenience class for technical tasks. | "The Helpful Ghost" |
| **Indirection** | Add a middleman to break coupling. | Using an Adapter to talk to a 3rd party API. | Direct link between two unstable components. | Add an intermediate object/interface. | "The Middleman" |
| **Protected Variation** | Protect stable parts from unstable parts. | Wrapping a legacy database in a stable interface. | A change in the DB breaks the entire UI. | Wrap the "varying" part in a stable "shield." | "The Shield" |

### 2. SOLID Principles (The "Rules" of Design)
| Name | Definition | Violation Example | Solution | Analogy |
| :--- | :--- | :--- | :--- | :--- |
| **S** (SRP) | One reason to change. | A class that parses JSON and saves to a File. | Split into JSONParser and FileSaver. | The Swiss Army Knife (Bad) vs The Scalpel (Good). |
| **O** (OCP) | Open for Extension, Closed for Modification. | Modifying a switch-case every time you add a feature. | Use Polymorphism/Interfaces to add new behavior. | Plug-Points: You add a lamp without rewiring the house. |
| **L** (LSP) | Subtypes must be substitutable. | An Ostrich class throwing an error for fly(). | Move fly() to a separate Flyable interface. | The Remote Control: If it says "Power," it must turn it ON. |
| **I** (ISP) | Don't force clients to use methods they don't need. | "Fat Interface" forcing an Online user to payInPerson. | Split the Fat Interface into smaller specialized ones. | The Menu: Don't buy the whole Buffet if you only want Salad. |
| **D** (DIP) | Depend on Abstractions, not Concretions. | High-level Switch depends on a Low-level Bulb. | Both depend on a Switchable Interface. | The Socket: The wall doesn't care if you plug in a Phone or a TV. |

---

## Unit 4: Structural, Behavioral & Anti-Patterns

### 1. Design Patterns (Structural & Behavioral)
| Name | Definition | Analogy | Key Use Case |
| :--- | :--- | :--- | :--- |
| **Adapter** | Translates incompatible interfaces. | Travel Plug: Bridge between different socket types. | Integrating Legacy code into new apps. |
| **Facade** | Simplified entry to a complex system. | Front Desk: You talk to one person, they handle the whole hotel. | Hiding a messy 10-class library behind one class. |
| **Proxy** | Placeholder to control access. | Credit Card: Represents money without being the cash. | Lazy Loading (Performance) or Security checks. |
| **Flyweight** | Shares data to save memory. | Library: Everyone shares the books instead of buying them. | Handling 10,000 icons/bullets in a document. |
| **Chain of Resp.** | Passes request along a chain. | Customer Support: Level 1 -> Level 2 -> Manager. | ATM dispensing $50 -> $20 -> $10 bills. |
| **Command** | Action as an object. | Restaurant Order Slip: The slip is the "stored" action. | Implementing Undo/Redo functionality. |
| **Iterator** | Traverse without knowing the shape. | TV Remote: You press "Next" without knowing the channel list. | Moving through a Tree or a List using next(). |

### 2. Anti-Patterns (The "Mistakes")
| Name | Definition | Symptoms | Solution |
| :--- | :--- | :--- | :--- |
| **Analysis Paralysis** | Getting stuck in the planning phase. | Endless meetings, document bloat, no code. | Time-boxing and Agile prototyping. |
| **The God Object** | One class that does everything. | 5,000 lines of code, hard to test, fragile. | Use Pure Fabrication to extract responsibilities. |
| **Spaghetti Code** | Unstructured, tangled dependencies. | Change in one file breaks ten unrelated files. | Follow High Cohesion and Low Coupling. |
