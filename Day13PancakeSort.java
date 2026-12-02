import java.util.Arrays;
import java.util.Random;

public class Day13PancakeSort {
    public static void main(String[] args) {
        int[] arr = new int[10];
        Random random = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100);
        }

        System.out.println("Before sorting array elements: ");
        System.out.println(Arrays.toString(arr));

        for(int size = arr.length-1; size > 1; size-- ){
            int max =0;
            for(int i = 1; i < size; i++){
                if(arr[i] > arr[max]){
                    max = i;
                }
            }
            int left =0;
            int right = max;

            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            left = 0;
            right = size -1;

            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        System.out.println("After sorting array elements: ");
        System.out.println(Arrays.toString(arr));

    }
}
