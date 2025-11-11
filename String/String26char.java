package String;

import java.util.HashSet;
import java.util.Scanner;

public class String26char {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        HashSet<Character> set = new HashSet<>();
        for (char x : s.toCharArray()) {
            set.add(x);

        }
        if (set.size() == 26) 
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}
