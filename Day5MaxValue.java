import java.util.Random;
import java.util.Scanner;

public class Day5MaxValue {
    public static void main(String[] args) {
       // int arr[] = new int[2];
        int arr[] = {5,5,5};

        Scanner sc = new Scanner(System.in);

        Random rand = new Random();

        // for (int i = 0; i < arr.length; i++) {

        //     arr[i] = rand.nextInt(100) + 1;

        // }

        if(arr.length  == 0)
            return;

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i] + " ");
        }

        System.out.println();
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) 
                max = arr[i];
            
        }


        System.out.println("Max Value: "+max);
        sc.close();
    }
}
