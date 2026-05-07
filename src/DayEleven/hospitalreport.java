package DayEleven;

import java.io.*;

public class hospitalreport {
    public static void main(String[] args) throws Exception {

        String patientFile = "C:/Users/KIIT/Desktop/patient.txt";
        String reportFile = "C:/Users/KIIT/Desktop/report.txt";

      
        BufferedWriter bw = new BufferedWriter(new FileWriter(patientFile, true));

        bw.write("ID: 101, Name: Aniket, Age: 22, Disease: Fever");
        bw.newLine();
        bw.write("ID: 202, Name: Sagnik, Age: 30, Disease: Flu");
        bw.newLine();

        bw.close();

        System.out.println("Patient records saved.\n");

        BufferedReader br = new BufferedReader(new FileReader(patientFile));

        String line;
        System.out.println("Patient Records:");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();

        BufferedWriter report = new BufferedWriter(new FileWriter(reportFile));

        report.write("----- Medical Report ------");
        report.newLine();
        report.write("Patient Name: Aniket");
        report.newLine();
        report.write("Age: 22");
        report.newLine();
        report.write("Disease: Fever");
        report.newLine();
        report.write("Treatment: Rest + Medicines");
        report.newLine();
        report.write("Test: LFT,URIC-ACID,USG");
        report.newLine();

        report.close();

        System.out.println("\nMedical report generated.");
    }
}
