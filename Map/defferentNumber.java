package Map;

import java.util.HashMap;
import java.util.Scanner;

public class defferentNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] a = new int[n]; 
        for(int i = 0; i < n; i++)
        {
            map.put(sc.nextInt(), 1);
        }
        System.out.println(map.size());

    }
}
