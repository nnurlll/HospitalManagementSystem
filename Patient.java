public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidNonNegativeMoney(outstandingBalance) ? outstandingBalance : 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    // No public setter for outstandingBalance (Step 4)

    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositiveMoney(amount)) {
            return false;
        }
        double updated = this.outstandingBalance + amount;
        if (!Double.isFinite(updated)) {
            return false;
        }
        this.outstandingBalance = updated;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidPositiveMoney(amount) || amount > this.outstandingBalance) {
            return false;
        }
        this.outstandingBalance -= amount;
        return true;
    }

    private boolean isValidText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private boolean isValidNonNegativeMoney(double amount) {
        return Double.isFinite(amount) && amount >= 0.0;
    }

    private boolean isValidPositiveMoney(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    @Override
    public void displayInfo() {
        // Uses protected id directly and private superclass fields via getters (Step 6)
        System.out.println("Patient -> ID: " + id + " | Name: " + getName()
                + " | Age: " + getAge() + " | Diagnosis: " + diagnosis
                + String.format(" | Balance: %.2f", outstandingBalance));
    }

    @Override
    public String toString() {
        return "Patient " + formatIdTag() + " {name='" + getName() + "', age=" + getAge()
                + ", diagnosis='" + diagnosis + "', outstandingBalance="
                + String.format("%.2f", outstandingBalance) + "}";
    }

    public String getShortTag() {
        return null;
    }
}
