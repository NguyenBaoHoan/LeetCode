package Array;

import java.util.Scanner;

public class B1768MergeStringsAlternately {

    static void mergeAlternately(String word1, String word2) {
        String[] w1 = word1.split("");
        String[] w2 = word2.split("");
        int n = Math.min(w1.length, w2.length);
        for (int i = 0; i < n; i++) {
            System.out.print(w1[i]);
            System.out.print(w2[i]);
        }
        if(w1.length > w2.length)
        {
            for(int i = n; i < w1.length; i++)
                System.out.print(w1[i]);
        }
        if(w1.length < w2.length)
        {
            for(int i = n; i < w2.length; i++)
                System.out.print(w2[i]);
        }


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        mergeAlternately(s1, s2);

    }
}