package Array;

import java.util.Scanner;

public class frequencyDifferentElement2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int [] a = new int[n];
        int[] cnt = new int[1000001];
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
        for(int i = 0; i < n; i++)
        {
            ++cnt[a[i]];
        }
        for(int i = 0; i < 1000001; i++)
        {
            if(cnt[i] > 0)
                System.out.println(i + " " + cnt[i]);
        }

    }
}
