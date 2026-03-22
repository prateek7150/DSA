import java.util.Arrays;
import java.util.HashSet;

public class UnioinOfTwoSortedArrays {
    public static int[] union(int arr1[], int arr2[]) {
        HashSet<Integer> set = new HashSet<>();

        for (int ele : arr1) {
            set.add(ele);
        }
        for (int ele : arr2) {
            set.add(ele);
        }

        int result[] = new int[set.size()];
        int index = 0;

        for (int ele : set) {
            result[index++] = ele;
        }

        return result;

    }

    public static void print(int arr[]) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr1[] = { 1, 2, 3, 1, 4, 5, 6, 7 };
        int arr2[] = { 1, 2, 3, 4, 5, 6, 7 };
        print(arr1);
        print(arr2);

        int result[] = union(arr1, arr2);
        Arrays.sort(result);
        print(result);
    }
}
