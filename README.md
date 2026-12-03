# University Enrollment & Billing System (Refactored OOP v2)

A modular, console-based Java application refactored from a monolithic legacy codebase (`UniversityLegacySystem.java`) using an **IS-A / CAN-DO Role Hierarchy**, **Interface Segregation**, **Encapsulation**, and **Safe Polymorphism**.

## Project Structure
- `src/com/university/interfaces/` — Segregated capability interfaces (`Enrollable`, `Auditable`, `Billable`, `GrantEligible`, `StipendReceivable`, `ClearanceEligible`, `RecordPrintable`)
- `src/com/university/model/` — Abstract base classes (`UniversityMember`, `AcademicStudent`) and concrete domain models (`RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, `ExternalAuditor`)
- `src/com/university/service/` — Registry and business logic (`UniversityRegistryService`)
- `src/com/university/app/` — Console UI entry point (`UniversityConsoleApp`)

## How to Compile & Run
```bash
javac -d bin src/com/university/interfaces/*.java src/com/university/model/*.java src/com/university/service/*.java src/com/university/app/*.java
java -cp bin com.university.app.UniversityConsoleApp
```
