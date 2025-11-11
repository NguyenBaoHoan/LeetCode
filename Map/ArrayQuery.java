package Map;

import java.util.HashMap;
import java.util.Scanner;

public class ArrayQuery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (map.containsKey(a[i])) {
                int frequency = map.get(a[i]);
                ++frequency;
                map.put(a[i], frequency);
            } else {
                map.put(a[i], 1);
            }
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int tt = sc.nextInt(), x = sc.nextInt();
            if (tt == 1) {
                if (map.containsKey(x)) {
                    int frequency = map.get(x);
                    ++frequency;
                    map.put(x, frequency);
                } else {
                    map.put(x, 1);
                }
            }
            else if( tt == 2)
            {
                if(map.containsKey(x))
                {
                    int frequency = map.get(x);
                    --frequency;
                    if(frequency == 0)
                    
                        map.remove(x);
                    
                    else
                        map.put(x, frequency);
                }
            }
            else{
                if(map.containsKey(x))
                    System.out.println("YES");
                else
                    System.out.println("NO");
            }
        }
    }
}
