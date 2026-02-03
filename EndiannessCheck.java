import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class EndiannessCheck {
    public static void main(String[] args) {
        int x = 0x12345678;

        // Allocate 4 bytes and put the int
        ByteBuffer buffer = ByteBuffer.allocate(4);
        buffer.putInt(x);

        // Get the underlying byte array
        byte[] bytes = buffer.array();

        // Check the first byte
        if ((bytes[0] & 0xFF) == 0x12) {
            System.out.println("This machine is Big Endian");
        } else if ((bytes[0] & 0xFF) == 0x78) {
            System.out.println("This machine is Little Endian");
        } else {
            System.out.println("This machine is Weird");
        }

        // Optional: show detected default order
        System.out.println("Java default ByteOrder: " + ByteOrder.nativeOrder());
    }
}
