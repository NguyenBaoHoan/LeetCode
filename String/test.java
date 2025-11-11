package String;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        
        StringBuilder sbd = new StringBuilder(s);
        sbd.reverse();
        
        if(sbd.toString().equals(s)){
            System.out.println("YES");
        }
        else
            System.out.println("NO");

    }
}
