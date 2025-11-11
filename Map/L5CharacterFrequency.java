package Map;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

import String.bigIntegerClass;



public class L5CharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[] s = new char[n];

        for(int i = 0; i < n; i++)
        {
            s[i] = sc.next().charAt(0);
        }
        TreeMap<Character, Integer> frequencyMap = new TreeMap<>();

        for (char c : s) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }
        for(Map.Entry<Character, Integer> entry : frequencyMap.entrySet()){
            System.out.print(entry.getKey()  + " "  + entry.getValue());
            break;
            
        }
        System.out.println();
        System.out.println();
        Map.Entry<Character, Integer> lastEntry = frequencyMap.lastEntry();
        if(lastEntry != null){
            System.out.print(lastEntry.getKey() + " " + lastEntry.getValue());
        }
        System.out.println();
        System.out.println();
        for(Map.Entry<Character, Integer> entry : frequencyMap.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        System.out.println();
        for(Map.Entry<Character, Integer> entry : frequencyMap.descendingMap().entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        sc.close();
        

    }
}
