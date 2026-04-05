import java.util.*;
public class Weekly_Assignments {
    public static void question1() {
        Scanner sc = new Scanner(System.in);
        int[] ages = new int[10];
        for (int i = 0; i < 10; i++) ages[i] = sc.nextInt();
        for (int age : ages) {
            if (age < 0) System.out.println("Invalid age");
            else if (age >= 18) System.out.println("The student with the age " + age + " can vote.");
            else System.out.println("The student with the age " + age + " cannot vote.");
        }
    }
    public static void question2() {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        for (int i = 0; i < 5; i++) arr[i] = sc.nextInt();
        for (int num : arr) {
            if (num > 0) {
                if (num % 2 == 0) System.out.println(num + " is positive and even");
                else System.out.println(num + " is positive and odd");
            } else if (num < 0) System.out.println(num + " is negative");
            else System.out.println(num + " is zero");
        }
        if (arr[0] == arr[4]) System.out.println("First and last are equal");
        else if (arr[0] > arr[4]) System.out.println("First is greater than last");
        else System.out.println("First is less than last");
    }
    public static void question3() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[] table = new int[10];
        for (int i = 1; i <= 10; i++) table[i - 1] = num * i;
        for (int i = 1; i <= 10; i++) System.out.println(num + " * " + i + " = " + table[i - 1]);
    }
    public static void question4() {
        Scanner sc = new Scanner(System.in);
        double[] arr = new double[10];
        double total = 0;
        int index = 0;
        while (true) {
            double n = sc.nextDouble();
            if (n <= 0 || index == 10) break;
            arr[index++] = n;
        }
        for (int i = 0; i < index; i++) {
            System.out.println(arr[i]);
            total += arr[i];
        }
        System.out.println("Total = " + total);
    }
    public static void question5() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[] res = new int[4];
        int idx = 0;
        for (int i = 6; i <= 9; i++) res[idx++] = num * i;
        idx = 0;
        for (int i = 6; i <= 9; i++) System.out.println(num + " * " + i + " = " + res[idx++]);
    }
    public static void question6() {
        Scanner sc = new Scanner(System.in);
        double[] h = new double[11];
        double sum = 0;
        for (int i = 0; i < 11; i++) {
            h[i] = sc.nextDouble();
            sum += h[i];
        }
        System.out.println("Mean height = " + (sum / 11));
    }
    public static void question7() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if (num <= 0) {
            System.out.println("Invalid input");
            return;
        }
        int[] odd = new int[num / 2 + 1];
        int[] even = new int[num / 2 + 1];
        int o = 0, e = 0;
        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0) even[e++] = i;
            else odd[o++] = i;
        }
        System.out.println("Odd numbers:");
        for (int i = 0; i < o; i++) System.out.print(odd[i] + " ");
        System.out.println("\nEven numbers:");
        for (int i = 0; i < e; i++) System.out.print(even[i] + " ");
    }
    public static void question8() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int max = 10;
        int[] f = new int[max];
        int idx = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                if (idx == max) {
                    max *= 2;
                    f = Arrays.copyOf(f, max);
                }
                f[idx++] = i;
            }
        }
        for (int i = 0; i < idx; i++) System.out.print(f[i] + " ");
    }
    public static void question9() {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] m = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                m[i][j] = sc.nextInt();

        int[] a = new int[r * c];
        int idx = 0;
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[idx++] = m[i][j];

        for (int v : a) System.out.print(v + " ");
    }
    public static void question10() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if (num <= 0) {
            System.out.println("Invalid input");
            return;
        }
        String[] a = new String[num + 1];
        for (int i = 1; i <= num; i++) {
            if (i % 3 == 0 && i % 5 == 0) a[i] = "FizzBuzz";
            else if (i % 3 == 0) a[i] = "Fizz";
            else if (i % 5 == 0) a[i] = "Buzz";
            else a[i] = String.valueOf(i);
        }
        for (int i = 1; i <= num; i++)
            System.out.println("Position " + i + " = " + a[i]);
    }
    public static void main(String[] args) {
        question1();
        question2();
        question3();
        question4();
        question5();
        question6();
        question7();
        question8();
        question9();
        question10();
    }
}