package Sort_Search;
import java.util.HashMap;
import java.util.Scanner;

public class BTdefferentNumberWithFrequency {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
            if(map.containsKey(a[i])){
                int frequency = map.get(a[i]);
                ++frequency;
                map.put(a[i], frequency); 
            }
            else{
                map.put(a[i], 1);
            }
        }
    }
}