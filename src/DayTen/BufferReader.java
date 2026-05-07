package DayTen;

import java.io.*;

public class BufferReader {
    public static void main(String[] args) throws Exception {

        BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\KIIT\\Desktop\\datat.txt", true));

        String data = "This is my message";

        bw.write(data);
        bw.newLine();

        bw.close();

        System.out.println("Data written successfully.");
    }
}