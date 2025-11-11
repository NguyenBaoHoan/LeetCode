package Sort_Search;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập n và mảng a
        int n = scanner.nextInt();
        int[] a = new int[n];

        // Nhập các phần tử vào mảng a
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        // Sắp xếp mảng a
        Arrays.sort(a);

        // Khởi tạo các biến
        int ans = 1;
        int cnt = 1;
        int res = a[0];

        // Thêm 10^18 vào cuối mảng
        long maxValue = (long) Math.pow(10, 18);
        a = Arrays.copyOf(a, a.length + 1);
        a[a.length - 1] = (int) maxValue;

        // Duyệt qua mảng để tìm kết quả
        for (int i = 1; i <= n; i++) {
            if (a[i] == a[i - 1]) {
                cnt++;
            } else {
                if (cnt > ans) {
                    ans = cnt;
                    res = a[i - 1];
                }
                cnt = 1;
            }
        }

        // In kết quả
        System.out.println(res + " " + ans);
    }
}
