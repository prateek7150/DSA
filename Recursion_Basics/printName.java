public class printName {
    public static void PrintName(int i, int n) {
        if (i > n) {
            return;
        }

        System.out.println("Learning Recursion");

        PrintName(i + 1, n);
    }

    public static void main(String[] args) {

        PrintName(0, 5);

    }
}