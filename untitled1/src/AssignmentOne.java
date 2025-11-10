import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AssignmentOne {
    private static List<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== Welcome to the Health Service Appointment System ===");
        System.out.println();

        // Part 3 – Using classes and objects
        System.out.println("=== Part 3: Using classes and objects ===");

        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Emily Carter", "Family Medicine", true, 10);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Michael Brown", "General Practice", false, 5);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Sarah Davis", "Pediatrics", true, 8);

        Specialist spec1 = new Specialist(201, "Dr. Robert Wilson", "Cardiology", "Interventional Cardiology", "FRACP");
        Specialist spec2 = new Specialist(202, "Dr. Lisa Garcia", "Neurology", "Stroke Medicine", "FRACP, FAHA");

        System.out.println("\n--- Health Professionals List ---");
        gp1.printDetails();
        System.out.println();
        gp2.printDetails();
        System.out.println();
        gp3.printDetails();
        System.out.println();
        spec1.printDetails();
        System.out.println();
        spec2.printDetails();

        System.out.println("\n------------------------------");

        // Part 5 – Collection of appointments
        System.out.println("\n=== Part 5: Collection of appointments ===");

        System.out.println("\n--- Creating Appointments ---");
        createAppointment("John Doe", "1234567890", "09:00", gp1);
        createAppointment("Jane Smith", "0987654321", "11:15", gp2);
        createAppointment("Bob Johnson", "1122334455", "14:30", spec1);
        createAppointment("Alice Williams", "5566778899", "16:00", spec2);
        createAppointment("", "5566778899", "17:00", spec2);

        System.out.println("\n--- Printing All Appointments ---");
        printExistingAppointments();

        String mobileToCancel = "0987654321";
        System.out.println("\n--- Canceling Appointment (Mobile: " + mobileToCancel + ") ---");
        cancelBooking(mobileToCancel);

        System.out.println("\n--- Printing Appointments After Cancellation ---");
        printExistingAppointments();

        System.out.println("\n------------------------------");
        System.out.println("=== Thank You for Using the System ===");
    }

    public static void createAppointment(String patientName, String patientMobile,
                                         String timeSlot, HealthProfessional doctor) {
        if (patientName == null || patientName.trim().isEmpty() ||
                patientMobile == null || patientMobile.trim().isEmpty() ||
                timeSlot == null || timeSlot.trim().isEmpty() ||
                doctor == null) {
            System.out.println("Error: All fields are required. Appointment not created.");
            return;
        }
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment created for " + patientName + " (ID: " + newAppointment.getAppointmentId() + ").");
    }

    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments.");
            return;
        }
        System.out.println("Total Appointments: " + appointments.size());
        for (Appointment app : appointments) {
            System.out.println("\n--------------------------------------");
            app.printDetails();
        }
        System.out.println("--------------------------------------");
    }

    public static void cancelBooking(String patientMobile) {
        if (patientMobile == null || patientMobile.trim().isEmpty()) {
            System.out.println("Error: Mobile number cannot be empty.");
            return;
        }

        boolean found = false;
        Iterator<Appointment> iterator = appointments.iterator();
        while (iterator.hasNext()) {
            Appointment app = iterator.next();
            if (app.getPatientMobile().equals(patientMobile)) {
                iterator.remove();
                found = true;
                System.out.println("Appointment for " + app.getPatientName() + " (ID: " + app.getAppointmentId() + ") canceled.");
                break;
            }
        }
        if (!found) {
            System.out.println("Error: No appointment found with mobile " + patientMobile + ".");
        }
    }
}