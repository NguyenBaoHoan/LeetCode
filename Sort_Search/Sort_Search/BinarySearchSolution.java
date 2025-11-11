package Sort_Search;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearchSolution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int x = sc.nextInt();
            if (Arrays.binarySearch(a, x) >= 0)
                System.out.println("YES");
            else
                System.out.println("NO");

        }
    }
}
