package Map;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;
import java.util.Map;

public class frequentWithMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<Integer, Integer> map = new HashMap<>();
        int[]  a = new int[n];
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
            if(map.containsKey(a[i])){
                int frequent = map.get(a[i]);
                ++frequent;
                map.put(a[i], frequent);
            }
            else{
                map.put(a[i], 1);
            }
        }
        // for(int i = 0; i < n; i++){
        //     if(map.containsKey(a[i])){
        //         System.out.println(a[i] + " " + map.get(a[i]));
        //         map.remove(a[i]);
        //     }
        // }
        Set<Map.Entry<Integer, Integer>> entrySet = map.entrySet();
        for(Map.Entry<Integer, Integer> entry : entrySet){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
