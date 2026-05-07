package DayNine;

import java.util.*;

class Random {
    int id;
    String name;
    int age;

    Random(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Patient ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}

public class hashmap {
    public static void main(String[] args) {

        HashMap<Integer, Random> map = new HashMap<>();

        map.put(101, new Random(101, "Aniket", 21));
        map.put(102, new Random(102, "Rahul", 25));

        map.put(101, new Random(101, "Aniket Updated", 22));

        System.out.println("Patient 101: " + map.get(101));

        System.out.println("Exists 102? " + map.containsKey(102));

        map.remove(102);

        System.out.println("\nAll Patients:");
        for (Random r : map.values()) {
            System.out.println(r);
        }

        System.out.println("\nTotal Patients: " + map.size());

        map.clear();
        System.out.println("System cleared.");
    }
}