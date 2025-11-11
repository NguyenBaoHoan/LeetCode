package String;

import java.util.Scanner;

public class B14LongestCommonPrefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] a = s.split("\\s+");
        String prefix = a[0];
        for(int i = 1; i < a.length; i++){
            while(!a[i].startsWith(prefix))
            {
                prefix = prefix.substring(0, prefix.length() - 1);
                if(prefix.isEmpty())
                    System.out.println("NONE");
            }
        }
        System.out.println(prefix);
    }
}
