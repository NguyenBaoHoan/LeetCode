package Sort_Search;

import java.util.Arrays;
import java.util.Scanner;

public class B215KthLargestElementinanArray {
    static int findKthLargest(int[] nums, int k){
        Arrays.sort(nums);
        int i =  nums.length - k;
        return nums[i];

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        System.out.println(findKthLargest(a, k));
    }
}