package Sort_Search;

import java.util.Arrays;
import java.util.Scanner;

public class BTdefferentNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int cnt = 1;
        Arrays.sort(a);
        for (int i = 1; i < n; i++) {
            if (a[i] != a[i - 1])
                ++cnt;
        }
        System.out.println(cnt);
    }
}