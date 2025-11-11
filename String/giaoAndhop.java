package String;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;
import java.util.TreeSet;

public class giaoAndhop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        
        TreeSet<Character> set1 = new TreeSet<>();
        TreeSet<Character> set2 = new TreeSet<>();
        for (char x : s1.toCharArray()) {
            set1.add(x);
        }
        for (char x : s2.toCharArray()) {
            set2.add(x);
        }
        
        set1.retainAll(set2);
        for(char c : set1){
            System.out.print(c);
        }
        System.out.println();
        for(char c : s1.toCharArray()){
            set2.add(c);
        }
        for(char x : set2){
            System.out.print(x);
        }
    }
}
