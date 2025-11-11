package Map;

import java.util.HashMap;
import java.util.Scanner;

public class elementQuery {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
            map.put(a[i], 1);
        }
        int Q = sc.nextInt();
        for(int i = 0; i < Q; i++)
        {
            int x = sc.nextInt();
            if(map.containsKey(x))
            {
                System.out.println("YES");
            }
            else
                System.out.println("NO");
        }

    }
}