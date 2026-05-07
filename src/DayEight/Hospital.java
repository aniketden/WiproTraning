package DayEight;

import java.util.LinkedList;

class patienr {
    String name;

    patienr(String name) {
        this.name = name;
    }
}

public class Hospital {

    public static void main(String[] args) {

        LinkedList<patienr> queue = new LinkedList<>();

       
        queue.add(new patienr("Rahul"));
        queue.add(new patienr("Anita"));
        queue.add(new patienr("Ravi"));

        queue.addFirst(new patienr("Emergency_Patient"));

       
        System.out.println("Patients in Queue:");
        for (patienr p : queue) {
            System.out.println(p.name);
        }

       
        patienr removed = queue.removeFirst();
        System.out.println("\nRemoved Patient: " + removed.name);

       
        System.out.println("\nFirst Patient: " + queue.getFirst().name);
        System.out.println("Last Patient: " + queue.getLast().name);
    }
}