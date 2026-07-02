import java.util.Scanner;

public class k6 {
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = r.nextInt();

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " array elements:");
        for (int i = 0; i < size; i++) {
            numbers[i] = r.nextInt();
        }
        int max = numbers[0]; 
        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("The largest (maximum) element is: " + max);
    }
}


