package Array;

import java.util.Scanner;

// bất lợi là phải nhỏ hơn int 
// và -1 cnt[-1]=> lỗi
// 0 <= a[i] <= 10^9 ==> cancel
// -10^3 <= a[i] <= 10^3 ==> cancel

public class countDifferentElement2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] cnt = new int[1000001];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++)
        {
            cnt[a[i]] = 1;
        }
        int dem = 0; 
        for(int i = 0; i < 1000001; i++)
        {
            if(cnt[i] == 1)
                ++dem;
        }
        System.out.println(dem);
    }
}
