import java.util.Scanner;


public class Main{
 
    public  static void main(String[] args)
    {
       //Problem - 1 : Write a java program that calculateds Simple interest and Total Amount 

       // Simple interest = P X R x T  / 100
       // P = Principle amount
       // R = Rate of interest 
       // T = Time 


       Scanner sc = new Scanner(System.in);

       System.out.println("Enter Principal :");
       double principal = sc.nextDouble();

       System.out.println("Enter Rate of Interest : ");
       double rate = sc.nextDouble();

       System.out.println("Enter Time : ");
       double time = sc.nextDouble();


       // simple interest 
       double simpleInterest; 

       simpleInterest = (principal * rate * time) / 100 ;

       double total = simpleInterest + principal ; 


       System.out.println("Simple Interest : " + simpleInterest);
       System.out.println("Total Amount : " + total);

    }
}