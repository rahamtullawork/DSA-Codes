// Conting the occurrences of a number using binary search

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Day9CountOccurenceBinaryS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // int[] arr = new int[22];
        // Random random = new Random();

        // // Generate random elements
        // for (int i = 0; i < arr.length; i = i + 2) {
        //     arr[i] = random.nextInt(100);
        //     arr[i+1]=arr[i];
        // }

        // // Sort the array
        // Arrays.sort(arr);

        int[] arr = {2, 4, 4, 4, 6, 8, 8, 8, 8, 10, 12, 12, 15, 18, 20};
        System.out.println(Arrays.toString(arr));

        System.out.println("Enter a element to find the first occurrence of it: ");
        int key = sc.nextInt();

        int low = 0;
        int high = arr.length-1;
        int first = -1;
        int last = -1;

        // Finding First Occurrence
        while (low <= high) {
            int mid = low + (high - low)/2;
            if(arr[mid] == key){
                first = mid;
                high = mid - 1;
            }
            else if(arr[mid] < key){
                low = mid + 1;
                
            }
            else{
                high = mid - 1;
            }
        }

        low = 0;
        high = arr.length-1;
        // Finding the Last Occurrence
        while (low <= high) {
            int mid = low + (high - low)/2;
            if(arr[mid] == key){
                last = mid;
                low = mid + 1;
            }
            else if(arr[mid] < key){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }

        if(first != -1){
            int count = last - first +1;
            System.out.println("Frequency of the element " +key+" is: "+count);
        }else{
            System.out.println("Element not found");
        }
        sc.close();

    }
}