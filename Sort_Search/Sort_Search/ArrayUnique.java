package Sort_Search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class ArrayUnique {
    public static int countPairs(int a[], int k) {
        int cnt = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : a) {
            if (map.containsKey(k - num))
                cnt += map.get(k - num);

            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println(countPairs(a, k));
    }
}