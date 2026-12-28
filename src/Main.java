import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Patient[] patients = new Patient[10];
    static int patientCnt = 0;
    static Doctor[] doctors = new Doctor[10];
    static int doctorCnt = 0;
    static Department[] departments = new Department[20];
    static int departmentCnt = 0;
    static Appointment[] appointments = new Appointment[20];
    static int appointmentCnt = 0;
    public static void main(String[] args){
        int input = scanner.nextInt();
        switch (input) {

            case 1:
                displayPatients();
                break;

            case 2:
                displayDoctors();
                break;

            case 3:
                displayDepartments();
                break;

            case 4:
                displayAppointments();
                break;

            case 5:
                findPerson();
                break;

            case 6:
                addPatientCharge();
                break;

            case 7:
                payPatientBill();
                break;

            case 8:
                updateDoctorSpecialization();
                break;

            case 0:
                System.out.println("Exit");
                break;
        }

    }
    private static Patient findPatient() {
        System.out.print("Enter patient ID: ");
        int id = scanner.nextInt();
        for (int i = 0; i < patientCnt; i++) {
            if (patients[i].getId() == id) {
                return patients[i];
            }
        }
    }
    public static void displayPatients() {
        for (int i = 0; i < patientCnt; i++) {
            patients[i].displayInfo();
        }
    }

    public static void displayDoctors() {
        for (int i = 0; i < doctorCnt; i++) {
            doctors[i].displayInfo();
        }
    }

    public static void displayDepartments() {
        for (int i = 0; i < departmentCnt; i++) {
            System.out.println(departments[i]);
        }
    }

    public static void displayAppointments() {
        for (int i = 0; i < appointmentCnt; i++) {
            System.out.println(appointments[i]);
        }
    }

    // 5. Find a person by ID
    public static void findPerson() {
        System.out.println("Enter ID: ");
        int id = scanner.nextInt();

        for (int i = 0; i < patientCnt; i++) {
            if (patients[i].getId() == id) {
                patients[i].displayInfo();
                return;
            }
        }
        for (int i = 0; i < doctorCnt; i++) {
            if (doctors[i].getId() == id) {
                doctors[i].displayInfo();
                return;
            }
        }
    }

    public static void addPatientCharge() {
        Patient patient = findPatient();
        System.out.print("Enter charge: ");
        double amount = scanner.nextDouble();
        if (patient.addCharge(amount)) {
            System.out.println("Charge added successfully!");
        } else {
            System.out.println("Charge rejected! Invalid amount.");
        }
    }

    public static void payPatientBill() {
        Patient patient = findPatient();
        System.out.print("Enter payment amount: ");
        double amount = scanner.nextDouble();

        if (patient.payBill(amount)) {
            System.out.println("Payment successful");
        } else {
            System.out.println("Payment denied");
        }
    }

    public static void updateDoctorSpecialization() {
        System.out.print("Enter doctor ID: ");
        int id = scanner.nextInt();
        Doctor doctor = null;
        for (int i = 0; i < doctorCnt; i++) {
            if (doctors[i].getId() == id) {
                doctor = doctors[i];
                break;
            }
        }
        scanner.nextLine();
        System.out.print("Enter new specialization: ");
        doctor.setSpecialization(scanner.nextLine());
    }


}