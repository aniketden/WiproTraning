package Day3;

public class empolyeeclass {
	public static void main(String[] args) {
		Employee e= new Employee();
		e.name="Aniket";
		e.age=24;
		e.setSalary(23230);
		e.printdetails();
	}

}
class Employee{
	String name;
	int age;
	private double salary;
	public void setSalary(double salary) {
		this.salary=salary;
	}
	public void printdetails() {
		System.out.println(this.name);
		System.out.println(this.age);
		System.out.println("Salary is: "+ this.salary);
	}
}
