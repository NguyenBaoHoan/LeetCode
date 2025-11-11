package String;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class sortDigitRemove0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char[] a = s.toCharArray();
        Arrays.sort(a);
        int idx = 0;
        while (idx < a.length - 1 && a[idx] == '0') {
            idx++;
        }
        for (int i = idx; i < a.length; i++) {
            System.out.print(a[i]);
        }
    }
}
