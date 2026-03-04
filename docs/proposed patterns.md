**Members Team-37** :

- Sohail Memon - 2025201075
- Kathan Patel - 2025201029
- Mohd Ahmad - 2025201039
- Ankit Chavda - 2025201045
- Tarun Rajai - 2025201034

# Design Patterns Analysis

## 1. Factory Pattern

### Location

- PassengerPlane.java
- Helicopter.java
- PassengerDrone.java

### Problem

Aircraft objects are created directly with inconsistent constructors and model validation scattered across multiple classes. Each aircraft type has different initialization logic embedded within constructors, leading to:

- Code duplication in validation
- Difficult maintenance when adding new aircraft types
- Inconsistent object creation patterns

Each class handles its own validation differently, and aircraft types have no common interface.

### Solution

Create an `AircraftFactory` to centralize aircraft creation

## 2. Strategy Pattern

### Location

- FlightOrder.java

### Problem

Payment processing logic is hard-coded within `FlightOrder` class with separate methods for each payment type:

- `processOrderWithCreditCard()`
- `processOrderWithPayPal()`
- `payWithCreditCard()`
- `payWithPayPal()`

This violates the Open/Closed Principle and makes adding new payment methods difficult.

### Solution

Implement a `PaymentStrategy` interface

## 3. Builder Pattern

### Location

- FlightOrder.java
- ScheduledFlight.java
- Customer.java

### Problem

Complex object construction with multiple parameters makes order creation cumbersome and error-prone

### Location

e.g. createOrder method in Customer.java

The order creation process involves multiple steps and validations that could be better organized.

### Solution

Create a `FlightOrderBuilder` for step-by-step construction:

## 4. Observer Pattern

### Location

- ScheduledFlight.java
- Schedule.java
- Customer.java

### Problem

There is no notification mechanism when flight details change:

- Price updates (`setCurrentPrice()`)
- Capacity changes (passengers added/removed)
- Flight cancellations
- Schedule modifications

Customers and orders are not notified of important changes affecting their bookings.

### Solution

Implement Observer pattern for flight change notifications

## 5. Adapter Pattern

### Location

- Flight.java
- ScheduledFlight.java

### Problem

Inconsistent interfaces for different aircraft types:

- `PassengerPlane`: public fields (`model`, `passengerCapacity`, `crewCapacity`)
- `Helicopter`: private fields with getter methods
- `PassengerDrone`: hardcoded values, no capacity methods

### Solution

Create a uniform `Aircraft` interface:
