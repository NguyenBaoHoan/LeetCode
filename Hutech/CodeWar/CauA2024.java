package Hutech.CodeWar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class CauA2024 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Integer mark[] = new Integer[10000007];
        Arrays.fill(mark, 0);
        for (int i = 0; i < n; i++) {
            mark[a[i]]++;
        }

        ArrayList<Integer> classes = new ArrayList<>();
        for (int i = 1; i <= 1000007; i++) {
            if (mark[i] > 0) {
                classes.add(i);
            }
        }

        // Sắp xếp theo số lượng giảm dần, mã lớp tăng dần nếu số lượng bằng nhau
        classes.sort((x, y) -> {
            if (mark[y] != mark[x])
                return mark[y] - mark[x];
            return x - y;
        });

        // In ra đúng format đề (trên 1 dòng, cách nhau dấu cách, không thừa dấu cách
        // cuối)
        for (int i = 0; i < classes.size(); i++) {
            
            
            System.out.print(classes.get(i) + " ");
        }
    }
}
