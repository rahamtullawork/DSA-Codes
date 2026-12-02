// First occurrence of a number using binary search

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Day9FirstOccurenceBinaryS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[22];
        Random random = new Random();

        // Generate random elements
        for (int i = 0; i < arr.length; i = i + 2) {
            arr[i] = random.nextInt(100);
            arr[i + 1] = arr[i];
        }

        // Sort the array
        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr));

        System.out.println("Enter a element to find the first occurrence of it: ");
        int key = sc.nextInt();

        int low = 0;
        int high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == key) {
                ans = mid;
                high = mid - 1;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

        }

        if (ans != -1) {
            System.out.println("First occurrence of the element " + key + " is: " + (ans + 1));
        } else {
            System.out.println("Element not found");
        }
        sc.close();

    }
}