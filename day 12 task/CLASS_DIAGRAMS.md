# Class diagrams

## Insurance Policy Hierarchy
```mermaid
classDiagram
class Policy {<<abstract>> -String policyNumber -PolicyStatus status +calculatePremium()* }
Policy <|-- MotorPolicy
Policy <|-- HealthPolicy
Policy <|-- TravelPolicy
Policy <|-- HomePolicy
Policy --> PolicyStatus
```

## Vehicle Rental System
```mermaid
classDiagram
class Vehicle {<<abstract>> -String registrationNumber +lateFee(int)* }
Vehicle <|-- Car
Vehicle <|-- Bike
Vehicle <|-- Van
Insurable <|.. Car
Insurable <|.. Bike
Rental o-- Vehicle
Rental o-- Customer
Vehicle --> VehicleType
```

## Hospital Billing Model
```mermaid
classDiagram
class Visit {<<abstract>> -String visitId +calculateBill()* +calculateBill(double) }
Visit <|-- OutPatientVisit
Visit <|-- InPatientVisit
Visit <|-- EmergencyVisit
Visit o-- Patient
Visit o-- Doctor
Visit --> VisitType
```
