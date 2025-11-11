package Array;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class B88MergeSortedArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int a[] = new int[n];

        int b[] = new int[m];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
        ArrayList<Integer> arr = new ArrayList<>();

        // Bước 2: Thêm phần tử hợp lệ của nums1 (m phần tử đầu)
        for (int i = 0; i < m; i++) {
            arr.add(a[i]);
        }

        // Bước 3: Thêm toàn bộ phần tử từ nums2
        for (int i = 0; i < n; i++) {
            arr.add(b[i]);
        }

        // Bước 4: Sắp xếp danh sách
        Collections.sort(arr);

        // Bước 5: Gán lại giá trị từ danh sách vào nums1
        for (int i = 0; i < m + n; i++) {
            a[i] = arr.get(i);
        }
    }
}
