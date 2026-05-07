package DayEleven;

import java.io.*;

class bankacc implements Serializable {
    int accNo;
    String name;
    double balance;

    bankacc(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }
}

public class bankapp {

    public static void main(String[] args) throws Exception {

        String path = "C:/Users/KIIT/Desktop/bank.txt";

       
        BufferedWriter bw = new BufferedWriter(new FileWriter(path, true));

        bw.write("Account: 101, Deposited: 5000");
        bw.newLine();
        bw.write("Account: 101, Withdrawn: 2000");
        bw.newLine();

        bw.close();

        System.out.println("Transaction history saved.\n");

        
        BufferedReader br = new BufferedReader(new FileReader(path));

        String line;
        System.out.println("Reading Transaction History:");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();

        bankacc a1 = new bankacc(101, "Aniket", 8000);

        ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("C:/Users/KIIT/Desktop/account.txt")
        );

        oos.writeObject(a1);
        oos.close();

        System.out.println("\nAccount object saved.\n");

        ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("C:/Users/KIIT/Desktop/account.txt")
        );

        bankacc a = (bankacc) ois.readObject();

        System.out.println("Reading Account Object:");
        System.out.println("AccNo: " + a.accNo);
        System.out.println("Name: " + a.name);
        System.out.println("Balance: " + a.balance);

        ois.close();
    }
}