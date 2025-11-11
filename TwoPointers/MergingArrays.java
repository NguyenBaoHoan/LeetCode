package TwoPointers;

import java.util.Scanner;

public class MergingArrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int[] a = new int[n1];
        int[] b = new int[n2];

        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }
        
        int i = 0;
        int j = 0;
        while(i < n1 && j < n2)
        {
            if(a[i] < b[j])
                System.out.println(a[i++]);
            else
                System.out.println(b[j++]);
        }
        while(i < n1)
            System.out.println(a[i++]);
        while(j < n2)
            System.out.println(b[j++]);

    }
}
