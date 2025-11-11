package String;

import java.util.Scanner;

public class convertString {
    public static String convert(String s){
        String res = "";
        for(int i = 0; i < s.length(); i++)
        {
            res += Character.toLowerCase(s.charAt(i));
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(convert(s));
        

    }
}
