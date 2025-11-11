package String;

import java.util.Scanner;

public class niceNumber12345 {
    public static boolean soDep(String s){
        for(int i = 0; i < s.length() - 1; i++)
        {
            if(Math.abs(s.charAt(i) - s.charAt(i + 1)) != 1){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        // int n = sc.nextInt();
        // int[] a = new int[n];
        // for(int i = 0; i < n; i++)
        // {
        //     a[i] = sc.nextInt();
        // }
        
        // boolean check = true;
        // for (int i = 0; i < n; i++) {
        //     for (int j = i + 1; j < n - 1; j++) {
        //         if (a[j] - a[i] != 1) {
        //             check = false;
        //             break;
        //         }
        //     }
        // }
        if(soDep(s) == true)
            System.out.println("YES");
        else  
            System.out.println("NO");
    }
}
