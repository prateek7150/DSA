import java.util.Arrays;
import java.util.HashSet;

public class IntersectionOfTwoArrays {
    public static int[] intersection(int arr1[], int arr2[]) {
        HashSet<Integer> set = new HashSet<>();

        for (int ele : arr1) {
            set.add(ele);
        }
        HashSet<Integer> resultSet = new HashSet<>();

        for (int ele : arr2) {
            if (set.contains(ele)) {
                resultSet.add(ele);
            }
        }

        int result[] = new int[resultSet.size()];
        int index = 0;

        for (int ele : resultSet) {
            result[index++] = ele;
        }

        Arrays.sort(result);

        return result;

    }

    public static void print(int arr[]) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr1[] = { 1, 2, 3, 45, 6, 7, 8 };
        print(arr1);
        int arr2[] = { 1, 2, 3, 45, 99, 6, 8 };
        print(arr2);

        int result[] = intersection(arr1, arr2);
        print(result);
    }
}
