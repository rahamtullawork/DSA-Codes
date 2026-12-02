import java.util.Arrays;
import java.util.Random;

public class Day10BubbleSort {
    public static void main(String[] args) {
        int[] arr = new int[5];
        Random random = new Random();

        for (int i = 0; i < arr.length; i ++) {
            arr[i] = random.nextInt(100);
        }

        System.out.println("Before sorting array elements: ");
        System.out.println(Arrays.toString(arr));
        arr = bubbleSort(arr);

        System.out.println("Array Elements after sorting: ");
        System.out.println(Arrays.toString(arr));

    }

    public static int [] bubbleSort(int [] arr){

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length- 1; j++){
                if(arr[j] > arr[j + 1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j+1] = temp;
                }
                //System.out.println("i = "+i +"  j =  "+ j);
            }
        }

        return arr;

    }
}
