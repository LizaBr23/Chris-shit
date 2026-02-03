import java.util.Arrays;

public class ArrayEqualityExample {
    public static void main(String[] args) {
        int[] array1 = {1, 2, 3};
        int[] array2 = {1, 2, 3};
        int[] array3 = array1;

        // 1. Using ==
        System.out.println("array1 == array2: " + (array1 == array2)); // false
        System.out.println("array1 == array3: " + (array1 == array3)); // true

        // 2. Using array.equals() - same as Object.equals()
        System.out.println("array1.equals(array2): " + array1.equals(array2)); // false
        System.out.println("array1.equals(array3): " + array1.equals(array3)); // true

        // 3. Using Arrays.equals() - compares contents
        System.out.println("Arrays.equals(array1, array2): " + Arrays.equals(array1, array2)); // true
        System.out.println("Arrays.equals(array1, array3): " + Arrays.equals(array1, array3)); // true
    }
}