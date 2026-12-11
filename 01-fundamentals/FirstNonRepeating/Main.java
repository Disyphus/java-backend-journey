import java.util.HashMap;
import java.util.Scanner;

// 1. Take a String as input using Scanner.
// 2. Create a method called firstNonRepeating().
// 3. Use a HashMap to store character frequencies.
// 4. Return the first non-repeating character.
// 5. If no such character exists, handle that case.

public class Main {

    public static Character firstNonRepeating(String str){

        //creating a hashmap with key = character and value = frequency 

        HashMap<Character , Integer> map = new HashMap<>();
        
        for(int i = 0 ; i < str.length() ; i++){
            Character ch = str.charAt(i);

            map.put(ch, map.getOrDefault(ch,0) + 1);
        }

        // check for first unique character 

        for(int i = 0 ; i < str.length() ; i++){
            if(map.get(str.charAt(i)) == 1){
                return str.charAt(i);
            }
        }

        return null; 

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String string = sc.nextLine();

        if(string.isEmpty()){
            System.out.println("Invalid String");
            return ;
        }
        
        Character uniqueCharacter = Main.firstNonRepeating(string);
        if(uniqueCharacter == null){
            System.out.println("No unique character exists");
        }
        else{
            System.out.println("Unique character : " + uniqueCharacter);
        }
    }
}
