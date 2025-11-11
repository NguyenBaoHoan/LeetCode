package String;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class splitString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "ngon  ngu.lap,trinh?java.hoc   !hanh?";
        s = s.replace('.', ' ');
        s = s.replace('?', ' ');
        s = s.replace('!', ' ');
        s = s.replace(',', ' ');
        String[] a = s.split("\\s+");
        Arrays.sort(a);
        for(int i = 0; i < a.length; i++){
            System.out.println(a[i]);
        }


    }
}
