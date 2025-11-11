package String;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class markerArrayWMap {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        // int[] cnt  = new int[256];
        // for(int x : s.toCharArray()){
        //     cnt[x]++;
        // }
        // for(int i = 0; i < 256; i++)
        // {
        //     if(cnt[i] > 0)
        //     {   
        //         System.out.println((char)i + " " + cnt[i]);
        //     }
        // }
        HashMap<Character, Integer> map = new HashMap<>();
        for(char x : s.toCharArray()){
            if(map.containsKey(x)){
                map.put(x, map.get(x) + 1);

            }
            else{
                map.put(x, 1);
            }
        }

        // for (Map.Entry<Character, Integer> entry : map.entrySet()) {
        //     System.out.println(entry.getKey() + " " + entry.getValue());
        // }

        // cách in khác
        for(char key : map.keySet()){
            System.out.println(key + " " + map.get(key));
        }
    }
}