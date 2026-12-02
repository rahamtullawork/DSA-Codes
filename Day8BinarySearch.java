import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Day8BinarySearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];
        Random random = new Random();

        // Generate random elements
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100);
        }

        // Sort the array
        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr));

        System.out.println("Enter element to be search: ");
        int search = sc.nextInt();

        int left = 0;
        int right = arr.length - 1;
        // int found = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == search) {
                System.out.println("Element found at index: " + (mid + 1));
                return;
            }

            else if (arr[mid] < search) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // if(found != -1){
        // System.out.println("Element found at index: " +(found+1));
        // }

        System.out.println("Element is not found");

        sc.close();

    }
}
