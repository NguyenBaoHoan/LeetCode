package String;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;

public class listdifferent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] a = s.split("\\s+");
        TreeSet<String> set1 = new TreeSet<>();
        for(String x : a){
            set1.add(x);
        }
        for(String x : set1){
            System.out.print(x + " ");
        }
        System.out.println();
        LinkedHashSet<String> set2 = new LinkedHashSet<>();
        for(String x : a){
            set2.add(x);
        }
        for(String x : set2){
            System.out.print(x + " ");
        }
    }
}
