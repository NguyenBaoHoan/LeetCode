
package Array;

import java.util.Scanner;

public class greaterThanXandLessX {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0 ; i < n; i++)
        {
            a[i] = sc.nextInt();

        }
        int x = sc.nextInt();
        int greater = 0;
        int less = 0;
        for(int i = 0; i < n; i++)
        {
            if(a[i] < x)
                ++greater;
            else  if(a[i] > x)  
                ++less;

        }
        System.out.println(greater);
        System.out.println(less);
    }
}