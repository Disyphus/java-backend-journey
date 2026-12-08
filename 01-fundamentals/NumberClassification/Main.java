import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Problem 2 : Write a Java program that accepts an integer and determines wheter it is  Positive Negative Zero
        // If Positive determine whether it is odd or even 


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int num = sc.nextInt();

        if(num < 0)
        {
            System.out.println("Negative number");
        }
        else if(num == 0)
        {
            System.out.println("Zero"
            );
        }
        else{
            if(num % 2 == 0)
            {
                System.out.println("The Number is Positive even");
            }
            else{
                System.out.println("The NUmber is Positive odd");
            }
        }
    }
}
