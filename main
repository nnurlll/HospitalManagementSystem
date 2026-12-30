import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient patient1 = new Patient("Akbobek Mereke", 34, "Migraine", 7500.0);
        Patient patient2 = new Patient("Medina Menlibay", 46, "Hypertension", 9500.0);
        Patient patient3 = new Patient();

        Doctor doctor1 = new Doctor("Dr. Rauan Omarov", 48, "Cardiology", 520000.0);
        Doctor doctor2 = new Doctor("Dr. Aigerim Baikenova", 33, "Neurology", 390000.0);
        Doctor doctor3 = new Doctor();

        Patient[] patients = {patient1, patient2, patient3};
        Doctor[] doctors = {doctor1, doctor2, doctor3};

        Department department1 = new Department("Neurology Center", new Doctor[]{doctor1});
        Department department2 = new Department("Outpatient Clinic", new Doctor[]{doctor2, doctor3});
        Department[] departments = {department1, department2};

        Appointment appointment1 = new Appointment(patient1, doctor1, "2026-12-30", "10:15", "111");
        Appointment appointment2 = new Appointment(patient2, doctor2, "2026-12-30", "13:45", "444");
        Appointment appointment3 = new Appointment(patient3, doctor3, "2026-12-31", "09:20", "666");
        Appointment[] appointments = {appointment1, appointment2, appointment3};

        Person[] people = {patient1, patient2, patient3, doctor1, doctor2, doctor3};

        for (Person person : people) {
            person.displayInfo();
        }
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid menu number.");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    for (Patient p : patients) {
                        p.displayInfo();
                    }
                }
                case 2 -> {
                    for (Doctor d : doctors) {
                        d.displayInfo();
                    }
                }
                case 3 -> {
                    for (Department dep : departments) {
                        dep.displayInfo();
                    }
                }
                case 4 -> {
                    for (Appointment app : appointments) {
                        app.displayInfo();
                    }
                }
                case 5 -> {
                    System.out.print("Enter person ID: ");
                    Integer id = readInt(scanner);
                    if (id == null) {
                        System.out.println("Error: Invalid ID input.");
                        break;
                    }
                    Person found = findPersonById(people, id);
                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Error: Person with ID " + id + " not found.");
                    }
                }
                case 6 -> {
                    System.out.print("Enter patient ID: ");
                    Integer id = readInt(scanner);
                    if (id == null) {
                        System.out.println("Error: Invalid ID input.");
                        break;
                    }
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                        break;
                    }
                    System.out.print("Enter charge amount: ");
                    Double amount = readDouble(scanner);
                    if (amount == null) {
                        System.out.println("Error: Invalid amount input.");
                        break;
                    }
                    if (patient.addCharge(amount)) {
                        System.out.println("Success: New balance is " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Charge rejected. Balance remains " + patient.getOutstandingBalance());
                    }
                }
                case 7 -> {
                    System.out.print("Enter patient ID: ");
                    Integer id = readInt(scanner);
                    if (id == null) {
                        System.out.println("Error: Invalid ID input.");
                        break;
                    }
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                        break;
                    }
                    System.out.print("Enter payment amount: ");
                    Double amount = readDouble(scanner);
                    if (amount == null) {
                        System.out.println("Error: Invalid amount input.");
                        break;
                    }
                    if (patient.payBill(amount)) {
                        System.out.println("Success: New balance is " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Payment rejected. Balance remains " + patient.getOutstandingBalance());
                    }
                }
                case 8 -> {
                    System.out.print("Enter doctor ID: ");
                    Integer id = readInt(scanner);
                    if (id == null) {
                        System.out.println("Error: Invalid ID input.");
                        break;
                    }
                    Doctor doctor = findDoctorById(doctors, id);
                    if (doctor == null) {
                        System.out.println("Error: Doctor with ID " + id + " not found.");
                        break;
                    }
                    System.out.print("Enter new specialization: ");
                    String newSpec = scanner.nextLine();
                    if (newSpec.isBlank()) {
                        System.out.println("Error: Specialization cannot be blank.");
                    } else {
                        doctor.setSpecialization(newSpec);
                        System.out.println("Success: Updated specialization to " + doctor.getSpecialization());
                    }
                }
                case 0 -> {
                    System.out.println("Exiting Hospital Management System.");
                    running = false;
                }
                default -> System.out.println("Error: Unknown menu option.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("Hospital Management System");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Choose an option: ");
    }

    private static Integer readInt(Scanner scanner) {
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            return null;
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    private static Double readDouble(Scanner scanner) {
        if (!scanner.hasNextDouble()) {
            scanner.nextLine();
            return null;
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d != null && d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}
