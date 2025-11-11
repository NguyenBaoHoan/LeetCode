package String;

import java.util.Scanner;

public class deleteSBuilder {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < sb.length(); i++) {
            char c = sb.charAt(i);
            if (c == 'h' || c == 'o' || c == 'a' || c == 'n') {
                sb.deleteCharAt(i);
                --i;
            }
        }
        if (sb.length() == 0)
            System.out.println("EMPTY");
        else
            System.out.println(sb.toString());
    }
}
