package Map;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class orderAppearance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        // Sử dụng LinkedHashMap để lưu các phần tử và thứ tự xuất hiện
        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

        // Đọc các phần tử và thêm vào map
        for (int i = 0; i < n; i++) {
        
            map.put(sc.nextInt(), 1);
        }
        for(int key : map.keySet()){
            System.out.println(key + " ");
        }
    }
}
