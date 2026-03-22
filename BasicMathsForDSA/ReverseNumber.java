public class ReverseNumber {
    public static int reverseNumber(int number) {
        int rev = 0;
        while (number > 0) {
            int digit = number % 10;
            rev = (rev * 10) + digit;

            number = number / 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        System.out.println(reverseNumber(7789));
    }

}
