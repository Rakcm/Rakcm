import java.util.Scanner;

public class k5 {
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int size = r.nextInt();  

        int[] numbers = new int[size];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            numbers[i] = r.nextInt();  
        }
        int evenCount = 0;
        int oddCount = 0;
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Even numbers count: " + evenCount);
        System.out.println("Odd numbers count: " + oddCount);
    }
}

    
    
