# Assignment 2: Vehicle Management System

**Name:** Ayagul Zhumadil

**Group:** BDA2605

## A. Project Overview

This is a simple Java program that works with vehicles and their drivers. It has these classes:

- **Vehicle** - an abstract class with the data and methods that all vehicles share.
- **Car, Motorcycle, Truck** - subclasses of Vehicle. Each one has its own fields and its own way to start and stop the engine.
- **Driver** - keeps the name and license number of a driver.
- **Main** - creates the vehicles and drivers, puts the vehicles in one array, and runs them in a loop.

In this project I used inheritance (subclasses extend Vehicle), an abstract class, method overriding, and a Driver that is linked to vehicles.

## B. Class Hierarchy

```
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck

Driver (a Vehicle has a Driver)
```

### Vehicle

Fields:
- `brand` (private)
- `year` (protected)
- `driver` (private)

Constructor: `Vehicle(brand, year)`. It checks that the brand is not empty and the year is positive.

Methods:
- `startEngine()` - abstract, no body
- `stopEngine()` - abstract, no body
- `displayInfo()` - prints the brand and year
- `logAction(String message)` - default access (no modifier)
- getters and setters for the fields

An abstract class cannot be created with `new`. Every subclass must write its own `startEngine()` and `stopEngine()`.

### Car, Motorcycle, Truck

| Class | Extra fields |
|-------|--------------|
| Car | `doors`, `fuelType` |
| Motorcycle | `hasSidecar` |
| Truck | `capacity`, `numAxles` |

Each constructor calls `super(brand, year)` as the first line.

Overridden methods:
- `startEngine()` - each vehicle prints a different message
- `stopEngine()` - each vehicle prints a different message
- `displayInfo()` - calls `super.displayInfo()` and then prints its own fields

### Driver

Fields: `name`, `licenseNumber`.

Method: `displayDriverInfo()` - prints the driver name and license number.

**Association:** Each Vehicle has a Driver field (composition). One Driver object can be given to many vehicles (aggregation).

### Access modifiers

- `private` - `brand`, `driver`, and the fields of the subclasses. Only the class itself can use them.
- `protected` - `year`. Subclasses can use it directly.
- default (no modifier) - `logAction()`. Only classes in the same package can use it.
- `public` - constructors, getters, setters and the other methods.

## C. Instructions to Compile and Run

```
cd src
javac *.java
java Main
```

## D. Screenshots

![Output](docs/screenshots/output1.png)
Output:

```
[LOG] Lamborghini Veneno: starting
Car engine starts (Petrol)
Brand: Lamborghini Veneno, Year: 2013
Doors: 2, Fuel: Petrol
Car engine stops
Driver: Ayagul, License: 270AYA
 
Motorcycle engine roars with a kick start
Brand: Ducati, Year: 2018
Sidecar: false
Motorcycle engine stops
Driver: Botagoz, License: 365BTA
 
Truck diesel engine starts slowly
Brand: Kenworth, Year: 1961
Capacity: 36.0 tons, Axles: 3
Truck engine stops
Driver: Aidana, License: 676DON
```

## E. Reflection

Inheritance made the code simpler. The common data and the method `displayInfo()` are written once in `Vehicle`, and Car, Motorcycle and Truck reuse them. Because all of them are vehicles, I could put them in one `Vehicle[]` array and use one loop. Overriding let each vehicle start and stop its engine in its own way, even though the loop calls the same method. The abstract class also forces every subclass to write `startEngine()` and `stopEngine()`.

The hardest part was the access modifiers. A subclass cannot use a private field of its parent, so I had to use a getter or make the field protected. The default access only works in the same package, so it was easy to mix up with protected. I also had to remember that `super(...)` must be the first line in the constructor, and to check for null so that a vehicle without a driver does not crash the program.
