package Set;

import java.util.HashSet;
import java.util.Scanner;

public class elementQuery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        int[] a = new int[n];
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
            set.add(a[i]);
        }
        int q = sc.nextInt();
        for(int i = 0; i < q; i++)
        {
            int x = sc.nextInt();
            if(set.contains(x))
                System.out.println("YES");
            else    
                System.out.println("NO");
        }
    }
}
