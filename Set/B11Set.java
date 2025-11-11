package Set;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class B11Set {
//     1. ĐỊNH NGHĨA SET
// - Set là một container mà mỗi phần tử trong đó là duy nhất, tức là sẽ không có 2 phần tử có giá trị giống nhau tồn tại trong set.
// - Set có tốc độ tìm kiếm phần tử cực kì nhanh nhờ được cài đặt bằng bảng băm (Hash table)
// 2. HashSet
// - HashSet chỉ lưu được các phần tử khác nhau. 
// - HashSet được cài đặt bằng bảng băm, vì thế tốc độ tìm kiếm phần tử đạt được là O(1). 
// - HashSet không có thứ tự, tức là các phần tử trong HashSet có thể xuất hiện nhiều thứ tự bất kì. -  --- HashSet chỉ lưu được các phần tử kiểu đối tượng
// 3. LinkedHashSet
// - LinkedHashSet chỉ lưu được các phần tử khác nhau. 
// - LinkedHashSet được cài đặt bằng bảng băm và danh sách liên kết, vì thế tốc độ tìm kiếm phần tử đạt được là O(1) . 
// -  LinkedHashSet có thứ tự là thứ tự bạn thêm các phần tử
//  vào set. 
// - LinkedHashSet chỉ lưu được các phần tử kiểu đối tượng.
// 4. Tree set
// - TreeSet chỉ lưu được các phần tử khác nhau. 
// - TreeSet được cài đặt bằng cây đỏ đen - (Red-black tree), các hàm tìm kiếm, xóa của TreeSet là LogN. 
// - TreeSet có thứ tự là thứ tự tăng dần. 
// - TreeSet chỉ lưu được các phần tử kiểu đối tượng.

    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        int[] a = { 1, 4, 4, 4, 2, 1, 3, 3 };
        for (int x : a) {
            set.add(x);
        }
        for (int x : set) {
            System.out.print(x + " ");
        }

    }
}
