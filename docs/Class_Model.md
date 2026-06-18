# Class Model

## Rider

| Field    | Type   |
|----------|--------|
| id       | Long   |
| name     | String |
| location | String |

---

## Driver

| Field           | Type    |
|-----------------|---------|
| id              | Long    |
| name            | String  |
| currentLocation | String  |
| available       | boolean |
| completedRides  | int     |

---

## Ride

| Field    | Type       |
|----------|------------|
| id       | Long       |
| rider    | Rider      |
| driver   | Driver     |
| distance | double     |
| status   | RideStatus |

---

## FareReceipt

| Field       | Type          |
|-------------|---------------|
| rideId      | Long          |
| amount      | double        |
| generatedAt | LocalDateTime |

---

## Enums

### RideStatus

- REQUESTED
- ASSIGNED
- COMPLETED
- CANCELLED

### VehicleType

- BIKE
- AUTO
- CAR