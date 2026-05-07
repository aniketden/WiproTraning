package DayFive;
final class Secure {

    public void Data() {
        System.out.println("Data is encrypted");
    }
}
/*
class Secured extends Secure {
    
}
*/
public class FinalClass {
	public static void main(String[] args) {
        Secure s1 = new Secure();
        s1.Data();
    }

}
