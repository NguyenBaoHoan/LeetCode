package Array;

import java.util.Scanner;

public class markArr3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[]  a = new int[n];
        
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
        int[] mark = new int[1000001];
        for(int i = 0; i < n; i++)
        {
            ++mark[a[i]];
        }
        for(int i = 0; i < n; i++)
        {
            if(mark[a[i]] > 0){
                System.out.println(a[i] + " " + mark[a[i]]);
                mark[a[i]] = 0;
            }
        }

    }
}
