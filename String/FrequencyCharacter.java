package String;
import java.util.HashMap;
import java.util.Scanner;

public class FrequencyCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        HashMap<Character, Integer> map = new HashMap<>();

        // Đếm số lần xuất hiện của từng ký tự
        for (char x : s.toCharArray()) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        char maxChar = ' ';
        int maxFrequency = 0;

        char minChar = ' ';
        int minFrequency = Integer.MAX_VALUE;

        // Tìm ký tự có tần số lớn nhất và nhỏ nhất, ưu tiên ký tự từ điển lớn hơn
        for (char key : map.keySet()) {
            int frequency = map.get(key);

            // Cập nhật cho ký tự có tần số lớn nhất
            if (frequency > maxFrequency || (frequency == maxFrequency && key > maxChar)) {
                maxChar = key;
                maxFrequency = frequency;
            }

            // Cập nhật cho ký tự có tần số nhỏ nhất
            if (frequency < minFrequency || (frequency == minFrequency && key > minChar)) {
                minChar = key;
                minFrequency = frequency;
            }
        }

        // In kết quả
        System.out.println(maxChar + " " + maxFrequency);
        System.out.println(minChar + " " + minFrequency);
    }
}
