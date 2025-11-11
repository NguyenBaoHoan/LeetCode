package Sort_Search;

import java.util.Arrays;
import java.util.Scanner;

public class B26RemoveDuplicatesfromSortedArray {

    static public int removeDuplicates(int[] nums){
        int n = nums.length;
        if(n == 0 || n == 1){
            return n;
        }
        int i =1 , j = 1;
        while(j < n){
            if(nums[j] != nums[j-1])
            {
                nums[i] = nums[j];
                i++;
            }
            ++j;
        }
        return i;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int dup = removeDuplicates(a);
        System.out.println(dup);
        

    }
}