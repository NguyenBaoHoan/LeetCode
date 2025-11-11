    package String;

    import java.util.Scanner;

    public class B344ReverseString {
        public static void reverseString(char[] s) {
            int l = 0;
            int r = s.length - 1;
            while (l <= r) {
                char temp = s[l];
                s[l] = s[r];
                s[r] = temp;
                l++; r--;
            }
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            char[] a = { 'h', 'e', 'l', 'l', 'o' };
            reverseString(a);
            for (char x : a) {
                System.out.print(x + " ");
            }

        }

    }
