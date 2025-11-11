package Array;

import java.util.Scanner;

public class countDifferentElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
        
        // for(int i = 0; i < n; i++)
        // {
        //     int check = 0;
        //     for(int j = 0; j < i; j ++)
        //     {
        //         if(a[i] == a[j])
        //         {
        //             check = 1;
        //             break;
        //         }
        //     }
        //     if(check == 0)
        //         ++cnt;
        // }
        // System.out.println(cnt);
        
    }
}
