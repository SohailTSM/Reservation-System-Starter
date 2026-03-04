# UML Class Diagrams - BEFORE Pattern Implementation

This folder contains UML class diagrams showing the structure of classes **BEFORE** applying design patterns.

## 📁 Files

### 1. `strategy_pattern_before.puml`

**Pattern:** Strategy Pattern  
**Target:** Payment Processing in FlightOrder

**Current Problems:**

- `FlightOrder` class contains hard-coded payment logic for both Credit Card and PayPal
- Payment methods are tightly coupled within the order class
- Violates Single Responsibility Principle (order processing + payment processing)
- Difficult to add new payment methods without modifying FlightOrder
- **Metrics:** CBO = 7, LCOM = 64, AMC = 16.62, RFC = 39

**Classes Involved:**

- `Order` (parent class)
- `FlightOrder` (contains all payment logic)
- `CreditCard` (payment data class)
- `Paypal` (static utility class)

### 2. `adapter_pattern_before.puml`

**Pattern:** Adapter Pattern  
**Target:** Aircraft Interface Uniformity

**Current Problems:**

- Three aircraft classes with inconsistent interfaces:
  - `PassengerPlane`: public fields, no getters
  - `Helicopter`: private fields with getters
  - `PassengerDrone`: private field, no getters
- `PassengerPlane` has 82-line switch statement (AMC = 82.00!)
- `Flight` and `ScheduledFlight` use `Object` type for aircraft (no type safety)
- Requires instanceof checks and casting
- **Metrics:** PassengerPlane AMC = 82.00, Flight CBO = 9

**Classes Involved:**

- `PassengerPlane` (public fields, switch statement)
- `Helicopter` (private fields, if-else)
- `PassengerDrone` (hardcoded values)
- `Flight` (uses Object for aircraft)
- `ScheduledFlight` (inherits from Flight)

### 3. `factory_pattern_before.puml`

**Pattern:** Factory Pattern  
**Target:** Aircraft Creation

**Current Problems:**

- Aircraft objects created directly using `new` keyword throughout codebase
- Validation logic scattered across constructors
- Each aircraft class has different initialization approach:
  - `PassengerPlane`: switch statement with 4 cases
  - `Helicopter`: if-else with 2 cases
  - `PassengerDrone`: single hardcoded model
- No centralized creation or validation
- Client code needs to know concrete aircraft classes

**Classes Involved:**

- `PassengerPlane`
- `Helicopter`
- `PassengerDrone`
- Client code (various classes that create aircraft)

---

## 🔧 How to View These Diagrams

### Option 1: VS Code Extension

Install **PlantUML** extension:

```bash
code --install-extension jebbs.plantuml
```

Then open any `.puml` file and press `Alt+D` to preview.

### Option 2: Online Viewer

Copy the content and paste into [PlantUML Online Editor](http://www.plantuml.com/plantuml/uml/)

### Option 3: Command Line

```bash
# Install PlantUML
sudo apt install plantuml

# Generate PNG images
plantuml docs/UML/before/*.puml

# This creates PNG files in the same directory
```

### Option 4: Generate with Java

```bash
# Download plantuml.jar
wget https://sourceforge.net/projects/plantuml/files/plantuml.jar/download -O plantuml.jar

# Generate diagrams
java -jar plantuml.jar docs/UML/before/*.puml
```

---

## 📊 Metrics Summary (Before Implementation)

| Class               | Pattern Target  | Key Metric Issue                 |
| ------------------- | --------------- | -------------------------------- |
| **FlightOrder**     | Strategy        | LCOM = 64, CBO = 7, AMC = 16.62  |
| **PassengerPlane**  | Adapter/Factory | AMC = 82.00 (worst in codebase!) |
| **Flight**          | Adapter         | CBO = 9, uses Object type        |
| **ScheduledFlight** | Adapter         | CBO = 8, inherits issues         |

---

## 📝 Next Steps

After implementing the patterns, create corresponding diagrams in `docs/UML/after/` folder showing:

- Strategy Pattern: PaymentStrategy interface with concrete implementations
- Adapter Pattern: Aircraft interface with uniform implementation
- Factory Pattern: AircraftFactory for centralized creation

Compare metrics before and after to demonstrate improvements.

---

**Generated:** March 3, 2026  
**Project:** Flight Reservation System  
**Assignment:** Take Home Activity 2 - Team 37
