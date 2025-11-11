package Sort_Search;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class BTsortOddNumber {

    public static int even(int n){
        int ans = 0;
        while(n != 0){
            if(n % 2 == 0){
                ++ans;
            }
            n /= 10;
        }
        return ans; 
    }
    public static int odd(int n){
        int ans = 0; 
        while(n != 0){
            if(n % 2 != 0)
                ++ ans;
            n /= 10;
        }
        return ans;
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Integer[] a = new Integer[n];
        Integer[] b = new Integer[n];
        for(int i =0; i < n; i++)
        {
            a[i] = sc.nextInt();
            b[i] = a[i];
        }
        Arrays.sort(a, new Comparator<Integer>() {
           public int compare(Integer o1, Integer o2)
           {
                if(even(o1) != even(o2))
                    return even(o1) - even(o2);
                else
                    return o1 - o2;
           } 
        });
        for(int x : a){
            System.out.print(x + " ");
        }
        System.out.println();

        Arrays.sort(a, new Comparator<Integer>() {
            public int compare(Integer o1, Integer o2){
                if(odd(o1) != odd(o2))
                    return odd(o1) - odd(o2);
                else    return o1 - o2;
            }
        });

        for(int x : a){
            System.out.print(x + " ");
        }
    }
}