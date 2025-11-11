package Map;

import java.util.HashMap;
import java.util.Scanner;

public class B217ContainsDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int x : nums) {
            if(map.containsKey(x)) {
                System.out.println("true");
                return;
            }   
            else{
                map.put(x, 1);
            }
        }
        System.out.println("false");
    }
}
