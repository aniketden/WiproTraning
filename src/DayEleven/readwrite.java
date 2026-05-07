package DayEleven;

import java.io.*;

public class readwrite {
    public static void main(String[] args) throws Exception {

        BufferedWriter bw = new BufferedWriter(
                new FileWriter("C:\\Users\\KIIT\\Desktop\\datat.txt", true)
        );
        bw.write("Hello my name is Aniket");
        bw.newLine();
        bw.close();

        BufferedReader br = new BufferedReader(
                new FileReader("C:\\Users\\KIIT\\Desktop\\datat.txt")
        );

        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }
}