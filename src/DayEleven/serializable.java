package DayEleven;

import java.io.*;

class hello implements Serializable {
    int id;
    String name;

    hello(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class serializable {
    public static void main(String[] args) throws Exception {

        hello s1 = new hello(101, "Aniket");

        ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("C:/Users/KIIT/Desktop/student.txt")
        );

        oos.writeObject(s1);
        oos.close();

        System.out.println("Object serialized successfully");
    }
}