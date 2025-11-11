package String;

import java.util.Scanner;

public class frequencyString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int[] cnt = new int[256]; 
        char[] a = s.toCharArray();
        for (char i = 0; i < a.length; i++) {
            cnt[a[i]]++;
        }
        for (int i = 0; i < 256; i++) { 
            if (cnt[i] > 0) {
                System.out.println((char) i + " " + cnt[i]);
            }
        }
        System.out.println();
        for(char c : a){
            if(cnt[c] > 0)
            {
                System.out.println(c + " " + cnt[c]);
                cnt[c] = 0;
            }
        }

    }
}
