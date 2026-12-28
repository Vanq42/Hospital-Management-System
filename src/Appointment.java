public class Appointment {
    private Doctor doctor;
    private Patient patient;
    private AppointmentDetails details;

    public Appointment(Doctor doctor, Patient patient, String date, String time, String room){
        setDoctor(doctor);
        setPatient(patient);
        this.details = new AppointmentDetails(date, time, room);
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayInfo(){
        System.out.println("Doctor: ");
        doctor.displayInfo();
        System.out.println("Patient: ");
        patient.displayInfo();
        System.out.println("AppoinmentDetails: ");
        details.displayInfo();
    }

    public static class AppointmentDetails {
        private String date;
        private String time;
        private String room;

        private AppointmentDetails(){
            date = "Not assigned";
            time = "Not assigned";
            room = "Not assigned";
        }

        private AppointmentDetails(String date, String time, String room){
            setDate(date);
            setTime(time);
            setRoom(room);
        }

        public void setDate(String date) {
            if (isValid(date)){
                this.date = date;
            }
        }

        public void setTime(String time) {
            if (isValid(time)){
                this.time = time;
            }
        }

        public void setRoom(String room) {
            if (isValid(room)){
                this.room = room;
            }
        }

        public void displayInfo(){
            System.out.println("Date: " + date);
            System.out.println("Time: " + time);
            System.out.println("Room: " + room);
        }

        private boolean isValid(String text){
            return text != null || !text.isBlank();
        }
    }

}
