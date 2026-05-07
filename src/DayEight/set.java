package DayEight;

import java.util.HashSet;

class Alpha {
    int id;
    String name;

    Alpha(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class set {

    public static void main(String[] args) {

        HashSet<Integer> ids = new HashSet<>();
        HashSet<Alpha> list = new HashSet<>();

       
        addData(1, "Aniket", ids, list);
        addData(2, "Akash", ids, list);
        addData(2, "Random", ids, list);

        System.out.println("\nRegistered Patients:");
        for (Alpha p : list) {
            System.out.println("ID: " + p.id + ", Name: " + p.name);
        }
    }
    static void addData(int id, String name, HashSet<Integer> ids, HashSet<Alpha> list) {

        if (ids.contains(id)) {
            System.out.println("ID " + id + " already registered");
        } else {
            ids.add(id);
            list.add(new Alpha(id, name));
            System.out.println("Patient added: " + name);
        }
    }
}