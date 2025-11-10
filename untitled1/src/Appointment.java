import java.util.concurrent.atomic.AtomicInteger;

public class Appointment {
    private static final AtomicInteger nextId = new AtomicInteger(1);
    private final int appointmentId;

    private String patientName;
    private String patientMobile;
    private String timeSlot;
    private HealthProfessional doctor;

    public Appointment() {
        this.appointmentId = nextId.getAndIncrement();
        this.patientName = "Unknown";
        this.patientMobile = "Unknown";
        this.timeSlot = "Unknown";
        this.doctor = new HealthProfessional();
    }

    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional doctor) {
        this.appointmentId = nextId.getAndIncrement();
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.doctor = doctor;
    }

    public void printDetails() {
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Preferred Time Slot: " + timeSlot);
        System.out.println("Consulting Doctor Details:");
        doctor.printDetails();
    }

    public int getAppointmentId() { return appointmentId; }
    public String getPatientName() { return patientName; }
    public String getPatientMobile() { return patientMobile; }
    public String getTimeSlot() { return timeSlot; }
    public HealthProfessional getDoctor() { return doctor; }
}