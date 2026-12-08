# Day 12 Task – Java Arrays, Enums and OOP

This package contains Java solutions for all three sets in the supplied Hexaware Day 12 assignment.

## Requirements
- JDK 17 or later (the code uses standard Java features and does not require preview features).
- Run commands from the project root.

## Compile
```bash
javac -d out $(find src/main/java -name "*.java")
```

## Run each solution
```bash
java -cp out com.hexaware.day12.insurance.InsuranceDemo
java -cp out com.hexaware.day12.rental.RentalDemo
java -cp out com.hexaware.day12.hospital.HospitalDemo
```
On Windows PowerShell, compile with:
```powershell
Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
```

## Set 1 – Insurance Policy Hierarchy
- `PolicyStatus` enum, abstract `Policy`, and Motor/Health/Travel concrete policies.
- Validated, encapsulated policy number; eight original policy records plus a new `HomePolicy`.
- One `Policy[]` loop demonstrates runtime polymorphism.
- 2D regional collection array and jagged branch array demonstrate totals.
- `HomePolicy` extends the abstraction without modifying the existing policy-processing loop (open/closed principle).

## Set 2 – Vehicle Rental System
- `VehicleType` enum stores daily rates; abstract `Vehicle` defines `lateFee`.
- Car, Bike and Van implement different late-fee rules; registration number is validated.
- `Rental` has-a `Vehicle` and `Customer`; rental invoice calculates base and late fees.
- Car and Bike implement `Insurable`.
- Rental concerns are split across Vehicle, Customer and Rental classes rather than a God class (single-responsibility separation).

## Set 3 – Hospital Billing Model
- `VisitType` enum and abstract `Visit`; outpatient, inpatient and emergency subclasses override billing.
- Immutable `visitId` uses `final`.
- Patient and Doctor are object references held by Visit; overloaded `calculateBill()` supports a discount variant.
- Visits are stored in an array and processed in one polymorphic loop; a 2D department total array is included.

## Design notes
- Inheritance is suitable for Motor/Health/Travel policies because they are kinds of Policy and share a common premium contract.
- Composition is suitable for Rental–Vehicle–Customer and Visit–Patient–Doctor: a rental is not a vehicle, and a visit is not a patient or doctor. These objects collaborate without forcing an incorrect IS-A relationship.
- An abstract class shares state and common implementation; an interface such as `Insurable` expresses a capability that unrelated vehicle classes can implement.
- Sample monthly arrays use illustrative values because the assignment does not prescribe actual business figures.
