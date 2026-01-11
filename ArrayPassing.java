import java.util.ArrayList;

public class ArrayPassing {
    String[] strings;

    ArrayPassing(String[] strings) {
        strings = new String[5];
        strings[0] = "Hello";
        strings[1] = "Hello";
        strings[2] = "Hello";
        strings[3] = "Hello";
        strings[4] = "Hello";
        this.strings = strings;
    }

    public static void main(String[] args) {
        String[] array2 = null;

        ArrayPassing ap = new ArrayPassing(array2);

        for (String s : array2)
            System.out.println(s);
        // System.out.println(ap.strings);
    }
}
