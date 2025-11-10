public class Specialist extends HealthProfessional {
    private String subspecialty;
    private String certification;

    public Specialist() {
        super();
        this.subspecialty = "Unknown";
        this.certification = "Not Certified";
    }

    public Specialist(int id, String name, String specialization, String subspecialty, String certification) {
        super(id, name, specialization);
        this.subspecialty = subspecialty;
        this.certification = certification;
    }

    @Override
    public void printDetails() {
        System.out.println("==============================");
        System.out.println("The health professional details are:");
        System.out.println("Type: Specialist");
        super.printDetails();
        System.out.println("Subspecialty: " + subspecialty);
        System.out.println("Certification: " + certification);
        System.out.println("==============================");
    }

    public String getSubspecialty() { return subspecialty; }
    public String getCertification() { return certification; }

    public void setSubspecialty(String subspecialty) { this.subspecialty = subspecialty; }
    public void setCertification(String certification) { this.certification = certification; }
}