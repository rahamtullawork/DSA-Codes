import java.util.Arrays;
import java.util.Random;

public class Day14InsertionSort {
    public static void main(String[] args) {
        int[] arr = new int[10];
        Random random = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100);
        }

        System.out.println("Before sorting array elements: ");
        System.out.println(Arrays.toString(arr));

        for(int i =1; i < arr.length; i++){
            int key = arr[i];
            int j = i -1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println("After sorting array elements: ");
        System.out.println(Arrays.toString(arr));

    }
}
