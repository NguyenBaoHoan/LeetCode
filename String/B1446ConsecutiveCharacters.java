package String;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Collections;

public class B1446ConsecutiveCharacters {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int max = 1;
        int currentMax = 1;
        for(int i = 1; i < s.length(); i++){
            if(s.charAt(i) == s.charAt(i-1)){
                currentMax++;
                max = Math.max(max , currentMax);
            }
            else{
                currentMax = 1;
            }
        }
        System.out.println(max);
    }
}