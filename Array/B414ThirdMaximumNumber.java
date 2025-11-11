package Array;

import java.util.Arrays;
import java.util.Scanner;

import String.sort1;

public class B414ThirdMaximumNumber {

    static public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int res = nums[nums.length - 1];
        int c = 1;
        for (int i = nums.length - 1; i >= 1; i--) {
            if(nums[i] != nums[i-1]){
                ++c;
                if(c == 3)
                res = nums[i - 1];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int res = thirdMax(a);
        System.out.println(res);
    }
}