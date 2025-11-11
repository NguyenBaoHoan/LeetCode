package Sort_Search;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class BTsortSumNumber {
    public static int countSum(int n) {
        int s = 0;
        while (n != 0) {
            s += n % 10;
            n /= 10;
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for(int i = 0; i < n; i++)
        {
            int tmp = sc.nextInt();
            a.add(tmp);
        }
        a.sort( new Comparator<Integer>() {
            public int compare(Integer o1, Integer o2){
                if(countSum(o1) != countSum(o2))
                    return countSum(o1) - countSum(o2);
                else
                    return o1 - o2;
            }
        });
        for(int x : a){
            System.out.print(x + " ");
        }
    }

}
