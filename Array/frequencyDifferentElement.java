package Array;

import java.util.Scanner;

public class frequencyDifferentElement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
        for(int i = 0; i < n; i++)
        {
            boolean check = false;
            
            for(int j = 0; j < i; j++)
            {
                if(a[i] == a[j])
                {
                    check = true;
                    break;
                }
            }
            if(check == false)
            {
                int cnt = 1;
                for(int j = i+1; j < n; j++)
                {
                    if(a[i] == a[j])
                        ++cnt;
                }
                System.out.println(a[i] + " " + cnt);
            }
        }
    }
}