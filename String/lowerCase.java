package String;

import java.util.Scanner;

public class lowerCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        s = s.toUpperCase();
        System.out.println(s);
        s = s.toLowerCase();
        System.out.println(s);
        
    }
}
