# SOLID Reflection

## S - Single Responsibility Principle

Each class has one responsibility.

Examples:

- RiderService → Rider operations
- DriverService → Driver operations
- RideService → Ride operations
- FareStrategy → Fare calculation
- RideMatchingStrategy → Driver matching

---

## O - Open Closed Principle

The application is open for extension and closed for modification.

New fare strategies can be added:

- SurgeFareStrategy
- FestivalFareStrategy

New matching strategies can be added:

- HighestRatedDriverStrategy
- NearestDriverStrategy

No existing service code changes are required.

---

## L - Liskov Substitution Principle

Any FareStrategy implementation can replace another.

Example:

DefaultFareStrategy

can be replaced with

PeakHourFareStrategy

without changing RideService.

---

## I - Interface Segregation Principle

Small focused interfaces:

- FareStrategy
- RideMatchingStrategy

Clients depend only on methods they require.

---

## D - Dependency Inversion Principle

RideService depends on abstractions.

Example:

```java
private final FareStrategy fareStrategy;

private final RideMatchingStrategy matchingStrategy;
```

Services do not depend on concrete implementations.