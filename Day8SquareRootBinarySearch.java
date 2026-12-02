import java.util.Scanner;

public class Day8SquareRootBinarySearch {
    public static int sqrt(int n) {

        if (n < 2)
            return n;

        int ans = 0;
        int left = 1;
        int right = n / 2;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long square = (long) mid * mid;

            if (square == n) {
                return mid;
            } else if (square < n) {
                ans = mid;
                left = mid + 1;
                System.out.println("in else if" + ans);
            } else {
                right = mid - 1;
                System.out.println("in else right value: "+right);
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value(16,49...):");
        int n = sc.nextInt();

        System.out.println("Square root of " + n + ": " + sqrt(n));

        sc.close();
    }
}
