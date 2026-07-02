public class k4 {
  public static void main(String[] args) {
    int sumOfDigits = 0;
    int number;
    int temp = number;

    while (temp > 0) {
        int digit = temp % 10;
        sumOfDigits += digit;
        temp /= 10;
    }

    return (number % sumOfDigits == 0);
}

public static void main(String[] args) {
    int num1 = 18;
    int num2 = 17;

    System.out.println(num1 + " is Harshad: " + isHarshad(num1)); // Output: true
    System.out.println(num2 + " is Harshad: " + isHarshad(num2)); // Output: false
}
  }
