import java.util.Scanner;
import java.util.Arrays;
public class Weekly_Assignments {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Level 2 Practice Programs ---");
            System.out.println("Select a program to run (1-10) or 0 to exit:");
            for (int i = 1; i <= 10; i++) {
                System.out.println(i + ". Program " + i);
            }
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Exiting.");
                break;
            }
            int choice = sc.nextInt();
            switch (choice) {
                case 0: exit = true; break;
                case 1: program1_ZaraBonus(); break;
                case 2: program2_YoungestTallest(); break;
                case 3: program3_LargestDigitsFixed(); break;
                case 4: program4_LargestDigitsDynamic(); break;
                case 5: program5_ReverseNumber(); break;
                case 6: program6_BMI_1D(); break;
                case 7: program7_BMI_2D(); break;
                case 8: program8_Grades_1D(); break;
                case 9: program9_Grades_2D(); break;
                case 10: program10_DigitFrequency(); break;
                default: System.out.println("Invalid choice. Please enter 1-10 or 0 to exit.");
            }
        }
        sc.close();
    }
    //1. Employee Bonus (Zara)
    public static void program1_ZaraBonus() {
        int employees = 10;
        double[] oldSalary = new double[employees];
        double[] yearsOfService = new double[employees];
        double[] newSalary = new double[employees];
        double[] bonusAmount = new double[employees];
        double totalBonus = 0, totalOldSalary = 0, totalNewSalary = 0;
        System.out.println("\n--- Program 1: Zara Employee Bonus ---");
        for (int i = 0; i < employees; i++) {
            System.out.print("Enter Salary for Employee " + (i + 1) + ": ");
            double sal = sc.nextDouble();
            System.out.print("Enter Years of Service for Employee " + (i + 1) + ": ");
            double yos = sc.nextDouble();
            if (sal <= 0 || yos < 0) {
                System.out.println("Invalid input! Salary and years must be positive. Try again.");
                i--; // Decrement index to repeat this iteration
            } else {
                oldSalary[i] = sal;
                yearsOfService[i] = yos;
            }
        }
        for (int i = 0; i < employees; i++) {
            if (yearsOfService[i] > 5) {
                bonusAmount[i] = oldSalary[i] * 0.05;
            } else {
                bonusAmount[i] = oldSalary[i] * 0.02;
            }
            newSalary[i] = oldSalary[i] + bonusAmount[i];

            totalBonus += bonusAmount[i];
            totalOldSalary += oldSalary[i];
            totalNewSalary += newSalary[i];
        }
        System.out.println("\nTotal Old Salary Payout: " + totalOldSalary);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary Payout: " + totalNewSalary);
    }
    //2. Youngest and Tallest (Amar, Akbar, Anthony)
    public static void program2_YoungestTallest() {
        String[] friends = {"Amar", "Akbar", "Anthony"};
        int[] age = new int[3];
        double[] height = new double[3];
        System.out.println("\n--- Program 2: Youngest and Tallest Friend ---");
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter age for " + friends[i] + ": ");
            age[i] = sc.nextInt();
            System.out.print("Enter height (in cm) for " + friends[i] + ": ");
            height[i] = sc.nextDouble();
        }
        int minAgeIndex = 0;
        int maxHeightIndex = 0;
        for (int i = 1; i < 3; i++) {
            if (age[i] < age[minAgeIndex]) minAgeIndex = i;
            if (height[i] > height[maxHeightIndex]) maxHeightIndex = i;
        }
        System.out.println("The youngest friend is " + friends[minAgeIndex] + " (Age: " + age[minAgeIndex] + ")");
        System.out.println("The tallest friend is " + friends[maxHeightIndex] + " (Height: " + height[maxHeightIndex] + ")");
    }
    //3. Largest and Second Largest Digit (Fixed Array)
    public static void program3_LargestDigitsFixed() {
        System.out.println("\n--- Program 3: Largest & Second Largest Digit (Fixed 10) ---");
        System.out.print("Enter a number: ");
        long number = Math.abs(sc.nextLong());
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        while (number != 0) {
            if (index == maxDigit) break;
            digits[index] = (int) (number % 10);
            number /= 10;
            index++;
        }
        int largest = -1, secondLargest = -1;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        System.out.println("Largest Digit: " + largest);
        System.out.println("Second Largest Digit: " + (secondLargest == -1 ? "None (all digits same)" : secondLargest));
    }
    // --- 4. Largest and Second Largest Digit (Dynamic Resize) ---
    public static void program4_LargestDigitsDynamic() {
        System.out.println("\n--- Program 4: Largest & Second Largest Digit (Dynamic Array) ---");
        System.out.print("Enter a very large number: ");
        sc.nextLine(); // consume newline
        String numStr = sc.nextLine().replace("-", ""); // Taking string to easily handle huge numbers for logic testing
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        for (int i = numStr.length() - 1; i >= 0; i--) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                System.arraycopy(digits, 0, temp, 0, digits.length);
                digits = temp;
                System.out.println("[Array resized to " + maxDigit + "]");
            }
            digits[index] = Character.getNumericValue(numStr.charAt(i));
            index++;
        }
        int largest = -1, secondLargest = -1;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        System.out.println("Largest Digit: " + largest);
        System.out.println("Second Largest Digit: " + (secondLargest == -1 ? "None (all digits same)" : secondLargest));
    }
    //5. Reverse a Number via Array
    public static void program5_ReverseNumber() {
        System.out.println("\n--- Program 5: Reverse Number Using Array ---");
        System.out.print("Enter a number: ");
        long number = Math.abs(sc.nextLong());
        long tempNum = number;
        int count = 0;
        while (tempNum != 0) {
            count++;
            tempNum /= 10;
        }
        if(count == 0) count = 1; // For input 0

        int[] digits = new int[count];
        tempNum = number;
        for (int i = 0; i < count; i++) {
            digits[i] = (int) (tempNum % 10);
            tempNum /= 10;
        }
        int[] reverseArray = new int[count];
        for (int i = 0; i < count; i++) {
            reverseArray[i] = digits[count - 1 - i];
        }
        System.out.print("Digits Array: " + Arrays.toString(digits) + "\n");
        System.out.print("Reversed Number Array Order: ");
        for (int i = 0; i < count; i++) {
            System.out.print(reverseArray[i] + " ");
        }
        System.out.println();
    }
    //Helper for BMI Category
    private static String getBMICategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 24.9) return "Normal";
        if (bmi < 29.9) return "Overweight";
        return "Obese";
    }

    //6. BMI 1D Array
    public static void program6_BMI_1D() {
        System.out.println("\n--- Program 6: BMI Calculator (1D Arrays) ---");
        System.out.print("Enter the number of persons: ");
        int n = sc.nextInt();
        double[] weight = new double[n];
        double[] height = new double[n];
        double[] bmi = new double[n];
        String[] status = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Person " + (i + 1) + " Weight (kg): ");
            weight[i] = sc.nextDouble();
            System.out.print("Person " + (i + 1) + " Height (m): ");
            height[i] = sc.nextDouble();
            bmi[i] = weight[i] / (height[i] * height[i]);
            status[i] = getBMICategory(bmi[i]);
        }
        System.out.printf("%-10s %-10s %-10s %-15s\n", "Height(m)", "Weight(kg)", "BMI", "Status");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-10.2f %-10.2f %-10.2f %-15s\n", height[i], weight[i], bmi[i], status[i]);
        }
    }

    //7. BMI 2D Array
    public static void program7_BMI_2D() {
        System.out.println("\n--- Program 7: BMI Calculator (2D Array) ---");
        System.out.print("Enter the number of persons: ");
        int n = sc.nextInt();
        double[][] personData = new double[n][3]; // [n][0] = wt, [n][1] = ht, [n][2] = bmi
        String[] weightStatus = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Person " + (i + 1) + " Weight (kg): ");
            double wt = sc.nextDouble();
            System.out.print("Person " + (i + 1) + " Height (m): ");
            double ht = sc.nextDouble();

            if (wt < 0 || ht < 0) {
                System.out.println("Values cannot be negative. Try again.");
                i--;
            } else {
                personData[i][0] = wt;
                personData[i][1] = ht;
                personData[i][2] = wt / (ht * ht);
                weightStatus[i] = getBMICategory(personData[i][2]);
            }
        }
        System.out.printf("%-10s %-10s %-10s %-15s\n", "Height(m)", "Weight(kg)", "BMI", "Status");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-10.2f %-10.2f %-10.2f %-15s\n", personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        }
    }
    // Helper for Grades
    private static String getGrade(double percentage) {
        if (percentage >= 90) return "A";
        if (percentage >= 80) return "B";
        if (percentage >= 70) return "C";
        if (percentage >= 60) return "D";
        return "F";
    }
    //8. Student Grades 1D Array
    public static void program8_Grades_1D() {
        System.out.println("\n--- Program 8: Student Grades (1D Arrays) ---");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        double[] physics = new double[n];
        double[] chem = new double[n];
        double[] math = new double[n];
        double[] percentage = new double[n];
        String[] grade = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print(" Physics Marks: "); double p = sc.nextDouble();
            System.out.print(" Chemistry Marks: "); double c = sc.nextDouble();
            System.out.print(" Maths Marks: "); double m = sc.nextDouble();
            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Marks cannot be negative. Please enter again.");
                i--;
            } else {
                physics[i] = p; chem[i] = c; math[i] = m;
                percentage[i] = ((p + c + m) / 300.0) * 100;
                grade[i] = getGrade(percentage[i]);
            }
        }
        System.out.printf("%-10s %-10s %-10s %-10s %-15s %-10s\n", "Student", "Physics", "Chemistry", "Maths", "Percentage(%)", "Grade");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-10d %-10.1f %-10.1f %-10.1f %-15.2f %-10s\n", (i + 1), physics[i], chem[i], math[i], percentage[i], grade[i]);
        }
    }
    // 9.Student Grades 2D Array
    public static void program9_Grades_2D() {
        System.out.println("\n--- Program 9: Student Grades (2D Array) ---");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        double[][] marks = new double[n][3]; // [n][0]=phy, [n][1]=chem, [n][2]=math
        double[] percentage = new double[n];
        String[] grade = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print(" Physics Marks: "); double p = sc.nextDouble();
            System.out.print(" Chemistry Marks: "); double c = sc.nextDouble();
            System.out.print(" Maths Marks: "); double m = sc.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Marks cannot be negative. Please enter again.");
                i--;
            } else {
                marks[i][0] = p; marks[i][1] = c; marks[i][2] = m;
                percentage[i] = ((p + c + m) / 300.0) * 100;
                grade[i] = getGrade(percentage[i]);
            }
        }
        System.out.printf("%-10s %-10s %-10s %-10s %-15s %-10s\n", "Student", "Physics", "Chemistry", "Maths", "Percentage(%)", "Grade");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-10d %-10.1f %-10.1f %-10.1f %-15.2f %-10s\n", (i + 1), marks[i][0], marks[i][1], marks[i][2], percentage[i], grade[i]);
        }
    }
    // --- 10. Digit Frequency ---
    public static void program10_DigitFrequency() {
        System.out.println("\n--- Program 10: Digit Frequency ---");
        System.out.print("Enter a number: ");
        long number = Math.abs(sc.nextLong());
        long tempNum = number;

        int count = 0;
        if (number == 0) {
            count = 1;
        } else {
            while (tempNum != 0) {
                count++;
                tempNum /= 10;
            }
        }
        int[] digits = new int[count];
        tempNum = number;
        for (int i = 0; i < count; i++) {
            digits[i] = (int) (tempNum % 10);
            tempNum /= 10;
        }
        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }
        System.out.println("Digit Frequencies:");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + ": " + frequency[i] + " times");
            }
        }
    }
}