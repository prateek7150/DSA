public class NtoOne {
    public static void printNtoOne(int i, int n) {
        if (i < 1) {
            return;
        }
        System.out.println(i);

        printNtoOne(i - 1, n);
    }

    public static void main(String[] args) {
        printNtoOne(15, 1);
    }

}
