public class Department {
    private String departmentName;
    private Doctor[] doctors;

    public Department() {
        departmentName = "Not assigned";
        doctors = new Doctor[0];
    }

    public Department(String name, Doctor[] doctors){
        setDepartmentName(name);
        setDoctors(doctors);
    }

    public void setDepartmentName(String name) {
        if (name != null || !name.isBlank()){
            this.departmentName = name;
        }
    }

    public void setDoctors(Doctor[] doctors) {
        if (doctors != null){
            this.doctors = doctors;
        }
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public void displayInfo(){
        System.out.println("Name: " + departmentName);
        System.out.println("Doctors: ");
        for (int i = 0; i < doctors.length; i++){
            doctors[i].displayInfo();
        }
    }
}
