package Array;

import java.util.Scanner;

public class markArr4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
        int[] mark = new int[1000001];
        for(int i = 0; i < n; i++)
        {
            mark[a[i]]++;
        }
        int max = mark[0];
        int soI = 0;
        for(int i = 0; i < 1000001; i++){
            if(mark[i] > max)
            {
                max = mark[i];
                soI = i;
            }
        }
        System.out.print(soI + " " + max);
    }
}
