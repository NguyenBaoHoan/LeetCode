package Map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class B242ValidAnagram {
    public static boolean ValidAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char charS = s.charAt(i);
            char charT = t.charAt(i);
            map.put(charS, map.getOrDefault(charS, 0) + 1);
            map.put(charT, map.getOrDefault(charT, 0) - 1);

        }
        for (int cnt : map.values()) {
            if (cnt != 0)
                return false;

        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String t = sc.nextLine();
        // char[] s1 = s.toCharArray();
        // char[] t1 = t.toCharArray();
        // Arrays.sort(s1);
        // Arrays.sort(t1);
        // if (Arrays.equals(s1, t1))
        // System.out.println("true");
        // else
        // System.out.println("false");
        if (ValidAnagram(s, t))

        {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
