package Map;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
public class B12Map {
    // TÍNH CHẤT CỦA MAP: 
    // - HASHMAP: không có key giống nhau
    // - LinkedHashMap<Integer, Integer> map = new LinketHashMap<>();
        // khác HashMap là thứ tự được xếp ban đầu
    // - TreeMap được cài đặt bằng cây đỏ đen, key trong TreeMap được sắp xếp theo thứ tự tăng dần
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1,2);
        map.put(1,4);
        map.put(3,4);
        Set<Map.Entry<Integer, Integer  >> entrySet = map.entrySet();
        for(Map.Entry<Integer, Integer> entry : entrySet){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        

    }
}
