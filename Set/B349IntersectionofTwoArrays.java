package Set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class B349IntersectionofTwoArrays {

    static public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> res = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }
        for(int num : res){
            if(set1.contains(num)){
                    res.add(num);
            }
        }

        int[] array = res.stream().mapToInt(Integer::intValue).toArray();
        return array;


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int[] a1 = new int[n1];
        int[] a2 = new int[n2];

        for (int i = 0; i < n1; i++) {
            a1[i] = sc.nextInt();
        }
        for (int i = 0; i < n2; i++) {
            a2[i] = sc.nextInt();
        }

    }

}
