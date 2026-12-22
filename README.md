# Vehicle Management System

## A. Project Overview
A small Java console program with vehicles and drivers.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`.
- **Abstraction:** `Vehicle` is abstract and has two abstract methods, `startEngine()` and `stopEngine()`.
- **Association:** every vehicle has a `Driver`. One driver can be used by several vehicles.

## B. Class Hierarchy
```
Vehicle (abstract)
├── Car
├── Motorcycle
└── Truck
```
![UML diagram](docs/uml-diagram.png)

**Overridden methods:** `startEngine()`, `stopEngine()` and `displayInfo()` are overridden in each subclass. Each constructor calls `super(brand, year)`.

**Access modifiers:**
- `private`: fields of subclasses and `Driver`, and `driver` in `Vehicle`.
- `protected`: `brand` in `Vehicle` (subclasses can use it).
- no modifier: `year` in `Vehicle` (visible only inside the same package).

**Driver relationship:** `Vehicle` stores a `Driver`. Drivers are created in `Main` and passed to vehicles, so one driver can belong to many vehicles (aggregation).

## C. How to Compile and Run
```
javac -d out src/*.java
java -cp out Main
```

## D. Screenshots
![Output](docs/screenshots/output.png)

## E. Reflection
Inheritance made the design simpler. The common fields and methods are written once in `Vehicle`, and each subclass only adds its own data. Method overriding lets every vehicle start and stop in its own way. In `Main` one loop over a `Vehicle` array calls the right method for each object automatically.

The hardest part was access modifiers. A `protected` field is open to subclasses, but also to the whole package. A field without a modifier is open only inside the package, and it is easy to forget that it is not private. Because of this, most fields are `private` and only `brand` is `protected`.
