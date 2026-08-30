public class EvenOdd {
    public static void main(String[] args) {
        int number = 15;

        // A number is even if it's divisible by 2 with no remainder
        if (number % 2 == 0) {
            System.out.println(number + " is an Even number.");
        } else {
            System.out.println(number + " is an Odd number.");
        }
    }
}
