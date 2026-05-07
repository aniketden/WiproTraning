package DayNine;

import java.util.*;

class Randommm {
    int id;
    String name;
    int age;

    Randommm(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Patient ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}

public class Treemap {
    public static void main(String[] args) {

        TreeMap<Integer, Randommm> map = new TreeMap<>();

        map.put(103, new Randommm(103, "Aniket", 23));
        map.put(101, new Randommm(101, "Ankur", 20));
        map.put(102, new Randommm(102, "Soni", 28));

        map.put(101, new Randommm(101, "Aniket Updated", 21));

        System.out.println("Patient 101: " + map.get(101));

        System.out.println("Exists 105? " + map.containsKey(105));

        map.remove(102);

        System.out.println("\nAll Patients:");
        for (Map.Entry<Integer, Randommm> entry : map.entrySet()) {
            System.out.println(entry.getValue());
        }

        System.out.println("\nTotal Patients: " + map.size());

        map.clear();
        System.out.println("System cleared.");
    }
}