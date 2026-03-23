# MetroPark Integrated System

A modern, refactored multilevel parking management system designed for maximum efficiency and modularity.

## Architecture Overview

```mermaid
classDiagram
    class SpaceCategory {
        <<enumeration>>
        COMPACT
        STANDARD
        HEAVY_DUTY
        +getRatePerHour()
    }
    class CarrierType {
        <<enumeration>>
        MOTORCYCLE
        PASSENGER_CAR
        COACH_BUS
        +isCompatibleWith(SpaceCategory)
    }
    class TransportCarrier {
        -String registrationId
        -CarrierType carrierType
    }
    class ParkingSpace {
        -String spaceId
        -SpaceCategory category
        -int level
        -boolean occupied
        +isAvailable()
        +reserve()
        +vacate()
    }
    class ValidationToken {
        -String tokenId
        -TransportCarrier carrier
        -ParkingSpace space
        -LocalDateTime issuedAt
    }
    class ManagementCore {
        -List<ParkingSpace> managedSpaces
        +allocateSpace()
        +processDeparture()
        +getLiveOccupancy()
    }
    class FeeService {
        <<service>>
        +computeStayFee()
    }

    ManagementCore --> ParkingSpace
    ManagementCore --> ValidationToken
    ValidationToken --> TransportCarrier
    ValidationToken --> ParkingSpace
    ParkingSpace --> SpaceCategory
    TransportCarrier --> CarrierType
```

## Key Enhancements

### 1. Unified Management Interface
The `ManagementCore` acts as the central brain of the facility, handling space allocation using proximity algorithms and managing the lifecycle of every parking transaction.

### 2. Intelligent Space Allocation
Spaces are categorized into `COMPACT`, `STANDARD`, and `HEAVY_DUTY`. The system automatically identifies the most suitable and nearest space relative to the entry `AccessPoint`.

### 3. Decoupled Billing Service
The `FeeService` provides independent logic for calculating stay fees, allowing for easy updates to pricing models without affecting the core management logic.

### 4. Professional Naming Convention
Transitioned from generic names to a more enterprise-ready vocabulary:
- `ParkingLot` -> `ManagementCore`
- `Vehicle` -> `TransportCarrier`
- `Ticket` -> `ValidationToken`
- `Gate` -> `AccessPoint`

## Usage Guide

### Compilation
To compile the system from the root directory:
```bash
javac -d out src/org/metropark/system/*.java
```

### Execution
To launch the integrated demonstration:
```bash
java -cp out org.metropark.system.MainApp
```

---
*Developed for MetroPark Integrated Solutions.*
