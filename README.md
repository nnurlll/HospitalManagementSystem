# HospitalManagementSystem

## Project Structure
- `Billable.java` - Interface declaring `addCharge(double)` and `payBill(double)`.
- `Person.java` — Direct superclass of `Patient` and `Doctor` (indirect superclass: `Object`).
- `Patient.java` — Subclass of `Person`, implements `Billable`.
- `Doctor.java` — Subclass of `Person`.
- `Department.java` — Aggregation (`Department` holds an array of existing `Doctor` references).
- `Appointment.java` — Association (`Patient`, `Doctor`) + Composition (`AppointmentDetails`).
- `AppointmentDetails.java` — Owned internally by `Appointment` via a `private final` reference.
- `main.java` — Console menu application with `Scanner` input validation.
- `docs/` — Contains the exported UML class diagram (PNG/PDF).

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
