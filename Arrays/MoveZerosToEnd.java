public class MoveZerosToEnd {
    public static void moveZeros(int arr[]) {
        int n = arr.length;

        int index = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill the remaining position with zeros

        while (index < n) {
            arr[index] = 0;
            index++;
        }

    }

    public static void print(int arr[]) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = { 1, 0, 2, 3, 2, 0, 0, 4, 5, 1 };
        print(arr);

        moveZeros(arr);

        print(arr);
    }

}
