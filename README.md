# HospitalManagementSystem

## How to Run
Open the project in IntelliJ IDEA and run src/Main.java. Menu options: 1 patients, 2 doctors, 3 departments, 4 appointments, 5 find by ID, 6 add charge, 7 pay bill, 8 change specialization, 0 exit.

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
        +displayInfo() void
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
        +displayInfo() void
    }

    Person <|-- Patient : inheritance
    Person <|-- Doctor : inheritance
    Billable <|.. Patient : realization
    Department "1" o-- "0..*" Doctor : aggregation
    Appointment "0..*" --> "1" Patient : association
    Appointment "0..*" --> "1" Doctor : association
    Appointment "1" *-- "1" AppointmentDetails : composition
```

## Test Results (Step 10)

| Test scenario | Input | Expected result | Actual result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | `patient1`–`patient3`, `doctor1`–`doctor3` | Unique IDs across both subclasses | Assigned IDs `1–6` sequentially via `idGenerator` |
| Invalid name, age or salary | `""`, `-5`, `150`, `-1000` | Safe constructor default or unchanged existing value | Constructors default to `"Unknown"`/`0`; setters reject invalid values and preserve state |
| Charge 2000 to balance | Menu `6`, ID `1` (`Akbobek Mereke`, `7500.0`), amount `2000` | Balance increases by `2000` | `Success: New balance is 9500.0` |
| Pay 3000 from balance | Menu `7`, ID `1`, amount `3000` | Balance decreases by `3000` | `Success: New balance is 6500.0` |
| Pay more than balance | Menu `7`, ID `1`, amount `9000` | Rejected; balance unchanged | `Error: Payment rejected. Balance remains 6500.0` |
| Zero, negative or nonfinite amount | `0`, `-100`, `NaN`, `Infinity` | Rejected; balance unchanged | Error printed; balance unchanged |
| Update a doctor specialization | Menu `8`, ID `4` (`Dr. Rauan Omarov`), `"Interventional Cardiology"` | Appointment displays updated value | Menu `4` showed `"Interventional Cardiology"` on `appointment1` |
| Display department / appointment | Menu `3` and `4` | Correct linked objects and owned details | Displayed `Neurology Center`, `Outpatient Clinic`, and appointments in rooms `111`, `444`, `666` |
| Unknown ID or invalid menu input | ID `99`, menu `"abc"` or `12` | Error message; menu continues | Error message shown; loop continued without crashing |
| Select Exit | Menu `0` | Application terminates normally | Printed `Exiting Hospital Management System.` and exited normally |
