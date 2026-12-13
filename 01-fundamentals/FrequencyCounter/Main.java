import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

// Given a string count the frequency of all the characters and print it 


public class Main {

    public static void printFrequency(String str){
        HashMap<Character , Integer> map = new HashMap<>();

        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(Map.Entry<Character , Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue() );
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String string = sc.nextLine();

        if(string.isEmpty()){
            System.out.println("Invalid String");
            return ;
        }

        printFrequency(string);
    }
    
}
