package Array;

import java.util.Scanner;

public class Bai21HinhVe2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++)
                System.out.print("*");
            System.out.println();
        }
        //
        System.out.println();
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < n - i; j++)
                System.out.print("*");
            System.out.println();
        }
        //

        System.out.println();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++)
                if (j <= n - i)
                    System.out.print(" ");
                else
                    System.out.print("*");
            System.out.println();
        }

        //
        System.out.println();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++)
                if (j < i)
                    System.out.print(" ");
                else
                    System.out.print("*");
            System.out.println();
        }

        //
        System.out.println();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j < i+1; j++)
                if (i == 1 || i == n || j == 1 || j == i)
                    System.out.print("*");
                else
                    System.out.print(" ");
            System.out.println();
        }
    }
}
