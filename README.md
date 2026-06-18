# RideWise - Console Based Ride Sharing System

## Overview

RideWise is a simplified ride-sharing system inspired by Uber/Ola.

The application allows users to:

* Register Riders
* Register Drivers
* View Available Drivers
* Request a Ride
* Match Drivers using different strategies
* Calculate Fare using different pricing strategies
* Complete or Cancel Rides
* Track Ride Status

The primary goal of this project is to demonstrate:

* Object-Oriented Programming (OOP)
* SOLID Principles
* Strategy Pattern
* Composition over Inheritance
* Low Coupling and High Cohesion
* Clean Layered Design

---

# Features

## Rider Management

* Register Rider
* View Rider Details

## Driver Management

* Register Driver
* Update Driver Availability
* View Available Drivers

## Ride Management

* Request Ride
* Assign Driver
* Complete Ride
* Cancel Ride
* View All Rides

## Fare Calculation

* Default Fare Strategy
* Peak Hour Fare Strategy

## Driver Matching

* Nearest Driver Strategy
* Least Active Driver Strategy

---

# Project Structure

```text
src/main/java/com/airtribe/ridewise

├── Main.java

├── model
│   ├── Rider.java
│   ├── Driver.java
│   ├── Ride.java
│   ├── FareReceipt.java
│   ├── RideStatus.java
│   └── VehicleType.java

├── repository
│   ├── RiderRepository.java
│   ├── DriverRepository.java
│   └── RideRepository.java

├── strategy
│   ├── matching
│   │   ├── RideMatchingStrategy.java
│   │   ├── NearestDriverStrategy.java
│   │   └── LeastActiveDriverStrategy.java
│   │
│   └── fare
│       ├── FareStrategy.java
│       ├── DefaultFareStrategy.java
│       └── PeakHourFareStrategy.java

├── service
│   ├── RiderService.java
│   ├── DriverService.java
│   └── RideService.java

├── exception
│   ├── RiderNotFoundException.java
│   ├── RideNotFoundException.java
│   └── NoDriverAvailableException.java

└── util
    └── IdGenerator.java
```

---

# Domain Model

## Rider

| Field    | Type   |
|----------|--------|
| id       | Long   |
| name     | String |
| location | String |

## Driver

| Field           | Type    |
|-----------------|---------|
| id              | Long    |
| name            | String  |
| currentLocation | String  |
| available       | boolean |
| completedRides  | int     |

## Ride

| Field    | Type       |
|----------|------------|
| id       | Long       |
| rider    | Rider      |
| driver   | Driver     |
| distance | double     |
| status   | RideStatus |

## FareReceipt

| Field       | Type          |
|-------------|---------------|
| rideId      | Long          |
| amount      | double        |
| generatedAt | LocalDateTime |

---

# Ride Status

```
REQUESTED
ASSIGNED
COMPLETED
CANCELLED
```

---

# Strategy Pattern

## Ride Matching Strategy

```java
public interface RideMatchingStrategy {

    Driver findDriver(
            Rider rider,
            List<Driver> drivers);
}
```

Implementations:

* NearestDriverStrategy
* LeastActiveDriverStrategy

---

## Fare Strategy

```java
public interface FareStrategy {

    double calculateFare(Ride ride);
}
```

Implementations:

* DefaultFareStrategy
* PeakHourFareStrategy

---

# SOLID Principles Applied

## Single Responsibility Principle (SRP)

Each class has a single responsibility.

Examples:

* RiderService
* DriverService
* RideService
* FareStrategy
* RideMatchingStrategy

---

## Open Closed Principle (OCP)

New strategies can be added without modifying existing services.

Example:

```
SurgeFareStrategy
HighestRatedDriverStrategy
```

---

## Liskov Substitution Principle (LSP)

Any implementation of:

```
FareStrategy
RideMatchingStrategy
```

can replace another implementation.

---

## Interface Segregation Principle (ISP)

Small focused interfaces:

```
FareStrategy
RideMatchingStrategy
```

---

## Dependency Inversion Principle (DIP)

RideService depends on abstractions.

```java
private final FareStrategy fareStrategy;
private final RideMatchingStrategy matchingStrategy;
```

instead of concrete implementations.

---

# Design Principles Used

## DRY

Business logic is centralized in services.

---

## KISS

Simple entity modeling.

No unnecessary complexity.

---

## YAGNI

Only MVP functionality is implemented.

---

## Law Of Demeter

Services communicate directly with collaborators.

No deep method chaining.

---

# Console Menu

```text
===== RideWise =====

1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit
```

---

# Sample Flow

## Register Rider

```text
Choice: 1

Name: Piyush
Location: Pune
```

---

## Register Driver

```text
Choice: 2

Name: Rahul
Location: Pune
```

---

## Request Ride

```text
Choice: 4

Rider Id: 1
Distance: 10
```

Output:

```text
Ride Assigned Successfully
```

---

## Complete Ride

```text
Choice: 5

Ride Id: 1
```

Output:

```text
Ride Completed Successfully
```

---

# How To Run

Build:

```bash
./gradlew clean build
```

Run:

```bash
java -cp build/classes/java/main com.airtribe.ridewise.Main
```

Or run Main.java directly from IntelliJ IDEA.

---

# Future Enhancements

* GPS Coordinates
* Surge Pricing
* Driver Ratings
* Rider Ratings
* Vehicle Based Pricing
* REST APIs
* Spring Boot Integration
* Database Persistence (JPA/Hibernate)
* Real Time Driver Tracking

---

# Learning Outcomes

This project demonstrates:

* OOP Design
* SOLID Principles
* Strategy Pattern
* Composition over Inheritance
* Repository Pattern
* Service Layer Pattern
* Low Coupling
* High Cohesion
* Clean Architecture Thinking
