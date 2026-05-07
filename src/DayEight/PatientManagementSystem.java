package DayEight;

import java.util.ArrayList;

class Patient {
    String name;
    int age;
    String disease;

    
    Patient(String name, int age, String disease) {
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Disease: " + disease);
    }
}

public class PatientManagementSystem {

    public static void main(String[] args) {

        ArrayList<Patient> patients = new ArrayList<>();

        patients.add(new Patient("Aniket", 25, "Fever"));
        patients.add(new Patient("Sagnik", 30, "Cold"));
        patients.add(new Patient("Arka", 40, "Headache"));

        System.out.println("List of Patients:");
        for (Patient p : patients) {
            p.display();
        }

        String searchName = "Ani";
        boolean found = false;

        System.out.println("Searching for patient: " + searchName);
        for (Patient p : patients) {
            if (p.name.equalsIgnoreCase(searchName)) {
                p.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient not found.");
        }
    }
}