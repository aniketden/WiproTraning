package DayNine;
import java.util.Comparator;
import java.util.TreeSet;
class Patient{
	int id;
	String name;
	int age;
	
	public Patient(int id, String name, int age) {
		this.id = id;
		this.name = name;
		this.age = age;
	}
    public String toString() {
        return "Patient ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
public class treeset {
public static void main(String[] args) {
	TreeSet<Patient> patients = new TreeSet<>(new Comparator<Patient>() {
		
		public int compare(Patient p1, Patient p2) {
            return p1.id - p2.id; 
        }
	});
	addPatient(patients, new Patient(101, "Aniket", 24));
    addPatient(patients, new Patient(102, "Arka", 23));
    addPatient(patients, new Patient(101, "Random", 40));
    
    System.out.println("\nList of unique registered patients:");
    for (Patient p : patients) {
        System.out.println(p);
    }
}
public static void addPatient(TreeSet<Patient> patients, Patient p) {
    if (!patients.add(p)) {
        System.out.println("ID " + p.id + " is already registered!");
    } else {
        System.out.println("Patient added: ID " + p.id);
    }
}
}