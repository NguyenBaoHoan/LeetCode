package Map;

import java.util.HashMap;
import java.util.Scanner;

public class IntersectionMath {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[m];
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            map.put(a[i], 1);
        }
        for (int i = 0; i < m; i++) {
            if (map.containsKey(b[i])) {
                map.put(b[i], 2);
            }
        }

        for (int i = 0; i < n; i++) {
            if (map.containsKey(a[i]) && map.get(a[i]) == 2) {
                System.out.print(a[i] + " ");
                map.remove(a[i]);
            }
        }

    }
}