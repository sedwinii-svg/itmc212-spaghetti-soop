# University Enrollment & Billing System (Modular v2)

Refactored multi-file Object-Oriented Programming (OOP) architecture for the University Enrollment & Billing System.

## Package Structure
- `com.university.interfaces`: Segregated role capabilities (`Auditable`, `Billable`, `ClearanceEligible`, `Enrollable`, `GrantEligible`, `RecordPrintable`, `StipendReceivable`)
- `com.university.model`: Encapsulated domain hierarchy (`UniversityMember`, `AcademicStudent`, `RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, `ExternalAuditor`)
- `com.university.service`: Safe polymorphic registry and service operations (`UniversityRegistryService`)
- `com.university.app`: Interactive console entry point (`UniversityConsoleApp`)

## Build & Run
```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin com.university.app.UniversityConsoleApp
```
