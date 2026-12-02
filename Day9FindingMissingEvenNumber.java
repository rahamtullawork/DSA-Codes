public class Day9FindingMissingEvenNumber {
    public static void main(String[] args) {

        int[] arr = { 2, 4, 6, 8, 10, 12, 16, 18, 20 };

        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length + 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == (mid * 2) + 2) {
                low = mid + 1;
            } else {
                ans = (mid * 2) + 2;
                high = mid - 1;
            }
        }

        System.out.println("Missing number: " + ans);
    }
}
