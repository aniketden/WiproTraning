package Day3;

public class bankaccount {
		public static void main(String[] args) {
			Bank b= new Bank();
			
			b.name="Aniket";
			b.Deposit(1200);
			b.withdraw(100);
			b.getBalance();
		}
	}
	class Bank{
		String name;
		private double balance=0;
		
		public void Deposit(double balance) {
			this.balance+=balance;
		}
		
		public void withdraw(double balance) {
			if (balance>this.balance)
				System.out.println("Insufficient balance");
			else {
				this.balance-=balance;
			}
		}
		public void getBalance() {
			System.out.println("Current Balance is: " +this.balance);
		}
	}

