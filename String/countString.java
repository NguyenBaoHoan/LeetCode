package String;

import java.util.Scanner;

public class countString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] a = s.split("\\s+");
        System.out.println(a.length);
    }
}
