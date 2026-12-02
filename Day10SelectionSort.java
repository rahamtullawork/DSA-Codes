import java.util.Arrays;
import java.util.Random;

public class Day10SelectionSort {
    public static void main(String[] args) {
        int[] arr = new int[10];
        Random random = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100);
        }

        System.out.println("Before sorting array elements: ");
        System.out.println(Arrays.toString(arr));
        arr = selectionSort(arr);

        System.out.println("Array Elements after sorting: ");
        System.out.println(Arrays.toString(arr));

    }

    private static int[] selectionSort(int[] arr) {

        for(int i = 0; i < arr.length-1; i++){
            int min = i;

            for(int j = i + 1; j < arr.length; j++){
                if(arr[j] < arr[min]){
                    min = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }

        return arr;
        
    }
}
