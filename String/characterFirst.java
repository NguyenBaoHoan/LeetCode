package String;

import java.util.Scanner;

public class characterFirst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int[] cnt = new int[256];
        for(char x : s.toCharArray()){
            if(cnt[x] != 0) {
                System.out.println(x);
                return;
            }
            ++cnt[x];
        }
            System.out.println("NONE");
    }
}
