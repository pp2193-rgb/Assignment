import java.util.Scanner;
public class Weekly_Assignments{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 1. Take the input for a number
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();
        // Convert to positive if the user enters a negative number
        number = Math.abs(number);
        long tempNum = number;
        // 2. Find the count of digits in the number
        int count = 0;
        if (number == 0) {
            count = 1; // Special case for the number 0
        } else {
            while (tempNum != 0) {
                count++;
                tempNum /= 10;
            }
        }
        // 3. Find the digits in the number and save them in an array
        int[] digits = new int[count];
        tempNum = number; // Reset tempNum to the original positive number
        for (int i = 0; i < count; i++) {
            digits[i] = (int) (tempNum % 10);
            tempNum /= 10;
        }
        // 4. Define a frequency array of size 10 and loop through the digits array
        int[] frequency = new int[10];
        for (int i = 0; i < count; i++) {
            // The value of the digit acts as the index for the frequency array
            frequency[digits[i]]++;
        }
        // 5. Display the frequency of each digit
        System.out.println("\nFrequency of each digit:");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " occurs " + frequency[i] + " time(s)");
            }
        }
        scanner.close();
    }
}