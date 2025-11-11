package String;

import java.math.BigInteger;
import java.util.Scanner;

public class bigIntegerClass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BigInteger a = new BigInteger("123498712598739434321343143124");
        BigInteger b = new BigInteger("12341561464359891238759123891483");
        System.out.println(a.add(b)); // cộng 2 số nguyên a, b
        System.out.println(a.subtract(b)); // trừ 2 số nguyên a, b
        System.out.println(a.multiply(b)); // nhân 2 số nguyên a, b
        System.out.println(a.divide(b)); // chia 2 số nguyên a, b 
        System.out.println(a.gcd(b)); // gcd
    }
} 