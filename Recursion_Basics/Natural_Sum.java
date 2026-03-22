public class Natural_Sum {
    public static void sum_of_n(int i, int sum) {
        if (i < 1) {
            System.out.print(sum + " ");

            return;
        }
        sum_of_n(i - 1, sum + i);
    }

    public static void main(String[] args) {

        sum_of_n(5, 0);

    }

}
