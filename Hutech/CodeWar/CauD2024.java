package Hutech.CodeWar;

import java.util.Scanner;

public class CauD2024 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];

        // Nhập mảng a
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int m = sc.nextInt();
        int b[] = new int[m];
        // Nhập mảng b
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int d = 0;
        for (int i = 0; i < n; i++) {
            d += a[i];
            for(int j = 0; j < m; j++){
                if(d == b[j])
                    d = 0;
            }
        }
        System.out.println(d);
    }
}
