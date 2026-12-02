public class Day9FindingMissingNumber {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5, 7, 8, 9, 10 };

        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length + 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == mid + 1) {
                low = mid + 1;
            } else {
                ans = mid + 1;
                high = mid - 1;
            }
        }

        System.out.println("Missing number: " + ans);
    }
}