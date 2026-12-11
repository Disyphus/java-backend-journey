import java.util.Scanner;

// Problem : 1. Takes n integers as input from the user.
// 2. Stores them in an integer array.
// 3. Finds the largest and smallest elements.
// 4. Calculates the sum and average.
// 5. Prints all the results.

public class Main {

    public int Largest(int[] a){

        // To find largest in the array 
        int max = a[0];

        for(int i = 1; i < a.length ; i++ ){
            if(max < a[i]){
                max = a[i];
            }
        }

        return max; 
    }

    public int Smallest(int[] a)
    {
        // To find Smallest in the array 
        int min = a[0];

        for(int i = 1; i < a.length ; i++ ){
            if(min > a[i]){
                min = a[i];
            }
        }

        return min; 
    }

    public int Sum(int[] a){
        //to return sum of all elements ; 

        int sum = 0; 

        for(int num : a){
            sum  = sum + num;
        }

        return sum;
    }

    public double Average(int[] a){

        int total = a.length;

        // int sum = 0; 

        // for(int num : a){
        //     sum  = sum + num;
        // }

        return (double)(Sum(a) / total);


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num; 

        System.out.println("Enter n : ");
        num = sc.nextInt();

        int[] arr = new int[num];

        for(int i=0 ; i<num ; i++){
            arr[i] = sc.nextInt();
        }


        Main obj = new Main();

        System.out.println("Largest element : " + obj.Largest(arr));
        System.out.println("Smalles element : " + obj.Smallest(arr));
        System.out.println("Sum : " + obj.Sum(arr));
        System.out.println("Average : " + obj.Average(arr));
    }
    
}
