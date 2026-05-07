package DayFirst;

public class esc {
	public static void main(String[] args) {
		String emp_name = "Aniket";
		int basic_salary = 20000;
		int bonus = 1600;
		int tax = 200;
		
		float salary = (basic_salary+bonus);
		float net_salary = (salary-tax);
		
		System.out.println("Name:"+ emp_name);
		System.out.println("Net Salary:"+ net_salary);
		
	}

}
