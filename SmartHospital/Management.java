package SmartHospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.*;
// import java.util.function.Consumer;
// import java.util.function.Function;
// import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Management {
    public static void main(String[] args) {
         
        //Doctor----
         Supplier<List<Doctor>> supplier = () -> List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
        );

        List<Doctor> doctors = supplier.get();

        
        System.out.println("===== ALL DOCTORS =====");

        Consumer<Doctor> display = d -> d.display();

        doctors.forEach(display);

        
        System.out.println("\n===== CARDIOLOGISTS =====");

        Predicate<Doctor> p =
            d -> d.getSpecialization().equalsIgnoreCase("Cardiologist");

        doctors.stream()
               .filter(p)
               .forEach(Doctor::display);

        
        System.out.println("\n===== FEES ABOVE 600 =====");

        doctors.stream()
               .filter(d -> d.getFee() > 600)
               .forEach(Doctor::display);

        
        System.out.println("\n===== SORTED BY FEE =====");

        doctors.stream()
               .sorted(Comparator.comparingDouble(Doctor::getFee))
               .forEach(Doctor::display);

        
        System.out.println("\n===== DOCTOR NAMES =====");

        Function<Doctor, String> getName = d -> d.getName();

        doctors.stream()
               .map(getName)
               .forEach(System.out::println);


        //Patient------

       
      Map<Integer, Patient> patients = Map.of(
        201, new Patient(201, "Rahul", 25, "Male"),
        202, new Patient(202, "Priya", 30, "Female"),
        203, new Patient(203, "Aman", 22, "Male"),
        204, new Patient(204, "Sneha", 28, "Female"),
        205, new Patient(205, "Rohit", 35, "Male")
);

    System.out.println("Search doctor by id: ");
    Scanner sc=new Scanner(System.in);
    int id=sc.nextInt();

    patients.get(id).display();


    List<Appointment> appointments = new ArrayList<>();

        int appointmentCounter = 1;

        
        System.out.println("\n===== BOOK APPOINTMENT =====");

        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();

        Optional<Patient> patient =
            Optional.ofNullable(patients.get(pid));

        Optional<Doctor> doctor =
            doctors.stream()
                   .filter(d -> d.getId() == did)
                   .findFirst();

        if (patient.isPresent() && doctor.isPresent()) {

            sc.nextLine();

            System.out.print("Enter Date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Time (HH:MM): ");
            LocalTime time = LocalTime.parse(sc.nextLine());

            
            boolean duplicate = appointments.stream()
                .anyMatch(a ->
                    a.getDoctorName().equals(doctor.get().getName()) &&
                    a.getDate().equals(date) &&
                    a.getTime().equals(time) &&
                    a.getStatus().equals("BOOKED")
                );

            if (duplicate) {
                System.out.println("Doctor already booked!");
            } else {

                Appointment a = new Appointment(
                    appointmentCounter++,
                    patient.get().getName(),
                    doctor.get().getName(),
                    date,
                    time,
                    doctor.get().getFee()
                );

                appointments.add(a);

                System.out.println("\nAppointment booked successfully!");
                a.display();
            }

        } else {
            System.out.println("Invalid Patient ID or Doctor ID!");
        }


        System.out.println("\n===== ALL APPOINTMENTS =====");

       if (appointments.isEmpty()) {
       System.out.println("No appointments found.");
       } else {
           appointments.forEach(Appointment::display);
       }

       System.out.println("\n===== SEARCH APPOINTMENT =====");

    System.out.print("Enter Appointment ID: ");
     int aid = sc.nextInt();

         Optional<Appointment> found = appointments.stream()
         .filter(a -> a.getAppointmentId() == aid)
        .findFirst();

     if (found.isPresent()) {
      found.get().display();
       }
     else {
    System.out.println("Appointment not found!");
    }


    System.out.println("\n===== TODAY'S APPOINTMENTS =====");

     LocalDate today = LocalDate.now();

   List<Appointment> todayList = appointments.stream()
    .filter(a -> a.getDate().equals(today))
    .filter(a -> a.getStatus().equals("BOOKED"))
    .collect(Collectors.toList());

   if (todayList.isEmpty()) {
    System.out.println("No appointments today.");
}
    else {
    todayList.forEach(Appointment::display);
  }


    }
}
