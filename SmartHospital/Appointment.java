package SmartHospital;


import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {

    private int appointmentId;
    private String patientName;
    private String doctorName;
    private LocalDate date;
    private LocalTime time;
    private double fee;
    private String status;

    
    public Appointment(int appointmentId, String patientName,
                       String doctorName, LocalDate date,
                       LocalTime time, double fee) {

        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
        this.fee = fee;
        this.status = "BOOKED";
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public double getFee() {
        return fee;
    }

    public String getStatus() {
        return status;
    }

   
    public void cancel() {
        status = "CANCELLED";
    }

    
    public void display() {
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient: " + patientName);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Fee: Rs." + fee);
        System.out.println("Status: " + status);



        
    }
}

