package Sort_Search;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class MinimumDistance {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int tmp = sc.nextInt();
            a.add(tmp);
        }
        a.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 - o2;
            }
        });
        // Initialize min to a large value to find the smallest difference
        int min = Integer.MAX_VALUE;

        // Loop through the list to calculate the minimum distance between consecutive
        // elements
        for (int i = 1; i < n; i++) {
            int diff = a.get(i) - a.get(i - 1);
            if (diff < min) {
                min = diff;
            }
        }
        System.out.println(min);
        sc.close();
    }
}