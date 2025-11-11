package String;

import java.util.Scanner;

public class countChar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char[] a = s.toCharArray();
        int character = 0;
        int diGit = 0;
        int specialChar = 0;
        for(int i = 0; i<a.length; i++)
        {
            if(Character.isDigit(a[i]))
                ++diGit;
            else if(Character.isAlphabetic(a[i]))
                ++character;
            else
                ++specialChar;
        }
        System.out.println(character + " " + diGit + " " + specialChar);

    }
}