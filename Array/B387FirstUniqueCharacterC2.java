package Array;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class B387FirstUniqueCharacterC2 {
    static int firstChar(String s) {
        int[] fre = new int[26];
        for (char c : s.toCharArray()) {
            fre[c - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (fre[c - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        
    }
}
