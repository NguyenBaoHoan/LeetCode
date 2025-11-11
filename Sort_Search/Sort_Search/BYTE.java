package Sort_Search;
import java.nio.charset.StandardCharsets;

public class BYTE {

    public static byte[] stringToByteArray(String inputString) {
        return inputString.getBytes(StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {
        String myString = "NGUYENBAOHOAN";
        byte[] byteArray = stringToByteArray(myString);

        // In ra dạng Hexa để dễ nhìn
        System.out.println("Chuỗi '" + myString + "' ở dạng byte (hex):");
        for (byte b : byteArray) {
            System.out.format("%02X", b);
        }
        System.out.println(); 

        // In ra dạng bit (dài hơn)
        System.out.println("Chuỗi '" + myString + "' ở dạng bit:");
        for (byte b : byteArray) {
            String binaryString = String.format("%8s", Integer.toBinaryString(b & 0xFF)).replace(' ', '0');
            System.out.print(binaryString);
        }
        System.out.println();
    }
}