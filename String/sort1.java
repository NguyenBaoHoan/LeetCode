package String;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class sort1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        String[] a = s.split("\\s+");
        
        Arrays.sort(a);
        for(String x  : a){
            System.out.print(x + " ");
        }

        Arrays.sort(a, new Comparator<String>(){

            @Override
            public int compare(String o1, String o2) {
                if(o1.length() != o2.length()){
                    return o1.length() - o2.length();
                }
                else
                    return o1.compareTo(o2);
            }

        });
        System.out.println("");
        for(String x : a){
            System.out.print(x + " ");
        }
    }
}