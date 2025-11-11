package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class AplusB {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < n; i++)
        {
            int tmp = sc.nextInt();
            list.add(tmp);
        }
        int min = Collections.min(list);
        int cnt = 0;
        for(int num : list){
            if(num == min)
                ++cnt;
        }
        System.out.println(cnt);
    }
}