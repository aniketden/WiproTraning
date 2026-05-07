package DayEleven;

import java.io.*;


class Employee implements Serializable {
 int id;
 String name;
 double salary;

 Employee(int id, String name, double salary) {
     this.id = id;
     this.name = name;
     this.salary = salary;
 }
}

public class employeemanagement {
 public static void main(String[] args) throws Exception {

     String path = "C:/Users/KIIT/Desktop/employee.txt";

     
     Employee e1 = new Employee(101, "Aniket", 50000);

    
     ObjectOutputStream oos = new ObjectOutputStream(
             new FileOutputStream(path)
     );

     oos.writeObject(e1);
     oos.close();

     System.out.println("Employee object saved.\n");

     ObjectInputStream ois = new ObjectInputStream(
             new FileInputStream(path)
     );

     Employee e = (Employee) ois.readObject();

     System.out.println("Employee Details:");
     System.out.println("ID: " + e.id);
     System.out.println("Name: " + e.name);
     System.out.println("Salary: " + e.salary);

     ois.close();
 }
}
