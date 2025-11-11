package Sort_Search;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class B11Linear {

    public static boolean LinearSearch(ArrayList<Integer> arr, int n, int x)
    {
        for(int i = 0; i < n; i++)
        {
            if(x == arr.get(i))
                return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> a = new ArrayList<>();
        int n = sc.nextInt();
        for(int i = 0; i < n; i++)
        {
            int tmp = sc.nextInt();
            a.add(i);
        }
        // for(int i = 0; i < n - 1; i++)
        // {
        //     for(int j = i + 1; j < n; j++)
        //     {
        //         if(a.get[i] % 2 == 0)
        //         {
        //             int tmp = a[i];
        //             a[i] = a[j];
        //             a[j] = tmp;
        //         }
        //     }
        // }


    }
}