package BinarySearch;

import java.util.Scanner;

public class B374GuessNumberHigherorLower {

    public static int guessNumber(int n) {
        Scanner sc = new Scanner(System.in);
        int pick = sc.nextInt();
        while (true) {
            int guessNumber = sc.nextInt();
            if (guessNumber == pick) {
                return guessNumber;
            } else if (guessNumber > pick) {
                return -1;
            } else {
                return 1;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n (upper limit): ");
        int n = sc.nextInt();

        System.out.print("Enter the picked number (1 to n): ");
        int pick = sc.nextInt();

    }
}
