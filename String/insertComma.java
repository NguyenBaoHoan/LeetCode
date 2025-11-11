package String;

import java.util.Scanner;

public class insertComma {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder("");

        int dem = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
            ++dem;
            if (dem % 3 == 0 && i != 0) { // Only append a comma if it's not the last digit
                sb.append(',');
            }
        }

        // Reverse the string back to its correct order
        System.out.println(sb.reverse().toString());
    }
}
