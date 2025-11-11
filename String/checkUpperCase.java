package String;

import java.util.Scanner;

public class checkUpperCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] a = s.split("\\s+");
        int cnt = 0;
        for(String x : a){
            if(x.compareTo(x.toUpperCase()) == 0){
                ++cnt;
            }
        }
        System.out.println(cnt);
    }
}
