package String;

import java.util.Scanner;
import java.util.StringTokenizer;

public class Tokenizer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = "ngon    ngu     lap trinh   java hoc   hanh";
        StringTokenizer st = new StringTokenizer(s);
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
    }
}
