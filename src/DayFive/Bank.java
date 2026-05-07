package DayFive;

class Account {
    private final int accno;
    private String name;

    public Account(int accNo, String name) {
        this.accno = accNo;
        this.name = name;
    }

    public int getAccno() {
        return accno;
    }

    public String getN() {
        return name;
    }
}
public class Bank {
	public static void main(String[] args) {
        Account a1 = new Account(887, "Aniket");

        System.out.println("Account Number: " + a1.getAccno());
        System.out.println("Customer Name: " + a1.getN());

	}

}
