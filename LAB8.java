import java.util.Arrays;

public class LAB8 {
    public static void main(String[] args) {
        Integer[] a = {5, 7, 3, 9, 19};
        Double[]  b = {10.5, 15.3, 8.7, 20.1, 25.0};
        Float[]   c = {1.1f, 2.2f, 3.3f, 4.4f};

        subtract(a);
        subtract(b);
        subtract(c);
    }

    static void subtract(Number[] arr) {
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < arr.length - 1; i++) {
            double x = arr[i].doubleValue();
            double y = arr[i + 1].doubleValue();
            if (arr instanceof Integer[])   arr[i] = (int)(y - x);
            if (arr instanceof Double[])    arr[i] = y - x;
            if (arr instanceof Float[])     arr[i] = (float)(y - x);
        }
        arr[arr.length - 1] = null;
        System.out.println(Arrays.toString(Arrays.copyOf(arr, arr.length - 1)));
    }
}