package String;

import java.util.Scanner;

public class sumLargaNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s =  "123457234545326456245542577354734";
        int sum = 0;
        for(int i = 0; i < s.length(); i++)
        {
            sum += s.charAt(i) - '0';
        } 
        System.out.println(sum);
    }
}