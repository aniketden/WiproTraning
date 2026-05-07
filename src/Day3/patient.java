package Day3;

class PatientData {
    private String name;
    private int age;
    private String disease;

   
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDisease() {
        return disease;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }
}

public class patient {
    public static void main(String[] args) {
        PatientData p = new PatientData();

        p.setName("Rahul");
        p.setAge(30);
        p.setDisease("Flu");

        System.out.println("Patient Name: " + p.getName());
        System.out.println("Age: " + p.getAge());
        System.out.println("Disease: " + p.getDisease());
    }
}