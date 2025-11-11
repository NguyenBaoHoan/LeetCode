package DynamicProgramming;

import java.util.Scanner;

public class Fibo {
    public static int fibo(int n) {
        if (n == 0)
            return 0;
        else if (n == 1)
            return 1;
        int mod = 1000000007; // or any other modulus you want to use
        int[] f = new int[1000000];
        f[0] = 0;
        f[1] = 1;
        for (int i = 2; i < 1000000; i++) {
            f[i] = f[i - 1] + f[i - 2];
            f[i] %= mod;
        }
        return f[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fibo(n));
    }

}
