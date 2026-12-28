public class Doctor extends Person{
    private String specialization;
    private double salary;

    public Doctor(){
        super();
        specialization = "Not assigned";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, int salary){
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }

    public void setSpecialization(String spec) {
        if (spec != null || !spec.isBlank()){
            this.specialization = spec;
        }
    }

    public void setSalary(double salary) {
        if (Double.isFinite(salary) && salary > 0){
            this.salary = salary;
        }
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }

    @Override
    public String toString(){
        return "Name: " + name + ", Age: " + age + ", Specialization:"  + specialization + ", Salary: " + salary;
    }
}
