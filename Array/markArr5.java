package Array;

import java.util.Scanner;

public class markArr5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        int[] mark = new int[1000001];
        for(int i = 0; i < n; i++){
            mark[a[i]]++;
        }
        int max = mark[a[0]];
        int soI = a[0];
        for(int i = 0; i < n; i++){
            if(mark[a[i]] > max){
                max = mark[a[i]];
                soI = a[i];
            }
        }
        System.out.println(soI + " " + max);
    }
}
