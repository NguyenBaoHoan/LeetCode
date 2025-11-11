package String;

import java.util.HashSet;
import java.util.Scanner;
import java.util.TreeSet;

public class chiXuatHienS1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập hai chuỗi
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        // Tạo tập hợp từ chuỗi s1 và s2
        HashSet<Character> set1 = new HashSet<>();
        HashSet<Character> set2 = new HashSet<>();

        for (char x : s1.toCharArray()) {
            set1.add(x);
        }
        for (char x : s2.toCharArray()) {
            set2.add(x);
        }

        // Lưu bản sao ban đầu của set2 (để tránh thay đổi khi xử lý set1)
        HashSet<Character> originalSet2 = new HashSet<>(set2);
        HashSet<Character> originalSet1 = new HashSet<>(set1);
        // Xử lý các ký tự chỉ xuất hiện trong s1 (không trong s2)
        set1.removeAll(set2);
        TreeSet<Character> sortSet1 = new TreeSet<>(set1);
        for (char x : sortSet1) {
            System.out.print(x);
        }
        System.out.println();

        // Xử lý các ký tự chỉ xuất hiện trong s2 (không trong s1)
        originalSet2.removeAll(originalSet1); // Sử dụng bản sao gốc
        TreeSet<Character> sortSet2 = new TreeSet<>(originalSet2);
        for (char x : sortSet2) {
            System.out.print(x);
        }
        
    }
}
