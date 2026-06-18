# Object Relationships

## Rider -> Ride

Association

A Rider can create multiple rides.

```text
Rider 1 ------ * Ride
```

---

## Driver -> Ride

Association

A Driver can complete multiple rides.

```text
Driver 1 ------ * Ride
```

---

## Ride -> FareReceipt

Composition

FareReceipt cannot exist without Ride.

```text
Ride ------ FareReceipt
```

---

## RideService -> Strategy

Composition

RideService uses:

- RideMatchingStrategy
- FareStrategy

```text
RideService
    |
    +---- RideMatchingStrategy
    |
    +---- FareStrategy
```

---

## Repository Relationships

```text
RiderService
    |
    +---- RiderRepository

DriverService
    |
    +---- DriverRepository

RideService
    |
    +---- RideRepository
    +---- RiderRepository
    +---- DriverRepository
```

---

## Architecture

```text
Main
  |
  v
Services
  |
  v
Repositories
  |
  v
Models

Strategies
  |
  v
RideService
```