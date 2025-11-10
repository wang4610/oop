public class GeneralPractitioner extends HealthProfessional {
    private boolean acceptsNewPatients;
    private int yearsOfExperience;

    public GeneralPractitioner() {
        super();
        this.acceptsNewPatients = true;
        this.yearsOfExperience = 0;
    }

    public GeneralPractitioner(int id, String name, String specialization, boolean acceptsNewPatients, int yearsOfExperience) {
        super(id, name, specialization);
        this.acceptsNewPatients = acceptsNewPatients;
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public void printDetails() {
        System.out.println("==============================");
        System.out.println("The health professional details are:");
        System.out.println("Type: General Practitioner");
        super.printDetails();
        System.out.println("Accepts New Patients: " + (acceptsNewPatients ? "Yes" : "No"));
        System.out.println("Years of Experience: " + yearsOfExperience);
        System.out.println("==============================");
    }

    public boolean isAcceptsNewPatients() { return acceptsNewPatients; }
    public int getYearsOfExperience() { return yearsOfExperience; }

    public void setAcceptsNewPatients(boolean acceptsNewPatients) { this.acceptsNewPatients = acceptsNewPatients; }
    public void setYearsOfExperience(int yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }
}