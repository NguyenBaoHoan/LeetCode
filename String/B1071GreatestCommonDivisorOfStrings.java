package String;

import java.util.Scanner;

public class B1071GreatestCommonDivisorOfStrings {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        String res = "";
        int i = 0;
        while(s1.charAt(i) == s2.charAt(i)){
            res += s1.charAt(i);
            i++;
        }
        System.out.println(res);
        
    }
}