package String;

import java.util.Scanner;

public class birth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] a = s.split("/");
        String ans = String.format("%02d", Integer.parseInt(a[0]))  + "/";
        ans += String.format("%02d", Integer.parseInt(a[1])) + "/" + a[2];
        System.out.println(ans);
    }
}
 