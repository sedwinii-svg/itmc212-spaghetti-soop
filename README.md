# University Enrollment & Billing System

A modular, console-based Java application for managing university members, course enrollment, tuition assessments, payments, official records, and clearance checks.

The project demonstrates object-oriented programming concepts through an abstract class hierarchy, focused capability interfaces, encapsulation, and polymorphism.

## Features

- View all registered university members.
- Register undergraduates, graduate students, international exchange students, teaching assistants, and external auditors.
- Enroll eligible students in courses or add courses to an external auditor's audit list.
- Calculate billing assessments and apply applicable grants, discounts, or stipend adjustments.
- Record payments and check outstanding balances.
- Display official records and evaluate clearance eligibility.
- Perform role-specific administrative updates:
  - Update a graduate student's thesis topic.
  - Update an exchange student's visa status.
  - Update a teaching assistant's monthly stipend.

The registry is initialized with sample records when the application starts. Records are stored in memory, so changes are not saved after the program exits.

## Requirements

- Java Development Kit (JDK) 8 or later
- A terminal or command prompt

Check that Java is installed:

```bash
java -version
javac -version
```

## Project Structure

```text
UniversityRefactoredSystem/
├── src/
│   └── com/university/
│       ├── app/
│       │   └── UniversityConsoleApp.java
│       ├── interfaces/
│       │   ├── Auditable.java
│       │   ├── Billable.java
│       │   ├── ClearanceEligible.java
│       │   ├── Enrollable.java
│       │   ├── GrantEligible.java
│       │   ├── RecordPrintable.java
│       │   └── StipendReceivable.java
│       ├── model/
│       │   ├── AcademicStudent.java
│       │   ├── ExternalAuditor.java
│       │   ├── GraduateStudent.java
│       │   ├── InternationalExchangeStudent.java
│       │   ├── RegularUndergrad.java
│       │   ├── TeachingAssistant.java
│       │   └── UniversityMember.java
│       └── service/
│           └── UniversityRegistryService.java
├── bin/                     # Compiled class files (if included)
└── README.md
```

## Compile and Run

Open a terminal in the project root directory (`UniversityRefactoredSystem`).

### macOS / Linux

Compile the source files:

```bash
mkdir -p bin
javac -d bin src/com/university/interfaces/*.java src/com/university/model/*.java src/com/university/service/*.java src/com/university/app/*.java
```

Run the application:

```bash
java -cp bin com.university.app.UniversityConsoleApp
```

### Windows (Command Prompt)

Compile the source files:

```bat
if not exist bin mkdir bin
javac -d bin src\com\university\interfaces\*.java src\com\university\model\*.java src\com\university\service\*.java src\com\university\app\*.java
```

Run the application:

```bat
java -cp bin com.university.app.UniversityConsoleApp
```

## Main Menu

When the application starts, use the following menu options:

| Option | Action |
|---|---|
| `1` | List all registered records |
| `2` | Register a new person |
| `3` | Enroll a course or add an audit course |
| `4` | Assess tuition/billing and optionally apply a grant or discount |
| `5` | Process a payment |
| `6` | View an official record and check clearance |
| `7` | Perform a role-specific administrative update |
| `0` | Exit the application |

Follow the prompts shown in the console. When selecting an existing member, use the record index displayed by option `1`.

## Design Overview

- **Abstract classes:** `UniversityMember` defines shared member information and billing/clearance behavior. `AcademicStudent` provides shared academic enrollment behavior.
- **Capability interfaces:** Interfaces such as `Enrollable`, `Auditable`, `GrantEligible`, and `StipendReceivable` describe specific abilities without forcing every member type to implement unrelated operations.
- **Encapsulation:** Fields are kept private and accessed or updated through methods that validate input.
- **Polymorphism:** The application works with `UniversityMember` references while each concrete member type provides its own registration, assessment, and record behavior.
- **Service layer:** `UniversityRegistryService` manages the member collection and delegates enrollment/audit and administrative operations.

## Notes and Limitations

- This is a console application; it does not include a graphical user interface.
- Data is held in memory and is reset to the sample data each time the application is launched.
- Monetary amounts are displayed in Philippine pesos (PHP).
- The application uses record indexes for selection rather than searching by member ID.
