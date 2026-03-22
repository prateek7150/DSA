public class ArmstrongNumber {
    public static boolean isArmstrongNumber(int number) {
        int checkNumber = number;
        int sum = 0;
        while (number > 0) {
            int lastDigit = number % 10;

            sum = sum + (lastDigit * lastDigit * lastDigit);

            number = number / 10;

        }

        return sum == checkNumber;

    }

    public static void main(String[] args) {
        System.out.println(isArmstrongNumber(371));
    }

}
