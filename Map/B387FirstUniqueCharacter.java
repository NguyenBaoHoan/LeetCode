package Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

import String.characterFirst;

public class B387FirstUniqueCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        for(char x : s.toCharArray()){
            
            map.put(x, map.getOrDefault(x, 0) + 1);
            
        }
        for(int i = 0; i < s.length(); i++){
            if(map.get(s.charAt(i)) == 1)
            {
                System.out.println(i);
                break;
            }
        }
        System.out.println("-1");
    }
}
