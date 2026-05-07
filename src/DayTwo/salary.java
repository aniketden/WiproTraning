package DayTwo;
import java.util.Scanner;
public class salary {
      public static void main(String[] args) {
    	  Scanner sc=new Scanner(System.in);
    	  System.out.println("Enter the no. of employee");
    	  int n=sc.nextInt();
    	  double[] salary=new double[n];
    	  for(int i=0;i<n;i++) {
    		  System.out.println("Enter the Salary of"+(i+1)+":");
    		  salary[i]=sc.nextDouble();
    		  
    		  
    	  }
    	  System.out.println("The Salaries are");
    	  for(int j=0;j<n;j++) {
    		  System.out.println("Salary of"+ (j+1)+":"+salary[j]);
    	  }
    	  
    	  
      }
}
