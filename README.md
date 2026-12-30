# HospitalManagementSystem

A console-based Java OOP project demonstrating **encapsulation**, **inheritance**, **polymorphism**, **interfaces**, and **object relationships** (association, aggregation, and composition).

## Project Structure
- `Billable.java` — Interface declaring `addCharge(double)` and `payBill(double)`.
- `Person.java` — Direct superclass of `Patient` and `Doctor` (indirect superclass: `Object`).
- `Patient.java` — Subclass of `Person`, implements `Billable`.
- `Doctor.java` — Subclass of `Person`.
- `Department.java` — Aggregation (`Department` holds an array of existing `Doctor` references).
- `Appointment.java` — Association (`Patient`, `Doctor`) + Composition (`AppointmentDetails`).
- `AppointmentDetails.java` — Owned internally by `Appointment` via a `private final` reference.
- `main.java` — Console menu application with `Scanner` input validation.
- `HospitalTests.java` — Automated unit tests covering Step 10 scenarios.

## How to Run
1. Compile all files:
   ```bash
   javac -d out *.java
   ```
2. Run the application:
   ```bash
   java -cp out Main
   ```
3. Run the tests:
   ```bash
   java -cp out HospitalTests
   ```

## UML Class Diagram

```mermaid
classDiagram
    class Billable {
        <<interface>>
        +addCharge(amount: double) boolean
        +payBill(amount: double) boolean
    }

    class Person {
        #id: int
        -name: String
        -age: int
        -idGenerator: int$ = 1
        +Person()
        +Person(name: String, age: int)
        +getId() int
        +getName() String
        +setName(name: String) boolean
        +getAge() int
        +setAge(age: int) boolean
        ~formatIdTag() String
        -isValidName(value: String) boolean
        -isValidAge(value: int) boolean
        +displayInfo() void
        +toString() String
    }

    class Patient {
        -diagnosis: String
        -outstandingBalance: double
        +Patient()
        +Patient(name: String, age: int, diagnosis: String, outstandingBalance: double)
        +getDiagnosis() String
        +setDiagnosis(diagnosis: String) boolean
        +getOutstandingBalance() double
        +addCharge(amount: double) boolean
        +payBill(amount: double) boolean
        -isValidText(value: String) boolean
        -isValidNonNegativeMoney(amount: double) boolean
        -isValidPositiveMoney(amount: double) boolean
        +displayInfo() void
        +toString() String
    }

    class Doctor {
        -specialization: String
        -salary: double
        +Doctor()
        +Doctor(name: String, age: int, specialization: String, salary: double)
        +getSpecialization() String
        +setSpecialization(specialization: String) boolean
        +getSalary() double
        +setSalary(salary: double) boolean
        -isValidText(value: String) boolean
        -isValidNonNegativeMoney(amount: double) boolean
        +displayInfo() void
        +toString() String
    }

    class Department {
        -name: String
        -doctors: Doctor[]
        +Department(name: String, doctors: Doctor[])
        +getName() String
        +getDoctors() Doctor[]
        +displayDepartmentInfo() void
    }

    class AppointmentDetails {
        -date: String
        -time: String
        -room: String
        +AppointmentDetails(date: String, time: String, room: String)
        +getDate() String
        +getTime() String
        +getRoom() String
        -validateField(value: String, fallback: String) String
        +toString() String
    }

    class Appointment {
        -patient: Patient
        -doctor: Doctor
        -details: AppointmentDetails
        +Appointment(patient: Patient, doctor: Doctor, date: String, time: String, room: String)
        +getPatient() Patient
        +getDoctor() Doctor
        +getDetails() AppointmentDetails
        +displayAppointment() void
    }

    Person <|-- Patient : inheritance
    Person <|-- Doctor : inheritance
    Billable <|.. Patient : realization
    Department "1" o-- "0..*" Doctor : aggregation
    Appointment "0..*" --> "1" Patient : association
    Appointment "0..*" --> "1" Doctor : association
    Appointment "1" *-- "1" AppointmentDetails : composition
```

## OOP Concepts Demonstrated
- **Direct & Indirect Superclasses:** `Person` is the direct superclass of `Patient` and `Doctor`; `java.lang.Object` is their indirect superclass. Overriding `toString()` demonstrates replacing an inherited `Object` method.
- **Access Modifiers:** `protected int id` is accessed directly inside subclasses; `private` superclass fields are accessed through getters; package-private `formatIdTag()` in `Person` is called by `Patient` and `Doctor`.
- **Polymorphism & Abstraction:** `Patient` and `Doctor` are stored in a `Person[]` array, calling overridden `displayInfo()` through a common reference. `Patient` implements the `Billable` interface.

## Test Results (Step 10)

| Test scenario | Input | Expected result | Actual result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | 3 patients (`p1–p3`), 3 doctors (`d1–d3`) | Unique IDs across both subclasses | Assigned IDs 1–6 sequentially via `idGenerator` |
| Invalid name, age or salary | `""`, `-5`, `150`, `-1000` | Safe constructor default or unchanged existing value | Constructors default to `"Unknown"`/`0`; setters return `false` and preserve state |
| Charge 2000 to balance 5000 | Menu `6`, ID `1`, amount `2000` | Balance becomes `7000` | Balance updated to `7000.00` |
| Pay 3000 from balance 7000 | Menu `7`, ID `1`, amount `3000` | Balance becomes `4000` | Balance updated to `4000.00` |
| Pay 5000 from balance 4000 | Menu `7`, ID `1`, amount `5000` | Rejected; balance unchanged | Error printed; balance remained `4000.00` |
| Zero, negative or nonfinite amount | `0`, `-100`, `NaN`, `Infinity` | Rejected; balance unchanged | Error printed; balance unchanged |
| Update a doctor specialization | Menu `8`, Doctor ID `5`, `"Pediatric Neurology"` | Appointment displays updated value | Menu `4` showed `"Pediatric Neurology"` on the linked appointment |
| Display department / appointment | Menu `3` and `4` | Correct linked objects and owned details | Departments and appointments displayed exact linked objects and date/time/room |
| Unknown ID or invalid menu input | ID `99`, menu `"abc"` or `12` | Error message; menu continues | Error message shown; loop continued without crashing |
| Select Exit | Menu `0` | Application terminates normally | Printed goodbye message and exited with code 0 |
