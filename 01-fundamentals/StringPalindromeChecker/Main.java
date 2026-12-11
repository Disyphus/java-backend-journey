import java.util.Scanner;


// 1. Take a string as input using Scanner.
// 2. Create a method called isPalindrome().
// 3. Pass the string as a parameter.
// 4. Return true if it is a palindrome, otherwise return false.
// 5. Display the result in main().

public class Main {

    public static boolean isPalindrome(String str){
       
        // two poiter method

        // modifying to lowercase 

        String string = str.toLowerCase();
     
        string = string.replace(" " , "");
        string = string.replaceAll("^[a-zA-Z0-9]","");

        for( int i = 0 ,j = string.length() - 1 ; i < j ; i++ , j--){

            if(string.charAt(i) != string.charAt(j)){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String : ");

        String str = sc.nextLine();

        if(str.isEmpty()){
            System.out.println("Invalid String");
            return ; 
        }

        if(!Main.isPalindrome(str)){
            System.out.println("String is not palindrome ");
        }
        else{
            System.out.println("String is a palindrome ");
        }
    }
    
}
