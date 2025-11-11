package Set;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Scanner;

public class UnionMath {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < n + m; i++) {
            set.add(sc.nextInt());
        }
        ArrayList<Integer> a = new ArrayList<>();
        for (int x : set) {
            a.add(x);
        }
        a.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            };
        });
        for(int x : a)
            System.out.print(x + " ");
    }
}