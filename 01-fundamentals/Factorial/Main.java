import java.util.Scanner;

public class Main {
    public int Factorial(int num)
    {
        // Method for calculating Factorial 
        if(num == 0){
            return 1;
        }
        
        return num * Factorial(num-1);
    }
    public static void main(String[] args) {
        // Problem 4 : To calculate Factorial of a number . 
        // also validate the input. 

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number : ");
        int num = sc.nextInt();

        if(num < 0 ){
            System.out.println("Invalid Input , Must be positive number");
            return ;
        }

        Main obj = new Main();
        System.out.println("The Factorial of " + num + " is : " + obj.Factorial(num));
    }
}
