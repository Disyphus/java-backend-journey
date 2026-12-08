import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Problem 3 : Find largest among three numbers 
        // Also handle case where two of them or all three of them are equal . 

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three Numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = a; 

        if( max <= b){
            max = b ;
        }
        if (max <= c ){
            max = c ;
        }

        System.out.println("The greatest among three is = " + max);
    }
}
