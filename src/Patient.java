public class Patient extends Person {
    private String diagnosis;
    private double outstandingBalance;

    public Patient(){
        super();
        diagnosis = "Not assigned";
        outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, int outstandingBalance){
        super(name, age);
        setDiagnosis(diagnosis);
        addCharge(outstandingBalance);
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis != null || !diagnosis.isBlank()){
            this.diagnosis = diagnosis;
        }
    }

    private boolean isFinitePositive(double number){
        return Double.isFinite(number) && number > 0;
    }

    public boolean addCharge(double amount){
        if (isFinitePositive(amount)){
            outstandingBalance += amount;
            return true;
        }
        return false;
    }

    public boolean payBill(double amount){
        if (isFinitePositive(amount) && amount < outstandingBalance){
            outstandingBalance -= amount;
            return true;
        }
        return false;
    }


    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void displayId(){
        System.out.println(id);
    }

    public void displayParent(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    @Override
    public void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Outstanding Balance: " + outstandingBalance);
    }

    @Override
    public String toString(){
        return "Name: " + name + ", Age: " + age + ", Diagnosis: " + diagnosis + ", Outstanding Balance: " + outstandingBalance;
    }
}
