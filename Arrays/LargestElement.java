public class LargestElement {
    public static int largestElement(int arr[]) {
        int n = arr.length;
        int largest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        return largest;
    }

    public static void main(String[] args) {
        int arr[] = { 12, 22, 28, 98, 36, 65 };
        System.out.println(largestElement(arr));

    }
}