import java.util.Scanner;
import java.util.HashMap;

// Problem : To return most frequent character in a given string . 

public class Main {

    public static Character mostFreqChar(String str)
    {
        HashMap<Character , Integer> map = new HashMap<>();

        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);
            map.put(ch , map.getOrDefault(ch, 0) + 1);
        }

        Character mostChar = null ; 
        int mostFreq = -1 ; 
        
        //instead of traversing map , traverse the string to maintain order 
        for(int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);

            if(mostFreq < map.get(ch)){
                mostFreq = map.get(ch);
                mostChar = ch;
            }
        }
        return mostChar;
    }
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        String string = sc.nextLine();

        if(string == null){
            System.Out.println("Invalid String");
        }

        System.out.println(mostFreqChar(string));cd


    }
    
}
